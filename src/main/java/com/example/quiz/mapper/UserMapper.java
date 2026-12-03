package com.example.quiz.mapper;

import com.example.quiz.model.user.User;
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

    //hard delete：按 id 物理删除，数据行直接从表里消失
    @Delete("DELETE FROM `user` WHERE id = #{id}")
    public int hardDeleteById(@Param("id") Long id);

    //hard delete：按用户名物理删除
    @Delete("DELETE FROM `user` WHERE userName = #{username}")
    public int hardDeleteByUsername(@Param("username") String username);
    @Select("SELECT COUNT(*) FROM user WHERE isDelete=0")
    public int count();

    @Select("SELECT * FROM user WHERE isDelete=0 limit #{start},#{pageSize}")
    public List<User> page(Integer start, Integer pageSize);

    @Select("SELECT * FROM user WHERE userName LIKE CONCAT('%', #{keyword}, '%') AND isDelete=0")
    List<User> findByName(String keyword);

    @Select("SELECT COUNT(*) FROM `user` WHERE userName = #{username} AND id != #{id} AND isDelete = 0")
    int existsByNameExcludeId(@Param("username") String username, @Param("id") Long id);

    @Update("<script>" +
            "UPDATE user SET userName = #{userName}" +
            "<if test='userPassword != null'>, userPassword = #{userPassword}</if>" +
            "<if test='userRole != null'>, userRole = #{userRole}</if>" +
            ", updateTime = #{updateTime} " +
            "WHERE id = #{id} AND isDelete = 0" +
            "</script>")
    int updateUser(User user);

    @Select("SELECT * FROM user WHERE userName = #{username} AND userPassword = #{password} AND isDelete = 0")
    User getByNameAndPassword(@Param("username") String username, @Param("password") String password);
}



