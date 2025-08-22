package com.tplink.apps.network.kasa.bean;

import java.io.Serializable;

public class DeviceLocationInfo implements Serializable {
    private Double latitude;
    private Double longitude;

    public DeviceLocationInfo() {
        Double valueOf = Double.valueOf(0.0d);
        this.latitude = valueOf;
        this.longitude = valueOf;
    }

    public DeviceLocationInfo(Double d10, Double d11) {
        this.longitude = d10;
        this.latitude = d11;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public void setLatitude(Double d10) {
        this.latitude = d10;
    }

    public void setLongitude(Double d10) {
        this.longitude = d10;
    }
}
