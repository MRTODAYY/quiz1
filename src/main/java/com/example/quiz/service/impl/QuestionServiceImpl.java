package com.example.quiz.service.impl;

import com.example.quiz.mapper.QuestionMapper;
import com.example.quiz.model.question.QSBean;
import com.example.quiz.model.question.QSBeanOut;
import com.example.quiz.model.question.QSBeanOutManage;
import com.example.quiz.model.question.QSBeanPage;
import com.example.quiz.model.question.Question;
import com.example.quiz.service.QuestionService;
import com.example.quiz.utils.Tools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    private QuestionMapper questionMapper;

    /**
     * 校验答案选项并把 QSBean 映射为 Question 实体（新增与更新复用）
     */
    private Question buildQuestionFromBean(QSBean qsBean) {
        String ans = qsBean.getAnswer();
        if (ans == null || !List.of("a", "b", "c", "d").contains(ans.toLowerCase())) {
            throw new IllegalArgumentException("Answer must be one of: a, b, c, or d");
        }

        Question q = new Question();
        q.setQuestionText(qsBean.getQuestion());

        q.setAnswer1Text(qsBean.getOptiona());
        q.setAnswer1Correct("a".equalsIgnoreCase(ans));

        q.setAnswer2Text(qsBean.getOptionb());
        q.setAnswer2Correct("b".equalsIgnoreCase(ans));

        q.setAnswer3Text(qsBean.getOptionc());
        q.setAnswer3Correct("c".equalsIgnoreCase(ans));

        q.setAnswer4Text(qsBean.getOptiond());
        q.setAnswer4Correct("d".equalsIgnoreCase(ans));
        return q;
    }

    /**
     * 把 QSBean（前端提交的题目表单）转成 Question 实体，再插入数据库
     * answer 只接受 a / b / c / d，对应哪一个选项正确
     */
    @Override
    public int insertQuestion(QSBean qsBean) {
        Question q = buildQuestionFromBean(qsBean);
        q.setIsDelete(0);
        Date now = new Date();
        q.setCreateTime(now);
        q.setUpdateTime(now);

        return questionMapper.insertQuestion(q);
    }

    /**
     * 更新未删除的题目内容与正确答案
     */
    @Override
    public boolean updateQuestion(QSBean qsBean) {
        Question q = buildQuestionFromBean(qsBean);
        q.setId(qsBean.getId());
        q.setUpdateTime(new Date());
        return questionMapper.updateQuestion(q) > 0;
    }

    /**
     * 逻辑删除：只把 isDelete 置 1，数据行保留
     * result > 0 表示真的删掉了一条（否则是 id 不存在或已经删过）
     */
    @Override
    public boolean delQuestion(Integer id) {
        int result = questionMapper.delQuestionById(id);
        return result > 0;
    }

    /**
     * 取 5 道题给考生端
     * mapper 返回的是 Question（数据库实体），这里转成 QSBeanOut（选项收成 list）
     */
    @Override
    public List<QSBeanOut> getQuestions() {
        List<Question> questionList = questionMapper.getQuestions();
        return Tools.convertToQSBeanList(questionList);
    }

    /**
     * 管理端分页：总数 + 当前页题目（含正确答案）
     * 注意教程里写的是 QSBeanOutManage qsBeanOutManage = Tools.convertToQSBeanManageList(...)
     * 那个类型是错的，convertToQSBeanManageList 返回的是 List<QSBeanOutManage>
     */
    @Override
    public QSBeanPage page(Integer page, Integer pageSize) {
        // 总记录数
        Integer total = questionMapper.count();

        // 分页查询结果
        Integer start = (page - 1) * pageSize;
        List<Question> questionList = questionMapper.page(start, pageSize);

        // Question → QSBeanOutManage
        List<QSBeanOutManage> qsBeanList = Tools.convertToQSBeanManageList(questionList);

        // 封装成 QSBeanPage
        QSBeanPage qsBeanPage = new QSBeanPage();
        qsBeanPage.setTotal(total);
        qsBeanPage.setQsBeanList(qsBeanList);
        return qsBeanPage;
    }

    /**
     * 按题干关键词模糊查询，返回管理端结构（含正确答案）
     * keyword 为空时 LIKE '%%' 会返回全部未删除题目
     */
    @Override
    public List<QSBeanOutManage> findByName(String keyword) {
        List<Question> questionList = questionMapper.findByName(keyword);
        return Tools.convertToQSBeanManageList(questionList);
    }
}
