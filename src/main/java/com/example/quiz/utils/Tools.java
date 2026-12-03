package com.example.quiz.utils;

import com.example.quiz.model.question.AnsBean;
import com.example.quiz.model.question.QSBeanOut;
import com.example.quiz.model.question.QSBeanOutManage;
import com.example.quiz.model.question.Question;

import java.util.ArrayList;
import java.util.List;

/**
 * 转换工具：数据库实体 → 接口输出对象
 */
public class Tools {

    private Tools() {
        // 工具类不实例化
    }

    /**
     * Question（4 个选项摊平成 8 个字段）→ QSBeanOut（选项收成一个 list）
     */
    public static List<QSBeanOut> convertToQSBeanList(List<Question> questionList) {
        List<QSBeanOut> result = new ArrayList<>();
        if (questionList == null || questionList.isEmpty()) {
            return result;
        }

        for (Question question : questionList) {
            QSBeanOut qsBean = new QSBeanOut();
            qsBean.setQuestion(question.getQuestionText());

            List<AnsBean> answers = new ArrayList<>();
            answers.add(new AnsBean(question.getAnswer1Text(), question.getAnswer1Correct()));
            answers.add(new AnsBean(question.getAnswer2Text(), question.getAnswer2Correct()));
            answers.add(new AnsBean(question.getAnswer3Text(), question.getAnswer3Correct()));
            answers.add(new AnsBean(question.getAnswer4Text(), question.getAnswer4Correct()));

            qsBean.setAnswers(answers);
            result.add(qsBean);
        }
        return result;
    }

    /**
     * Question → QSBeanOutManage（管理端：题干 + 4 个选项文本 + 正确答案文本）
     */
    public static List<QSBeanOutManage> convertToQSBeanManageList(List<Question> questionList) {
        List<QSBeanOutManage> result = new ArrayList<>();
        if (questionList == null) {
            return result;
        }

        for (Question question : questionList) {
            // 跳过已删除的问题
            if (question.getIsDelete() != null && question.getIsDelete() == 1) {
                continue;
            }

            QSBeanOutManage bean = new QSBeanOutManage();
            bean.setId(question.getId());
            bean.setQuestionText(question.getQuestionText());

            // 构建选项列表（固定 4 个）
            List<String> options = new ArrayList<>(4);
            options.add(question.getAnswer1Text() != null ? question.getAnswer1Text() : "");
            options.add(question.getAnswer2Text() != null ? question.getAnswer2Text() : "");
            options.add(question.getAnswer3Text() != null ? question.getAnswer3Text() : "");
            options.add(question.getAnswer4Text() != null ? question.getAnswer4Text() : "");
            bean.setOptions(options);

            // 找出正确答案的文本
            bean.setAnswer(determineCorrectAnswer(question));
            result.add(bean);
        }

        return result;
    }

    /**
     * 找出 4 个选项里被标记为 correct 的那一个，返回它的文本；没有则返回空串
     */
    private static String determineCorrectAnswer(Question question) {
        if (Boolean.TRUE.equals(question.getAnswer1Correct())) {
            return question.getAnswer1Text() != null ? question.getAnswer1Text() : "";
        }
        if (Boolean.TRUE.equals(question.getAnswer2Correct())) {
            return question.getAnswer2Text() != null ? question.getAnswer2Text() : "";
        }
        if (Boolean.TRUE.equals(question.getAnswer3Correct())) {
            return question.getAnswer3Text() != null ? question.getAnswer3Text() : "";
        }
        if (Boolean.TRUE.equals(question.getAnswer4Correct())) {
            return question.getAnswer4Text() != null ? question.getAnswer4Text() : "";
        }
        return "";
    }
}
