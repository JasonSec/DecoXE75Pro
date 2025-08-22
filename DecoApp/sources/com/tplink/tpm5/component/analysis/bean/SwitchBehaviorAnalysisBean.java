package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class SwitchBehaviorAnalysisBean {
    private boolean enable;
    private SaveResultType saveResult;

    public SwitchBehaviorAnalysisBean(boolean z10) {
        this.enable = z10;
    }

    public SwitchBehaviorAnalysisBean(boolean z10, SaveResultType saveResultType) {
        this.enable = z10;
        this.saveResult = saveResultType;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
