package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class SaveResultAnalysisBean {
    private SaveResultType saveResult;
    private String version;

    public SaveResultAnalysisBean(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public String getVersion() {
        return this.version;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
