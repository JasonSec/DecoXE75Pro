package com.tplink.tpm5.component.smart.client.repository.bo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumIotLockStatus {
    LOCKED("locked"),
    UNLOCKED("unlocked"),
    JAMMED("jammed");
    
    private static final Map<String, EnumIotLockStatus> stringToEnum = null;
    private final String name;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumIotLockStatus enumIotLockStatus : values()) {
            stringToEnum.put(enumIotLockStatus.toString(), enumIotLockStatus);
        }
    }

    private EnumIotLockStatus(String str) {
        this.name = str;
    }

    public static EnumIotLockStatus fromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return stringToEnum.get(str);
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return getName();
    }
}
