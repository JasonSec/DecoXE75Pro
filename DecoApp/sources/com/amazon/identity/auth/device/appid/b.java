package com.amazon.identity.auth.device.appid;

import android.content.Context;
import android.content.pm.PackageManager;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.utils.i;
import com.amazon.identity.auth.map.device.utils.a;

public abstract class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17456a = "com.amazon.identity.auth.device.appid.b";

    /* renamed from: b  reason: collision with root package name */
    static final /* synthetic */ boolean f17457b = false;

    private String m(String str, Context context) {
        a.l(f17456a, "Finding API Key for ", str);
        return o(context, str).a();
    }

    public boolean a(String str, Context context) {
        String str2 = f17456a;
        a.l(str2, "isAPIKeyValid : packageName=", str);
        if (str != null) {
            return l(str, context) != null;
        }
        a.q(str2, "packageName can't be null!");
        return false;
    }

    public abstract String b(String str, Context context);

    public abstract String c(String str, Context context);

    public abstract String e(String str, Context context);

    public String f(String str, Context context) {
        String str2 = f17456a;
        a.l(str2, "getAppLabel : packageName=", str);
        if (str == null) {
            a.q(str2, "packageName can't be null!");
            return null;
        }
        try {
            return (String) context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
        } catch (PackageManager.NameNotFoundException e10) {
            String str3 = f17456a;
            a.d(str3, "" + e10.getMessage(), e10);
            return null;
        }
    }

    public boolean g(String str, String str2, Context context) {
        String str3;
        String str4 = f17456a;
        a.l(str4, "isAPIKeyValid : packageName=" + str, "apiKey=" + str2);
        if (str == null) {
            str3 = "packageName can't be null!";
        } else if (str2 != null) {
            return a.a(str, str2, context) != null;
        } else {
            str3 = "apiKey can't be null!";
        }
        a.q(str4, str3);
        return false;
    }

    public boolean i(Context context) {
        if (context != null) {
            return a(context.getPackageName(), context);
        }
        a.q(f17456a, "context can't be null!");
        return false;
    }

    public abstract String[] j(String str, Context context);

    public abstract String k(String str, Context context);

    public AppInfo l(String str, Context context) {
        a.l(f17456a, "getAppInfo : packageName=", str);
        return n(str, context);
    }

    public AppInfo n(String str, Context context) {
        String str2 = f17456a;
        a.l(str2, "getAppInfoFromAPIKey : packageName=", str);
        if (str != null) {
            return a.a(str, m(str, context), context);
        }
        a.q(str2, "packageName can't be null!");
        return null;
    }

    public i o(Context context, String str) {
        return new i(context, str);
    }
}
