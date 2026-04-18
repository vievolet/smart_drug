package com.example.entity;

public class Account {

    private String stname;//姓名

    private String staffname;//员工账号
    private String userid;//超级管理员id

    private String username;//超级管理员登录账号

    private String staffpassword;
    private String password;
    private String role;

    private String staffphone;


    public String getStname() {
        return this.stname;
    }

    public void setStname(final String stname) {
        this.stname = stname;
    }

    public String getStaffpassword() {
        return this.staffpassword;
    }

    public void setStaffpassword(final String staffpassword) {
        this.staffpassword = staffpassword;
    }

    public String getStaffphone() {
        return this.staffphone;
    }

    public void setStaffphone(final String staffphone) {
        this.staffphone = staffphone;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStaffname() {
        return this.staffname;
    }

    public void setStaffname(final String staffname) {
        this.staffname = staffname;
    }
}
