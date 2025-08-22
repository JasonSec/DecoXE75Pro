package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumTMPClientType {
    PC(0, "pc"),
    PHONE(1, "phone"),
    LAPTOP(2, "laptop"),
    TABLET(3, "tablet"),
    ENTERTAINMENT(4, "entertainment"),
    PRINTER(5, "printer"),
    IOT_DEVICE(6, "iot_device"),
    OTHER(7, "other");
    
    private static Map<String, EnumTMPClientType> dist;
    private String name;
    private int value;

    static {
        int i10;
        dist = new HashMap();
        for (EnumTMPClientType enumTMPClientType : values()) {
            dist.put(enumTMPClientType.getName(), enumTMPClientType);
        }
    }

    private EnumTMPClientType(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumTMPClientType value(String str) {
        if (!TextUtils.isEmpty(str)) {
            return dist.get(str);
        }
        return null;
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setValue(int i10) {
        this.value = i10;
    }

    public String toString() {
        return getName();
    }
}
