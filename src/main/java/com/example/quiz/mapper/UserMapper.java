package com.example.quiz.mapper;

import com.example.quiz.model.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper {

    /**
     * 查询所有用户
     */
    @Select("select * from user")
    List<User> list();

    /**
     * 新增用户
     * useGeneratedKeys=true：拿到自增主键
     * keyProperty="id"：把返回的自增id回填到user对象的id属性
     */
    @Insert("insert into user(userName, userPassword, isDelete, userRole, createTime, updateTime) " +
            "values(#{userName}, #{userPassword}, #{isDelete}, #{userRole}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int saveUser(User user);
}
