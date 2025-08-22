package r2;

import android.os.Build;
import android.util.Log;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f22337a = "TRuntime.";

    /* renamed from: b  reason: collision with root package name */
    private static final int f22338b = 23;

    private a() {
    }

    private static String a(String str, String str2) {
        String str3 = str + str2;
        return str3.length() > 23 ? str3.substring(0, 23) : str3;
    }

    public static void b(String str, String str2) {
        String g10 = g(str);
        if (Log.isLoggable(g10, 3)) {
            Log.d(g10, str2);
        }
    }

    public static void c(String str, String str2, Object obj) {
        String g10 = g(str);
        if (Log.isLoggable(g10, 3)) {
            Log.d(g10, String.format(str2, new Object[]{obj}));
        }
    }

    public static void d(String str, String str2, Object obj, Object obj2) {
        String g10 = g(str);
        if (Log.isLoggable(g10, 3)) {
            Log.d(g10, String.format(str2, new Object[]{obj, obj2}));
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        String g10 = g(str);
        if (Log.isLoggable(g10, 3)) {
            Log.d(g10, String.format(str2, objArr));
        }
    }

    public static void f(String str, String str2, Throwable th2) {
        String g10 = g(str);
        if (Log.isLoggable(g10, 6)) {
            Log.e(g10, str2, th2);
        }
    }

    private static String g(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return a(f22337a, str);
        }
        return f22337a + str;
    }

    public static void h(String str, String str2, Object obj) {
        String g10 = g(str);
        if (Log.isLoggable(g10, 4)) {
            Log.i(g10, String.format(str2, new Object[]{obj}));
        }
    }

    public static void i(String str, String str2, Object obj) {
        String g10 = g(str);
        if (Log.isLoggable(g10, 5)) {
            Log.w(g10, String.format(str2, new Object[]{obj}));
        }
    }
}
