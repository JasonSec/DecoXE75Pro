package com.tplink.tpm5.component.smart.client.repository.bo;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum EnumIotNestAccountStatus {
    LINKED("linked"),
    UNLINKED("unlinked");
    
    private static final Map<String, EnumIotNestAccountStatus> dist = null;
    private final String name;

    static {
        int i10;
        dist = new HashMap();
        for (EnumIotNestAccountStatus enumIotNestAccountStatus : values()) {
            dist.put(enumIotNestAccountStatus.getName(), enumIotNestAccountStatus);
        }
    }

    private EnumIotNestAccountStatus(String str) {
        this.name = str;
    }

    public static EnumIotNestAccountStatus fromString(String str) {
        if (!TextUtils.isEmpty(str)) {
            return dist.get(str);
        }
        return null;
    }

    public String getName() {
        return this.name;
    }
}
