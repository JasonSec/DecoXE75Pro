package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class ScanWiFiRequest extends Request {
    private WirelessBand band;
    private Integer refresh;
    private ScanType scanType;

    public WirelessBand getBand() {
        return this.band;
    }

    public String getMethod() {
        return AbstractSmartDevice.SCAN_WIFI;
    }

    public Integer getRefresh() {
        return this.refresh;
    }

    public ScanType getScanType() {
        return this.scanType;
    }

    public void setBand(WirelessBand wirelessBand) {
        this.band = wirelessBand;
    }

    public void setRefresh(Integer num) {
        this.refresh = num;
    }

    public void setScanType(ScanType scanType2) {
        this.scanType = scanType2;
    }
}
