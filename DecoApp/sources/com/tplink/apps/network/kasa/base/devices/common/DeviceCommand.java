package com.tplink.apps.network.kasa.base.devices.common;

import com.tplink.apps.network.kasa.base.devices.SmartDevice;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;

public class DeviceCommand implements Runnable {
    private IOTRequest command;
    private SmartDevice device;

    public DeviceCommand(SmartDevice smartDevice, IOTRequest iOTRequest) {
        this.device = smartDevice;
        this.command = iOTRequest;
    }

    public IOTRequest getCommand() {
        return this.command;
    }

    public SmartDevice getDevice() {
        return this.device;
    }

    public void run() {
        try {
            IOTResponse invoke = this.device.invoke(this.command);
            if (this.command.getResponseHandler() != null) {
                this.command.getResponseHandler().handle(invoke);
            }
        } catch (Exception e10) {
            if (this.command.getResponseHandler() != null) {
                this.command.getResponseHandler().handle(this.command.clone(e10));
            }
        }
    }

    public void setCommand(IOTRequest iOTRequest) {
        this.command = iOTRequest;
    }

    public void setDevice(SmartDevice smartDevice) {
        this.device = smartDevice;
    }
}
