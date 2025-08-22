package com.tplink.libtpnetwork.mesh.repository.bo.device.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SignalLevelListResult {
    @SerializedName("device_list")
    private List<SignalLevelBean> deviceList;

    public static class SignalLevelBean {
        @SerializedName("device_id")
        private String deviceId;
        @SerializedName("signal_level")
        private int signalLevel;
        @SerializedName("signal_strength")
        private int signalStrength;

        public String getDeviceId() {
            return this.deviceId;
        }

        public int getSignalLevel() {
            return this.signalLevel;
        }

        public int getSignalStrength() {
            return this.signalStrength;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setSignalLevel(int i10) {
            this.signalLevel = i10;
        }

        public void setSignalStrength(int i10) {
            this.signalStrength = i10;
        }
    }

    public List<SignalLevelBean> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceList(List<SignalLevelBean> list) {
        this.deviceList = list;
    }
}
