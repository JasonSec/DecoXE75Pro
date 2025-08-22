package com.tplink.tpm5.component.network.qos.repository.bo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumQosCustomLevel {
    RESTRICTIVE(0, "restrictive"),
    NORMAL(1, "normal"),
    PRIOR(2, "prior");
    
    private static final Map<String, EnumQosCustomLevel> stringToEnum = null;
    private final String name;
    private final int value;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumQosCustomLevel enumQosCustomLevel : values()) {
            stringToEnum.put(enumQosCustomLevel.getName(), enumQosCustomLevel);
        }
    }

    private EnumQosCustomLevel(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumQosCustomLevel fromString(String str) {
        if (!TextUtils.isEmpty(str)) {
            Map<String, EnumQosCustomLevel> map = stringToEnum;
            if (map.get(str) != null) {
                return map.get(str);
            }
        }
        return NORMAL;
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
