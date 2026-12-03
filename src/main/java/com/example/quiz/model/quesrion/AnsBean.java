package com.example.quiz.model.quesrion;

/**
 * 单个选项：文本 + 是否正确
 * 给考生端的 JSON 长这样：{"text":"Java","correct":false}
 */
public class AnsBean {

    private String text;
    private Boolean correct;

    public AnsBean() {
    }

    public AnsBean(String text, Boolean correct) {
        this.text = text;
        this.correct = correct;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Boolean getCorrect() {
        return correct;
    }

    public void setCorrect(Boolean correct) {
        this.correct = correct;
    }
}
