package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import java.util.List;
import rd.b;

public class SpeedTestAnalysisBean {
    @SerializedName("down_speed")
    private long downloadSpeed;
    @SerializedName("is_auto")
    private Boolean isAuto;
    @SerializedName("select_server_id")
    private List<String> selectServerIdList;
    @SerializedName("server_type")
    private String serverType;
    @SerializedName("up_speed")
    private long uploadSpeed;

    public SpeedTestAnalysisBean(long j10, long j11, boolean z10, List<String> list, String str) {
        this.uploadSpeed = j10;
        this.downloadSpeed = j11;
        this.isAuto = Boolean.valueOf(z10);
        this.selectServerIdList = list;
        this.serverType = str;
    }

    public SpeedTestAnalysisBean(SpeedTestBean speedTestBean) {
        this.uploadSpeed = speedTestBean.getUploadSpeed();
        this.downloadSpeed = speedTestBean.getDownloadSpeed();
    }

    public long getDownloadSpeed() {
        return this.downloadSpeed;
    }

    public List<String> getSelectServerIdList() {
        return this.selectServerIdList;
    }

    public String getServerType() {
        return this.serverType;
    }

    public long getUploadSpeed() {
        return this.uploadSpeed;
    }

    public boolean isAuto() {
        return this.isAuto.booleanValue();
    }

    public void setAuto(boolean z10) {
        this.isAuto = Boolean.valueOf(z10);
    }

    public void setDownloadSpeed(long j10) {
        this.downloadSpeed = j10;
    }

    public void setSelectServerIdList(List<String> list) {
        this.selectServerIdList = list;
    }

    public void setServerType(String str) {
        this.serverType = str;
    }

    public void setUploadSpeed(long j10) {
        this.uploadSpeed = j10;
    }

    public String toString() {
        return b.a().z(this);
    }
}
