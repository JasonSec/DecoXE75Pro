package com.tplink.tpm5.component.smart.client.repository.bo;

import java.util.HashMap;
import java.util.Map;

public enum EnumIotThermostatAwayHomeMode {
    HOME(1, "home"),
    AWAY(2, "away");
    
    private static final Map<String, EnumIotThermostatAwayHomeMode> stringToEnum = null;
    private final String name;
    private final int value;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumIotThermostatAwayHomeMode enumIotThermostatAwayHomeMode : values()) {
            stringToEnum.put(enumIotThermostatAwayHomeMode.toString(), enumIotThermostatAwayHomeMode);
        }
    }

    private EnumIotThermostatAwayHomeMode(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumIotThermostatAwayHomeMode fromString(String str) {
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
