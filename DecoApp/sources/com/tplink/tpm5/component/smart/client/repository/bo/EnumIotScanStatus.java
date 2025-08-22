package com.tplink.tpm5.component.smart.client.repository.bo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumIotScanStatus {
    SCANNING("scanning"),
    IDLE("idle");
    
    private static Map<String, EnumIotScanStatus> stringToEnum;
    private String name;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumIotScanStatus enumIotScanStatus : values()) {
            stringToEnum.put(enumIotScanStatus.toString(), enumIotScanStatus);
        }
    }

    private EnumIotScanStatus(String str) {
        this.name = str;
    }

    public static EnumIotScanStatus fromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return stringToEnum.get(str);
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return this.name;
    }
}
