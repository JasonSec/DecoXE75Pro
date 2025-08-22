package com.tplink.apps.network.kasa.base.common;

import androidx.constraintlayout.core.motion.utils.v;
import com.google.gson.JsonParseException;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.o;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.network.kasa.base.devices.smartplug.AbstractSmartPlug;
import com.tplink.apps.network.kasa.base.exceptions.IOTRuntimeException;
import com.tplink.apps.network.tapo.b;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import yf.e;

public enum DeviceCategory {
    DEVICE_DEFAULT(0, "default"),
    DEVICE_ROUTER(1, "router"),
    DEVICE_SMART_ROUTER(2, "smartRouter"),
    DEVICE_HUB(3, "hub"),
    DEVICE_RANGE_EXTENDER(201, "rangeExtender"),
    DEVICE_ON_OFF_LIGHT(301, "onOffLight"),
    DEVICE_DIMMABLE_LIGHT(302, "dimmableLight"),
    DEVICE_COLORED_DIMMABLE_LIGHT(303, "coloredDimmableLight"),
    DEVICE_TUNABLE_WHITE_LIGHT(304, "tunableWhiteLight"),
    DEVICE_LIGHT_BULB(305, "lightBulb"),
    DEVICE_SWITCH(401, IoTOnboardingDeviceModel.IotCategory.SWITCH),
    DEVICE_ON_OFF_SWITCH(Integer.valueOf(v.c.f6167c), "onOffSwitch"),
    DEVICE_DIMMER_SWITCH(403, "dimmerSwitch"),
    DEVICE_COLOR_DIMMER_SWITCH(404, "colorDimmerSwitch"),
    DEVICE_SMART_PLUG(405, AbstractSmartPlug.MODULE),
    DEVICE_THERMOSTAT(501, "thermostat"),
    DEVICE_HEATING_COOLING_UNIT(502, "heatingCoolingUnit"),
    DEVICE_ZONE_CONTROLLER(601, "zoneController"),
    DEVICE_SHADE(Integer.valueOf(v.h.f6275k), "shade"),
    DEVICE_WINDOW_COVERING(Integer.valueOf(v.h.f6276l), "windowCovering"),
    DEVICE_PUMP(801, "pump"),
    DEVICE_METER(Integer.valueOf(v.b.f6159k), "meter"),
    DEVICE_MONITOR(1001, "monitor"),
    DEVICE_REMOTE_CONTROL(1101, "remoteControl"),
    DEVICE_ALARM(1201, "alarm"),
    DEVICE_SENSOR(1202, IoTOnboardingDeviceModel.IotCategory.SENSOR),
    DEVICE_LIGHT_SENSOR(1203, "lightSensor"),
    DEVICE_OCCUPANCY_SENSOR(1204, "occupancySensor"),
    DEVICE_TEMPERATURE_SENSOR(1205, "temperatureSensor"),
    DEVICE_PRESSURE_SENSOR(1206, "pressureSensor"),
    DEVICE_FLOW_SENSOR(1207, "flowSensor"),
    DEVICE_HUMIDITY_SENSOR(1208, "humiditySensor"),
    DEVICE_MOTION_SENSOR(1209, "motionSensor"),
    DEVICE_CONTACT_SENSOR(Integer.valueOf(e.W), "contactSensor"),
    DEVICE_DOOR_LOCK(Integer.valueOf(b.a.f44714l), "doorLock"),
    DEVICE_LOCK(1302, IoTOnboardingDeviceModel.IotCategory.LOCK),
    DEVICE_CAMERA(1401, ModuleType.MODULE_TYPE.CAMERA),
    DEVICE_OUTDOOR_CAMERA(1402, "outdoorCamera");
    
    private static Map<Integer, DeviceCategory> idToCategoryMap;
    private static Map<String, DeviceCategory> valueToCategoryMap;

    /* renamed from: id  reason: collision with root package name */
    private Integer f44167id;
    private String value;

    public static class Deserializer implements h<DeviceCategory> {
        public DeviceCategory deserialize(i iVar, Type type, g gVar) throws JsonParseException {
            return DeviceCategory.fromValue(iVar.G());
        }
    }

    public static class Serializer implements o<DeviceCategory> {
        public i serialize(DeviceCategory deviceCategory, Type type, n nVar) {
            return new m(deviceCategory.value());
        }
    }

