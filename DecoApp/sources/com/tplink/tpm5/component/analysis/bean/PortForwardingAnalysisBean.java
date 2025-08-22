package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import rd.b;

public class PortForwardingAnalysisBean {
    @SerializedName("list_count")
    private int listCount;
    private SaveResultType saveResult;

    public PortForwardingAnalysisBean() {
    }

    public PortForwardingAnalysisBean(int i10, SaveResultType saveResultType) {
        this.listCount = i10;
        this.saveResult = saveResultType;
    }

    public int getListCount() {
        return this.listCount;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public void setListCount(int i10) {
        this.listCount = i10;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public String toString() {
        return b.a().z(this);
    }
}
