package com.tplink.libtpnetwork.cloud.basic.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;

public class DeviceFeatureReDataBean {
    @SerializedName("custom_nickname")
    private String customNickname;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("extra_info")
    private ExtraInfoBean extraInfo;
    @SerializedName("set_gateway_support")
    private boolean isGatewaySupport;
    private String mac;
    private EnumDeviceNicknameType nickname = EnumDeviceNicknameType.CUSTOM;

    public static class ExtraInfoBean {
        @SerializedName("device_color")
        private String deviceColor;

        public String getDeviceColor() {
            return this.deviceColor;
        }

        public void setDeviceColor(String str) {
            this.deviceColor = str;
        }
    }

    public String getCustomNickname() {
        return this.customNickname;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public ExtraInfoBean getExtraInfo() {
        return this.extraInfo;
    }

    public String getMac() {
        return this.mac;
    }

    public EnumDeviceNicknameType getNickname() {
        return this.nickname;
    }

    public boolean isGatewaySupport() {
        return this.isGatewaySupport;
    }

    public void setCustomNickname(String str) {
        this.customNickname = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setExtraInfo(ExtraInfoBean extraInfoBean) {
        this.extraInfo = extraInfoBean;
    }

    public void setGatewaySupport(boolean z10) {
        this.isGatewaySupport = z10;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setNickname(EnumDeviceNicknameType enumDeviceNicknameType) {
        this.nickname = enumDeviceNicknameType;
    }
}
