package com.tplink.apps.network.kasa.base.common;

import androidx.annotation.Nullable;

public enum DeviceCipherType {
    BASE64(0),
    MD5(1);
    
    private int value;

    private DeviceCipherType(int i10) {
        this.value = i10;
    }

    @Nullable
    public static DeviceCipherType fromValue(int i10) {
        for (DeviceCipherType deviceCipherType : values()) {
            if (deviceCipherType.value == i10) {
                return deviceCipherType;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
