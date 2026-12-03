package com.example.quiz.service;

import com.example.quiz.model.Result;

public interface UserService {

    //add user to mysql
    public Result saveUser(String username, String password, String checkpassword);

    //delete user by id;
    public boolean deleteUserById(Long id);

    //delete user by username;
    public boolean deleteUserByName(String username);
}
