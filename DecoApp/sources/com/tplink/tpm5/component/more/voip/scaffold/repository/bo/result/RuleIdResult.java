package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class RuleIdResult {
    @SerializedName("rule_id")
    private String ruleId;

    public String getRuleId() {
        return this.ruleId;
    }

    public void setRuleId(String str) {
        this.ruleId = str;
    }
}
