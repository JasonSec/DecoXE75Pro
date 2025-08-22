package com.tplink.apps.network.kasa.base.devices.common;

import com.amazon.identity.auth.device.authorization.n;
import java.util.HashMap;
import java.util.Map;

public enum AccessPointCipherType {
    NONE(0, "NONE"),
    TKIP(1, "TKIP"),
    AES(2, "AES"),
    AUTO(3, n.f17573a),
    CCMP(4, "CCMP");
    
    private static Map<Integer, AccessPointCipherType> id2AccessPointCipherType;
    private static Map<String, AccessPointCipherType> value2AccessPointCipherType;

    /* renamed from: id  reason: collision with root package name */
    private int f44171id;
    private String value;

    static {
        int i10;
        id2AccessPointCipherType = new HashMap();
        value2AccessPointCipherType = new HashMap();
        for (AccessPointCipherType accessPointCipherType : (AccessPointCipherType[]) AccessPointCipherType.class.getEnumConstants()) {
            id2AccessPointCipherType.put(Integer.valueOf(accessPointCipherType.getId()), accessPointCipherType);
            value2AccessPointCipherType.put(accessPointCipherType.getValue(), accessPointCipherType);
        }
    }

    private AccessPointCipherType(int i10, String str) {
        this.f44171id = i10;
        this.value = str;
    }

    public static AccessPointCipherType fromId(Integer num) {
        return id2AccessPointCipherType.get(num);
    }

    public static AccessPointCipherType fromValue(String str) {
        return value2AccessPointCipherType.get(str.toUpperCase());
    }

    public int getId() {
        return this.f44171id;
    }

    public String getValue() {
        return this.value;
    }

    public void setId(int i10) {
        this.f44171id = i10;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
