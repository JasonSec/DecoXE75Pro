package com.tplink.tpm5.component.more.led.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class DeviceResultBean implements Serializable {
    private static final long serialVersionUID = 6332373614181468005L;
    @SerializedName("device_list")
    private List<DeviceBean> deviceList;

    public static class DeviceBean implements Serializable {
        private static final long serialVersionUID = -1432862787088711764L;
        @SerializedName("device_id")
        private String deviceId;
        @SerializedName("led_category")
        private Boolean ledCategory;

        public String getDeviceId() {
            return this.deviceId;
        }

        public Boolean getLedCategory() {
            return this.ledCategory;
        }

        public boolean isLedScheduleSupport() {
            return Boolean.TRUE.equals(this.ledCategory);
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setLedCategory(Boolean bool) {
            this.ledCategory = bool;
        }
    }

    public List<DeviceBean> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceList(List<DeviceBean> list) {
        this.deviceList = list;
    }
}
