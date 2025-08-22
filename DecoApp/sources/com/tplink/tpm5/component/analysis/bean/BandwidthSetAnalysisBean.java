package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class BandwidthSetAnalysisBean {
    private int channel;
    private SaveResultType saveResult;

    public BandwidthSetAnalysisBean() {
    }

    public BandwidthSetAnalysisBean(int i10, SaveResultType saveResultType) {
        this.channel = i10;
        this.saveResult = saveResultType;
    }

    public int getChannel() {
        return this.channel;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public void setChannel(int i10) {
        this.channel = i10;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
