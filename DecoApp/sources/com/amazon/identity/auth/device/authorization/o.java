package com.amazon.identity.auth.device.authorization;

import android.text.TextUtils;
import com.amazon.identity.auth.map.device.utils.a;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17577a = "com.amazon.identity.auth.device.authorization.o";

    /* renamed from: b  reason: collision with root package name */
    private static final String f17578b = " ";

    /* renamed from: c  reason: collision with root package name */
    private static final String f17579c = "\\+";

    private o() {
    }

    public static String[] a(String str) {
        String str2 = f17577a;
        a.g(str2, "Extracting scope string array from " + str);
        return str.contains(" ") ? TextUtils.split(str, " ") : TextUtils.split(str, f17579c);
    }

    public static String b(String[] strArr) {
        return TextUtils.join(" ", strArr);
    }
}
