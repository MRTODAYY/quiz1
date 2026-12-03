package com.example.quiz;

import com.example.quiz.mapper.UserMapper;
import com.example.quiz.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.List;

@SpringBootTest
class QuizApplicationTests {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void testSaveUser(){
        User user = new User();
        user.setUserName("toms");
        user.setUserPassword("password123");
        user.setUserRole(0);
        user.setIsDelete(0);

        Date now = new Date();
        user.setCreateTime(now);
        user.setUpdateTime(now);

        // 执行插入，result 是受影响行数，成功为 1
        int result = userMapper.saveUser(user);
        System.out.println(result);

        // @Options 生效：数据库自增id自动回填到user对象
        System.out.println(user.getId());
    }
    @Test
    public void testExistsByName(){
        String name = "toms";
        int result = userMapper.existsByName(name);
        System.out.println(result);
    }

    @Test
    public void testDeleteUserById(){
        Long id = 1L;
        int result = userMapper.deleteUserById(id);
        System.out.println(result);
    }

    @Test
    public void testDeleteUserByUsername(){
        String username = "toms";
        int result = userMapper.deleteByUsername(username);
        System.out.println(result);
    }

}
