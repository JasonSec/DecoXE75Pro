package com.tplink.libtpanalytics.utils.encrypt;

import android.content.Context;
import android.os.Handler;
import android.util.Base64;
import com.tplink.libtpanalytics.utils.l;
import com.tplink.libtputility.security.a;
import java.io.File;
import org.json.JSONObject;
import xc.b;
import xc.c;

public class g implements c {

    /* renamed from: e  reason: collision with root package name */
    private static final String f55305e = "TPAAesEncrypter";

    /* renamed from: f  reason: collision with root package name */
    private static final String f55306f = "tpa_model_cache";

    /* renamed from: g  reason: collision with root package name */
    private static final String f55307g = "tpa_model_file_key";

    /* renamed from: h  reason: collision with root package name */
    private static final String f55308h = "tpa_model";

    /* renamed from: i  reason: collision with root package name */
    private static final String f55309i = "TPA_TPSERIALIZEUTILS_AES_KEY";

    /* renamed from: j  reason: collision with root package name */
    private static final String f55310j = "TPA_TPSERIALIZEUTILS_AES_VECTOR";

    /* renamed from: k  reason: collision with root package name */
    private static volatile String f55311k;

    /* renamed from: l  reason: collision with root package name */
    private static volatile a f55312l;

    /* renamed from: a  reason: collision with root package name */
    private b f55313a;

    /* renamed from: b  reason: collision with root package name */
    private d f55314b;

    /* renamed from: c  reason: collision with root package name */
    private vc.a f55315c;

    /* renamed from: d  reason: collision with root package name */
    private Handler f55316d = new Handler(qc.a.f67867a.getLooper());

    private void d(Context context, com.tplink.libtputility.security.b bVar) {
        f55312l = new a();
        long currentTimeMillis = System.currentTimeMillis();
        l.y(context).C(currentTimeMillis);
        o("evo" + currentTimeMillis);
        k(bVar.b(f55312l.j(), f55307g), bVar.b(f55312l.i(), f55307g));
    }

