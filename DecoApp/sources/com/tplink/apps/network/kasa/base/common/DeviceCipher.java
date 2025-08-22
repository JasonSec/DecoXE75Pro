package com.tplink.apps.network.kasa.base.common;

import java.io.Serializable;
import java.util.List;

public class DeviceCipher implements Serializable {
    private List<DeviceCipherType> supportedCipherTypes;

    public List<DeviceCipherType> getSupportedCipherTypes() {
        return this.supportedCipherTypes;
    }

    public void setSupportedCipherTypes(List<DeviceCipherType> list) {
        this.supportedCipherTypes = list;
    }
}
