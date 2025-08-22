package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class GetDeviceContextRequest extends Request {
    public String getMethod() {
        return AbstractSmartDevice.GET_DEVICE_CONTEXT;
    }
}
