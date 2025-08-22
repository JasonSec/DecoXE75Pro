package com.tplink.tpm5.component.more.speedtest.repository.bo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumTMPSpeedTestStatus {
    DOWNLOAD("down_test"),
    UPLOAD("up_test"),
    IDLE("idle");
    
    private static Map<String, EnumTMPSpeedTestStatus> data;
    private String name;

    static {
        int i10;
        data = new HashMap();
        for (EnumTMPSpeedTestStatus enumTMPSpeedTestStatus : values()) {
            data.put(enumTMPSpeedTestStatus.getName(), enumTMPSpeedTestStatus);
        }
    }

    private EnumTMPSpeedTestStatus(String str) {
        this.name = str;
    }

    public static EnumTMPSpeedTestStatus fromString(String str) {
        if (!TextUtils.isEmpty(str)) {
            return data.get(str);
        }
        return null;
    }

    public String getName() {
        return this.name;
    }
}
