package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class RuleRemoveParams {
    @SerializedName("rule_list")
    private List<String> ruleList;

    public RuleRemoveParams(List<String> list) {
        this.ruleList = list;
    }

    public List<String> getRuleList() {
        return this.ruleList;
    }

    public void setRuleList(List<String> list) {
        this.ruleList = list;
    }
}
