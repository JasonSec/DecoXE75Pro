package com.tplink.tpm5.component.smart.client.repository.bo;

import android.text.TextUtils;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import java.util.HashMap;
import java.util.Map;

public enum EnumIotCategoryType implements Cloneable {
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
    TIME(11, "time"),
    ALL(12, "all"),
    LIGHT_STRIP(13, IoTOnboardingDeviceModel.IotCategory.LIGHT_STRIP);
    
    private static Map<String, EnumIotCategoryType> stringToEnum;
    private String name;
    private int value;

    static {
        stringToEnum = new HashMap();
        for (EnumIotCategoryType enumIotCategoryType : values()) {
            stringToEnum.put(enumIotCategoryType.toString(), enumIotCategoryType);
        }
    }

    private EnumIotCategoryType(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumIotCategoryType fromString(String str) {
        if (!TextUtils.isEmpty(str)) {
            return stringToEnum.get(str);
        }
        return null;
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
