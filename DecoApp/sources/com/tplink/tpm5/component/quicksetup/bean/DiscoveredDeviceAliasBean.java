package com.tplink.tpm5.component.quicksetup.bean;

import androidx.annotation.NonNull;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.SignalLevelBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.DeviceAliasBatchParams;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import java.io.Serializable;

public class DiscoveredDeviceAliasBean implements Serializable, Comparable<DiscoveredDeviceAliasBean> {
    private static final long serialVersionUID = -2537125269424025231L;
    private boolean avsSupport;
    private String brandType;
    private String countryCode;
    private String deviceColor;
    private String deviceId;
    private String deviceModel;
    private boolean localDevice;
    private String mac;
    private QsNickNameBean nickname;
    private int nicknameCategory;
    private SignalLevelBean signalLevel;

    public DiscoveredDeviceAliasBean() {
    }

    public DiscoveredDeviceAliasBean(String str, String str2, String str3, boolean z10) {
        this.deviceId = str;
        this.mac = str2;
        this.deviceModel = str3;
        this.localDevice = z10;
    }

    public int compareTo(@NonNull DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        return d.c(this.mac).compareToIgnoreCase(d.c(discoveredDeviceAliasBean.mac));
    }

    public String getBrandType() {
        String str = this.brandType;
        return str == null ? "Deco" : str;
    }

    public String getCountryCode() {
        String str = this.countryCode;
        return str == null ? "" : str;
    }

    public String getDeviceColor() {
        return this.deviceColor;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getMac() {
        return this.mac;
    }

    public QsNickNameBean getNickname() {
        return this.nickname;
    }

    public int getNicknameCategory() {
        return this.nicknameCategory;
    }

    public SignalLevelBean getSignalLevel() {
        return this.signalLevel;
    }

    public boolean isAvsSupport() {
        return this.avsSupport;
    }

    public boolean isLocalDevice() {
        return this.localDevice;
    }

    public void setAvsSupport(boolean z10) {
        this.avsSupport = z10;
    }

    public void setBrandType(String str) {
        this.brandType = str;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setDeviceColor(String str) {
        this.deviceColor = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setLocalDevice(boolean z10) {
        this.localDevice = z10;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setNickname(QsNickNameBean qsNickNameBean) {
        this.nickname = qsNickNameBean;
    }

    public void setNicknameCategory(int i10) {
        this.nicknameCategory = i10;
    }

    public void setSignalLevel(SignalLevelBean signalLevelBean) {
        this.signalLevel = signalLevelBean;
    }

    public DeviceAliasBatchParams.DeviceAliasBean toDeviceAliasBean() {
        DeviceAliasBatchParams.DeviceAliasBean deviceAliasBean = new DeviceAliasBatchParams.DeviceAliasBean();
        deviceAliasBean.setDeviceId(this.deviceId);
        deviceAliasBean.setMac(this.mac);
        deviceAliasBean.setNickname(this.nickname);
        return deviceAliasBean;
    }
}
