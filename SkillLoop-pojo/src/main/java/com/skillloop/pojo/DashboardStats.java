package com.skillloop.pojo;

import java.io.Serializable;

/** Carries DashboardStats data between layers. */
public class DashboardStats implements Serializable {
    private static final long serialVersionUID = 1L;

    private int totalUsers;
    private int totalSkills;
    private int totalProjects;
    private int openProjects;
    private int pendingRequests;
    private int unreadNotifications;
    private int creditBalance;

    public int getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(int totalUsers) {
        this.totalUsers = totalUsers;
    }

    public int getTotalSkills() {
        return totalSkills;
    }

    public void setTotalSkills(int totalSkills) {
        this.totalSkills = totalSkills;
    }

    public int getTotalProjects() {
        return totalProjects;
    }

    public void setTotalProjects(int totalProjects) {
        this.totalProjects = totalProjects;
    }

    public int getOpenProjects() {
        return openProjects;
    }

    public void setOpenProjects(int openProjects) {
        this.openProjects = openProjects;
    }

    public int getPendingRequests() {
        return pendingRequests;
    }

    public void setPendingRequests(int pendingRequests) {
        this.pendingRequests = pendingRequests;
    }

    public int getUnreadNotifications() {
        return unreadNotifications;
    }

    public void setUnreadNotifications(int unreadNotifications) {
        this.unreadNotifications = unreadNotifications;
    }

    public int getCreditBalance() {
        return creditBalance;
    }

    public void setCreditBalance(int creditBalance) {
        this.creditBalance = creditBalance;
    }
}
