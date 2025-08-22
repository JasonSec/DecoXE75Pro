package com.tplink.apps.network.tapo.bean.quicksetup.result;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class WirelessScanInfoResult implements Serializable {
    @SerializedName("ap_list")
    private List<WirelessScanInfoBean> apList;
    @SerializedName("start_index")
    private int startIndex;
    private int sum;

    public List<WirelessScanInfoBean> getApList() {
        return this.apList;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public int getSum() {
        return this.sum;
    }

    public void setApList(List<WirelessScanInfoBean> list) {
        this.apList = list;
    }

    public void setStartIndex(int i10) {
        this.startIndex = i10;
    }

    public void setSum(int i10) {
        this.sum = i10;
    }
}
