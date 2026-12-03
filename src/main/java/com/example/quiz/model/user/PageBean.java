package com.example.quiz.model.user;

import java.util.List;

public class PageBean {

    /** 总记录数 */
    private Integer total;

    /** 当前页的数据 */
    private List<User> row;

    public PageBean() {
    }

    public PageBean(Integer total, List<User> row) {
        this.total = total;
        this.row = row;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public void setRow(List<User> row) {
        this.row = row;
    }

    public Integer getTotal() {
        return total;
    }

    public List<User> getRow() {
        return row;
    }

    @Override
    public String toString() {
        return "PageBean{" +
                "total=" + total +
                ", row=" + row +
                '}';
    }
}
