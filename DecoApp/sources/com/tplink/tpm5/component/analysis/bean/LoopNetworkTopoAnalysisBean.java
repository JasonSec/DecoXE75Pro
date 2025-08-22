package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import rd.b;

public class LoopNetworkTopoAnalysisBean {
    @SerializedName("fap_device_mode")
    String fapDeviceMode;
    @SerializedName("loop_device_list")
    List<String> loopDeviceList;

    public LoopNetworkTopoAnalysisBean(String str, List<String> list) {
        this.fapDeviceMode = str;
        this.loopDeviceList = list;
    }

    public String getFapDeviceMode() {
        return this.fapDeviceMode;
    }

    public List<String> getLoopDeviceList() {
        return this.loopDeviceList;
    }

    public void setFapDeviceMode(String str) {
        this.fapDeviceMode = str;
    }

    public void setLoopDeviceList(List<String> list) {
        this.loopDeviceList = list;
    }

    public String toString() {
        return b.a().z(this);
    }
}
