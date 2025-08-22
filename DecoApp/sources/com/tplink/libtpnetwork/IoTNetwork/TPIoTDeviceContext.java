package com.tplink.libtpnetwork.IoTNetwork;

import com.tplink.libtpnetwork.IoTNetwork.common.ALIoTDevice;
import java.io.Serializable;
import mb.d;

public class TPIoTDeviceContext implements Serializable {
    private String deviceIdMD5;
    private ALIoTDevice iotDevice;
    private d tcAccountContext;

    public TPIoTDeviceContext(String str, d dVar) {
        this.deviceIdMD5 = str;
        this.tcAccountContext = dVar;
    }

    public TPIoTDeviceContext(d dVar, ALIoTDevice aLIoTDevice) {
        this.tcAccountContext = dVar;
        this.iotDevice = aLIoTDevice;
        this.deviceIdMD5 = aLIoTDevice.getDeviceIdMD5();
    }

    public d getAccountContext() {
        return this.tcAccountContext;
    }

    public String getDeviceIdMD5() {
        ALIoTDevice aLIoTDevice = this.iotDevice;
        return aLIoTDevice != null ? aLIoTDevice.getDeviceIdMD5() : this.deviceIdMD5;
    }

    public ALIoTDevice getIoTDevice() {
        return this.iotDevice;
    }

    public String getMac() {
        ALIoTDevice aLIoTDevice = this.iotDevice;
        if (aLIoTDevice != null) {
            return aLIoTDevice.getMac();
        }
        return null;
    }

    public void setAccountContext(d dVar) {
        this.tcAccountContext = dVar;
    }

    public void setIoTDevice(ALIoTDevice aLIoTDevice) {
        this.iotDevice = aLIoTDevice;
    }
}
