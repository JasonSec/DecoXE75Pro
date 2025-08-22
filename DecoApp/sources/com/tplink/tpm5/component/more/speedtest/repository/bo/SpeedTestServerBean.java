package com.tplink.tpm5.component.more.speedtest.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class SpeedTestServerBean implements Serializable {
    @SerializedName("delay_time")
    private Integer delayTime;
    @SerializedName("host_name")
    private String hostName;
    private boolean isAutoItem;
    private boolean isSelect;
    @SerializedName("name")
    private String locationName;
    @SerializedName("server_id")
    private String serverId;

    public SpeedTestServerBean() {
        this.isAutoItem = false;
        this.isSelect = false;
    }

    public SpeedTestServerBean(boolean z10, boolean z11) {
        this.isAutoItem = z10;
        this.isSelect = z11;
    }

    public Integer getDelayTime() {
        return this.delayTime;
    }

    public String getHostName() {
        return this.hostName;
    }

    public String getLocationName() {
        return this.locationName;
    }

    public String getServerId() {
        return this.serverId;
    }

    public boolean isAutoItem() {
        return this.isAutoItem;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setAutoItem(boolean z10) {
        this.isAutoItem = z10;
    }

    public void setDelayTime(Integer num) {
        this.delayTime = num;
    }

    public void setHostName(String str) {
        this.hostName = str;
    }

    public void setLocationName(String str) {
        this.locationName = str;
    }

    public void setSelect(boolean z10) {
        this.isSelect = z10;
    }

    public void setServerId(String str) {
        this.serverId = str;
    }
}
