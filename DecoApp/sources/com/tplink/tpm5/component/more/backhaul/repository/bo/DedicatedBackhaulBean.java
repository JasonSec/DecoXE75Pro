package com.tplink.tpm5.component.more.backhaul.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class DedicatedBackhaulBean implements Serializable {
    @SerializedName("enable_5g2")
    private Boolean enable5g2;
    @SerializedName("enable_6g")
    private Boolean enable6g;
    private transient long timestamp = System.currentTimeMillis();

    public DedicatedBackhaulBean() {
    }

    public DedicatedBackhaulBean(Boolean bool) {
        this.enable5g2 = bool;
    }

    public Boolean getEnable5g2() {
        return this.enable5g2;
    }

    public Boolean getEnable6g() {
        return this.enable6g;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setEnable5g2(Boolean bool) {
        this.enable5g2 = bool;
    }

    public void setEnable6g(Boolean bool) {
        this.enable6g = bool;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
