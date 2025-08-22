package com.tplink.nbu.bean.matter;

public class MatterNodeIdParams {
    private String appType;
    private int batchSize;
    private String terminalUUID;
    private String token;

    public MatterNodeIdParams() {
    }

    public MatterNodeIdParams(String str, String str2, String str3, int i10) {
        this.token = str;
        this.appType = str2;
        this.terminalUUID = str3;
        this.batchSize = i10;
    }

    public String getAppType() {
        return this.appType;
    }

    public int getBatchSize() {
        return this.batchSize;
    }

    public String getTerminalUUID() {
        return this.terminalUUID;
    }

    public String getToken() {
        return this.token;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setBatchSize(int i10) {
        this.batchSize = i10;
    }

    public void setTerminalUUID(String str) {
        this.terminalUUID = str;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
