package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.quicksetup.repository.bo.BackhaulBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import java.io.Serializable;

public class QsMasterResult implements Serializable {
    private BackhaulBean backhaul;
    private String deviceColor;
    private String deviceModel;
    @SerializedName("group_id")
    private String groupId;
    @SerializedName("group_key")
    private String groupKey;
    private String inetStatus;
    @SerializedName("is_homeshield_support")
    private Boolean isHomeshieldSupport;
    private boolean isSupportDifferentNickname;
    private boolean isTopologyLimit;
    @SerializedName("master_device_id")
    private String masterDeviceId;
    private int onBoardingVersion;
    @SerializedName("reboot_time")
    private Integer rebootTime;
    @SerializedName("suit_count")
    private Integer suitCount;
    private int supportREModelVersion;
    private QsWirelessBean wireless;

    public BackhaulBean getBackhaul() {
        return this.backhaul;
    }

    public String getDeviceColor() {
        return this.deviceColor;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getGroupKey() {
        return this.groupKey;
    }

    public Boolean getHomeshieldSupport() {
        return this.isHomeshieldSupport;
    }

    public String getInetStatus() {
        return this.inetStatus;
    }

    public String getMasterDeviceId() {
        return this.masterDeviceId;
    }

    public int getOnBoardingVersion() {
        return this.onBoardingVersion;
    }

    public Integer getRebootTime() {
        return this.rebootTime;
    }

    public Integer getSuitCount() {
        return this.suitCount;
    }

    public int getSupportREModelVersion() {
        return this.supportREModelVersion;
    }

    public QsWirelessBean getWireless() {
        return this.wireless;
    }

    public String getWirelessSsid() {
        QsWirelessBean qsWirelessBean = this.wireless;
        return (qsWirelessBean == null || qsWirelessBean.getSsid() == null) ? "" : this.wireless.getSsid();
    }

    public boolean isSupportDifferentNickname() {
        return this.isSupportDifferentNickname;
    }

    public boolean isTopologyLimit() {
        return this.isTopologyLimit;
    }

    public void setBackhaul(BackhaulBean backhaulBean) {
        this.backhaul = backhaulBean;
    }

    public void setDeviceColor(String str) {
        this.deviceColor = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setGroupKey(String str) {
        this.groupKey = str;
    }

    public void setHomeshieldSupport(Boolean bool) {
        this.isHomeshieldSupport = bool;
    }

    public void setInetStatus(String str) {
        this.inetStatus = str;
    }

    public void setMasterDeviceId(String str) {
        this.masterDeviceId = str;
    }

    public void setOnBoardingVersion(int i10) {
        this.onBoardingVersion = i10;
    }

    public void setRebootTime(Integer num) {
        this.rebootTime = num;
    }

    public void setSuitCount(Integer num) {
        this.suitCount = num;
    }

    public void setSupportDifferentNickname(boolean z10) {
        this.isSupportDifferentNickname = z10;
    }

    public void setSupportREModelVersion(int i10) {
        this.supportREModelVersion = i10;
    }

    public void setTopologyLimit(boolean z10) {
        this.isTopologyLimit = z10;
    }

    public void setWireless(QsWirelessBean qsWirelessBean) {
        this.wireless = qsWirelessBean;
    }
}
