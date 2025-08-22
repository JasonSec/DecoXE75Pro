package com.tplink.apps.network.kasa.bean;

import android.text.TextUtils;

public class UserDevice {
    private String alias;
    private String deviceMeta;
    private String manufacturer;
    private String model;
    private String osVersion;
    private String uuid;

    public UserDevice clone() {
        return new UserDevice().mergeFrom(this);
    }

    public String getAlias() {
        return this.alias;
    }

    public String getDeviceMeta() {
        return this.deviceMeta;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getUuid() {
        return this.uuid;
    }

    public UserDevice mergeFrom(UserDevice userDevice) {
        String str = userDevice.manufacturer;
        if (str != null) {
            setManufacturer(str);
        }
        String str2 = userDevice.model;
        if (str2 != null) {
            setModel(str2);
        }
        String str3 = userDevice.uuid;
        if (str3 != null) {
            setUuid(str3);
        }
        String str4 = userDevice.osVersion;
        if (str4 != null) {
            setOsVersion(str4);
        }
        String str5 = userDevice.alias;
        if (str5 != null) {
            setAlias(str5);
        }
        String str6 = userDevice.deviceMeta;
        if (str6 != null) {
            setDeviceMeta(str6);
        }
        return this;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setDeviceMeta(String str) {
        this.deviceMeta = str;
    }

    public void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public String toString() {
        if (!TextUtils.isEmpty(getManufacturer())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("manufacturer : ");
            sb2.append(getManufacturer());
        }
        if (!TextUtils.isEmpty(getModel())) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(",model : ");
            sb3.append(getModel());
        }
        if (!TextUtils.isEmpty(getOsVersion())) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(",osVersion : ");
            sb4.append(getOsVersion());
        }
        if (!TextUtils.isEmpty(getUuid())) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(",uuid : ");
            sb5.append(getUuid());
        }
        if (!TextUtils.isEmpty(getAlias())) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(",alias : ");
            sb6.append(getAlias());
        }
        if (!TextUtils.isEmpty(getDeviceMeta())) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(",deviceMeta : ");
            sb7.append(getDeviceMeta());
        }
        return super.toString();
    }
}
