package com.tplink.tpm5.component.more.internetbackup.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.vpn.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import java.io.Serializable;
import java.util.List;

public class InternetBackupBean implements Serializable {
    @SerializedName("client_access")
    private ClientAccessBean clientAccess;
    @SerializedName("connected_hotspot")
    private String connectedHotspot;
    private Boolean enable;
    @SerializedName("hotspot_count_max")
    private Integer hotspotCountMax;
    @SerializedName("hotspot_list")
    private List<HotspotBean> hotspotList;
    @SerializedName("speed_limit")
    private SpeedLimitInfoBean speedLimit;

    public InternetBackupBean() {
    }

    public InternetBackupBean(ClientAccessBean clientAccessBean) {
        this.clientAccess = clientAccessBean;
    }

    public InternetBackupBean(SpeedLimitInfoBean speedLimitInfoBean) {
        this.speedLimit = speedLimitInfoBean;
    }

    public InternetBackupBean(Boolean bool) {
        this.enable = bool;
    }

    public InternetBackupBean(String str) {
        this.connectedHotspot = str;
    }

    public ClientAccessBean getClientAccess() {
        return this.clientAccess;
    }

    public String getConnectedHotspot() {
        return this.connectedHotspot;
    }

    public Integer getHotspotCountMax() {
        return this.hotspotCountMax;
    }

    public List<HotspotBean> getHotspotList() {
        return this.hotspotList;
    }

    public SpeedLimitInfoBean getSpeedLimit() {
        return this.speedLimit;
    }

    public Boolean isEnable() {
        return this.enable;
    }

    public void setClientAccess(ClientAccessBean clientAccessBean) {
        this.clientAccess = clientAccessBean;
    }

    public void setConnectedHotspot(String str) {
        this.connectedHotspot = str;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setHotspotCountMax(Integer num) {
        this.hotspotCountMax = num;
    }

    public void setHotspotList(List<HotspotBean> list) {
        this.hotspotList = list;
    }

    public void setSpeedLimit(SpeedLimitInfoBean speedLimitInfoBean) {
        this.speedLimit = speedLimitInfoBean;
    }
}
