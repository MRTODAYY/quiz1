package com.example.quiz.controller;

import com.example.quiz.model.quesrion.QSBean;
import com.example.quiz.model.quesrion.QSBeanOut;
import com.example.quiz.model.quesrion.QSBeanOutManage;
import com.example.quiz.model.quesrion.QSBeanPage;
import com.example.quiz.model.quesrion.Result;
import com.example.quiz.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

    // 管理端：分页查询（含正确答案）
    @GetMapping("/questions")
    public Result getPage(@RequestParam(defaultValue = "1") Integer page,
                          @RequestParam(defaultValue = "5") Integer pageSize) {
        QSBeanPage qsBeanPage = questionService.page(page, pageSize);
        return Result.success(qsBeanPage);
    }

    // 管理端：按题干关键词模糊查询（含正确答案）
    @GetMapping("/findQuestion")
    public Result findQuestion(String keyword) {
        List<QSBeanOutManage> qsBeanOut = questionService.findByName(keyword);
        return Result.success(qsBeanOut);
    }

}
