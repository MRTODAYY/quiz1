package com.example.quiz.model.question;

import java.util.List;

/**
 * 管理端看到的题目：题干 + 4 个选项文本 + 正确答案文本
 * 跟 QSBeanOut 的区别：这个是给管理员/老师看的，包含答案
 */
public class QSBeanOutManage {

    private Integer id;
    private String questionText;
    private List<String> options;
    private String answer;

    public QSBeanOutManage() {
    }

    public QSBeanOutManage(String questionText, List<String> options, String answer) {
        this.questionText = questionText;
        this.options = options;
        this.answer = answer;
    }

    public QSBeanOutManage(Integer id, String questionText, List<String> options, String answer) {
        this.id = id;
        this.questionText = questionText;
        this.options = options;
        this.answer = answer;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setOptions(List<String> options) {
        this.options = options;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}
