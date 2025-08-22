package com.tplink.tpm5.component.smart.space.repository.bo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumIotLocation {
    home,
    living_room,
    kitchen,
    study,
    bedroom,
    hallway,
    office,
    master_bedroom,
    backyard,
    dining_room,
    downstairs,
    driveway,
    entryway,
    front_yard,
    kids_room,
    upstairs,
    others;
    
    private static Map<String, EnumIotLocation> stringToEnum;

    static {
        stringToEnum = new HashMap();
        for (EnumIotLocation enumIotLocation : values()) {
            stringToEnum.put(enumIotLocation.toString(), enumIotLocation);
        }
    }

    public static EnumIotLocation fromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return others;
        }
        EnumIotLocation enumIotLocation = stringToEnum.get(str);
        return enumIotLocation == null ? others : enumIotLocation;
    }
}
