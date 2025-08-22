package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class QsMacCloneBean implements Serializable {
    @SerializedName("clone_mode")
    private String cloneMode;
    private boolean enable;
    private String mac;

    public String getCloneMode() {
        return this.cloneMode;
    }

    public String getMac() {
        return this.mac;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setCloneMode(String str) {
        this.cloneMode = str;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setMac(String str) {
        this.mac = str;
    }
}
