package com.tplink.tpm5.component.more.report.tm.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class ShortcutAutoInfoBean implements Serializable {
    @SerializedName("rule_id")
    private String ruleId;
    private String state;
    @JsonAdapter(Base64TypeAdapter.class)
    private String title;

    public String getRuleId() {
        return this.ruleId;
    }

    public String getState() {
        return this.state;
    }

    public String getTitle() {
        return this.title;
    }

    public void setRuleId(String str) {
        this.ruleId = str;
    }

    public void setState(String str) {
        this.state = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
