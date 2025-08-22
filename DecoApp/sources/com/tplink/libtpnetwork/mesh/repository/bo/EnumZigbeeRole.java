package com.tplink.libtpnetwork.mesh.repository.bo;

import java.util.HashMap;
import java.util.Map;

public enum EnumZigbeeRole {
    ZIGBEE_MASTER(0, "master"),
    ZIGBEE_SLAVE(1, "slave"),
    ZIGBEE_NONE(2, "none");
    
    private static Map<String, EnumZigbeeRole> stringToEnum;
    private String name;
    private int value;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumZigbeeRole enumZigbeeRole : values()) {
            stringToEnum.put(enumZigbeeRole.toString(), enumZigbeeRole);
        }
    }

    private EnumZigbeeRole(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumZigbeeRole fromString(String str) {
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
