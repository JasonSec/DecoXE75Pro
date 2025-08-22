package com.tplink.nbu.https;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.u;
import okhttp3.w;
import okhttp3.x;
import xd.a;

public class y implements w {

    /* renamed from: d  reason: collision with root package name */
    private static final String f57432d = "HmacSHA1";

    /* renamed from: e  reason: collision with root package name */
    private static final String f57433e = "Id=%1$s,Timestamp=%2$s,AccessKey=%3$s,Signature=%4$s";

    /* renamed from: f  reason: collision with root package name */
    public static final String f57434f = "X-Authorization";

    /* renamed from: a  reason: collision with root package name */
    private AtomicInteger f57435a = new AtomicInteger(0);

    /* renamed from: b  reason: collision with root package name */
    private final String f57436b;

    /* renamed from: c  reason: collision with root package name */
    private final String f57437c;

    y(String str, String str2) {
        this.f57436b = str;
        this.f57437c = str2;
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.nbu.https.y.a(okhttp3.c0):java.lang.String");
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
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f57437c.getBytes(), f57432d);
        Mac instance = Mac.getInstance(f57432d);
        instance.init(secretKeySpec);
        return a.x(instance.doFinal(sb2.toString().getBytes()));
    }

    public d0 intercept(w.a aVar) throws IOException {
        String str;
        b0 m10 = aVar.m();
        String c10 = m10.c("nbu-signature-required");
        String g10 = m10.g();
        if (!ok.a.f87262g.equals(c10)) {
            return aVar.c(m10);
        }
        u.a aVar2 = null;
        try {
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            String valueOf = String.valueOf(this.f57435a.getAndAdd(1));
            String h10 = m10.k().h();
            c0 a10 = m10.a();
            if ("GET".equals(g10)) {
                str = a.f(a.q("".getBytes()));
            } else {
                if (a10 != null) {
                    if (a10.a() > 0) {
                        str = a(a10);
                    }
                }
                str = a(c0.d(x.d("application/json"), "{}"));
            }
            String b10 = b(str, currentTimeMillis, valueOf, h10);
            aVar2 = m10.e().i();
            aVar2.b("X-Authorization", String.format(f57433e, new Object[]{valueOf, Long.valueOf(currentTimeMillis), this.f57436b, b10}));
        } catch (InvalidKeyException | NoSuchAlgorithmException e10) {
            e10.printStackTrace();
        }
        b0.a h11 = m10.h();
        if (aVar2 != null) {
            h11.i(aVar2.h());
        }
        h11.n("nbu-signature-required");
        return aVar.c(h11.b());
    }
}
