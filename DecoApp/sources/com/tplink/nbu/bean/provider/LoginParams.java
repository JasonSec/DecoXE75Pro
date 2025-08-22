package com.tplink.nbu.bean.provider;

public class LoginParams {
    private String email;
    private String password;

    public LoginParams() {
    }

    public LoginParams(String str, String str2) {
        this.email = str;
        this.password = str2;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPassword() {
        return this.password;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }
}
