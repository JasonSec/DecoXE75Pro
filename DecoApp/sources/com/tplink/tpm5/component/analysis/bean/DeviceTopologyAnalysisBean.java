package com.tplink.tpm5.component.analysis.bean;

import com.tplink.libtpnetwork.mesh.repository.bo.device.EthPortStatus;

public class DeviceTopologyAnalysisBean {
    private int badDecoCount;
    private String currentStatus;
    private int decoCount;

    public DeviceTopologyAnalysisBean() {
    }

    public DeviceTopologyAnalysisBean(int i10, int i11, int i12) {
        this.currentStatus = 3 == i10 ? "internetOffline" : 2 == i10 ? "decoOffline" : (1 == i10 || 4 == i10) ? "internetBad" : EthPortStatus.WELL;
        this.badDecoCount = i11;
        this.decoCount = i12;
    }

    public int getBadDecoCount() {
        return this.badDecoCount;
    }

    public String getCurrentStatus() {
        return this.currentStatus;
    }

    public int getDecoCount() {
        return this.decoCount;
    }

    public void setBadDecoCount(int i10) {
        this.badDecoCount = i10;
    }

    public void setCurrentStatus(String str) {
        this.currentStatus = str;
    }

    public void setDecoCount(int i10) {
        this.decoCount = i10;
    }
}
