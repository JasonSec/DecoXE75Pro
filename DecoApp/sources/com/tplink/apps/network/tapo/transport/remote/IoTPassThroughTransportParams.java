package com.tplink.apps.network.tapo.transport.remote;

import com.tplink.apps.network.tapo.transport.IoTTransportBaseParams;
import mb.d;

public class IoTPassThroughTransportParams extends IoTTransportBaseParams {
    private String deviceId;
    private String host;
    private d tcAccountContext;

    public IoTPassThroughTransportParams() {
    }

    public IoTPassThroughTransportParams(String str, String str2, d dVar) {
        this.host = str;
        this.deviceId = str2;
        this.tcAccountContext = dVar;
    }

    public d getAccountContext() {
        return this.tcAccountContext;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getHost() {
        return this.host;
    }

    public void setAccountContext(d dVar) {
        this.tcAccountContext = dVar;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setHost(String str) {
        this.host = str;
    }
}
