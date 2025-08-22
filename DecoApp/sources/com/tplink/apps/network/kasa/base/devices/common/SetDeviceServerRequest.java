package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class SetDeviceServerRequest extends Request {
    private String deviceServer;
    private String sefServer;

    public String getDeviceServer() {
        return this.deviceServer;
    }

    public String getMethod() {
        return AbstractSmartDevice.SET_DEVICE_SERVER;
    }

    public String getSefServer() {
        return this.sefServer;
    }

    public void setDeviceServer(String str) {
        this.deviceServer = str;
    }

    public void setSefServer(String str) {
        this.sefServer = str;
    }
}
