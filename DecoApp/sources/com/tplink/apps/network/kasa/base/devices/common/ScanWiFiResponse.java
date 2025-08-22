package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.protocol.Response;
import java.util.List;

public class ScanWiFiResponse extends Response {
    private List<AccessPoint> accessPoints;
    private Boolean wpa3Support;

    public List<AccessPoint> getAccessPoints() {
        return this.accessPoints;
    }

    public Boolean getWpa3Support() {
        return this.wpa3Support;
    }

    public void setAccessPoints(List<AccessPoint> list) {
        this.accessPoints = list;
    }

    public void setWpa3Support(Boolean bool) {
        this.wpa3Support = bool;
    }
}
