package com.tplink.libtpinappmessaging.utils;

import android.text.TextUtils;
import com.google.firebase.messaging.RemoteMessage;
import org.json.JSONException;
import org.json.JSONObject;

public class o {
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        r1 = r1.get(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String a(java.util.Map<java.lang.String, java.lang.String> r1, java.lang.String r2, java.lang.String r3) {
        /*
            if (r1 == 0) goto L_0x0018
            int r0 = r1.size()
            if (r0 <= 0) goto L_0x0018
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L_0x0018
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r3 = r1
        L_0x0018:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpinappmessaging.utils.o.a(java.util.Map, java.lang.String, java.lang.String):java.lang.String");
    }

    public static String b(RemoteMessage remoteMessage) {
        String a10 = a(remoteMessage.getData(), "iac", "");
        if (TextUtils.isEmpty(a10)) {
            return "";
        }
        try {
            return new JSONObject(a10).optString("msgType", "");
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public static String c(RemoteMessage remoteMessage) {
        String a10 = a(remoteMessage.getData(), "iac", "");
        String b10 = b(remoteMessage);
        if (TextUtils.isEmpty(a10) || !"pushWithTaskId".equals(b10)) {
            return "";
        }
        try {
            return new JSONObject(a10).optString("taskId", "");
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }
}
