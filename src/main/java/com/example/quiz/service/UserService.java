package com.example.quiz.service;

import com.example.quiz.model.user.PageBean;
import com.example.quiz.model.Result;
import com.example.quiz.model.user.User;

import java.util.List;

public interface UserService {

    //add user to mysql
    public Result saveUser(String username, String password, String checkpassword);

    //update user in mysql
    Result updateUser(Long id, String username, String password, String checkpassword, Integer userRole);

    //delete user by id;
    public boolean deleteUserById(Long id);

    //delete user by username;
    public boolean deleteUserByName(String username);

    //hard delete by id（物理删除，数据不可恢复）
    public boolean hardDeleteUserById(Long id);

    //hard delete by username（物理删除，数据不可恢复）
    public boolean hardDeleteUserByName(String username);
    //分页查询用户;
    public PageBean page(Integer page, Integer pageSize);

    //根据用户名关键字，查询用户
    List<User> findByName(String keyword);

    //用户登录
    User login(String username, String password);

}
