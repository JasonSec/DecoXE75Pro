package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;
import com.tplink.apps.network.kasa.base.protocol.Request;

public class GetCloudInfoRequest extends Request {
    public String getMethod() {
        return AbstractSmartDevice.GET_CLOUD_INFO;
    }
}
