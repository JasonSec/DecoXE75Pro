package com.tplink.tpm5.component.smart.client.repository.bo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumIotSensorStatus {
    NONE(0, "none"),
    WARN(1, "warn"),
    EMERGENCY(2, "emrg"),
    OPEN(3, "open"),
    CLOSE(4, "close"),
    DETECT(5, "detect"),
    NORMAL(6, "normal"),
    LOW(7, "low"),
    ALL(8, "all");
    
    private static final Map<String, EnumIotSensorStatus> stringToEnum = null;
    private final String name;
    private final int value;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumIotSensorStatus enumIotSensorStatus : values()) {
            stringToEnum.put(enumIotSensorStatus.getName(), enumIotSensorStatus);
        }
    }

    private EnumIotSensorStatus(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumIotSensorStatus fromString(String str) {
        if (!TextUtils.isEmpty(str)) {
            return stringToEnum.get(str);
        }
        return null;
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
