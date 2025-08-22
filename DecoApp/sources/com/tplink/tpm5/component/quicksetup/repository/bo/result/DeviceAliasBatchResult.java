package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class DeviceAliasBatchResult {
    @SerializedName("device_list")
    private List<DeviceAliasErrorBean> deviceList = new ArrayList();
    @SerializedName("is_master_qualified")
    private boolean masterQualified = true;

    public static class DeviceAliasErrorBean {
        @SerializedName("device_id")
        private String deviceId;
        @SerializedName("error_code")
        private int errorCode;
        private String mac;

        public String getDeviceId() {
            return this.deviceId;
        }

        public int getErrorCode() {
            return this.errorCode;
        }

        public String getMac() {
            return this.mac;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setErrorCode(int i10) {
            this.errorCode = i10;
        }

        public void setMac(String str) {
            this.mac = str;
        }
    }

    public List<DeviceAliasErrorBean> getDeviceList() {
        return this.deviceList;
    }

    public boolean isMasterQualified() {
        return this.masterQualified;
    }

    public void setDeviceList(List<DeviceAliasErrorBean> list) {
        this.deviceList = list;
    }

    public void setMasterQualified(boolean z10) {
        this.masterQualified = z10;
    }
}
