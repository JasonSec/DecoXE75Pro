package com.tplink.tpm5.component.network.message.repository.bo.content;

import java.io.Serializable;

public class HomeCareCloudContent implements Serializable {
    private String attackType;
    private String content;
    private String title;

    public HomeCareCloudContent() {
    }

    public HomeCareCloudContent(String str, String str2, String str3) {
        this.title = str;
        this.content = str2;
        this.attackType = str3;
    }

    public String getAttackType() {
        return this.attackType;
    }

    public String getContent() {
        return this.content;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAttackType(String str) {
        this.attackType = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
