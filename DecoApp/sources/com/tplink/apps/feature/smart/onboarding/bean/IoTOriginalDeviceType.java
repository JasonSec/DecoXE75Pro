package com.tplink.apps.feature.smart.onboarding.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface IoTOriginalDeviceType {
    public static final String KASA_SMART_PLUG = "SMART.KASAPLUG";
    public static final String KASA_SMART_SWITCH = "SMART.KASASWITCH";
    public static final String SMART_BLUB = "IOT.SMARTBULB";
    public static final String SMART_PLUG = "IOT.SMARTPLUGSWITCH";
    public static final String TAPO_SMART_BLUB = "SMART.TAPOBULB";
    public static final String TAPO_SMART_PLUG = "SMART.TAPOPLUG";
    public static final String TAPO_SMART_SWITCH = "SMART.TAPOSWITCH";
}
