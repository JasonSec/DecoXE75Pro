package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class RuleIdRemoveResult {
    @SerializedName("rule_list")
    private List<RuleIdBean> ruleList;

    public static class RuleIdBean {
        @SerializedName("error_code")
        private int errorCode;
        @SerializedName("rule_id")
        private String ruleId;

        public int getErrorCode() {
            return this.errorCode;
        }

        public String getRuleId() {
            return this.ruleId;
        }

        public void setErrorCode(int i10) {
            this.errorCode = i10;
        }

        public void setRuleId(String str) {
            this.ruleId = str;
        }
    }

    public List<RuleIdBean> getRuleList() {
        return this.ruleList;
    }

    public void setRuleList(List<RuleIdBean> list) {
        this.ruleList = list;
    }
}
