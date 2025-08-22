package com.tplink.libtpnetwork.mesh.repository.bo;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

public enum EnumOperationMode {
    MODE_ROUTER(0, "Router"),
    MODE_LTE(1, "LTE"),
    MODE_REPEATER(2, "Repeater"),
    MODE_DSL_MODEM(3, "DSL_Modem"),
    MODE_3G4G_ROUTER(4, "3G4G_Router"),
    MODE_AP(5, "AP"),
    MODE_MOBILE_5G(6, "Mobile_5G"),
    MODE_MOBILE_BRIDGE(7, "Mobile_Bridge");
    
    private static Map<String, EnumOperationMode> stringToEnum;
    private String name;
    private int value;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumOperationMode enumOperationMode : values()) {
            stringToEnum.put(enumOperationMode.toString(), enumOperationMode);
        }
    }

    private EnumOperationMode(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumOperationMode fromString(String str) {
        return stringToEnum.get(str);
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }

    @NonNull
    public String toString() {
        return getName();
    }
}
