package com.example.quiz.mapper;

import com.example.quiz.model.Question;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

@Mapper
public interface QuestionMapper {
    @Insert("INSERT INTO questions (questiontext,answer1text," +
            "answer1correct,answer2text, answer2correct, answer3text," +
            "answer3correct,answer4text, answer4correct, isDelete, createTime, updateTime)" +
            " VALUES (#{questionText},#{answer1Text}, #{answer1Correct}, #{answer2Text}, #{answer2Correct},#{answer3Text}, #{answer3Correct},#{answer4Text}, #{answer4Correct}, #{isDelete},#{createTime},#{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertQuestion(Question question);
}
