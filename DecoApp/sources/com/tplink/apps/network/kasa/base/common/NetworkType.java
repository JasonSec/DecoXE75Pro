package com.tplink.apps.network.kasa.base.common;

public enum NetworkType {
    DEFAULT(0),
    ZIGBEE(1),
    ZWAVE_IP(2),
    BLUETOOTH(3),
    WIFI2G(4),
    WIFI5G(5),
    NFC(6),
    ALLJOYN(7),
    ZWAVE_OPEN(8),
    ZIGBEE_GENERIC(9),
    GENERIC(10),
    MAX(11),
    ETHERNET(12);
    
    private final int value;

    private NetworkType(int i10) {
        this.value = i10;
    }

    public static NetworkType fromValue(int i10) {
        for (NetworkType networkType : values()) {
            if (networkType.value == i10) {
                return networkType;
            }
        }
        throw new IllegalArgumentException(String.valueOf(i10));
    }

    public int value() {
        return this.value;
    }
}
