package com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.iotdevice.enumbean;

import android.text.TextUtils;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import java.util.HashMap;
import java.util.Map;

public enum IotCategory implements Cloneable {
    LIGHT(1, "light"),
    SWITCH(2, IoTOnboardingDeviceModel.IotCategory.SWITCH),
    LOCK(3, IoTOnboardingDeviceModel.IotCategory.LOCK),
    THERMOSTAT(4, "thermostat"),
    OCCUPANCY_TAG(5, "occupancyTag"),
    SENSOR(6, IoTOnboardingDeviceModel.IotCategory.SENSOR),
    NETWORK_DEVICE(7, "network_device"),
    NOTIFICATION(8, "notification"),
    SECURITY(9, "security"),
    HUEBRIDGE(10, IoTOnboardingDeviceModel.IotCategory.HUEBRIDGE),
    ALL(11, "all");
    
    private static Map<String, IotCategory> stringToEnum;
    private String name;
    private int value;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (IotCategory iotCategory : values()) {
            stringToEnum.put(iotCategory.toString(), iotCategory);
        }
    }

    private IotCategory(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static IotCategory fromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return stringToEnum.get(str);
    }

    public String getDisplayName() {
        return this.name.substring(0, 1).toUpperCase() + this.name.substring(1);
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }

    public String toString() {
        return this.name;
    }
}
