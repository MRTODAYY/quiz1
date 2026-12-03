package com.example.quiz.service.impl;

import com.example.quiz.mapper.UserMapper;
import com.example.quiz.model.User.PageBean;
import com.example.quiz.model.quesrion.Result;
import com.example.quiz.model.User.User;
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

    public Result saveUser(String username, String password, String checkpassword) {
        // 1.判空
        if (StringUtils.isAnyBlank(username, password, checkpassword)) {
            return Result.error("用户名或密码不能为空");
        }
        // 2.两次密码是否一致
        if (!password.equals(checkpassword)) {
            return Result.error("两次输入的密码不一致");
        }
        // 3.用户名正则：只能字母数字
        String regex = "^[a-zA-Z0-9]+$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(username);
        if (!matcher.matches()) {
            return Result.error("用户名包含特殊字符");
        }

        // 查询数据库，确定是否已经存在用户名：count > 0 说明已存在
        int userExist = userMapper.existsByName(username);
        if (userExist > 0) {
            return Result.error("用户名已存在");
        }

        // 4.MD5加盐加密
        final String SALT = "com.quiz";
        String encryptedPassword = DigestUtils.md5DigestAsHex((SALT + password).getBytes());

        // 封装user对象
        User user = new User();
        user.setUserName(username);
        user.setUserPassword(encryptedPassword);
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


}

