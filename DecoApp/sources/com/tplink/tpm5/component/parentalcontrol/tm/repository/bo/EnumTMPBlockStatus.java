package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo;

import android.text.TextUtils;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.HomeModeStatus;
import java.util.HashMap;
import java.util.Map;

public enum EnumTMPBlockStatus {
    BLOCKED("blocked"),
    UNBLOCKED(HomeModeStatus.UNBLOCKED);
    
    private static final Map<String, EnumTMPBlockStatus> MAP = null;
    private final String name;

    static {
        int i10;
        MAP = new HashMap();
        for (EnumTMPBlockStatus enumTMPBlockStatus : values()) {
            MAP.put(enumTMPBlockStatus.getName(), enumTMPBlockStatus);
        }
    }

    private EnumTMPBlockStatus(String str) {
        this.name = str;
    }

    public static EnumTMPBlockStatus fromString(String str) {
        if (!TextUtils.isEmpty(str)) {
            return MAP.get(str);
        }
        return null;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return getName();
    }
}
