package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.util.encoders.c;

public class n {

    /* renamed from: a  reason: collision with root package name */
    private final String f99742a;

    /* renamed from: b  reason: collision with root package name */
    private final String f99743b;

    /* renamed from: c  reason: collision with root package name */
    private final String f99744c;

    /* renamed from: d  reason: collision with root package name */
    private final String f99745d;

    n(String str) {
        this.f99742a = "-----BEGIN " + str + "-----";
        this.f99743b = "-----BEGIN X509 " + str + "-----";
        this.f99744c = "-----END " + str + "-----";
        this.f99745d = "-----END X509 " + str + "-----";
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0025 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String a(java.io.InputStream r5) throws java.io.IOException {
        /*
            r4 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
        L_0x0005:
            int r1 = r5.read()
            r2 = 13
            if (r1 == r2) goto L_0x001b
            r3 = 10
            if (r1 == r3) goto L_0x001b
            if (r1 < 0) goto L_0x001b
            if (r1 != r2) goto L_0x0016
            goto L_0x0005
        L_0x0016:
            char r1 = (char) r1
            r0.append(r1)
            goto L_0x0005
        L_0x001b:
            if (r1 < 0) goto L_0x0023
            int r2 = r0.length()
            if (r2 == 0) goto L_0x0005
        L_0x0023:
            if (r1 >= 0) goto L_0x0027
            r5 = 0
            return r5
        L_0x0027:
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.n.a(java.io.InputStream):java.lang.String");
    }

    /* access modifiers changed from: package-private */
    public f0 b(InputStream inputStream) throws IOException {
        String a10;
        StringBuffer stringBuffer = new StringBuffer();
        do {
            a10 = a(inputStream);
            if (a10 == null || a10.startsWith(this.f99742a) || a10.startsWith(this.f99743b)) {
            }
            a10 = a(inputStream);
            break;
        } while (a10.startsWith(this.f99743b));
        while (true) {
            String a11 = a(inputStream);
            if (a11 != null && !a11.startsWith(this.f99744c) && !a11.startsWith(this.f99745d)) {
                stringBuffer.append(a11);
            }
        }
        if (stringBuffer.length() == 0) {
            return null;
        }
        c0 r10 = new s(c.c(stringBuffer.toString())).r();
        if (r10 instanceof f0) {
            return (f0) r10;
        }
        throw new IOException("malformed PEM data encountered");
    }
}
