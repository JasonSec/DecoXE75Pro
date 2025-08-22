package com.tplink.tpm5.component.smart.client.repository.bo;

import com.tplink.apps.network.kasa.base.devices.AbstractSmartDevice;

public enum EnumIotInetStatus {
    ONLINE(0, "online"),
    OFFLINE(1, "offline"),
    RESET(2, AbstractSmartDevice.RESET_DEVICE);
    
    private final String name;
    private final int value;

    private EnumIotInetStatus(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }

    public String toString() {
        return getName();
    }
}
