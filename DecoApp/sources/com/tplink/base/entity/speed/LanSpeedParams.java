package com.tplink.base.entity.speed;

import java.io.Serializable;

public class LanSpeedParams implements Serializable {
    private int duration;
    private Protocol protocol;
    private String serverAddress;
    private int threadNum;

    public LanSpeedParams() {
    }

    public LanSpeedParams(String str, int i10, Protocol protocol2, int i11) {
        this.serverAddress = str;
        this.duration = i10;
        this.protocol = protocol2;
        this.threadNum = i11;
    }

    public int getDuration() {
        return this.duration;
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    public String getServerAddress() {
        return this.serverAddress;
    }

    public int getThreadNum() {
        return this.threadNum;
    }

    public void setDuration(int i10) {
        this.duration = i10;
    }

    public void setProtocol(Protocol protocol2) {
        this.protocol = protocol2;
    }

    public void setServerAddress(String str) {
        this.serverAddress = str;
    }

    public void setThreadNum(int i10) {
        this.threadNum = i10;
    }
}
