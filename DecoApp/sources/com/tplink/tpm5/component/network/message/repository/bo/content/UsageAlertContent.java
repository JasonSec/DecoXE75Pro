package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class UsageAlertContent implements Serializable {
    @SerializedName("threshold")
    private int threshold;

    public int getThreshold() {
        return this.threshold;
    }

    public void setThreshold(int i10) {
        this.threshold = i10;
    }
}
