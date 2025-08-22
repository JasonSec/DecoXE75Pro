package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class ContentAnalysisBean {
    private String content;

    public ContentAnalysisBean() {
    }

    public ContentAnalysisBean(String str) {
        this.content = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
