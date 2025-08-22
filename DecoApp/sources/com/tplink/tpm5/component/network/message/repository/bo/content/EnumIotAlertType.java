package com.tplink.tpm5.component.network.message.repository.bo.content;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumIotAlertType {
    PREVENT(0, "prevent"),
    BLOCK(1, "block"),
    INFECTED_BLOCK(2, "infected_block"),
    LOW_BATTERY(3, "low_battery"),
    SMOKE(4, "smoke"),
    CO(5, "co"),
    WATER_LEAK(6, "water_leak");
    
    private static Map<String, EnumIotAlertType> dist;
    private String name;
    private int value;

    static {
        int i10;
        dist = new HashMap();
        for (EnumIotAlertType enumIotAlertType : values()) {
            dist.put(enumIotAlertType.getName(), enumIotAlertType);
        }
    }

    private EnumIotAlertType(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumIotAlertType value(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        dist.get(str);
        return null;
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setValue(int i10) {
        this.value = i10;
    }
}
