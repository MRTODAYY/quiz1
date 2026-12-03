package com.example.quiz.model.quesrion;

import java.util.List;

/**
 * 管理端分页包装：总数 + 当前页题目列表
 */
public class QSBeanPage {

    private int total;
    private List<QSBeanOutManage> qsBeanList;

    public QSBeanPage() {
    }

    public QSBeanPage(int total, List<QSBeanOutManage> qsBeanList) {
        this.total = total;
        this.qsBeanList = qsBeanList;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public List<QSBeanOutManage> getQsBeanList() {
        return qsBeanList;
    }

    public void setQsBeanList(List<QSBeanOutManage> qsBeanList) {
        this.qsBeanList = qsBeanList;
    }
}
