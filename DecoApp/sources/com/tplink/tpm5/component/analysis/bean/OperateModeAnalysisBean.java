package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import rd.b;

public class OperateModeAnalysisBean {
    private String mode;
    private String originalMode;
    private SaveResultType saveResult;

    public OperateModeAnalysisBean() {
    }

    public OperateModeAnalysisBean(EnumOperationMode enumOperationMode, EnumOperationMode enumOperationMode2, SaveResultType saveResultType) {
        this.originalMode = enumOperationMode.toString();
        this.mode = enumOperationMode2.toString();
        this.saveResult = saveResultType;
    }

    public String getMode() {
        return this.mode;
    }

    public String getOriginalMode() {
        return this.originalMode;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setOriginalMode(String str) {
        this.originalMode = str;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
