package com.tplink.base.entity.wireless.wirelessdata;

import java.io.Serializable;

public class SafeData implements Serializable {
    public boolean isArpAttack;
    public boolean isConfigurationEmpty;
    public boolean isDNSHijack;
    public boolean isEncrypted;
    public boolean isFishing;

    public SafeData() {
    }

    public SafeData(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        setFishing(bool.booleanValue());
        setEncrypted(bool2.booleanValue());
        setArpAttack(bool3.booleanValue());
        setDNSHijack(bool4.booleanValue());
        setConfigurationEmpty(bool5.booleanValue());
    }

    public void setArpAttack(boolean z10) {
        this.isArpAttack = z10;
    }

    public void setConfigurationEmpty(boolean z10) {
        this.isConfigurationEmpty = z10;
    }

    public void setDNSHijack(boolean z10) {
        this.isDNSHijack = z10;
    }

    public void setEncrypted(boolean z10) {
        this.isEncrypted = z10;
    }

    public void setFishing(boolean z10) {
        this.isFishing = z10;
    }

    public String toString() {
        return "isEncrypted is:" + this.isEncrypted + ",isFishing is:" + this.isFishing + ",isArpAttack is:" + this.isArpAttack + ",isDNSHijack is:" + this.isDNSHijack + ",isConfigurationEmpty is:" + this.isConfigurationEmpty;
    }
}
