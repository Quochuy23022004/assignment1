package com.example.afinal.model;

public class User {

    private int id_user;
    private String user_name;
    private String password;
    private String email;
    private String avatar;
    private String gender;
    private String status;
    private String phone;
    private String create_at;
    private String update_at;

    public User() {
    }

    public User(int id_user, String user_name, String password, String email,
                String avatar, String gender, String status, String phone,
                String create_at, String update_at) {

        this.id_user = id_user;
        this.user_name = user_name;
        this.password = password;
        this.email = email;
        this.avatar = avatar;
        this.gender = gender;
        this.status = status;
        this.phone = phone;
        this.create_at = create_at;
        this.update_at = update_at;
    }

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCreate_at() {
        return create_at;
    }

    public void setCreate_at(String create_at) {
        this.create_at = create_at;
    }

    public String getUpdate_at() {
        return update_at;
    }

    public void setUpdate_at(String update_at) {
        this.update_at = update_at;
    }
}