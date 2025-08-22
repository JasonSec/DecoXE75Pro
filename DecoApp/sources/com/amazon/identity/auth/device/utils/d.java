package com.amazon.identity.auth.device.utils;

import java.security.InvalidParameterException;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17964a = "\\.";

    private d() {
    }

    public static String a(int[] iArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int append : iArr) {
            stringBuffer.append(append);
            stringBuffer.append('.');
        }
        return stringBuffer.substring(0, stringBuffer.length() - 1);
    }

    public static int[] b(String str) {
        String[] split = str.split(f17964a);
        if (split.length >= 1) {
            int[] iArr = new int[split.length];
            try {
                int length = split.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    iArr[i11] = Integer.parseInt(split[i10]);
                    i10++;
                    i11 = i12;
                }
                return iArr;
            } catch (NumberFormatException unused) {
                throw new InvalidParameterException("getVersionInfo: version (" + str + ") must be in format of X[.X.X]... - where X must be an integer");
            }
        } else {
            throw new InvalidParameterException("version (" + str + ") must be in format of X.X.X");
        }
    }
}
