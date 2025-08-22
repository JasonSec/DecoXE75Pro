package com.amazon.identity.auth.device.endpoint;

import android.text.TextUtils;
import com.amazon.identity.auth.map.device.utils.a;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

public class k {

    /* renamed from: d  reason: collision with root package name */
    private static final String f17854d = "k";

    /* renamed from: a  reason: collision with root package name */
    private final int f17855a;

    /* renamed from: b  reason: collision with root package name */
    private final String f17856b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, String> f17857c;

    private k(int i10, String str, Map<String, String> map) {
        this.f17855a = i10;
        this.f17856b = str;
        this.f17857c = map;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0044 A[SYNTHETIC, Splitter:B:24:0x0044] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0060 A[SYNTHETIC, Splitter:B:36:0x0060] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:14:0x002d=Splitter:B:14:0x002d, B:28:0x004e=Splitter:B:28:0x004e} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String e(java.io.InputStream r8) {
        /*
            java.lang.String r0 = "Cannot close BufferedReader"
            java.lang.String r1 = "Cannot close response stream"
            r2 = 0
            if (r8 != 0) goto L_0x0008
            return r2
        L_0x0008:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0037, all -> 0x0033 }
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0037, all -> 0x0033 }
            java.lang.String r6 = "UTF-8"
            r5.<init>(r8, r6)     // Catch:{ IOException -> 0x0037, all -> 0x0033 }
            r4.<init>(r5)     // Catch:{ IOException -> 0x0037, all -> 0x0033 }
        L_0x0019:
            java.lang.String r2 = r4.readLine()     // Catch:{ IOException -> 0x0031 }
            if (r2 == 0) goto L_0x0023
            r3.append(r2)     // Catch:{ IOException -> 0x0031 }
            goto L_0x0019
        L_0x0023:
            r4.close()     // Catch:{ IOException -> 0x0027 }
            goto L_0x002d
        L_0x0027:
            r2 = move-exception
            java.lang.String r4 = f17854d
            com.amazon.identity.auth.map.device.utils.a.d(r4, r0, r2)
        L_0x002d:
            r8.close()     // Catch:{ IOException -> 0x0052 }
            goto L_0x0058
        L_0x0031:
            r2 = move-exception
            goto L_0x003b
        L_0x0033:
            r3 = move-exception
            r4 = r2
            r2 = r3
            goto L_0x005e
        L_0x0037:
            r4 = move-exception
            r7 = r4
            r4 = r2
            r2 = r7
        L_0x003b:
            java.lang.String r5 = f17854d     // Catch:{ all -> 0x005d }
            java.lang.String r6 = "Cannot parse response stream"
            com.amazon.identity.auth.map.device.utils.a.d(r5, r6, r2)     // Catch:{ all -> 0x005d }
            if (r4 == 0) goto L_0x004e
            r4.close()     // Catch:{ IOException -> 0x0048 }
            goto L_0x004e
        L_0x0048:
            r2 = move-exception
            java.lang.String r4 = f17854d
            com.amazon.identity.auth.map.device.utils.a.d(r4, r0, r2)
        L_0x004e:
            r8.close()     // Catch:{ IOException -> 0x0052 }
            goto L_0x0058
        L_0x0052:
            r8 = move-exception
            java.lang.String r0 = f17854d
            com.amazon.identity.auth.map.device.utils.a.d(r0, r1, r8)
        L_0x0058:
            java.lang.String r8 = r3.toString()
            return r8
        L_0x005d:
            r2 = move-exception
        L_0x005e:
            if (r4 == 0) goto L_0x006a
            r4.close()     // Catch:{ IOException -> 0x0064 }
            goto L_0x006a
        L_0x0064:
            r3 = move-exception
            java.lang.String r4 = f17854d
            com.amazon.identity.auth.map.device.utils.a.d(r4, r0, r3)
        L_0x006a:
            r8.close()     // Catch:{ IOException -> 0x006e }
            goto L_0x0074
        L_0x006e:
            r8 = move-exception
            java.lang.String r0 = f17854d
            com.amazon.identity.auth.map.device.utils.a.d(r0, r1, r8)
        L_0x0074:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.endpoint.k.e(java.io.InputStream):java.lang.String");
    }

    public static k f(HttpsURLConnection httpsURLConnection) throws IOException {
        try {
            return new k(j.k(httpsURLConnection), g(httpsURLConnection), h(httpsURLConnection));
        } finally {
            httpsURLConnection.disconnect();
        }
    }

    private static String g(HttpsURLConnection httpsURLConnection) {
        InputStream inputStream;
        try {
            inputStream = httpsURLConnection.getInputStream();
        } catch (IOException unused) {
            inputStream = httpsURLConnection.getErrorStream();
        }
        if (inputStream == null) {
            return null;
        }
        String e10 = e(inputStream);
        a.l(f17854d, "Response received", String.format("Request to %s received response %s", new Object[]{httpsURLConnection.getURL().toString(), e10}));
        return e10;
    }

    private static Map<String, String> h(HttpURLConnection httpURLConnection) {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : httpURLConnection.getHeaderFields().entrySet()) {
            String join = TextUtils.join(", ", (Iterable) next.getValue());
            hashMap.put(next.getKey(), join);
            a.l(f17854d, "Header from response: name=" + ((String) next.getKey()), "val=" + join);
        }
        return hashMap;
    }

    public String a() {
        return this.f17857c.get("Location");
    }

    public String b() {
        return this.f17856b;
    }

    public int c() {
        return this.f17855a;
    }

    public Map<String, String> d() {
        return this.f17857c;
    }
}
