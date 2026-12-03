package com.example.quiz.service;

import com.example.quiz.model.QSBean;
import com.example.quiz.model.QSBeanOut;

import java.util.List;

public interface QuestionService {

    //插入新问题到数据库
    int insertQuestion(QSBean qsBean);

    //删除问题（逻辑删除：isDelete 置 1）
    //注意：这是接口，只有签名；实现写在 QuestionServiceImpl 里
    boolean delQuestion(Integer id);

    //获取5个新问题（给考生端，选项收成 list）
    List<QSBeanOut> getQuestions();

    // ===== 以下 2 个方法等建好 QSBeanOutManage / QSBeanPage 三个类再放开 =====
    // //分页
    // QSBeanPage page(Integer page, Integer pageSize);
    //
    // //通过关键词找题目列表
    // List<QSBeanOutManage> findByName(String keyword);
}
