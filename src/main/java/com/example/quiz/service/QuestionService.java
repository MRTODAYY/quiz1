package com.example.quiz.service;

import com.example.quiz.model.QSBean;

public interface QuestionService {

    //插入新问题到数据库
    int insertQuestion(QSBean qsBean);

    //删除问题（逻辑删除：isDelete 置 1）
    //注意：这是接口，只有签名；实现写在 QuestionServiceImpl 里
    boolean delQuestion(Integer id);

    // ===== 以下 3 个方法等建好 QSBeanOut / QSBeanOutManage / QSBeanPage 三个类再放开 =====
    // //获取5个新问题
    // List<QSBeanOut> getQuestions();
    //
    // //分页
    // QSBeanPage page(Integer page, Integer pageSize);
    //
    // //通过关键词找题目列表
    // List<QSBeanOutManage> findByName(String keyword);
}
