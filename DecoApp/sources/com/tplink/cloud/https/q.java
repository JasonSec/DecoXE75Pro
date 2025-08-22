package com.tplink.cloud.https;

import com.tplink.cloud.https.u;
import okhttp3.w;

public class q implements w {

    /* renamed from: a  reason: collision with root package name */
    private final u.a f45962a;

    public q(u.a aVar) {
        this.f45962a = aVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: okhttp3.v$a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r6v0 */
    /* JADX WARNING: type inference failed for: r6v3 */
    /* JADX WARNING: type inference failed for: r6v5 */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public okhttp3.d0 intercept(@androidx.annotation.NonNull okhttp3.w.a r8) throws java.io.IOException {
        /*
            r7 = this;
            okhttp3.b0 r0 = r8.m()
            okhttp3.v r1 = r0.k()
            java.lang.String r2 = "query-params-required"
            java.lang.String r3 = r0.c(r2)
            java.lang.String r4 = "false"
            java.lang.String r5 = "token-required"
            r6 = 0
            if (r3 == 0) goto L_0x001b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x00e7
        L_0x001b:
            java.lang.String r3 = r0.c(r5)
            if (r3 == 0) goto L_0x0027
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x002d
        L_0x0027:
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r6 = r3.getToken()
        L_0x002d:
            okhttp3.v$a r1 = r1.s()
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.m()
            java.lang.String r4 = "appName"
            okhttp3.v$a r1 = r1.g(r4, r3)
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.d()
            java.lang.String r4 = "appVer"
            okhttp3.v$a r1 = r1.g(r4, r3)
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.g()
            java.lang.String r4 = "netType"
            okhttp3.v$a r1 = r1.g(r4, r3)
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.c()
            java.lang.String r4 = "termID"
            okhttp3.v$a r1 = r1.g(r4, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Android "
            r3.append(r4)
            java.lang.String r4 = android.os.Build.VERSION.RELEASE
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "ospf"
            okhttp3.v$a r1 = r1.g(r4, r3)
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.k()
            if (r3 != 0) goto L_0x0085
            java.lang.String r3 = "TPLINK"
            goto L_0x008b
        L_0x0085:
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.k()
        L_0x008b:
            java.lang.String r4 = "brand"
            okhttp3.v$a r1 = r1.g(r4, r3)
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.getLocale()
            if (r3 != 0) goto L_0x00a1
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r3 = r3.toString()
        L_0x00a1:
            java.lang.String r4 = "locale"
            r1.g(r4, r3)
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.getModel()
            if (r3 == 0) goto L_0x00b9
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.getModel()
            java.lang.String r4 = "model"
            r1.g(r4, r3)
        L_0x00b9:
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.l()
            if (r3 == 0) goto L_0x00cc
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.l()
            java.lang.String r4 = "termName"
            r1.g(r4, r3)
        L_0x00cc:
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.n()
            if (r3 == 0) goto L_0x00df
            com.tplink.cloud.https.u$a r3 = r7.f45962a
            java.lang.String r3 = r3.n()
            java.lang.String r4 = "termMeta"
            r1.g(r4, r3)
        L_0x00df:
            if (r6 == 0) goto L_0x00e6
            java.lang.String r3 = "token"
            r1.g(r3, r6)
        L_0x00e6:
            r6 = r1
        L_0x00e7:
            okhttp3.b0$a r1 = r0.h()
            if (r6 == 0) goto L_0x00f4
            okhttp3.v r3 = r6.h()
            r1.s(r3)
        L_0x00f4:
            r1.n(r5)
            r1.n(r2)
            java.lang.String r2 = "Content-Type"
            java.lang.String r0 = r0.c(r2)
            if (r0 != 0) goto L_0x0107
            java.lang.String r0 = "application/json;charset=UTF-8"
            r1.a(r2, r0)
        L_0x0107:
            okhttp3.b0 r0 = r1.b()
            okhttp3.d0 r8 = r8.c(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.cloud.https.q.intercept(okhttp3.w$a):okhttp3.d0");
    }
}
