package com.amazon.identity.auth.map.device.utils;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.amazon.identity.auth.device.env.b;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f18100a = "com.amazon.identity.auth.map.device.utils.a";

    /* renamed from: b  reason: collision with root package name */
    private static final String f18101b = ".PII";

    /* renamed from: c  reason: collision with root package name */
    private static final String f18102c = "<obscured>";

    /* renamed from: d  reason: collision with root package name */
    private static final String f18103d = ":";

    /* renamed from: e  reason: collision with root package name */
    private static final String f18104e = "com.amazon.identity.pii";

    /* renamed from: f  reason: collision with root package name */
    private static final String f18105f = "N/A";

    /* renamed from: g  reason: collision with root package name */
    public static boolean f18106g = i();

    /* renamed from: h  reason: collision with root package name */
    private static final String f18107h = "eng";

    /* renamed from: i  reason: collision with root package name */
    private static final String f18108i = "userdebug";

    /* renamed from: j  reason: collision with root package name */
    private static final String f18109j = "^(?:(.*?)_)??(?:([^_]*)_)?([0-9]+)$";

    /* renamed from: k  reason: collision with root package name */
    private static final int f18110k = 3;

    /* renamed from: l  reason: collision with root package name */
    private static final int f18111l = 2;

    public static int a(String str, String str2) {
        return Log.d(str, str2);
    }

    public static int b(String str, String str2, Throwable th2) {
        return Log.d(str, str2, th2);
    }

    public static int c(String str, String str2) {
        return Log.e(str, str2);
    }

    public static int d(String str, String str2, Throwable th2) {
        return Log.e(str, str2, th2);
    }

    public static String e(Throwable th2) {
        return Log.getStackTraceString(th2);
    }

    private static String f(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer(str);
        if (!TextUtils.isEmpty(str2)) {
            stringBuffer.append(f18103d);
            stringBuffer.append(str2);
        }
        return stringBuffer.toString();
    }

    public static int g(String str, String str2) {
        return Log.i(str, str2);
    }

    public static int h(String str, String str2, Throwable th2) {
        return Log.i(str, str2, th2);
    }

    private static boolean i() {
        try {
            String str = Build.VERSION.INCREMENTAL;
            if (TextUtils.isEmpty(str)) {
                q(f18100a, "Incremental version was empty");
                return false;
            }
            Pattern compile = Pattern.compile(f18109j);
            String str2 = f18100a;
            l(str2, "Extracting verison incremental", "Build.VERSION.INCREMENTAL: " + str);
            Matcher matcher = compile.matcher(str);
            if (!matcher.find()) {
                l(str2, "Incremental version '%s' was in invalid format.", "ver=" + str);
                return false;
            } else if (matcher.groupCount() < 3) {
                c(str2, "Error parsing build version string.");
                return false;
            } else {
                String group = matcher.group(2);
                l(str2, "Extracting flavor", "Build flavor: " + group);
                if (!TextUtils.isEmpty(group) && (group.equals(f18108i) || group.equals(f18107h))) {
                    g(str2, "MAP is running on 1st party debug");
                    return true;
                }
                return false;
            }
        } catch (Exception e10) {
            d(f18100a, e10.getMessage(), e10);
        }
    }

    public static boolean j(String str, int i10) {
        return Log.isLoggable(str, i10);
    }

    private static int k(String str, String str2, String str3, Throwable th2, int i10) {
        String f10 = f(str2, str3);
        return th2 != null ? i10 == 4 ? Log.i(str, f10, th2) : Log.d(str, f10, th2) : i10 == 4 ? Log.i(str, f10) : Log.d(str, f10);
    }

    public static int l(String str, String str2, String str3) {
        return m(str, str2, str3, (Throwable) null);
    }

    public static int m(String str, String str2, String str3, Throwable th2) {
        char c10;
        if (str == null) {
            str = "NULL_TAG";
        }
        String str4 = str + f18101b;
        if (f18106g) {
            c10 = 4;
        } else {
            c10 = 3;
            if (b.b() && Log.isLoggable(f18104e, 3)) {
                return k(str4, str2, str3, th2, 3);
            }
            if (!b.b()) {
                return k(str4, str2, str3, th2, 3);
            }
            str3 = f18102c;
        }
        String f10 = f(str2, str3);
        return th2 != null ? c10 == 4 ? Log.i(str4, f10, th2) : Log.d(str4, f10, th2) : c10 == 4 ? Log.i(str4, f10) : Log.d(str4, f10);
    }

    public static int n(int i10, String str, String str2) {
        return Log.println(i10, str, str2);
    }

    public static int o(String str, String str2) {
        return Log.v(str, str2);
    }

    public static int p(String str, String str2, Throwable th2) {
        return Log.v(str, str2, th2);
    }

    public static int q(String str, String str2) {
        return Log.w(str, str2);
    }

    public static int r(String str, String str2, Throwable th2) {
        return Log.w(str, str2, th2);
    }

    public static int s(String str, Throwable th2) {
        return Log.w(str, f18105f, th2);
    }

    public static int t(String str, String str2) {
        return Log.wtf(str, str2);
    }

    public static int u(String str, String str2, Throwable th2) {
        return Log.wtf(str, str2, th2);
    }

    public static int v(String str, Throwable th2) {
        return Log.wtf(str, th2);
    }
}
