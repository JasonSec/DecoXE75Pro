package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class OfflineDetectionModeAnalysisBean {
    private String detectMode;
    private SaveResultType saveResult;

    public OfflineDetectionModeAnalysisBean(String str, SaveResultType saveResultType) {
        this.detectMode = str;
        this.saveResult = saveResultType;
    }

    public String getDetectMode() {
        return this.detectMode;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public void setDetectMode(String str) {
        this.detectMode = str;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
