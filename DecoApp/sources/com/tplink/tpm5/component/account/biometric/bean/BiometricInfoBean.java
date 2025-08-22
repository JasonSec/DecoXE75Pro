package com.tplink.tpm5.component.account.biometric.bean;

import androidx.annotation.Keep;

@Keep
public class BiometricInfoBean {
    private String cipherPassword;
    private String iv;
    private int loginSucceededCount;
    private String username;

    public String getCipherPassword() {
        return this.cipherPassword;
    }

    public String getIv() {
        return this.iv;
    }

    public int getLoginSucceededCount() {
        return this.loginSucceededCount;
    }

    public String getUsername() {
        return this.username;
    }

    public void setCipherPassword(String str) {
        this.cipherPassword = str;
    }

    public void setIv(String str) {
        this.iv = str;
    }

    public void setLoginSucceededCount(int i10) {
        this.loginSucceededCount = i10;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
