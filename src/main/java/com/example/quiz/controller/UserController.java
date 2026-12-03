package com.example.quiz.controller;

import com.example.quiz.model.user.LoginRequest;
import com.example.quiz.model.user.PageBean;
import com.example.quiz.model.user.RegisterRequest;
import com.example.quiz.model.user.UpdateUserRequest;
import com.example.quiz.model.Result;
import com.example.quiz.model.user.User;
import com.example.quiz.service.UserService;
import com.example.quiz.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result login(@RequestBody LoginRequest loginRequest) {
        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();
        if (StringUtils.isAnyBlank(username, password)) {
            return Result.error("用户名或密码不能为空");
        }
        User userResult = userService.login(username.trim(), password);
        if (userResult != null) {
            Claims claims = Jwts.claims();
            claims.put("id", userResult.getId());
            claims.put("username", userResult.getUserName());

            String token = JwtUtil.generateTokenWithClaims(claims);
            Result result = Result.success("用户登录成功");
            result.setData(token);
            return result;
        }
        return Result.error("用户名或密码错误");
    }

    @PostMapping(value = "/register", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Result addUserJson(@RequestBody RegisterRequest request){
        return userService.saveUser(request.getUsername(), request.getPassword(), request.getCheckpassword());
    }

    @RequestMapping("/register")
    public Result addUser(String username, String password, String checkpassword){
        Result result = userService.saveUser(username, password, checkpassword);
        return result;
    }

    @PostMapping(value = "/updateUser", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Result updateUser(@RequestBody UpdateUserRequest request) {
        return userService.updateUser(
                request.getId(),
                request.getUsername(),
                request.getPassword(),
                request.getCheckpassword(),
                request.getUserRole()
        );
    }
    @GetMapping("/deleteById")
    public Result deleteUserById(Long id) {
        boolean success = userService.deleteUserById(id);
        if (success) {
            return Result.success("用户已删除");
        }
        return Result.error("用户不存在或已被删除");
    }

    @GetMapping("/deleteByName")
    public Result deleteUser(String username) {
        boolean success = userService.deleteUserByName(username);
        if (success) {
            return Result.success("用户已删除");
        }
        return Result.error("用户不存在或已被删除");
    }

    @GetMapping("/hardDeleteById")
    public Result hardDeleteUserById(Long id) {
        boolean success = userService.hardDeleteUserById(id);
        if (success) {
            return Result.success("用户已彻底删除");
        }
        return Result.error("用户不存在，删除失败");
    }

    @GetMapping("/hardDeleteByName")
    public Result hardDeleteUserByName(String username) {
        boolean success = userService.hardDeleteUserByName(username);
        if (success) {
            return Result.success("用户已彻底删除");
        }
        return Result.error("用户不存在，删除失败");
    }
    // 分页接口
    @GetMapping("/users")
    public Result getPage(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "5") Integer pageSize
    ){
        PageBean pageBean = userService.page(page, pageSize);
        return Result.success(pageBean);
    }

    // 模糊查询接口
    @GetMapping("/findUser")
    public Result getUser(String keyword){
        List<User> users = userService.findByName(keyword);
        return Result.success(users);
    }

}

//    @Autowired
//    private UserMapper userMapper;
//
//    //注册接口
//    @RequestMapping("/register")
//    public Result addUser(String username, String password, String checkpassword) {
//        // 1.判空
//        if (StringUtils.isAnyBlank(username, password, checkpassword)) {
//            return Result.error("用户名或密码不能为空");
//        }
//        // 2.两次密码是否一致
//        if (!password.equals(checkpassword)) {
//            return Result.error("两次输入的密码不一致");
//        }
//        // 3.用户名正则：只能字母数字
//        String regex = "^[a-zA-Z0-9]+$";
//        Pattern pattern = Pattern.compile(regex);
//        Matcher matcher = pattern.matcher(username);
//        if (!matcher.matches()) {
//            return Result.error("用户名包含特殊字符");
//        }
//
//        // ========== 新增：校验用户名是否已经存在 ==========
//        User existUser = userMapper.selectByUserName(username);
//        if (existUser != null) {
//            return Result.error("该用户名已被注册");
//        }
//
//        // 4.MD5加盐加密
//        final String SALT = "com.quiz";
//        String encryptedPassword = DigestUtils.md5DigestAsHex((SALT + password).getBytes());
//
//        // 封装user对象
//        User user = new User();
//        user.setUserName(username);
//        user.setUserPassword(encryptedPassword);
//        user.setUserRole(0); //普通用户
//        user.setIsDelete(0);
//        Date now = new Date();
//        user.setCreateTime(now);
//        user.setUpdateTime(now);
//
//        // 插入数据库
//        int result = userMapper.saveUser(user);
//        if (result > 0) {
//            return Result.success("新增用户成功");
//        } else {
//            return Result.error("注册用户失败");
//        }
//    }
//}
