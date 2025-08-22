package com.tplink.libtpnetwork.mesh.repository.bo.negotiation;

public class AccountModifyBean {
    private String email;
    private String password;
    private String phone;

    public AccountModifyBean() {
    }

    public AccountModifyBean(String str, String str2) {
        this.email = str;
        this.password = str2;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPassword() {
        return this.password;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }
}
