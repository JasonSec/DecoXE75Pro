package com.amazon.identity.auth.device;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.identity.auth.device.api.authorization.Region;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17885a = "com.amazon.lwa.LWASharedPreferences";

    /* renamed from: b  reason: collision with root package name */
    private static final String f17886b = "com.amazon.lwa.isTokenObtainedFromSSO";

    /* renamed from: c  reason: collision with root package name */
    private static final String f17887c = "com.amazon.lwa.sandboxMode";

    /* renamed from: d  reason: collision with root package name */
    private static final String f17888d = "com.amazon.lwa.regionMode";

    /* renamed from: e  reason: collision with root package name */
    private static final String f17889e = "com.amazon.lwa.encryption.key";

    public static String a(Context context) {
        return b(context).getString(f17889e, (String) null);
    }

    private static SharedPreferences b(Context context) {
        return context.getSharedPreferences(f17885a, 0);
    }

    public static Region c(Context context) {
        return Region.valueOf(b(context).getString(f17888d, Region.AUTO.toString()));
    }

    public static String d(Context context, String str) {
        return b(context).getString(str, (String) null);
    }

    public static boolean e(Context context) {
        return b(context).getBoolean(f17887c, false);
    }

    public static boolean f(Context context) {
        return b(context).getBoolean(f17886b, false);
    }

    public static void g(Context context, String str) {
        b(context).edit().putString(f17889e, str).commit();
    }

    public static void h(Context context, String str, String str2) {
        b(context).edit().putString(str, str2).commit();
    }

    public static void i(Context context, Region region) {
        b(context).edit().putString(f17888d, region.toString()).commit();
    }

    public static void j(Context context, boolean z10) {
        b(context).edit().putBoolean(f17887c, z10).commit();
    }

    public static void k(Context context, boolean z10) {
        b(context).edit().putBoolean(f17886b, z10).commit();
    }
}
