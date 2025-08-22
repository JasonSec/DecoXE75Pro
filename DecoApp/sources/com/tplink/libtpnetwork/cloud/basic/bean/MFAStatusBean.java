package com.tplink.libtpnetwork.cloud.basic.bean;

import androidx.annotation.Keep;

@Keep
public class MFAStatusBean {
    private String configName;
    private int configVersion;
    private boolean rollback;

    public MFAStatusBean(int i10, String str, boolean z10) {
        this.configVersion = i10;
        this.configName = str;
        this.rollback = z10;
    }

    public String getConfigName() {
        return this.configName;
    }

    public int getConfigVersion() {
        return this.configVersion;
    }

    public boolean isRollback() {
        return this.rollback;
    }

    public void setConfigName(String str) {
        this.configName = str;
    }

    public void setConfigVersion(int i10) {
        this.configVersion = i10;
    }

    public void setRollback(boolean z10) {
        this.rollback = z10;
    }
}
