package com.example.quiz.service.impl;

import com.example.quiz.mapper.UserMapper;
import com.example.quiz.model.user.PageBean;
import com.example.quiz.model.Result;
import com.example.quiz.model.user.User;
import com.example.quiz.service.UserService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service

public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    private static final String SALT = "com.quiz";
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9]+$");

    private String encryptPassword(String rawPassword) {
        return DigestUtils.md5DigestAsHex((SALT + rawPassword).getBytes());
    }

    private Result validateUsername(String username, Long excludeId) {
        if (StringUtils.isBlank(username)) {
            return Result.error("用户名不能为空");
        }
        if (!USERNAME_PATTERN.matcher(username).matches()) {
            return Result.error("用户名包含特殊字符");
        }
        int userExist = excludeId == null
                ? userMapper.existsByName(username)
                : userMapper.existsByNameExcludeId(username, excludeId);
        if (userExist > 0) {
            return Result.error("用户名已存在");
        }
        return null;
    }

    public Result saveUser(String username, String password, String checkpassword) {
        // 1.判空
        if (StringUtils.isAnyBlank(username, password, checkpassword)) {
            return Result.error("用户名或密码不能为空");
        }
        // 2.两次密码是否一致
        if (!password.equals(checkpassword)) {
            return Result.error("两次输入的密码不一致");
        }
        // 3.用户名正则与查重
        Result nameError = validateUsername(username, null);
        if (nameError != null) {
            return nameError;
        }

        // 4.MD5加盐加密与封装
        User user = new User();
        user.setUserName(username);
        user.setUserPassword(encryptPassword(password));
        user.setUserRole(0); //普通用户
        user.setIsDelete(0);
        Date now = new Date();
        user.setCreateTime(now);
        user.setUpdateTime(now);

        // 插入数据库
        int result = userMapper.saveUser(user);
        if (result > 0) {
            return Result.success("新增用户成功");
        } else {
            return Result.error("注册用户失败");
        }
    }

    @Override
    public Result updateUser(Long id, String username, String password, String checkpassword, Integer userRole) {
        if (id == null) {
            return Result.error("用户 id 不能为空");
        }
        Result nameError = validateUsername(username, id);
        if (nameError != null) {
            return nameError;
        }

        User user = new User();
        user.setId(id);
        user.setUserName(username);
        if (StringUtils.isNotBlank(password) || StringUtils.isNotBlank(checkpassword)) {
            if (StringUtils.isAnyBlank(password, checkpassword)) {
                return Result.error("请完整填写新密码和确认密码");
            }
            if (!password.equals(checkpassword)) {
                return Result.error("两次输入的密码不一致");
            }
            user.setUserPassword(encryptPassword(password));
        }
        if (userRole != null) {
            user.setUserRole(userRole);
        }
        user.setUpdateTime(new Date());

        int result = userMapper.updateUser(user);
        if (result > 0) {
            return Result.success("用户信息更新成功");
        }
        return Result.error("用户不存在或已被删除");
    }

    @Override
    public boolean deleteUserById(Long id) {
        int result = userMapper.deleteUserById(id);
        return result > 0;
    }

    @Override
    public boolean deleteUserByName(String username) {
        int result = userMapper.deleteByUsername(username);
        return result > 0;
    }

    @Override
    public boolean hardDeleteUserById(Long id) {
        int result = userMapper.hardDeleteById(id);
        return result > 0;
    }

    @Override
    public boolean hardDeleteUserByName(String username) {
        int result = userMapper.hardDeleteByUsername(username);
        return result > 0;
    }

    @Override
    public PageBean page(Integer page, Integer pageSize) {
        //获取总的记录数；
        Integer total=userMapper.count();
        //获取分页查询结果列表；
        Integer start = (page-1)*pageSize;
        List<User> userList=userMapper.page(start, pageSize);
        for (User user : userList) {
            user.setUserPassword("*******");
        }
        //封装PageBean对象；
        PageBean pageBean = new PageBean();
        pageBean.setTotal(total);
        pageBean.setRow(userList);
        return pageBean;
    }

    @Override
    public List<User> findByName(String keyword) {
        List<User> userList=userMapper.findByName(keyword);
        for(User user:userList){
            user.setUserPassword("*******");
        }
        return userList;
    }

    @Override
    public User login(String username, String password) {
        String encryptedPassword = encryptPassword(password);
        return userMapper.getByNameAndPassword(username, encryptedPassword);
    }

}

