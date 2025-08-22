package com.tplink.apps.feature.smart.management.client.bean.analysis;

import androidx.annotation.NonNull;
import rd.b;

public class SaveResultAnalysisBean {
    private SaveResultType saveResult;

    public SaveResultAnalysisBean(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
