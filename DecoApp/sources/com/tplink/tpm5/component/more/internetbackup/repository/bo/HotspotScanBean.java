package com.tplink.tpm5.component.more.internetbackup.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class HotspotScanBean {
    @SerializedName("hotspot_list")
    private List<HotspotScanInfoBean> hotspotList;
    @SerializedName("max_discover_time")
    private int maxDiscoverTime;

    public List<HotspotScanInfoBean> getHotspotList() {
        return this.hotspotList;
    }

    public int getMaxDiscoverTime() {
        return this.maxDiscoverTime;
    }

    public void setHotspotList(List<HotspotScanInfoBean> list) {
        this.hotspotList = list;
    }

    public void setMaxDiscoverTime(int i10) {
        this.maxDiscoverTime = i10;
    }
}
