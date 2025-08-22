package com.tplink.tpm5.component.smart.client.repository.bo;

import android.text.TextUtils;
import com.tplink.apps.network.kasa.base.client.Module;
import java.util.HashMap;
import java.util.Map;

public enum EnumIotModuleType {
    UNKNOWN(Integer.MAX_VALUE, "unknown"),
    OTHER(2147483646, "other"),
    ZIGBEE(1, "zigbee"),
    TPRA(2, "tpra"),
    BLE(3, "ble"),
    NEST(4, "nest"),
    HUE(5, "hue"),
    CLOUD(6, Module.CLOUD),
    NETWORK(7, "network"),
    NETWORK_DEVICE(8, "network_device"),
    NOTIFICATION(9, "notification"),
    TAPO(10, "tapo"),
    MATTER(11, "matter");
    
    private static Map<String, EnumIotModuleType> enumDist;
    private static Map<String, EnumIotModuleType> stringToEnum;
    private String name;
    private int value;

    static {
        stringToEnum = new HashMap();
        enumDist = new HashMap();
        for (EnumIotModuleType enumIotModuleType : values()) {
            stringToEnum.put(enumIotModuleType.toString(), enumIotModuleType);
            enumDist.put(enumIotModuleType.getName(), enumIotModuleType);
        }
    }

    private EnumIotModuleType(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumIotModuleType fromName(String str) {
        if (!TextUtils.isEmpty(str)) {
            return enumDist.get(str);
        }
        return null;
    }

    public static EnumIotModuleType fromString(String str) {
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
