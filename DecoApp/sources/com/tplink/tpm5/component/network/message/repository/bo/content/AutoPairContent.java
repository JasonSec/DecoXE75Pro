package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class AutoPairContent implements Serializable {
    @SerializedName("new_added_mac")
    private String addedMac;
    private int success;
    @SerializedName("is_timeout")
    private boolean timeout;
    private int total;

    public String getAddedMac() {
        return this.addedMac;
    }

    public int getSuccess() {
        return this.success;
    }

    public int getTotal() {
        return this.total;
    }

    public boolean isTimeout() {
        return this.timeout;
    }

    public void setAddedMac(String str) {
        this.addedMac = str;
    }

    public void setSuccess(int i10) {
        this.success = i10;
    }

    public void setTimeout(boolean z10) {
        this.timeout = z10;
    }

    public void setTotal(int i10) {
        this.total = i10;
    }
}
