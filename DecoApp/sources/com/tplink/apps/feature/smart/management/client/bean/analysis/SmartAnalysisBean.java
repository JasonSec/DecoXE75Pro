package com.tplink.apps.feature.smart.management.client.bean.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import java.util.List;
import rd.b;

public class SmartAnalysisBean {
    private int automation;
    @SerializedName("iot_client_list")
    List<IotClientBean> iotClientList;
    private int shortcut;
    @SerializedName("default")
    private boolean smartHome;

    public SmartAnalysisBean() {
    }

    public SmartAnalysisBean(boolean z10) {
        this.smartHome = z10;
    }

    public SmartAnalysisBean(boolean z10, int i10, int i11, List<IotClientBean> list) {
        this.smartHome = z10;
        this.shortcut = i10;
        this.automation = i11;
        this.iotClientList = list;
    }

    public int getAutomation() {
        return this.automation;
    }

    public int getShortcut() {
        return this.shortcut;
    }

    public void setAutomation(int i10) {
        this.automation = i10;
    }

    public void setShortcut(int i10) {
        this.shortcut = i10;
    }

    public String toString() {
        return b.a().z(this);
    }
}
