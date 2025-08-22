package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.io.Serializable;

public class QsCloudAccountBean implements Serializable {
    private String password;
    private String username;

    public QsCloudAccountBean() {
    }

    public QsCloudAccountBean(String str, String str2) {
        this.username = str;
        this.password = str2;
    }

    public String getPassword() {
        return this.password;
    }

    public String getUsername() {
        return this.username;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
