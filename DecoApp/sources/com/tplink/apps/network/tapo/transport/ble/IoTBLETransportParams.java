package com.tplink.apps.network.tapo.transport.ble;

import com.tplink.apps.network.tapo.transport.IoTTransportBaseParams;

public class IoTBLETransportParams extends IoTTransportBaseParams {
    private String bleDeviceAddress;

    public IoTBLETransportParams(String str) {
        this.bleDeviceAddress = str;
    }

    public String getBleDeviceAddress() {
        return this.bleDeviceAddress;
    }

    public void setBleDeviceAddress(String str) {
        this.bleDeviceAddress = str;
    }
}
