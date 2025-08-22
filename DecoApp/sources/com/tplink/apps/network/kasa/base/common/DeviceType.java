package com.tplink.apps.network.kasa.base.common;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.utils.b;
import com.tplink.apps.network.kasa.base.common.DeviceRegistry;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public enum DeviceType {
    RANGE_EXTENDER("RANGE_EXTENDER"),
    SMART_PLUG("SMART_PLUG"),
    SMART_SWITCH("SMART_SWITCH"),
    SMART_BULB("SMART_BULB"),
    SMART_PLUG_MINI("SMART_PLUG_MINI"),
    SMART_ROUTER("SMART_ROUTER"),
    SMART_DIMMER("SMART_DIMMER"),
    CONTACT_SENSOR("CONTACT_SENSOR"),
    MOTION_SENSOR("MOTION_SENSOR"),
    DOOR_LOCK("DOOR_LOCK"),
    IOT_ROUTER_SMART_BULB("IOT_ROUTER_SMART_BULB"),
    AMAZON_ALEXA("AMAZON_ALEXA"),
    GOOGLE_ASSISTANT("GOOGLE_ASSISTANT"),
    SAMSUNG_SMARTTHINGS("SAMSUNG_SMARTTHINGS"),
    EXTENDER_SMART_PLUG("EXTENDER_SMART_PLUG"),
    IP_CAMERA("IP_CAMERA"),
    GROUPS("GROUPS"),
    HUB("HUB"),
    IFTTT("IFTTT"),
    UNKNOWN(AntivirusInfoType.UNKNOWN),
    TAPO_SMART_BULB("TAPO_SMART_BULB"),
    TAPO_SMART_PLUG("TAPO_SMART_PLUG");
    
    private static final Map<Criteria, DeviceType> DEVICE_DISPLAY_TYPE_LOOKUP_TABLE = null;
    private static final Set<String> MODEL_FILTER_LIST = null;
    private static final Set<String> VIRTUAL_MODEL_FILTER_LIST = null;
    private static final Map<Criteria, DeviceType> VIRTUAL_TO_REAL_DEVICE_DISPLAY_TYPE_LOOKUP_TABLE = null;
    private String value;

    private static class Criteria {
        private final String deviceModel;
        private final String deviceType;

        Criteria(String str, String str2) {
            this.deviceType = str;
            this.deviceModel = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Criteria criteria = (Criteria) obj;
            String str = this.deviceType;
            if (str == null ? criteria.deviceType != null : !str.equals(criteria.deviceType)) {
                return false;
            }
            String str2 = this.deviceModel;
            String str3 = criteria.deviceModel;
            return str2 != null ? str2.equals(str3) : str3 == null;
        }

        public int hashCode() {
            String str = this.deviceType;
            int i10 = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.deviceModel;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return hashCode + i10;
        }
    }

    public static class Query {
        /* access modifiers changed from: private */
        public final boolean shouldSearchForRealDeviceFromVirtual;

        private Query(boolean z10) {
            this.shouldSearchForRealDeviceFromVirtual = z10;
        }

        public static Query getDefault() {
            return new Query(true);
        }
    }

    static {
        DeviceType deviceType;
        DeviceType deviceType2;
        DeviceType deviceType3;
        DeviceType deviceType4;
        DeviceType deviceType5;
        DeviceType deviceType6;
        DeviceType deviceType7;
        DeviceType deviceType8;
        DeviceType deviceType9;
        DeviceType deviceType10;
        DeviceType deviceType11;
        DeviceType deviceType12;
        DeviceType deviceType13;
        DeviceType deviceType14;
        DeviceType deviceType15;
        HashMap hashMap = new HashMap();
        DEVICE_DISPLAY_TYPE_LOOKUP_TABLE = hashMap;
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", (String) null), deviceType2);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP105), deviceType5);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP115), deviceType5);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP10), deviceType5);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP125), deviceType5);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS103), deviceType5);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS105), deviceType5);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP100), deviceType5);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS200), deviceType3);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS200_V2), deviceType3);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS200), deviceType3);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS200M), deviceType3);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS210), deviceType3);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS220), deviceType7);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS230), deviceType7);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220), deviceType7);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220M), deviceType7);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.ES20M), deviceType7);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.ES10), deviceType3);
        hashMap.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP405), deviceType2);
        hashMap.put(new Criteria("IOT.SMARTBULB", (String) null), deviceType4);
        hashMap.put(new Criteria(DeviceRegistry.IOT_RANGEEXTENDER, (String) null), deviceType);
        DeviceType deviceType16 = deviceType12;
        hashMap.put(new Criteria(DeviceRegistry.IOT_RANGEEXTENDER_SMARTPLUG, (String) null), deviceType16);
        hashMap.put(new Criteria(DeviceRegistry.IOT_ROUTER, (String) null), deviceType6);
        hashMap.put(new Criteria(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR, (String) null), deviceType9);
        hashMap.put(new Criteria(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR, (String) null), deviceType8);
        hashMap.put(new Criteria(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK, (String) null), deviceType10);
        hashMap.put(new Criteria(DeviceRegistry.IOTROUTER_DEVICE_TEMPERATURE_DIMMABLE_LIGHT, (String) null), deviceType11);
        hashMap.put(new Criteria(DeviceRegistry.IOTROUTER_DEVICE_DIMMABLE_LIGHT, (String) null), deviceType11);
        hashMap.put(new Criteria(DeviceRegistry.IOTROUTER_DEVICE_COLORED_DIMMABLE_LIGHT, (String) null), deviceType11);
        hashMap.put(new Criteria(DeviceRegistry.IOT_CAMERA, (String) null), deviceType13);
        hashMap.put(new Criteria(DeviceRegistry.IOT_HUB, (String) null), deviceType14);
        DeviceType deviceType17 = deviceType15;
        hashMap.put(new Criteria((String) null, (String) null), deviceType17);
        HashMap hashMap2 = new HashMap();
        VIRTUAL_TO_REAL_DEVICE_DISPLAY_TYPE_LOOKUP_TABLE = hashMap2;
        hashMap2.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.RangeExtender.RE270K), deviceType16);
        hashMap2.put(new Criteria("IOT.SMARTPLUGSWITCH", DeviceRegistry.RangeExtender.RE370K), deviceType16);
        hashMap2.put(new Criteria((String) null, (String) null), deviceType17);
        HashSet hashSet = new HashSet();
        MODEL_FILTER_LIST = hashSet;
        hashSet.add(DeviceRegistry.SmartPlug.KP105);
        hashSet.add(DeviceRegistry.SmartPlug.KP115);
        hashSet.add(DeviceRegistry.SmartPlug.EP10);
        hashSet.add(DeviceRegistry.SmartPlug.KP125);
        hashSet.add(DeviceRegistry.SmartPlug.HS103);
        hashSet.add(DeviceRegistry.SmartPlug.HS105);
        hashSet.add(DeviceRegistry.SmartPlug.KP100);
        hashSet.add(DeviceRegistry.SmartPlug.HS200);
        hashSet.add(DeviceRegistry.SmartPlug.HS200_V2);
        hashSet.add(DeviceRegistry.SmartPlug.KS200M);
        hashSet.add(DeviceRegistry.SmartPlug.HS210);
        hashSet.add(DeviceRegistry.SmartPlug.HS220);
        hashSet.add(DeviceRegistry.SmartPlug.KS230);
        hashSet.add(DeviceRegistry.SmartPlug.KS200);
        hashSet.add(DeviceRegistry.SmartPlug.KS220);
        hashSet.add(DeviceRegistry.SmartPlug.KS220M);
        hashSet.add(DeviceRegistry.SmartPlug.ES20M);
        hashSet.add(DeviceRegistry.SmartPlug.ES10);
        hashSet.add(DeviceRegistry.SmartPlug.KP405);
        HashSet hashSet2 = new HashSet();
        VIRTUAL_MODEL_FILTER_LIST = hashSet2;
        hashSet2.add(DeviceRegistry.RangeExtender.RE270K);
        hashSet2.add(DeviceRegistry.RangeExtender.RE370K);
    }

    private DeviceType(String str) {
        this.value = str;
    }

    private static String filterModels(String str) {
        if (MODEL_FILTER_LIST.contains(str)) {
            return str;
        }
        return null;
    }

    private static String filterVirtualModels(String str) {
        if (VIRTUAL_MODEL_FILTER_LIST.contains(str)) {
            return str;
        }
        return null;
    }

    @NonNull
    public static DeviceType fromValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return UNKNOWN;
        }
        for (DeviceType deviceType : values()) {
            if (deviceType.getValue().equalsIgnoreCase(str)) {
                return deviceType;
            }
        }
        return UNKNOWN;
    }

    @NonNull
    public static DeviceType getDeviceTypeFrom(DeviceContext deviceContext) {
        return deviceContext == null ? UNKNOWN : getDeviceTypeFrom(deviceContext.getDeviceType(), sanitizeForCoreModelString(deviceContext.getModel()));
    }

    @NonNull
    public static DeviceType getDeviceTypeFrom(DeviceContext deviceContext, Query query) {
        if (deviceContext == null) {
            return UNKNOWN;
        }
        String deviceType = deviceContext.getDeviceType();
        String sanitizeForCoreModelString = sanitizeForCoreModelString(deviceContext.getModel());
        if (!query.shouldSearchForRealDeviceFromVirtual) {
            return getDeviceTypeFrom(deviceType, sanitizeForCoreModelString);
        }
        DeviceType realDeviceTypeFromVirtual = getRealDeviceTypeFromVirtual(deviceContext);
        return realDeviceTypeFromVirtual != UNKNOWN ? realDeviceTypeFromVirtual : getDeviceTypeFrom(deviceType, sanitizeForCoreModelString);
    }

    @NonNull
    private static DeviceType getDeviceTypeFrom(String str, String str2) {
        DeviceType deviceType = DEVICE_DISPLAY_TYPE_LOOKUP_TABLE.get(new Criteria(str, filterModels(str2)));
        return deviceType != null ? deviceType : UNKNOWN;
    }

    @NonNull
    private static DeviceType getRealDeviceTypeFromVirtual(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return UNKNOWN;
        }
        DeviceType deviceType = VIRTUAL_TO_REAL_DEVICE_DISPLAY_TYPE_LOOKUP_TABLE.get(new Criteria(deviceContext.getDeviceType(), filterVirtualModels(deviceContext.getModel())));
        return deviceType != null ? deviceType : UNKNOWN;
    }

    private static String sanitizeForCoreModelString(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Class<DeviceType> cls = DeviceType.class;
        if (!str.matches(".*\\(.*\\)$")) {
            return str.matches(".*\\.V.*$") ? str.substring(0, str.indexOf(b.f17338h)) : str;
        }
        try {
            return str.substring(0, str.indexOf("("));
        } catch (IndexOutOfBoundsException e10) {
            Log.e(cls.getSimpleName(), Log.getStackTraceString(e10));
            return str;
        }
    }

    public String getValue() {
        return this.value;
    }
}
