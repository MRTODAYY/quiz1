package com.example.quiz.mapper;

import com.example.quiz.model.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    /**
     * 查询所有用户
     */
    @Select("select * from user")
    List<User> list();

    /**
     * 按用户名统计：存在返回 1，不存在返回 0
     * 注意：列名是 userName，PPT 里的 useName 是错字，会报 Unknown column 'useName'
     */
    @Select("SELECT COUNT(*) FROM `user` WHERE userName = #{username} AND isDelete = 0")
    int existsByName(@Param("username") String username);

    /**
     * 新增用户
     * useGeneratedKeys=true：拿到自增主键
     * keyProperty="id"：把返回的自增id回填到user对象的id属性
     */
    @Insert("insert into user(userName, userPassword, isDelete, userRole, createTime, updateTime) " +
            "values(#{userName}, #{userPassword}, #{isDelete}, #{userRole}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int saveUser(User user);
    //根据id删除用户；
    @Update("UPDATE user SET isDelete = 1, updateTime = NOW() WHERE id = #{id} AND isDelete = 0")
    public int deleteUserById(@Param("id") Long id);

    //根据username删除用户；
    @Update("UPDATE user SET isDelete = 1, updateTime = NOW() WHERE userName = #{username} AND isDelete = 0")
    public int deleteByUsername(@Param("username") String username);

}
