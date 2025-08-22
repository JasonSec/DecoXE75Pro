package com.tplink.tpm5.component.more.usb.repository.bo;

import java.io.Serializable;

public class AuthenticationBean implements Serializable {
    private boolean enable;
    private String password;
    private String username;

    public AuthenticationBean() {
    }

    public AuthenticationBean(boolean z10, String str, String str2) {
        this.enable = z10;
        this.username = str;
        this.password = str2;
    }

    public String getPassword() {
        return this.password;
    }

    public String getUsername() {
        return this.username;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void merge(AuthenticationBean authenticationBean) {
        if (authenticationBean != null) {
            this.enable = authenticationBean.enable;
            String str = authenticationBean.username;
            if (str != null) {
                this.username = str;
            }
            String str2 = authenticationBean.password;
            if (str2 != null) {
                this.password = str2;
            }
        }
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
