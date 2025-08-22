package com.amazon.identity.auth.device.utils;

import com.amazon.identity.auth.device.dataobject.c;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17968a = ",";

    public static String a(String[] strArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < strArr.length; i10++) {
            sb2.append(strArr[i10]);
            if (i10 < strArr.length - 1) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    public static String[] b(String str) {
        return str.split(",");
    }

    public static String[] c(c[] cVarArr) {
        String[] strArr = new String[cVarArr.length];
        for (int i10 = 0; i10 < cVarArr.length; i10++) {
            strArr[i10] = cVarArr[i10].d();
        }
        return strArr;
    }
}
