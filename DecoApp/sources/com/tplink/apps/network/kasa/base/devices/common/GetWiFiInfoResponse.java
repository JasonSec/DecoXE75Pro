package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.protocol.Response;
import java.util.List;

public class GetWiFiInfoResponse extends Response {
    private List<AccessPoint> wifiInfoList;

    public List<AccessPoint> getWifiInfoList() {
        return this.wifiInfoList;
    }

    public void setWifiInfoList(List<AccessPoint> list) {
        this.wifiInfoList = list;
    }
}
