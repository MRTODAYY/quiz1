package com.example.quiz.service;

import com.example.quiz.model.Result;

public interface UserService {
    //add user to mysql
    Result saveUser(String username, String password, String checkpassword);
}