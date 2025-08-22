package com.tplink.tpm5.component.more.speedtest.repository.bo.results;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SpeedTestServerResult implements Serializable {
    @SerializedName("is_auto")
    private Boolean isAutoSelect;
    @SerializedName("type")
    private String modeType;
    @SerializedName("multi_server_list")
    private List<SpeedTestServerBean> multiServerList = new ArrayList();
    @SerializedName("select_server_id_list")
    private List<String> selectServerIdList = new ArrayList();
    @SerializedName("select_server_id")
    private String serverId;
    @SerializedName("server_list")
    private List<SpeedTestServerBean> serverList = new ArrayList();
    @SerializedName("single_server_list")
    private List<SpeedTestServerBean> singleServerList = new ArrayList();

    public Boolean getAutoSelect() {
        return this.isAutoSelect;
    }

    public String getModeType() {
        return this.modeType;
    }

    public List<SpeedTestServerBean> getMultiServerList() {
        return this.multiServerList;
    }

    public List<String> getSelectServerIdList() {
        return this.selectServerIdList;
    }

    public String getServerId() {
        return this.serverId;
    }

    public List<SpeedTestServerBean> getServerList() {
        return this.serverList;
    }

    public List<SpeedTestServerBean> getSingleServerList() {
        return this.singleServerList;
    }

    public boolean isAutoSelect() {
        Boolean bool = this.isAutoSelect;
        return bool != null && bool.booleanValue();
    }

    public void setAutoSelect(Boolean bool) {
        this.isAutoSelect = bool;
    }

    public void setModeType(String str) {
        this.modeType = str;
    }

    public void setMultiServerList(List<SpeedTestServerBean> list) {
        this.multiServerList = list;
    }

    public void setSelectServerIdList(List<String> list) {
        this.selectServerIdList = list;
    }

    public void setServerId(String str) {
        this.serverId = str;
    }

    public void setServerList(List<SpeedTestServerBean> list) {
        this.serverList = list;
    }

    public void setSingleServerList(List<SpeedTestServerBean> list) {
        this.singleServerList = list;
    }
}
