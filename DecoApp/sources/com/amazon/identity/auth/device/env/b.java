package com.amazon.identity.auth.device.env;

import android.content.Context;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import javax.net.ssl.HttpsURLConnection;

public class b {
    public static synchronized a a(Context context, AppInfo appInfo) {
        c cVar;
        synchronized (b.class) {
            cVar = new c(context, appInfo);
        }
        return cVar;
    }

    public static boolean b() {
        return true;
    }

    public static void c(HttpsURLConnection httpsURLConnection) {
    }
}
