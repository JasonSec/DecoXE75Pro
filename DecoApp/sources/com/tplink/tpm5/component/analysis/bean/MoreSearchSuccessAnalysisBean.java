package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class MoreSearchSuccessAnalysisBean {
    String content;
    String module;
    long time;

    public MoreSearchSuccessAnalysisBean() {
    }

    public MoreSearchSuccessAnalysisBean(String str, long j10, String str2) {
        this.content = str;
        this.time = j10;
        this.module = str2;
    }

    public String getContent() {
        return this.content;
    }

    public String getModule() {
        return this.module;
    }

    public long getTime() {
        return this.time;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setModule(String str) {
        this.module = str;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
