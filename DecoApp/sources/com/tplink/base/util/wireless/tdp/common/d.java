package com.tplink.base.util.wireless.tdp.common;

import android.text.TextUtils;

public class d {
    public static final int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 122137009:
                if (str.equals("SMART.IPCAMERA")) {
                    c10 = 0;
                    break;
                }
                break;
            case 2070323930:
                if (str.equals("SMART.TAPOBULB")) {
                    c10 = 1;
                    break;
                }
                break;
            case 2070732639:
                if (str.equals("SMART.TAPOPLUG")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return 32;
            case 1:
                return 31;
            case 2:
                return 30;
            default:
                return 0;
        }
    }
}
