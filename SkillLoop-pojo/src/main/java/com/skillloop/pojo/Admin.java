package com.skillloop.pojo;

import java.io.Serializable;
import java.time.LocalDateTime;

/** Carries Admin data between layers. */
public class Admin implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private int userId;
    private String designation;
    private LocalDateTime createdAt;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
