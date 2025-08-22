package com.tplink.tpm5.component.more.macclone.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class MacCloneBean implements Serializable {
    private boolean enable;
    private String mac;
    @SerializedName("clone_mode")
    private EnumMacCloneMode mode;

    public MacCloneBean() {
        this.mode = EnumMacCloneMode.CUSTOM;
    }

    public MacCloneBean(boolean z10, EnumMacCloneMode enumMacCloneMode, String str) {
        EnumMacCloneMode enumMacCloneMode2 = EnumMacCloneMode.CUSTOM;
        this.enable = z10;
        this.mode = enumMacCloneMode;
        this.mac = str;
    }

    public String getMac() {
        return this.mac;
    }

    public EnumMacCloneMode getMode() {
        return this.mode;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setMode(EnumMacCloneMode enumMacCloneMode) {
        this.mode = enumMacCloneMode;
    }
}
