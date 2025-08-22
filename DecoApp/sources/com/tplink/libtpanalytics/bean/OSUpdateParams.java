package com.tplink.libtpanalytics.bean;

public class OSUpdateParams {
    private String lastVersion;

    public OSUpdateParams(String str) {
        this.lastVersion = str;
    }

    public String getLastVersion() {
        return this.lastVersion;
    }

    public void setLastVersion(String str) {
        this.lastVersion = str;
    }
}
