package com.tplink.tpm5.component.analysis.bean;

import java.util.Map;
import rd.b;

public class NetworkOptimizeAnalysisBean {
    private Map<String, String> channel;
    private Boolean isComplete;
    private String networkQuality;
    private SaveResultType saveResult;
    private long time;

    public Map<String, String> getChannel() {
        return this.channel;
    }

    public Boolean getComplete() {
        return this.isComplete;
    }

    public String getNetworkQuality() {
        return this.networkQuality;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public long getTime() {
        return this.time;
    }

    public void setChannel(Map<String, String> map) {
        this.channel = map;
    }

    public void setComplete(Boolean bool) {
        this.isComplete = bool;
    }

    public void setNetworkQuality(String str) {
        this.networkQuality = str;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public String toString() {
        return b.a().z(this);
    }
}
