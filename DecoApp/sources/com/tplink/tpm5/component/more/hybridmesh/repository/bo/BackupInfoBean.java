package com.tplink.tpm5.component.more.hybridmesh.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class BackupInfoBean {
    @SerializedName("backup_device_id")
    private String deviceId;
    @SerializedName("device_list")
    private List<String> deviceList;

    public BackupInfoBean() {
    }

    public BackupInfoBean(String str) {
        this.deviceId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public List<String> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceList(List<String> list) {
        this.deviceList = list;
    }
}
