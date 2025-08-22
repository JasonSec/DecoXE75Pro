package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class SetDeviceAliasRequest extends Request {
    private String alias;

    public String getAlias() {
        return this.alias;
    }

    public String getMethod() {
        return AbstractSmartDevice.SET_DEVICE_ALIAS;
    }

    public void setAlias(String str) {
        this.alias = str;
    }
}
