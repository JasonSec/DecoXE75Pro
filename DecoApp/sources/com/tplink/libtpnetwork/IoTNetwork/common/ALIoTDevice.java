package com.tplink.libtpnetwork.IoTNetwork.common;

import com.tplink.apps.network.tdp.bean.TDPIoTDevice;
import java.io.Serializable;
import xd.b;

public class ALIoTDevice implements Serializable {
    private TDPIoTDevice tdpIoTDevice;

    public ALIoTDevice(TDPIoTDevice tDPIoTDevice) {
        this.tdpIoTDevice = tDPIoTDevice;
    }

    public String getDeviceIdMD5() {
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        return (tDPIoTDevice == null || b.i(tDPIoTDevice.getDeviceId())) ? "" : this.tdpIoTDevice.getDeviceId();
    }

    public String getDeviceType() {
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        String deviceType = tDPIoTDevice != null ? tDPIoTDevice.getDeviceType() : null;
        return !b.i(deviceType) ? deviceType : "";
    }

    public String getIp() {
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        return (tDPIoTDevice == null || tDPIoTDevice.getIp() == null) ? "" : this.tdpIoTDevice.getIp();
    }

    public String getMac() {
        TDPIoTDevice tDPIoTDevice = this.tdpIoTDevice;
        return (tDPIoTDevice == null || tDPIoTDevice.getMac() == null) ? "" : this.tdpIoTDevice.getMac();
    }

    public TDPIoTDevice getTDPIoTDevice() {
        return this.tdpIoTDevice;
    }

    public void setTDPIoTDevice(TDPIoTDevice tDPIoTDevice) {
        this.tdpIoTDevice = tDPIoTDevice;
    }
}
