package com.example.quiz.model.quesrion;

import java.util.List;

/**
 * 给考生看的题目：题干 + 4 个选项
 * 注意它跟 Question 的区别：Question 是数据库实体（4 个选项摊平成 8 个字段），
 * QSBeanOut 是接口输出（选项收成一个 list），前端好渲染
 */
public class QSBeanOut {

    private String question;
    private List<AnsBean> answers;

    public QSBeanOut() {
    }

    public QSBeanOut(String question, List<AnsBean> answers) {
        this.question = question;
        this.answers = answers;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<AnsBean> getAnswers() {
        return answers;
    }

    public void setAnswers(List<AnsBean> answers) {
        this.answers = answers;
    }
}
