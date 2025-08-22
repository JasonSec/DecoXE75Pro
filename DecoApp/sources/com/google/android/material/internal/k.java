package com.google.android.material.internal;

import android.os.Build;
import androidx.annotation.RestrictTo;
import java.util.Locale;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class k {

    /* renamed from: a  reason: collision with root package name */
    private static final String f24129a = "lge";

    /* renamed from: b  reason: collision with root package name */
    private static final String f24130b = "samsung";

    /* renamed from: c  reason: collision with root package name */
    private static final String f24131c = "meizu";

    private k() {
    }

    public static boolean a() {
        return b() || d();
    }

    public static boolean b() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals(f24129a);
    }

    public static boolean c() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals(f24131c);
    }

    public static boolean d() {
        return Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals(f24130b);
    }
}
