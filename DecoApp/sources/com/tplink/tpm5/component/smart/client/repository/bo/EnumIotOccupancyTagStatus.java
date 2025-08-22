package com.tplink.tpm5.component.smart.client.repository.bo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumIotOccupancyTagStatus {
    HOME(0, "home"),
    AWAY(1, "away"),
    UNKNOWN(3, "unknown");
    
    private static final Map<String, EnumIotOccupancyTagStatus> stringToEnum = null;
    private final String name;
    private final int value;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumIotOccupancyTagStatus enumIotOccupancyTagStatus : values()) {
            stringToEnum.put(enumIotOccupancyTagStatus.getName(), enumIotOccupancyTagStatus);
        }
    }

    private EnumIotOccupancyTagStatus(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumIotOccupancyTagStatus fromString(String str) {
        if (!TextUtils.isEmpty(str)) {
            Map<String, EnumIotOccupancyTagStatus> map = stringToEnum;
            if (map.get(str) != null) {
                return map.get(str);
            }
        }
        return UNKNOWN;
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
