package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.io.Serializable;
import java.util.List;

public class DeviceTssListResult implements Serializable {
    @SerializedName("device_list")
    private List<DeviceTssResult> deviceTssResultList;

    public static class DeviceTssResult implements Serializable {
        @SerializedName("device_info")
        private List<Short> deviceInfo;
        @SerializedName("mac")
        private String deviceMac;
        @SerializedName("device_model")
        private String deviceModel;
        @SerializedName("device_type")
        private String deviceType;

        public String getDeviceColor() {
            List<Short> list = this.deviceInfo;
            if (list == null || list.isEmpty()) {
                return null;
            }
            return this.deviceInfo.get(0).shortValue() == 1 ? OnboardingDeviceModel.DEVICE_COLOR_BLACK : OnboardingDeviceModel.DEVICE_COLOR_WHITE;
        }

        public List<Short> getDeviceInfo() {
            return this.deviceInfo;
        }

        public String getDeviceMac() {
            return this.deviceMac;
        }

        public String getDeviceModel() {
            return this.deviceModel;
        }

        public String getDeviceType() {
            return this.deviceType;
        }

        public void setDeviceInfo(List<Short> list) {
            this.deviceInfo = list;
        }

        public void setDeviceMac(String str) {
            this.deviceMac = str;
        }

        public void setDeviceModel(String str) {
            this.deviceModel = str;
        }

        public void setDeviceType(String str) {
            this.deviceType = str;
        }
    }

    public List<DeviceTssResult> getDeviceTssResultList() {
        return this.deviceTssResultList;
    }

    public void setDeviceTssResultList(List<DeviceTssResult> list) {
        this.deviceTssResultList = list;
    }
}
