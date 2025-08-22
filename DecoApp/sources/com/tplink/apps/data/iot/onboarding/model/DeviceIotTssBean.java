package com.tplink.apps.data.iot.onboarding.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import java.io.Serializable;

public class DeviceIotTssBean implements Serializable {
    private String countryCode;
    private String deviceHwVer;
    private String deviceId;
    private String deviceMac;
    private String deviceModel;
    private String deviceType;
    private String displayName;
    private String originalDeviceModel;
    private String originalDeviceType;
    private String ssid;
    private String systemMode;

    public DeviceIotTssBean() {
    }

    public DeviceIotTssBean(@NonNull TssDeviceBean tssDeviceBean, String str, String str2) {
        this.deviceId = tssDeviceBean.getDeviceId();
        this.deviceMac = parseDeviceMac(tssDeviceBean.getDeviceMac());
        this.deviceModel = parseDeviceModel(tssDeviceBean.getDeviceModel());
        this.deviceHwVer = tssDeviceBean.getDeviceHwVer();
        this.deviceType = tssDeviceBean.getDeviceType();
        this.countryCode = tssDeviceBean.getCountryCode();
        this.ssid = str;
        this.systemMode = str2;
        this.displayName = tssDeviceBean.getBrandType() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + tssDeviceBean.getDeviceModel();
        this.originalDeviceModel = tssDeviceBean.getDeviceModel();
        this.originalDeviceType = tssDeviceBean.getDeviceType();
    }

    private String parseDeviceMac(String str) {
        if (str.length() > 12) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str);
        for (int i10 = 2; i10 < sb2.length(); i10 += 3) {
            sb2.insert(i10, "-");
        }
        return sb2.toString();
    }

    private String parseDeviceModel(String str) {
        String trim = str.toLowerCase().replaceFirst("tapo", "").replaceFirst(AppType.KASA, "").trim();
        int indexOf = trim.indexOf(40);
        if (indexOf != -1) {
            trim = trim.substring(0, indexOf);
        }
        int indexOf2 = trim.indexOf(32);
        if (indexOf2 != -1) {
            trim = trim.substring(0, indexOf2);
        }
        return trim.toUpperCase();
    }

    public String getCountryCode() {
        String str = this.countryCode;
        return str == null ? "" : str;
    }

    public String getDeviceHwVer() {
        return this.deviceHwVer;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public String getDeviceMac() {
        return this.deviceMac;
    }

    public String getDeviceModel() {
        String str = this.deviceModel;
        return str == null ? "" : str;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getOriDeviceMac() {
        return this.deviceMac.replace("-", "");
    }

    public String getOriginalDeviceModel() {
        return this.originalDeviceModel;
    }

    public String getOriginalDeviceType() {
        return this.originalDeviceType;
    }

    public String getSsid() {
        return this.ssid;
    }

    public String getSystemMode() {
        return this.systemMode;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setDeviceHwVer(String str) {
        this.deviceHwVer = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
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

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setOriginalDeviceModel(String str) {
        this.originalDeviceModel = str;
    }

    public void setOriginalDeviceType(String str) {
        this.originalDeviceType = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setSystemMode(String str) {
        this.systemMode = str;
    }
}
