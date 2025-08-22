package org.greenrobot.greendao;

import android.util.Log;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f102675a = "greenDAO";

    /* renamed from: b  reason: collision with root package name */
    public static final int f102676b = 2;

    /* renamed from: c  reason: collision with root package name */
    public static final int f102677c = 3;

    /* renamed from: d  reason: collision with root package name */
    public static final int f102678d = 4;

    /* renamed from: e  reason: collision with root package name */
    public static final int f102679e = 5;

    /* renamed from: f  reason: collision with root package name */
    public static final int f102680f = 6;

    /* renamed from: g  reason: collision with root package name */
    public static final int f102681g = 7;

    public static int a(String str) {
        return Log.d(f102675a, str);
    }

    public static int b(String str, Throwable th2) {
        return Log.d(f102675a, str, th2);
    }

    public static int c(String str) {
        return Log.w(f102675a, str);
    }

    public static int d(String str, Throwable th2) {
        return Log.e(f102675a, str, th2);
    }

    public static String e(Throwable th2) {
        return Log.getStackTraceString(th2);
    }

    public static int f(String str) {
        return Log.i(f102675a, str);
    }

    public static int g(String str, Throwable th2) {
        return Log.i(f102675a, str, th2);
    }

    public static boolean h(int i10) {
        return Log.isLoggable(f102675a, i10);
    }

    public static int i(int i10, String str) {
        return Log.println(i10, f102675a, str);
    }

    public static int j(String str) {
        return Log.v(f102675a, str);
    }

    public static int k(String str, Throwable th2) {
        return Log.v(f102675a, str, th2);
    }

    public static int l(String str) {
        return Log.w(f102675a, str);
    }

    public static int m(String str, Throwable th2) {
        return Log.w(f102675a, str, th2);
    }

    public static int n(Throwable th2) {
        return Log.w(f102675a, th2);
    }
}
