package com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.iotdevice.enumbean;

import android.text.TextUtils;
import com.tplink.apps.network.kasa.base.client.Module;
import java.util.HashMap;
import java.util.Map;

public enum IotModuleType {
    ZIGBEE(1, "zigbee"),
    TPRA(2, "tpra"),
    BLE(3, "ble"),
    NEST(4, "nest"),
    HUE(5, "hue"),
    CLOUD(6, Module.CLOUD),
    NETWORK(7, "network");
    
    private static Map<String, IotModuleType> stringToEnum;
    private String name;
    private int value;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (IotModuleType iotModuleType : values()) {
            stringToEnum.put(iotModuleType.toString(), iotModuleType);
        }
    }

    private IotModuleType(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static IotModuleType fromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return stringToEnum.get(str);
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
