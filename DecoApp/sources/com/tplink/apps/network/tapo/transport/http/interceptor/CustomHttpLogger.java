package com.tplink.apps.network.tapo.transport.http.interceptor;

import androidx.annotation.NonNull;
import okhttp3.logging.HttpLoggingInterceptor;

public class CustomHttpLogger implements HttpLoggingInterceptor.a {
    private static final String TAG = "IOT_HTTP";
    private StringBuilder mMessage = new StringBuilder();

    private void addIndentBlank(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(9);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        if (r4 != '}') goto L_0x003c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String formatJson(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = ""
            if (r8 == 0) goto L_0x0060
            boolean r1 = r0.equals(r8)
            if (r1 == 0) goto L_0x000b
            goto L_0x0060
        L_0x000b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = r1
            r3 = r2
        L_0x0013:
            int r4 = r8.length()
            if (r1 >= r4) goto L_0x005b
            char r4 = r8.charAt(r1)
            r5 = 44
            r6 = 10
            if (r4 == r5) goto L_0x004c
            r2 = 91
            if (r4 == r2) goto L_0x0040
            r2 = 93
            if (r4 == r2) goto L_0x0034
            r2 = 123(0x7b, float:1.72E-43)
            if (r4 == r2) goto L_0x0040
            r2 = 125(0x7d, float:1.75E-43)
            if (r4 == r2) goto L_0x0034
            goto L_0x003c
        L_0x0034:
            r0.append(r6)
            int r3 = r3 + -1
            r7.addIndentBlank(r0, r3)
        L_0x003c:
            r0.append(r4)
            goto L_0x0057
        L_0x0040:
            r0.append(r4)
            r0.append(r6)
            int r3 = r3 + 1
        L_0x0048:
            r7.addIndentBlank(r0, r3)
            goto L_0x0057
        L_0x004c:
            r0.append(r4)
            r5 = 92
            if (r2 == r5) goto L_0x0057
            r0.append(r6)
            goto L_0x0048
        L_0x0057:
            int r1 = r1 + 1
            r2 = r4
            goto L_0x0013
        L_0x005b:
            java.lang.String r8 = r0.toString()
            return r8
        L_0x0060:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tapo.transport.http.interceptor.CustomHttpLogger.formatJson(java.lang.String):java.lang.String");
    }

    public void log(@NonNull String str) {
        if (str.startsWith("--> POST")) {
            this.mMessage.setLength(0);
        }
        if ((str.startsWith("{") && str.endsWith("}")) || (str.startsWith("[") && str.endsWith("]"))) {
            str = formatJson(str);
        }
        this.mMessage.append(str.concat("\n"));
        str.startsWith("<-- END HTTP");
    }
}
