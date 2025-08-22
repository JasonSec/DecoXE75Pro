package com.amazon.identity.auth.device.appid;

import android.content.Context;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.map.device.utils.a;

public final class d extends b {

    /* renamed from: c  reason: collision with root package name */
    private static final String f17458c = "com.amazon.identity.auth.device.appid.d";

    /* renamed from: d  reason: collision with root package name */
    private static final String f17459d = "amzn://";

    public String b(String str, Context context) {
        String str2 = f17458c;
        a.g(str2, "getAppFamilyId : packageName=" + str);
        if (str == null) {
            a.q(str2, "packageName can't be null!");
            return null;
        }
        AppInfo l10 = l(str, context);
        if (l10 == null) {
            return null;
        }
        return l10.u();
    }

    public String c(String str, Context context) {
        String str2 = f17458c;
        a.g(str2, "getAppVariantId : packageName=" + str);
        if (str == null) {
            a.q(str2, "packageName can't be null!");
            return null;
        }
        AppInfo l10 = l(str, context);
        if (l10 == null) {
            return null;
        }
        return l10.v();
    }

    public String[] d(String str, Context context) {
        String str2 = f17458c;
        a.g(str2, "getAppPermissions : packageName=" + str);
        if (str == null) {
            a.q(str2, "packageName can't be null!");
            return null;
        }
        AppInfo l10 = l(str, context);
        if (l10 == null) {
            return null;
        }
        return l10.K();
    }

    public String e(String str, Context context) {
        return null;
    }

    public String[] h(String str, Context context) {
        String str2 = f17458c;
        a.g(str2, "getAllowedScopes : packageName=" + str);
        if (str == null) {
            a.q(str2, "packageName can't be null!");
            return null;
        }
        AppInfo l10 = l(str, context);
        if (l10 == null) {
            return null;
        }
        return l10.t();
    }

    public String[] j(String str, Context context) {
        return null;
    }

    public String k(String str, Context context) {
        return null;
    }

    public AppInfo p(String str, String str2, Context context) {
        String str3 = f17458c;
        a.g(str3, "getAppInfo : packageName=" + str);
        if (str != null) {
            return a.b(str, str2, false, context);
        }
        a.q(str3, "packageName can't be null!");
        return null;
    }

    public String q(Context context) {
        return f17459d + context.getPackageName();
    }

    public boolean r(String str, String str2, Context context) {
        String str3;
        String str4 = f17458c;
        a.l(str4, "isAPIKeyValid : packageName=" + str, "apiKey=" + str2);
        if (str == null) {
            str3 = "packageName can't be null!";
        } else if (str2 != null) {
            return a.b(str, str2, false, context) != null;
        } else {
            str3 = "apiKey can't be null!";
        }
        a.q(str4, str3);
        return false;
    }
}
