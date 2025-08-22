package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.protocol.Response;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;

public class GetDeviceContextResponse extends Response {
    private DeviceContextImpl deviceContext;

    public DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    public void setDeviceContext(DeviceContext deviceContext2) {
        this.deviceContext = (DeviceContextImpl) deviceContext2;
    }
}
