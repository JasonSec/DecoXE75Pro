package com.tplink.tpm5.component.quicksetup.repository.bo;

import androidx.annotation.NonNull;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.DeviceTssListResult;
import java.io.Serializable;

public class DeviceTssBean implements Serializable, Comparable<DeviceTssBean> {
    private static final long serialVersionUID = 237105913186669805L;
    private String customNickname;
    private String deviceColor;
    private String deviceMac;
    private String deviceModel;
    private String deviceType;
    private String nickname;

    public DeviceTssBean() {
    }

    public DeviceTssBean(DeviceTssListResult.DeviceTssResult deviceTssResult) {
        this.deviceType = deviceTssResult.getDeviceType();
        this.deviceModel = deviceTssResult.getDeviceModel();
        this.deviceMac = deviceTssResult.getDeviceMac();
        this.deviceColor = deviceTssResult.getDeviceColor();
    }

    public DeviceTssBean(String str, String str2, String str3, String str4) {
        this.deviceType = str;
        this.deviceModel = str2;
        this.deviceMac = str3;
        this.deviceColor = str4;
    }

    public int compareTo(@NonNull DeviceTssBean deviceTssBean) {
        String displayDeviceModel = OnboardingDeviceModel.getDisplayDeviceModel(this.deviceModel);
        String displayDeviceModel2 = OnboardingDeviceModel.getDisplayDeviceModel(deviceTssBean.getDeviceModel());
        return displayDeviceModel.equals(displayDeviceModel2) ? this.deviceMac.compareToIgnoreCase(deviceTssBean.getDeviceMac()) : displayDeviceModel.compareToIgnoreCase(displayDeviceModel2);
    }

    public String getCustomNickname() {
        return this.customNickname;
    }

    public String getDeviceColor() {
        return this.deviceColor;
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

    public String getNickname() {
        return this.nickname;
    }

    public void setCustomNickname(String str) {
        this.customNickname = str;
    }

    public void setDeviceColor(String str) {
        this.deviceColor = str;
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

    public void setNickname(String str) {
        this.nickname = str;
    }
}
