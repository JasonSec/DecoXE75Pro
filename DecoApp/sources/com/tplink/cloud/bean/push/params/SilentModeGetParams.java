package com.tplink.cloud.bean.push.params;

public class SilentModeGetParams {
    private int index;
    private String loginToken;

    public int getIndex() {
        return this.index;
    }

    public String getLoginToken() {
        return this.loginToken;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }

    public void setLoginToken(String str) {
        this.loginToken = str;
    }
}
