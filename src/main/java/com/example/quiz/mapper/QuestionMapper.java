package com.example.quiz.mapper;

import com.example.quiz.model.Question;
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

}


