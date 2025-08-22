package a2;

import android.content.Context;
import com.amazon.identity.auth.device.appid.d;
import com.amazon.identity.auth.device.dataobject.AppInfo;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f16465a = "a2.a";

    private a() {
    }

    public static AppInfo a(String str, Context context) {
        String str2 = f16465a;
        com.amazon.identity.auth.map.device.utils.a.a(str2, "getAppInfo for " + str);
        return new d().l(str, context);
    }

    public static boolean b(String str, Context context) {
        String str2 = f16465a;
        com.amazon.identity.auth.map.device.utils.a.a(str2, "isAPIKeyValid for " + str);
        return new d().a(str, context);
    }
}
