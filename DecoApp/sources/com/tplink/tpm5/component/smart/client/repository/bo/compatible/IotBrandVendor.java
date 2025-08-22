package com.tplink.tpm5.component.smart.client.repository.bo.compatible;

import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import java.util.HashMap;
import java.util.Map;

public enum IotBrandVendor {
    CREE(1, "Cree"),
    ECOBEE(2, "Ecobee"),
    EMERSON(3, "Emerson"),
    GE(4, "GE"),
    JASCO(5, "Jasco"),
    MIPOW(6, "Mipow"),
    HONEYWELL(7, "Honeywell"),
    IHOME(8, "iHome"),
    KWIKSET(9, "Kwikset"),
    LEVITON(10, "Leviton"),
    LIFX(11, "LIFX"),
    NEST(12, "Nest"),
    OSRAM(13, "OSRAM"),
    PHILIPS(14, IoTOnboardingDeviceModel.IoTBrand.PHILIPS),
    SMARTTHINGS(15, "SmartThings"),
    SENGLED(16, "Sengled"),
    BEON(17, "BeON"),
    GUNITECH(18, "Gunitech"),
    SECURIFY(19, "Securifi"),
    AUGUST(20, "August"),
    CENTRALITE(21, "Centralite"),
    SMARTENIT(22, "Smartenit"),
    TPLINK(23, "TP-Link"),
    MULLERLICHT(24, "MüLLER-LICHT tint"),
    OTHER(25, "Other");
    
    private static Map<String, IotBrandVendor> stringToEnum;
    private String name;
    private int value;

    static {
        stringToEnum = new HashMap();
        for (IotBrandVendor iotBrandVendor : values()) {
            stringToEnum.put(iotBrandVendor.toString(), iotBrandVendor);
        }
    }

    private IotBrandVendor(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static IotBrandVendor fromString(String str) {
        return str == null ? OTHER : stringToEnum.get(str) == null ? OTHER : stringToEnum.get(str);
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
