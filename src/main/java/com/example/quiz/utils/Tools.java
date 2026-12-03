package com.example.quiz.utils;

import com.example.quiz.model.AnsBean;
import com.example.quiz.model.QSBeanOut;
import com.example.quiz.model.Question;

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
}
