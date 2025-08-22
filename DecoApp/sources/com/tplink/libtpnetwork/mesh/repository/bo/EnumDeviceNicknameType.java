package com.tplink.libtpnetwork.mesh.repository.bo;

import android.content.Context;
import android.text.TextUtils;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import id.b;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public enum EnumDeviceNicknameType {
    BEDROOM("bedroom"),
    HALLWAY("hallway"),
    KITCHEN("kitchen"),
    LIVING_ROOM("living_room"),
    MASTER_BEDROOM("master_bedroom"),
    OFFICE("office"),
    STUDY("study"),
    GARDEN("garden"),
    GARAGE("garage"),
    FRONT_DOOR("front_door"),
    BACK_YARD("back_yard"),
    BASEMENT("basement"),
    FAMILY_ROOM("family_room"),
    STUDY_ROOM("study_room"),
    CUSTOM("custom");
    
    private static final String KEY_NICKNAME_PREFIX = null;
    private static final String NEW_NICKNAME_PREFIX = null;
    private static Locale sLocale;
    private static Map<EnumDeviceNicknameType, String> sMap;
    private static Map<String, EnumDeviceNicknameType> sTypeMap;
    private String name;

    static {
        KEY_NICKNAME_PREFIX = String.valueOf(' ') + ' ' + 12 + 12;
        NEW_NICKNAME_PREFIX = String.valueOf(12) + ' ' + 12 + ' ';
        sLocale = null;
        sMap = new HashMap();
        sTypeMap = new HashMap();
        initMap();
    }

    private EnumDeviceNicknameType(String str) {
        this.name = str;
    }

    public static EnumDeviceNicknameType fromString(String str) {
        initMap();
        return sTypeMap.get(str);
    }

    public static String fromType(EnumDeviceNicknameType enumDeviceNicknameType) {
        initMap();
        return sMap.get(enumDeviceNicknameType);
    }

    public static String getCustomNicknameWithMagicIfNeed(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        EnumDeviceNicknameType fromString = fromString(str);
        if (fromString != GARDEN && fromString != GARAGE && fromString != FRONT_DOOR && fromString != BACK_YARD) {
            return "";
        }
        return KEY_NICKNAME_PREFIX + str;
    }

    public static String getCustomNicknameWithoutMagic(String str) {
        String location;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = KEY_NICKNAME_PREFIX;
        if (str.startsWith(str2)) {
            String location2 = getLocation(str.replaceFirst(str2, ""));
            return location2 == null ? str : location2;
        }
        String str3 = NEW_NICKNAME_PREFIX;
        return (!str.startsWith(str3) || (location = getLocation(str.replaceFirst(str3, ""))) == null) ? str : location;
    }

    public static String getLocation(String str) {
        EnumDeviceNicknameType fromString = fromString(str);
        if (fromString != null) {
            return fromType(fromString);
        }
        return null;
    }

    public static String getNicknameFromMagicNickname(boolean z10, String str) {
        if (z10 && str != null) {
            String str2 = KEY_NICKNAME_PREFIX;
            if (str.startsWith(str2)) {
                return str.replaceFirst(str2, "");
            }
        }
        if (str != null) {
            String str3 = NEW_NICKNAME_PREFIX;
            if (str.startsWith(str3)) {
                return str.replaceFirst(str3, "");
            }
        }
        return CUSTOM.getName();
    }

    private static void initMap() {
        if (!Locale.getDefault().equals(sLocale)) {
            sLocale = Locale.getDefault();
            Context context = AppDataStoreDAO.A().p().get();
            sMap.put(BEDROOM, context.getString(b.m.location_bedroom));
            sMap.put(HALLWAY, context.getString(b.m.location_hallway));
            sMap.put(KITCHEN, context.getString(b.m.location_kitchen));
            sMap.put(LIVING_ROOM, context.getString(b.m.location_living_room));
            sMap.put(MASTER_BEDROOM, context.getString(b.m.location_main_bedroom));
            sMap.put(OFFICE, context.getString(b.m.location_office));
            sMap.put(STUDY, context.getString(b.m.location_study));
            sMap.put(GARDEN, context.getString(b.m.location_garden));
            sMap.put(GARAGE, context.getString(b.m.location_garage));
            sMap.put(FRONT_DOOR, context.getString(b.m.location_front_door));
            sMap.put(BACK_YARD, context.getString(b.m.location_back_yard));
            sMap.put(BASEMENT, context.getString(b.m.location_basement));
            sMap.put(FAMILY_ROOM, context.getString(b.m.location_family_room));
            sMap.put(STUDY_ROOM, context.getString(b.m.location_study_room));
            sMap.put(CUSTOM, context.getString(b.m.location_custom));
            for (EnumDeviceNicknameType enumDeviceNicknameType : values()) {
                sTypeMap.put(enumDeviceNicknameType.getName(), enumDeviceNicknameType);
            }
        }
    }

    public String getName() {
        return this.name;
    }
}
