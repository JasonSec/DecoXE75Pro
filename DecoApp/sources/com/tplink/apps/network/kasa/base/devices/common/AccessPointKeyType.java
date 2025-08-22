package com.tplink.apps.network.kasa.base.devices.common;

import java.util.HashMap;
import java.util.Map;

public enum AccessPointKeyType {
    NONE(0, "NONE"),
    WEP(1, "WEP"),
    WPAPSK(2, "WPA_PSK"),
    WPA2PSK(3, "WPA2_PSK"),
    WEP64(4, "WEP64"),
    WEP128(5, "WEP128"),
    WPAAUTO(6, "WPA_AUTO"),
    WPA3(7, "WPA3");
    
    private static Map<Integer, AccessPointKeyType> id2AccessPointKeyType;
    private static Map<String, AccessPointKeyType> value2AccessPointKeyType;

    /* renamed from: id  reason: collision with root package name */
    private int f44172id;
    private String value;

    static {
        int i10;
        id2AccessPointKeyType = new HashMap();
        value2AccessPointKeyType = new HashMap();
        for (AccessPointKeyType accessPointKeyType : (AccessPointKeyType[]) AccessPointKeyType.class.getEnumConstants()) {
            id2AccessPointKeyType.put(Integer.valueOf(accessPointKeyType.getId()), accessPointKeyType);
            value2AccessPointKeyType.put(accessPointKeyType.getValue(), accessPointKeyType);
        }
    }

    private AccessPointKeyType(int i10, String str) {
        this.f44172id = i10;
        this.value = str;
    }

    public static AccessPointKeyType fromId(Integer num) {
        return id2AccessPointKeyType.get(num);
    }

    public static AccessPointKeyType fromValue(String str) {
        return value2AccessPointKeyType.get(str.toUpperCase());
    }

    public static String toValue(AccessPointKeyType accessPointKeyType) {
        return accessPointKeyType.getValue().toUpperCase();
    }

    public int getId() {
        return this.f44172id;
    }

    public String getValue() {
        return this.value;
    }

    public void setId(int i10) {
        this.f44172id = i10;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
