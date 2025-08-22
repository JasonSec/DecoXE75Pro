package com.tplink.base.util;

import android.os.Build;
import android.text.TextUtils;

public class t {

    /* renamed from: a  reason: collision with root package name */
    public static final String f45492a = "MIUI";

    /* renamed from: b  reason: collision with root package name */
    public static final String f45493b = "EMUI";

    /* renamed from: c  reason: collision with root package name */
    public static final String f45494c = "FLYME";

    /* renamed from: d  reason: collision with root package name */
    public static final String f45495d = "OPPO";

    /* renamed from: e  reason: collision with root package name */
    public static final String f45496e = "SMARTISAN";

    /* renamed from: f  reason: collision with root package name */
    public static final String f45497f = "VIVO";

    /* renamed from: g  reason: collision with root package name */
    public static final String f45498g = "QIKU";

    /* renamed from: h  reason: collision with root package name */
    private static final String f45499h = "ro.miui.ui.version.name";

    /* renamed from: i  reason: collision with root package name */
    private static final String f45500i = "ro.build.version.emui";

    /* renamed from: j  reason: collision with root package name */
    private static final String f45501j = "ro.build.version.opporom";

    /* renamed from: k  reason: collision with root package name */
    private static final String f45502k = "ro.smartisan.version";

    /* renamed from: l  reason: collision with root package name */
    private static final String f45503l = "ro.vivo.os.version";

    /* renamed from: m  reason: collision with root package name */
    private static String f45504m;

    /* renamed from: n  reason: collision with root package name */
    private static String f45505n;

    public static boolean a(String str) {
        String upperCase;
        String str2 = f45504m;
        if (str2 != null) {
            return str2.equals(str);
        }
        String c10 = c(f45499h);
        f45505n = c10;
        if (!TextUtils.isEmpty(c10)) {
            upperCase = f45492a;
        } else {
            String c11 = c(f45500i);
            f45505n = c11;
            if (!TextUtils.isEmpty(c11)) {
                upperCase = f45493b;
            } else {
                String c12 = c(f45501j);
                f45505n = c12;
                if (!TextUtils.isEmpty(c12)) {
                    upperCase = f45495d;
                } else {
                    String c13 = c(f45503l);
                    f45505n = c13;
                    if (!TextUtils.isEmpty(c13)) {
                        upperCase = f45497f;
                    } else {
                        String c14 = c(f45502k);
                        f45505n = c14;
                        if (!TextUtils.isEmpty(c14)) {
                            upperCase = f45496e;
                        } else {
                            String str3 = Build.DISPLAY;
                            f45505n = str3;
                            if (str3.toUpperCase().contains(f45494c)) {
                                f45504m = f45494c;
                                return f45504m.equals(str);
                            }
                            f45505n = "unknown";
                            upperCase = Build.MANUFACTURER.toUpperCase();
                        }
                    }
                }
            }
        }
        f45504m = upperCase;
        return f45504m.equals(str);
    }

    public static String b() {
        if (f45504m == null) {
            a("");
        }
        return f45504m;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040 A[SYNTHETIC, Splitter:B:14:0x0040] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004c A[SYNTHETIC, Splitter:B:23:0x004c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c(java.lang.String r4) {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            r2.<init>()     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            java.lang.String r3 = "getprop "
            r2.append(r3)     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            r2.append(r4)     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            java.lang.String r4 = r2.toString()     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            java.lang.Process r4 = r1.exec(r4)     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            java.io.InputStream r4 = r4.getInputStream()     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            r2.<init>(r4)     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            r4 = 1024(0x400, float:1.435E-42)
            r1.<init>(r2, r4)     // Catch:{ IOException -> 0x0049, all -> 0x003d }
            java.lang.String r4 = r1.readLine()     // Catch:{ IOException -> 0x004a, all -> 0x003a }
            r1.close()     // Catch:{ IOException -> 0x004a, all -> 0x003a }
            r1.close()     // Catch:{ IOException -> 0x0035 }
            goto L_0x0039
        L_0x0035:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0039:
            return r4
        L_0x003a:
            r4 = move-exception
            r0 = r1
            goto L_0x003e
        L_0x003d:
            r4 = move-exception
        L_0x003e:
            if (r0 == 0) goto L_0x0048
            r0.close()     // Catch:{ IOException -> 0x0044 }
            goto L_0x0048
        L_0x0044:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0048:
            throw r4
        L_0x0049:
            r1 = r0
        L_0x004a:
            if (r1 == 0) goto L_0x0054
            r1.close()     // Catch:{ IOException -> 0x0050 }
            goto L_0x0054
        L_0x0050:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0054:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.t.c(java.lang.String):java.lang.String");
    }

    public static String d() {
        if (f45505n == null) {
            a("");
        }
        return f45505n;
    }

    public static boolean e() {
        return a(f45498g) || a("360");
    }

    public static boolean f() {
        return a(f45493b);
    }

    public static boolean g() {
        return a(f45494c);
    }

    public static boolean h() {
        return a(f45492a);
    }

    public static boolean i() {
        return a(f45495d);
    }

    public static boolean j() {
        return a(f45496e);
    }

    public static boolean k() {
        return a(f45497f);
    }
}
