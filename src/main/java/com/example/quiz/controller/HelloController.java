package com.example.quiz.controller;

import com.example.quiz.model.Result;
import com.example.quiz.model.SimpleUser;
import com.example.quiz.model.SimpleUser;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

//    @RequestMapping("/hello")
//    public String hello(){
//        System.out.println("hello");
//        return "hello world";
//    }
@RequestMapping("/hello")
public Result hello(){
    System.out.println("hello");
    return Result.success();
}

//    @RequestMapping("/simpleParam")
//    public String getParam(String name, Integer age) {
//        System.out.println(name + ":" + age);
//        return "ok";
//    }
@RequestMapping("/simpleParam")
public Result simpleParam(String name, Integer age){
    System.out.println(name + ":" + age);;
    return Result.success("simpleParam");
}

//    @RequestMapping("/simpleUser")
//    public Object getUser(SimpleUser user) {
//        System.out.println(user);
//        SimpleUser simpleUser = new SimpleUser();
//        simpleUser.setAge(user.getAge()+10);
//        simpleUser.setName(user.getName());
//        return simpleUser;
//    }
@RequestMapping("/simpleUser")
public Result getUser(SimpleUser user){
    SimpleUser simpleUser = new SimpleUser();
    simpleUser.setAge(user.getAge()+10);
    simpleUser.setName(user.getName());
    return Result.success(simpleUser);
}


}
