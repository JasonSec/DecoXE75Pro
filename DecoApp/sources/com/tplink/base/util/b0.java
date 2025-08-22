package com.tplink.base.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import bb.e;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Locale;
import java.util.UUID;
import td.a;

public class b0 {
    public static String a() {
        return "TP-Link_wifi_toolkit_Android";
    }

    public static String b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e10) {
            a.g(context.getClass().getSimpleName(), "获取app版本信息失败");
            e10.getStackTrace();
            return "";
        }
    }

    public static int c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception e10) {
            a.g(context.getClass().getSimpleName(), "获取app版本信息失败");
            e10.getStackTrace();
            return 0;
        }
    }

    public static String d(Context context) {
        String str;
        String str2 = "";
        try {
            loop0:
            while (true) {
                str = str2;
                for (T t10 : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                    try {
                        if (t10.getName().equalsIgnoreCase("wlan0")) {
                            byte[] hardwareAddress = t10.getHardwareAddress();
                            if (hardwareAddress != null) {
                                StringBuilder sb2 = new StringBuilder();
                                int length = hardwareAddress.length;
                                for (int i10 = 0; i10 < length; i10++) {
                                    sb2.append(String.format("%02X:", new Object[]{Byte.valueOf(hardwareAddress[i10])}));
                                }
                                if (sb2.length() > 0) {
                                    sb2.deleteCharAt(sb2.length() - 1);
                                }
                                str = sb2.toString();
                            }
                        }
                    } catch (Exception unused) {
                        str2 = str;
                        str = str2;
                        return str.toUpperCase().replaceAll(":", "-");
                    }
                }
                break loop0;
            }
        } catch (Exception unused2) {
            str = str2;
            return str.toUpperCase().replaceAll(":", "-");
        }
        return str.toUpperCase().replaceAll(":", "-");
    }

    public static String e() {
        return Locale.getDefault().toString().replace("_", "-");
    }

    public static String f() {
        return Build.MODEL;
    }

    public static String g() {
        return "Android " + Build.VERSION.RELEASE;
    }

    public static String h(e eVar) {
        String C = z.C(eVar, cb.e.f35639e);
        if (TextUtils.isEmpty(C)) {
            C = d(eVar.a().getApplicationContext());
            if (TextUtils.isEmpty(C)) {
                C = UUID.randomUUID().toString();
            }
            z.L(eVar, cb.e.f35639e, C);
        }
        return C;
    }
}
