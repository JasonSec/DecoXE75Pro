package com.tplink.apps.network.tapo.bean.quicksetup.params;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class WirelessScanInfoParams implements Serializable {
    @SerializedName("start_index")
    private int startIndex;

    public WirelessScanInfoParams(int i10) {
        this.startIndex = i10;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public void setStartIndex(int i10) {
        this.startIndex = i10;
    }
}
