package com.tplink.libtpnetwork.mesh.repository.bo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumGroupStatus {
    CONNECTED(0, "connected"),
    DISCONNECTED(1, "disconnected");
    
    private static Map<String, EnumGroupStatus> stringToEnum;
    private String name;
    private int value;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumGroupStatus enumGroupStatus : values()) {
            stringToEnum.put(enumGroupStatus.getName(), enumGroupStatus);
        }
    }

    private EnumGroupStatus(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumGroupStatus fromString(String str) {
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
