package com.tplink.tpm5.component.antivirus.tm.repository.bo.params;

public class CategoryOrRuleListParams {
    private int version;

    public CategoryOrRuleListParams() {
        this.version = 1;
    }

    public CategoryOrRuleListParams(int i10) {
        this.version = i10;
    }

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}
