package com.tplink.cloud.bean.push.params;

public class SilentModeDeleteParams {
    private String loginToken;
    private int ruleId;

    public String getLoginToken() {
        return this.loginToken;
    }

    public int getRuleId() {
        return this.ruleId;
    }

    public void setLoginToken(String str) {
        this.loginToken = str;
    }

    public void setRuleId(int i10) {
        this.ruleId = i10;
    }
}
