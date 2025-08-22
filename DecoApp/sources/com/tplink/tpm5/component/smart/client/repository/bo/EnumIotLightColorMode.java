package com.tplink.tpm5.component.smart.client.repository.bo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumIotLightColorMode {
    COLOR(0, "rgb"),
    TEMPERATURE(1, "temp"),
    UNKONWN(2, "unknown"),
    EFFECT(3, "effect");
    
    private static final Map<String, EnumIotLightColorMode> stringToEnum = null;
    private final String name;
    private final int value;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumIotLightColorMode enumIotLightColorMode : values()) {
            stringToEnum.put(enumIotLightColorMode.toString(), enumIotLightColorMode);
        }
    }

    private EnumIotLightColorMode(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumIotLightColorMode fromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return UNKONWN;
        }
        Map<String, EnumIotLightColorMode> map = stringToEnum;
        return map.get(str) == null ? UNKONWN : map.get(str);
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
