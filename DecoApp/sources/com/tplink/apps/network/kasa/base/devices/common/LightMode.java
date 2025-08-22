package com.tplink.apps.network.kasa.base.devices.common;

public enum LightMode {
    NORMAL("normal"),
    CIRCADIAN("circadian"),
    LAST_STATUS("last_status"),
    INSTANT_ON_OFF("instant_on_off"),
    GENTLE_ON_OFF("gentle_on_off"),
    NONE("none"),
    LIGHTING_EFFECT("lighting_effect"),
    CUSTOMIZE_PRESET("customize_preset");
    
    private String value;

    private LightMode(String str) {
        this.value = str;
    }

    public static LightMode fromValue(String str) {
        for (LightMode lightMode : values()) {
            if (lightMode.getValue().equalsIgnoreCase(str)) {
                return lightMode;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
