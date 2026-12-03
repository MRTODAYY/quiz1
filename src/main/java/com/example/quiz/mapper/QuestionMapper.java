package com.example.quiz.mapper;

import com.example.quiz.model.question.Question;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface QuestionMapper {
    @Insert("INSERT INTO questions (questiontext,answer1text," +
            "answer1correct,answer2text, answer2correct, answer3text," +
            "answer3correct,answer4text, answer4correct, isDelete, createTime, updateTime)" +
            " VALUES (#{questionText},#{answer1Text}, #{answer1Correct}, #{answer2Text}, #{answer2Correct},#{answer3Text}, #{answer3Correct},#{answer4Text}, #{answer4Correct}, #{isDelete},#{createTime},#{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertQuestion(Question question);

    //根据id删除题目（questions.id 是 int，所以用 Integer）
    @Update("UPDATE questions SET isDelete = 1 WHERE id = #{id} AND isDelete = 0")
    public int delQuestionById(@Param("id") Integer id);

    //随机取 5 道未删除的题目（考生端每次答题抽题）
    @Select("SELECT * FROM `questions` WHERE isDelete = 0 ORDER BY RAND() LIMIT 5")
    public List<Question> getQuestions();

    //未删除题目总数（管理端分页用）
    @Select("SELECT COUNT(*) FROM `questions` WHERE isDelete = 0")
    public int count();

    //分页查询（管理端）
    @Select("SELECT * FROM `questions` WHERE isDelete = 0 LIMIT #{start}, #{pageSize}")
    public List<Question> page(@Param("start") Integer start, @Param("pageSize") Integer pageSize);

    //按题干关键词模糊查询（管理端）
    @Select("SELECT * FROM `questions` WHERE questionText LIKE CONCAT('%', #{keyword}, '%') AND isDelete = 0")
    public List<Question> findByName(@Param("keyword") String keyword);

    //更新题目（管理端）
    @Update("UPDATE questions SET questiontext = #{questionText}, " +
            "answer1text = #{answer1Text}, answer1correct = #{answer1Correct}, " +
            "answer2text = #{answer2Text}, answer2correct = #{answer2Correct}, " +
            "answer3text = #{answer3Text}, answer3correct = #{answer3Correct}, " +
            "answer4text = #{answer4Text}, answer4correct = #{answer4Correct}, " +
            "updateTime = #{updateTime} " +
            "WHERE id = #{id} AND isDelete = 0")
    int updateQuestion(Question question);

}


