package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.quicksetup.repository.bo.SignalLevelBean;
import java.util.ArrayList;
import java.util.List;

public class DiscoveredDeviceListResult {
    @SerializedName("device_list")
    private List<DiscoveredDeviceBean> deviceList = new ArrayList();
    @SerializedName("inet_status")
    private String inetStatus;
    @SerializedName("max_discover_time")
    private int maxDiscoverTime;
    @SerializedName("tss_bind_device_list")
    private List<DiscoveredDeviceBean> tssDeviceList = new ArrayList();

    public static class DiscoveredDeviceBean {
        @SerializedName("avs_support")
        private boolean avsSupport;
        @SerializedName("device_id")
        private String deviceId;
        @SerializedName("device_model")
        private String deviceModel;
        @SerializedName("device_type")
        private String deviceType;
        @SerializedName("extra_info")
        private ExtraInfoBean extraInfo;
        @SerializedName("enable_iptv_port")
        private boolean iptvPortEnable;
        private String mac;
        @SerializedName("signal_level")
        private SignalLevelBean signalLevel;

        public static class ExtraInfoBean {
            @SerializedName("device_color")
            private String deviceColor;
            @SerializedName("nickname_category")
            private Integer nicknameCategory;

            public String getDeviceColor() {
                return this.deviceColor;
            }

            public Integer getNicknameCategory() {
                return this.nicknameCategory;
            }

            public void setDeviceColor(String str) {
                this.deviceColor = str;
            }

            public void setNicknameCategory(Integer num) {
                this.nicknameCategory = num;
            }
        }

        public String getDeviceId() {
            return this.deviceId;
        }

        public String getDeviceModel() {
            return this.deviceModel;
        }

        public String getDeviceType() {
            return this.deviceType;
        }

        public ExtraInfoBean getExtraInfo() {
            return this.extraInfo;
        }

        public String getMac() {
            return this.mac;
        }

        public SignalLevelBean getSignalLevel() {
            return this.signalLevel;
        }

        public boolean isAvsSupport() {
            return this.avsSupport;
        }

        public boolean isIptvPortEnable() {
            return this.iptvPortEnable;
        }

        public void setAvsSupport(boolean z10) {
            this.avsSupport = z10;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setDeviceModel(String str) {
            this.deviceModel = str;
        }

        public void setDeviceType(String str) {
            this.deviceType = str;
        }

        public void setExtraInfo(ExtraInfoBean extraInfoBean) {
            this.extraInfo = extraInfoBean;
        }

        public void setIptvPortEnable(boolean z10) {
            this.iptvPortEnable = z10;
        }

        public void setMac(String str) {
            this.mac = str;
        }

        public void setSignalLevel(SignalLevelBean signalLevelBean) {
            this.signalLevel = signalLevelBean;
        }
    }

    public List<DiscoveredDeviceBean> getDeviceList() {
        return this.deviceList;
    }

    public String getInetStatus() {
        return this.inetStatus;
    }

    public int getMaxDiscoverTime() {
        return this.maxDiscoverTime;
    }

    public List<DiscoveredDeviceBean> getTssDeviceList() {
        return this.tssDeviceList;
    }

    public void setDeviceList(List<DiscoveredDeviceBean> list) {
        this.deviceList = list;
    }

    public void setInetStatus(String str) {
        this.inetStatus = str;
    }

    public void setMaxDiscoverTime(int i10) {
        this.maxDiscoverTime = i10;
    }

    public void setTssDeviceList(List<DiscoveredDeviceBean> list) {
        this.tssDeviceList = list;
    }
}
