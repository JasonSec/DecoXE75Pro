package com.alibaba.android.arouter.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.alibaba.android.arouter.launcher.a;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private static String f17348a;

    /* renamed from: b  reason: collision with root package name */
    private static int f17349b;

    private static PackageInfo a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
        } catch (Exception unused) {
            a.f17286e.error("ARouter::", "Get package info error.");
            return null;
        }
    }

    public static boolean b(Context context) {
        PackageInfo a10 = a(context);
        if (a10 != null) {
            String str = a10.versionName;
            int i10 = a10.versionCode;
            SharedPreferences sharedPreferences = context.getSharedPreferences(b.f17340j, 0);
            if (str.equals(sharedPreferences.getString(b.f17342l, (String) null)) && i10 == sharedPreferences.getInt(b.f17343m, -1)) {
                return false;
            }
            f17348a = str;
            f17349b = i10;
        }
        return true;
    }

    public static void c(Context context) {
        if (!TextUtils.isEmpty(f17348a) && f17349b != 0) {
            context.getSharedPreferences(b.f17340j, 0).edit().putString(b.f17342l, f17348a).putInt(b.f17343m, f17349b).apply();
        }
    }
}
