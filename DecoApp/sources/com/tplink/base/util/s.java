package com.tplink.base.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

public class s {
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0047 A[SYNTHETIC, Splitter:B:24:0x0047] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0059 A[SYNTHETIC, Splitter:B:31:0x0059] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Boolean a(java.lang.String r3, int r4) {
        /*
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch:{ Exception -> 0x003f }
            r1.<init>(r3)     // Catch:{ Exception -> 0x003f }
            java.net.URLConnection r3 = r1.openConnection()     // Catch:{ Exception -> 0x003f }
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch:{ Exception -> 0x003f }
            r0 = 0
            r3.setUseCaches(r0)     // Catch:{ Exception -> 0x003a, all -> 0x0037 }
            r1 = 1
            r3.setInstanceFollowRedirects(r1)     // Catch:{ Exception -> 0x003a, all -> 0x0037 }
            r3.setConnectTimeout(r4)     // Catch:{ Exception -> 0x003a, all -> 0x0037 }
            r3.connect()     // Catch:{ Exception -> 0x003a, all -> 0x0037 }
            int r4 = r3.getResponseCode()     // Catch:{ Exception -> 0x003a, all -> 0x0037 }
            r2 = 200(0xc8, float:2.8E-43)
            if (r4 != r2) goto L_0x0023
            r0 = r1
        L_0x0023:
            java.io.InputStream r4 = r3.getInputStream()     // Catch:{ IOException -> 0x002b }
            r4.close()     // Catch:{ IOException -> 0x002b }
            goto L_0x002f
        L_0x002b:
            r4 = move-exception
            r4.printStackTrace()
        L_0x002f:
            r3.disconnect()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            return r3
        L_0x0037:
            r4 = move-exception
            r0 = r3
            goto L_0x0057
        L_0x003a:
            r4 = move-exception
            r0 = r3
            goto L_0x0040
        L_0x003d:
            r4 = move-exception
            goto L_0x0057
        L_0x003f:
            r4 = move-exception
        L_0x0040:
            r4.printStackTrace()     // Catch:{ all -> 0x003d }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0056
            java.io.InputStream r4 = r0.getInputStream()     // Catch:{ IOException -> 0x004f }
            r4.close()     // Catch:{ IOException -> 0x004f }
            goto L_0x0053
        L_0x004f:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0053:
            r0.disconnect()
        L_0x0056:
            return r3
        L_0x0057:
            if (r0 == 0) goto L_0x0068
            java.io.InputStream r3 = r0.getInputStream()     // Catch:{ IOException -> 0x0061 }
            r3.close()     // Catch:{ IOException -> 0x0061 }
            goto L_0x0065
        L_0x0061:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0065:
            r0.disconnect()
        L_0x0068:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.s.a(java.lang.String, int):java.lang.Boolean");
    }

    public static boolean b(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) {
            return false;
        }
        return activeNetworkInfo.getType() == 1 || activeNetworkInfo.getType() == 0;
    }
}
