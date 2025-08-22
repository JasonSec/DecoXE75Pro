package com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum AlertType {
    PREVENT,
    BLOCK,
    INFECTED_BLOCK,
    LOW_BATTERY,
    SMOKE,
    CO,
    WATER_LEAK;
    
    private static Map<String, AlertType> stringToEnum;

    static {
        AlertType alertType;
        AlertType alertType2;
        AlertType alertType3;
        AlertType alertType4;
        AlertType alertType5;
        AlertType alertType6;
        AlertType alertType7;
        HashMap hashMap = new HashMap();
        stringToEnum = hashMap;
        hashMap.put("prevent", alertType);
        stringToEnum.put("block", alertType2);
        stringToEnum.put("infected_block", alertType3);
        stringToEnum.put("low_battery", alertType4);
        stringToEnum.put("smoke", alertType5);
        stringToEnum.put("co", alertType6);
        stringToEnum.put("water_leak", alertType7);
    }

    public static AlertType fromString(String str) {
        if (!TextUtils.isEmpty(str) && stringToEnum.get(str) != null) {
            return stringToEnum.get(str);
        }
        return null;
    }
}
