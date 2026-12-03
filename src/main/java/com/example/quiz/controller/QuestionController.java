package com.example.quiz.controller;

import com.example.quiz.model.QSBean;
import com.example.quiz.model.QSBeanOut;
import com.example.quiz.model.Result;
import com.example.quiz.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @PostMapping("/addQuestion")
    public Result addQuestion(QSBean question) {
        int result = questionService.insertQuestion(question);
        if (result > 0) {
            return Result.success("插入新问题成功");
        } else {
            return Result.error("插入失败");
        }
    }
    @GetMapping("/delQuestion")
    public Result deleteQuestion(Integer id) {
        boolean success = questionService.delQuestion(id);
        if (success) {
            return Result.success("题目删除成功");
        }
        return Result.error("题目不存在或已被删除");
    }

    // 考生端：随机取 5 道题
    @GetMapping("/getQuestion")
    public Result getQuestion() {
        List<QSBeanOut> qsBeanOut = questionService.getQuestions();
        return Result.success(qsBeanOut);
    }

}
