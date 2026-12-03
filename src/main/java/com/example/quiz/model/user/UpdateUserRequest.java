package com.example.quiz.model.user;

public class UpdateUserRequest extends RegisterRequest {
    private Long id;
    private Integer userRole;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getUserRole() {
        return userRole;
    }

    public void setUserRole(Integer userRole) {
        this.userRole = userRole;
    }
}
