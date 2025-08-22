package com.tplink.tpm5.component.more.wireless.bean;

import android.content.Context;
import com.tplink.tpm5.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum WirelessMloBandType {
    BAND_2_5_6(Arrays.asList(new String[]{"band2", "band5", "band6"}), R.string.mlo_band_2_4_band_5_band_6_title, R.string.mlo_band_2_4_band_5_band_6_translate_title),
    BAND_5_6(Arrays.asList(new String[]{"band5", "band6"}), R.string.mlo_band_5_band_6_title, R.string.wireless_band_5_6_content),
    BAND_2_6(Arrays.asList(new String[]{"band2", "band6"}), R.string.mlo_band_2_4_band_6_title, R.string.wireless_band_2_6_content),
    BAND_2_5(Arrays.asList(new String[]{"band2", "band5"}), R.string.mlo_band_2_4_band_5_title, R.string.wireless_band_2_5_content);
    
    private final List<String> band;
    private final int nameRes;
    private final int simpleNameRes;

    private WirelessMloBandType(List<String> list, int i10, int i11) {
        this.band = list;
        this.simpleNameRes = i10;
        this.nameRes = i11;
    }

    public static int bandToString(List<String> list) {
        if (list == null) {
            return -1;
        }
        for (WirelessMloBandType wirelessMloBandType : values()) {
            if (equalsBand(wirelessMloBandType, list)) {
                return wirelessMloBandType.getNameRes();
            }
        }
        return -1;
    }

    public static int bandToStringSimple(List<String> list) {
        if (list == null) {
            return -1;
        }
        for (WirelessMloBandType wirelessMloBandType : values()) {
            if (equalsBand(wirelessMloBandType, list)) {
                return wirelessMloBandType.getSimpleNameRes();
            }
        }
        return -1;
    }

    private static boolean equalsBand(WirelessMloBandType wirelessMloBandType, List<String> list) {
        Collections.sort(wirelessMloBandType.getBand());
        Collections.sort(list);
        return Arrays.equals(wirelessMloBandType.getBand().toArray(), list.toArray());
    }

    public static List<String> getWirelessMloBand(Context context, String str) {
        WirelessMloBandType wirelessMloBandType = BAND_2_5_6;
        if (context.getString(wirelessMloBandType.getNameRes()).equals(str)) {
            return wirelessMloBandType.getBand();
        }
        WirelessMloBandType wirelessMloBandType2 = BAND_5_6;
        if (context.getString(wirelessMloBandType2.getNameRes()).equals(str)) {
            return wirelessMloBandType2.getBand();
        }
        WirelessMloBandType wirelessMloBandType3 = BAND_2_6;
        if (context.getString(wirelessMloBandType3.getNameRes()).equals(str)) {
            return wirelessMloBandType3.getBand();
        }
        WirelessMloBandType wirelessMloBandType4 = BAND_2_5;
        return context.getString(wirelessMloBandType4.getNameRes()).equals(str) ? wirelessMloBandType4.getBand() : new ArrayList();
    }

    public List<String> getBand() {
        return this.band;
    }

    public int getNameRes() {
        return this.nameRes;
    }

    public int getSimpleNameRes() {
        return this.simpleNameRes;
    }
}
