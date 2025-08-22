package com.tplink.tpm5.component.more.wps.repository.bo.results;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wps.repository.bo.WPSBean;
import java.util.ArrayList;
import java.util.List;

public class WPSInfoResult {
    private Boolean enable;
    @SerializedName("scanning_time")
    private int scanningTime;
    @SerializedName("wps_list")
    private List<WPSBean> wpsBeanList = new ArrayList();

    public Boolean getEnable() {
        return this.enable;
    }

    public int getScanningTime() {
        return this.scanningTime;
    }

    public List<WPSBean> getWpsBeanList() {
        return this.wpsBeanList;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setScanningTime(int i10) {
        this.scanningTime = i10;
    }

    public void setWpsBeanList(List<WPSBean> list) {
        this.wpsBeanList = list;
    }
}