    private boolean h(Context context) {
        long u10 = l.y(context).u();
        return u10 != -1 && System.currentTimeMillis() - u10 < 86400000;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(vc.a aVar) {
        this.f55313a.a(aVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0078 A[SYNTHETIC, Splitter:B:28:0x0078] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0080 A[Catch:{ IOException -> 0x007c }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x008f A[SYNTHETIC, Splitter:B:37:0x008f] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0097 A[Catch:{ IOException -> 0x0093 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.json.JSONObject j() {
        /*
            r6 = this;
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = f55311k
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r3 = "tpa_model"
            r1.append(r3)
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r1 = 0
            java.io.FileReader r2 = new java.io.FileReader     // Catch:{ IOException -> 0x006c, JSONException -> 0x006a, all -> 0x0065 }
            r2.<init>(r0)     // Catch:{ IOException -> 0x006c, JSONException -> 0x006a, all -> 0x0065 }
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0062, JSONException -> 0x0060, all -> 0x005b }
            r0.<init>(r2)     // Catch:{ IOException -> 0x0062, JSONException -> 0x0060, all -> 0x005b }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            r3.<init>()     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
        L_0x0033:
            java.lang.String r4 = r0.readLine()     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            if (r4 == 0) goto L_0x003d
            r3.append(r4)     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            goto L_0x0033
        L_0x003d:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            java.lang.String r3 = r3.toString()     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            r4.<init>(r3)     // Catch:{ IOException -> 0x0059, JSONException -> 0x0057 }
            r0.close()     // Catch:{ IOException -> 0x004d }
            r2.close()     // Catch:{ IOException -> 0x004d }
            goto L_0x0055
        L_0x004d:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            td.a.f(r0)
        L_0x0055:
            r1 = r4
            goto L_0x008b
        L_0x0057:
            r3 = move-exception
            goto L_0x006f
        L_0x0059:
            r3 = move-exception
            goto L_0x006f
        L_0x005b:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L_0x008d
        L_0x0060:
            r3 = move-exception
            goto L_0x0063
        L_0x0062:
            r3 = move-exception
        L_0x0063:
            r0 = r1
            goto L_0x006f
        L_0x0065:
            r0 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
            goto L_0x008d
        L_0x006a:
            r3 = move-exception
            goto L_0x006d
        L_0x006c:
            r3 = move-exception
        L_0x006d:
            r0 = r1
            r2 = r0
        L_0x006f:
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x008c }
            td.a.f(r3)     // Catch:{ all -> 0x008c }
            if (r0 == 0) goto L_0x007e
            r0.close()     // Catch:{ IOException -> 0x007c }
            goto L_0x007e
        L_0x007c:
            r0 = move-exception
            goto L_0x0084
        L_0x007e:
            if (r2 == 0) goto L_0x008b
            r2.close()     // Catch:{ IOException -> 0x007c }
            goto L_0x008b
        L_0x0084:
            java.lang.String r0 = r0.toString()
            td.a.f(r0)
        L_0x008b:
            return r1
        L_0x008c:
            r1 = move-exception
        L_0x008d:
            if (r0 == 0) goto L_0x0095
            r0.close()     // Catch:{ IOException -> 0x0093 }
            goto L_0x0095
        L_0x0093:
            r0 = move-exception
            goto L_0x009b
        L_0x0095:
            if (r2 == 0) goto L_0x00a2
            r2.close()     // Catch:{ IOException -> 0x0093 }
            goto L_0x00a2
        L_0x009b:
            java.lang.String r0 = r0.toString()
            td.a.f(r0)
        L_0x00a2:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpanalytics.utils.encrypt.g.j():org.json.JSONObject");
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a A[SYNTHETIC, Splitter:B:24:0x007a] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0082 A[Catch:{ IOException -> 0x007e }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0091 A[SYNTHETIC, Splitter:B:33:0x0091] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0099 A[Catch:{ IOException -> 0x0095 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void k(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = f55311k
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = "tpa_model"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L_0x0026
            r0.mkdirs()
        L_0x0026:
            java.io.File r1 = new java.io.File
            r1.<init>(r0, r2)
            r0 = 0
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            r2.<init>()     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            java.lang.String r3 = "TPA_TPSERIALIZEUTILS_AES_KEY"
            r2.put(r3, r6)     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            java.lang.String r6 = "TPA_TPSERIALIZEUTILS_AES_VECTOR"
            r2.put(r6, r7)     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            java.io.FileWriter r6 = new java.io.FileWriter     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            r6.<init>(r1)     // Catch:{ IOException -> 0x006d, JSONException -> 0x006b, all -> 0x0066 }
            java.io.BufferedWriter r7 = new java.io.BufferedWriter     // Catch:{ IOException -> 0x0061, JSONException -> 0x005f, all -> 0x005a }
            r7.<init>(r6)     // Catch:{ IOException -> 0x0061, JSONException -> 0x005f, all -> 0x005a }
            java.lang.String r0 = r2.toString()     // Catch:{ IOException -> 0x0058, JSONException -> 0x0056 }
            r7.write(r0)     // Catch:{ IOException -> 0x0058, JSONException -> 0x0056 }
            r7.flush()     // Catch:{ IOException -> 0x0058, JSONException -> 0x0056 }
            r7.close()     // Catch:{ IOException -> 0x007e }
            r6.close()     // Catch:{ IOException -> 0x007e }
            goto L_0x008d
        L_0x0056:
            r0 = move-exception
            goto L_0x0071
        L_0x0058:
            r0 = move-exception
            goto L_0x0071
        L_0x005a:
            r7 = move-exception
            r4 = r0
            r0 = r7
            r7 = r4
            goto L_0x008f
        L_0x005f:
            r7 = move-exception
            goto L_0x0062
        L_0x0061:
            r7 = move-exception
        L_0x0062:
            r4 = r0
            r0 = r7
            r7 = r4
            goto L_0x0071
        L_0x0066:
            r6 = move-exception
            r7 = r0
            r0 = r6
            r6 = r7
            goto L_0x008f
        L_0x006b:
            r6 = move-exception
            goto L_0x006e
        L_0x006d:
            r6 = move-exception
        L_0x006e:
            r7 = r0
            r0 = r6
            r6 = r7
        L_0x0071:
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x008e }
            td.a.f(r0)     // Catch:{ all -> 0x008e }
            if (r7 == 0) goto L_0x0080
            r7.close()     // Catch:{ IOException -> 0x007e }
            goto L_0x0080
        L_0x007e:
            r6 = move-exception
            goto L_0x0086
        L_0x0080:
            if (r6 == 0) goto L_0x008d
            r6.close()     // Catch:{ IOException -> 0x007e }
            goto L_0x008d
        L_0x0086:
            java.lang.String r6 = r6.toString()
            td.a.f(r6)
        L_0x008d:
            return
        L_0x008e:
            r0 = move-exception
        L_0x008f:
            if (r7 == 0) goto L_0x0097
            r7.close()     // Catch:{ IOException -> 0x0095 }
            goto L_0x0097
        L_0x0095:
            r6 = move-exception
            goto L_0x009d
        L_0x0097:
            if (r6 == 0) goto L_0x00a4
            r6.close()     // Catch:{ IOException -> 0x0095 }
            goto L_0x00a4
        L_0x009d:
            java.lang.String r6 = r6.toString()
            td.a.f(r6)
        L_0x00a4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpanalytics.utils.encrypt.g.k(java.lang.String, java.lang.String):void");
    }

    private void n(Context context) {
        long u10 = l.y(context).u();
        o("evo" + u10);
    }

    private void o(String str) {
        vc.a aVar = new vc.a();
        this.f55315c = aVar;
        aVar.e(str);
        aVar.g(256);
        aVar.h("AES/CBC/PKCS7Padding");
        byte[] decode = Base64.decode(f55312l.j(), 0);
        byte[] decode2 = Base64.decode(f55312l.i(), 0);
        byte[] bArr = new byte[(decode.length + decode2.length)];
        System.arraycopy(decode, 0, bArr, 0, decode.length);
        System.arraycopy(decode2, 0, bArr, decode.length, decode2.length);
        try {
            aVar.f(Base64.encodeToString(this.f55314b.t(bArr), 2));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f55316d.post(new f(this, aVar));
    }

    public String a(String str) {
        if (!xd.b.i(str) && f55312l != null) {
            try {
                return Base64.encodeToString(f55312l.f(str.getBytes()), 2);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return "";
    }

    public String b(String str) {
        if (!xd.b.i(str) && f55312l != null) {
            try {
                return Base64.encodeToString(f55312l.c(str.getBytes()), 2);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return "";
    }

    public vc.a e() {
        return this.f55315c;
    }

    public String f() {
        vc.a aVar = this.f55315c;
        return aVar != null ? aVar.a() : "";
    }

    public void g(Context context) {
        String str;
        String str2;
        if (f55311k == null) {
            synchronized (g.class) {
                f55311k = context.getCacheDir().getAbsolutePath() + File.separator + f55306f;
                File file = new File(f55311k);
                if (!file.exists()) {
                    file.mkdirs();
                }
                com.tplink.libtputility.security.b c10 = com.tplink.libtputility.security.b.c();
                if (c10.f(f55307g)) {
                    JSONObject j10 = j();
                    if (j10 != null) {
                        str = c10.a(j10.optString(f55309i, ""), f55307g);
                        str2 = c10.a(j10.optString(f55310j, ""), f55307g);
                    } else {
                        str = null;
                        str2 = null;
                    }
                    if (xd.b.i(str) || xd.b.i(str2) || !h(context)) {
                        qd.b.d(file);
                    } else {
                        f55312l = new a(str, str2);
                        n(context);
                    }
                } else {
                    c10.e(context, f55307g);
                }
                d(context, c10);
            }
        }
    }

    public void l(b bVar) {
        this.f55313a = bVar;
    }

    public void m(d dVar) {
        this.f55314b = dVar;
    }
}