    static {
        HashMap hashMap = new HashMap();
        DeviceCategory[] values = values();
        int length = values.length;
        int i10 = 0;
        while (i10 < length) {
            DeviceCategory deviceCategory = values[i10];
            if (!hashMap.containsKey(deviceCategory.value())) {
                hashMap.put(deviceCategory.value(), deviceCategory);
                i10++;
            } else {
                throw new ExceptionInInitializerError(String.format("Device category value %s not unique", new Object[]{deviceCategory.value}));
            }
        }
        valueToCategoryMap = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        DeviceCategory[] values2 = values();
        int length2 = values2.length;
        int i11 = 0;
        while (i11 < length2) {
            DeviceCategory deviceCategory2 = values2[i11];
            if (!hashMap2.containsKey(deviceCategory2.getId())) {
                hashMap2.put(deviceCategory2.getId(), deviceCategory2);
                i11++;
            } else {
                throw new ExceptionInInitializerError(String.format("Device category value %d not unique", new Object[]{deviceCategory2.f44167id}));
            }
        }
        idToCategoryMap = Collections.unmodifiableMap(hashMap2);
    }

    private DeviceCategory(Integer num, String str) {
        this.f44167id = num;
        this.value = str;
    }

    public static DeviceCategory[] allSensors() {
        return new DeviceCategory[]{DEVICE_ALARM, DEVICE_SENSOR, DEVICE_LIGHT_SENSOR, DEVICE_OCCUPANCY_SENSOR, DEVICE_TEMPERATURE_SENSOR, DEVICE_PRESSURE_SENSOR, DEVICE_FLOW_SENSOR, DEVICE_HUMIDITY_SENSOR, DEVICE_MOTION_SENSOR, DEVICE_CONTACT_SENSOR};
    }

    public static DeviceCategory fromId(Integer num) {
        DeviceCategory deviceCategory = idToCategoryMap.get(num);
        if (deviceCategory != null) {
            return deviceCategory;
        }
        throw new IOTRuntimeException((Integer) -99000, String.format("device category %d not defined", new Object[]{num}));
    }

    public static DeviceCategory fromValue(String str) throws IOTRuntimeException {
        DeviceCategory deviceCategory = valueToCategoryMap.get(str);
        if (deviceCategory == null) {
            try {
                deviceCategory = valueOf(str);
            } catch (Exception unused) {
            }
        }
        if (deviceCategory != null) {
            return deviceCategory;
        }
        throw new IOTRuntimeException((Integer) -99000, String.format("device category %s not defined", new Object[]{str}));
    }

    public static List<Long> getDeviceCategoryIds(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String fromValue : list) {
            arrayList.add(Long.valueOf((long) fromValue(fromValue).getId().intValue()));
        }
        return arrayList;
    }

    public static List<String> getDeviceCategoryValues(List<Long> list) {
        ArrayList arrayList = new ArrayList();
        for (Long intValue : list) {
            arrayList.add(fromId(Integer.valueOf(intValue.intValue())).value());
        }
        return arrayList;
    }

    public Integer getId() {
        return this.f44167id;
    }

    public DeviceCategory getNormalizedCategory() {
        if (com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), 1, 100)) {
            return DEVICE_SMART_ROUTER;
        }
        if (com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), 101, 200)) {
            return DEVICE_RANGE_EXTENDER;
        }
        if (com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), 301, 400)) {
            return DEVICE_LIGHT_BULB;
        }
        if (com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), 401, 500)) {
            return DEVICE_SWITCH;
        }
        if (com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), 501, 600)) {
            return this;
        }
        if (com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), 601, v.h.f6274j)) {
            return DEVICE_ZONE_CONTROLLER;
        }
        if (com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), v.h.f6275k, e.f68397p0)) {
            return DEVICE_SHADE;
        }
        if (com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), 801, 900)) {
            return DEVICE_PUMP;
        }
        if (com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), v.b.f6159k, 1000)) {
            return DEVICE_METER;
        }
        if (com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), 1001, 1100)) {
            return DEVICE_PUMP;
        }
        if (com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), 1201, b.a.f44713k) || com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), b.a.f44714l, e.U)) {
            return this;
        }
        com.tplink.apps.network.kasa.util.b.a(this.f44167id.intValue(), 1401, 1500);
        return this;
    }

    public String toString() {
        return value();
    }

    public String value() {
        return this.value;
    }
}
