package com.tplink.tpm5.component.network.qos.repository.bo;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public enum EnumQosMode {
    STANDARD(0, "fair"),
    GAMING(1, "game"),
    STEAMING(2, "media"),
    SURFING(3, "surf"),
    CHATING(4, "chat"),
    STREAMING_MEDIA(5, "streaming_media"),
    ONLINE_CONFERENCE(6, "online_conference"),
    SOCIAL(7, "social"),
    CUSTOM(8, "custom");
    
    private static final Map<String, EnumQosMode> stringToEnum = null;
    private final String name;
    private final int value;

    static {
        int i10;
        stringToEnum = new HashMap();
        for (EnumQosMode enumQosMode : values()) {
            stringToEnum.put(enumQosMode.getName(), enumQosMode);
        }
    }

    private EnumQosMode(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumQosMode fromString(String str) {
        Map<String, EnumQosMode> map = stringToEnum;
        if (map.get(str) == null) {
            return null;
        }
        return map.get(str);
    }

    public static List<EnumQosMode> getHomeCareEnumQosModeList() {
        return Arrays.asList(new EnumQosMode[]{STANDARD, GAMING, STREAMING_MEDIA, SOCIAL, ONLINE_CONFERENCE, CUSTOM});
    }

    public static List<EnumQosMode> getTMEnumQosModeList() {
        return Arrays.asList(new EnumQosMode[]{STANDARD, GAMING, STEAMING, SURFING, CHATING, CUSTOM});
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
