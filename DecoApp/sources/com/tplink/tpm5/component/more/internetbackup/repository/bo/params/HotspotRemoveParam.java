package com.tplink.tpm5.component.more.internetbackup.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class HotspotRemoveParam {
    @SerializedName("hotspot_list")
    private List<String> hotspotList;

    public HotspotRemoveParam(List<String> list) {
        this.hotspotList = list;
    }

    public List<String> getHotspotList() {
        return this.hotspotList;
    }

    public void setHotspotList(List<String> list) {
        this.hotspotList = list;
    }
}
