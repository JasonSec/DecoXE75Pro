package com.tplink.cloud.https;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.w;
import xd.a;

public class r implements w {

    /* renamed from: c  reason: collision with root package name */
    private static final String f45963c = "HmacSHA1";

    /* renamed from: d  reason: collision with root package name */
    private static final String f45964d = "Timestamp=%1$s, Nonce=%2$s, AccessKey=%3$s, Signature=%4$s";

    /* renamed from: e  reason: collision with root package name */
    public static final String f45965e = "X-Authorization";

    /* renamed from: f  reason: collision with root package name */
    public static final String f45966f = "Content-MD5";

    /* renamed from: g  reason: collision with root package name */
    private static final long f45967g = 9999999999L;

    /* renamed from: a  reason: collision with root package name */
    private final String f45968a;

    /* renamed from: b  reason: collision with root package name */
    private final String f45969b;

    public r(String str, String str2) {
        this.f45968a = str;
        this.f45969b = str2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0011, code lost:
        if (r3.length <= 0) goto L_0x0013;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String a(okhttp3.c0 r3) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            r2 = this;
            java.lang.String r0 = "{}"
            if (r3 == 0) goto L_0x0013
            okio.c r1 = new okio.c
            r1.<init>()
            r3.h(r1)
            byte[] r3 = r1.p2()
            int r1 = r3.length
            if (r1 > 0) goto L_0x0017
        L_0x0013:
            byte[] r3 = r0.getBytes()
        L_0x0017:
            byte[] r3 = xd.a.q(r3)
            java.lang.String r3 = xd.a.f(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.cloud.https.r.a(okhttp3.c0):java.lang.String");
    }

    private String b(String str, long j10, String str2, String str3) throws NoSuchAlgorithmException, InvalidKeyException {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(str);
            sb2.append("\n");
        }
        sb2.append(j10);
        sb2.append("\n");
        if (str2 != null) {
            sb2.append(str2);
            sb2.append("\n");
        }
        sb2.append(str3);
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f45969b.getBytes(), f45963c);
        Mac instance = Mac.getInstance(f45963c);
        instance.init(secretKeySpec);
        return a.x(instance.doFinal(sb2.toString().getBytes()));
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0063 A[Catch:{ InvalidKeyException | NoSuchAlgorithmException -> 0x008e }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b0  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public okhttp3.d0 intercept(okhttp3.w.a r13) throws java.io.IOException {
        /*
            r12 = this;
            okhttp3.b0 r0 = r13.m()
            java.lang.String r1 = "signature-required"
            java.lang.String r2 = r0.c(r1)
            java.lang.String r3 = "true"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x00c0
            r2 = 0
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch:{ NoSuchAlgorithmException -> 0x0099, InvalidKeyException -> 0x0097 }
            java.lang.String r3 = r3.toString()     // Catch:{ NoSuchAlgorithmException -> 0x0099, InvalidKeyException -> 0x0097 }
            okhttp3.v r4 = r0.k()     // Catch:{ NoSuchAlgorithmException -> 0x0099, InvalidKeyException -> 0x0097 }
            java.lang.String r9 = r4.h()     // Catch:{ NoSuchAlgorithmException -> 0x0099, InvalidKeyException -> 0x0097 }
            okhttp3.c0 r4 = r0.a()     // Catch:{ NoSuchAlgorithmException -> 0x0099, InvalidKeyException -> 0x0097 }
            if (r4 == 0) goto L_0x003b
            long r5 = r4.a()     // Catch:{ NoSuchAlgorithmException -> 0x0099, InvalidKeyException -> 0x0097 }
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 > 0) goto L_0x0034
            goto L_0x003b
        L_0x0034:
            java.lang.String r4 = r12.a(r4)     // Catch:{ NoSuchAlgorithmException -> 0x0099, InvalidKeyException -> 0x0097 }
            r11 = r2
            r10 = r4
            goto L_0x004d
        L_0x003b:
            java.lang.String r4 = "application/json"
            okhttp3.x r4 = okhttp3.x.d(r4)     // Catch:{ NoSuchAlgorithmException -> 0x0099, InvalidKeyException -> 0x0097 }
            java.lang.String r5 = "{}"
            okhttp3.c0 r4 = okhttp3.c0.d(r4, r5)     // Catch:{ NoSuchAlgorithmException -> 0x0099, InvalidKeyException -> 0x0097 }
            java.lang.String r5 = r12.a(r4)     // Catch:{ NoSuchAlgorithmException -> 0x0094, InvalidKeyException -> 0x0092 }
            r11 = r4
            r10 = r5
        L_0x004d:
            r6 = 9999999999(0x2540be3ff, double:4.940656458E-314)
            r4 = r12
            r5 = r10
            r8 = r3
            java.lang.String r4 = r4.b(r5, r6, r8, r9)     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            okhttp3.u r5 = r0.e()     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            okhttp3.u$a r2 = r5.i()     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            if (r10 == 0) goto L_0x0068
            java.lang.String r5 = "Content-MD5"
            r2.b(r5, r10)     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
        L_0x0068:
            java.lang.String r5 = "X-Authorization"
            java.lang.String r6 = "Timestamp=%1$s, Nonce=%2$s, AccessKey=%3$s, Signature=%4$s"
            r7 = 4
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            r8 = 9999999999(0x2540be3ff, double:4.940656458E-314)
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            r9 = 0
            r7[r9] = r8     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            r8 = 1
            r7[r8] = r3     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            java.lang.String r3 = r12.f45968a     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            r8 = 2
            r7[r8] = r3     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            r3 = 3
            r7[r3] = r4     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            java.lang.String r3 = java.lang.String.format(r6, r7)     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            r2.b(r5, r3)     // Catch:{ NoSuchAlgorithmException -> 0x0090, InvalidKeyException -> 0x008e }
            goto L_0x009e
        L_0x008e:
            r3 = move-exception
            goto L_0x009b
        L_0x0090:
            r3 = move-exception
            goto L_0x009b
        L_0x0092:
            r3 = move-exception
            goto L_0x0095
        L_0x0094:
            r3 = move-exception
        L_0x0095:
            r11 = r4
            goto L_0x009b
        L_0x0097:
            r3 = move-exception
            goto L_0x009a
        L_0x0099:
            r3 = move-exception
        L_0x009a:
            r11 = r2
        L_0x009b:
            r3.printStackTrace()
        L_0x009e:
            okhttp3.b0$a r3 = r0.h()
            if (r2 == 0) goto L_0x00ab
            okhttp3.u r2 = r2.h()
            r3.i(r2)
        L_0x00ab:
            r3.n(r1)
            if (r11 == 0) goto L_0x00b7
            java.lang.String r0 = r0.g()
            r3.j(r0, r11)
        L_0x00b7:
            okhttp3.b0 r0 = r3.b()
            okhttp3.d0 r13 = r13.c(r0)
            return r13
        L_0x00c0:
            okhttp3.d0 r13 = r13.c(r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.cloud.https.r.intercept(okhttp3.w$a):okhttp3.d0");
    }
}
