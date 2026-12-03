package com.example.quiz.service;

import com.example.quiz.model.question.QSBean;
import com.example.quiz.model.question.QSBeanOut;
import com.example.quiz.model.question.QSBeanOutManage;
import com.example.quiz.model.question.QSBeanPage;

import java.util.List;

public interface QuestionService {

    //插入新问题到数据库
    int insertQuestion(QSBean qsBean);

    //更新题目
    boolean updateQuestion(QSBean qsBean);

    //删除问题（逻辑删除：isDelete 置 1）
    //注意：这是接口，只有签名；实现写在 QuestionServiceImpl 里
    boolean delQuestion(Integer id);

    //获取5个新问题（给考生端，选项收成 list）
    List<QSBeanOut> getQuestions();

    //分页（给管理端，含正确答案）
    QSBeanPage page(Integer page, Integer pageSize);

    //通过关键词找题目列表（管理端，含正确答案）
    List<QSBeanOutManage> findByName(String keyword);
}
