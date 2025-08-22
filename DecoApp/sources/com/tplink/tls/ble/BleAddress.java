package com.tplink.tls.ble;

import java.net.SocketAddress;

public class BleAddress extends SocketAddress {
    private static final long serialVersionUID = -2194472742972939981L;
    private final String bluetoothAddress;

    public BleAddress(String str) {
        this.bluetoothAddress = str;
    }

    public String getBluetoothAddress() {
        return this.bluetoothAddress;
    }
}
