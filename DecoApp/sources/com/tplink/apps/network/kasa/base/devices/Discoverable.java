package com.tplink.apps.network.kasa.base.devices;

import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;

public interface Discoverable {
    IOTResponse<DiscoveryResponse> discover(IOTRequest<DiscoveryRequest> iOTRequest);

    DeviceContext getDeviceContext(String str);
}
