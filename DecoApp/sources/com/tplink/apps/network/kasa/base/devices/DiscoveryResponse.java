package com.tplink.apps.network.kasa.base.devices;

import com.tplink.apps.network.kasa.base.protocol.Response;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import java.util.List;

public class DiscoveryResponse extends Response {
    private List<DeviceContextImpl> devices;

    public List<DeviceContextImpl> getDevices() {
        return this.devices;
    }

    public void setDevices(List<DeviceContextImpl> list) {
        this.devices = list;
    }
}
