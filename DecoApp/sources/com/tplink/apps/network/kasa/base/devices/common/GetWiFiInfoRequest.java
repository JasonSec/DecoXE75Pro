package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class GetWiFiInfoRequest extends Request {
    public String getMethod() {
        return AbstractSmartDevice.GET_WI_FI_INFO;
    }
}
