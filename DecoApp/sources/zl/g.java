package zl;

import java.util.List;

public class g extends b {

    /* renamed from: a  reason: collision with root package name */
    private List<b> f98614a;

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0068, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0071, code lost:
        throw r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public g(byte[] r6, java.util.Map<java.lang.Integer, javax.security.auth.kerberos.KerberosKey> r7) throws jcifs.pac.PACDecodingException {
        /*
            r5 = this;
            java.lang.Class<org.bouncycastle.asn1.z2> r0 = org.bouncycastle.asn1.z2.class
            r5.<init>()
            org.bouncycastle.asn1.s r1 = new org.bouncycastle.asn1.s     // Catch:{ IOException -> 0x0072 }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ IOException -> 0x0072 }
            r2.<init>(r6)     // Catch:{ IOException -> 0x0072 }
            r1.<init>((java.io.InputStream) r2)     // Catch:{ IOException -> 0x0072 }
            org.bouncycastle.asn1.c0 r6 = yl.a.c(r0, r1)     // Catch:{ all -> 0x0066 }
            org.bouncycastle.asn1.z2 r6 = (org.bouncycastle.asn1.z2) r6     // Catch:{ all -> 0x0066 }
            r1.close()     // Catch:{ IOException -> 0x0072 }
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r5.f98614a = r1
            java.util.Enumeration r6 = r6.d0()
        L_0x0023:
            boolean r1 = r6.hasMoreElements()
            if (r1 == 0) goto L_0x0065
            java.lang.Object r1 = yl.a.b(r0, r6)
            org.bouncycastle.asn1.z2 r1 = (org.bouncycastle.asn1.z2) r1
            r2 = 0
            java.lang.Class<org.bouncycastle.asn1.n2> r3 = org.bouncycastle.asn1.n2.class
            org.bouncycastle.asn1.c0 r2 = yl.a.e(r3, r1, r2)
            org.bouncycastle.asn1.n0 r2 = (org.bouncycastle.asn1.n0) r2
            java.lang.Class<org.bouncycastle.asn1.t> r4 = org.bouncycastle.asn1.t.class
            org.bouncycastle.asn1.c0 r2 = yl.a.d(r4, r2)
            org.bouncycastle.asn1.t r2 = (org.bouncycastle.asn1.t) r2
            r4 = 1
            org.bouncycastle.asn1.c0 r1 = yl.a.e(r3, r1, r4)
            org.bouncycastle.asn1.n0 r1 = (org.bouncycastle.asn1.n0) r1
            java.lang.Class<org.bouncycastle.asn1.f2> r3 = org.bouncycastle.asn1.f2.class
            org.bouncycastle.asn1.c0 r1 = yl.a.d(r3, r1)
            org.bouncycastle.asn1.f2 r1 = (org.bouncycastle.asn1.f2) r1
            java.util.List<zl.b> r3 = r5.f98614a
            java.math.BigInteger r2 = r2.c0()
            int r2 = r2.intValue()
            byte[] r1 = r1.b0()
            java.util.List r1 = zl.b.a(r2, r1, r7)
            r3.addAll(r1)
            goto L_0x0023
        L_0x0065:
            return
        L_0x0066:
            r6 = move-exception
            throw r6     // Catch:{ all -> 0x0068 }
        L_0x0068:
            r7 = move-exception
            r1.close()     // Catch:{ all -> 0x006d }
            goto L_0x0071
        L_0x006d:
            r0 = move-exception
            r6.addSuppressed(r0)     // Catch:{ IOException -> 0x0072 }
        L_0x0071:
            throw r7     // Catch:{ IOException -> 0x0072 }
        L_0x0072:
            r6 = move-exception
            jcifs.pac.PACDecodingException r7 = new jcifs.pac.PACDecodingException
            java.lang.String r0 = "Malformed kerberos ticket"
            r7.<init>(r0, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: zl.g.<init>(byte[], java.util.Map):void");
    }

    public List<b> b() {
        return this.f98614a;
    }
}
