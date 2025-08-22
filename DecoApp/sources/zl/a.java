package zl;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private byte f98591a;

    /* renamed from: b  reason: collision with root package name */
    private h f98592b;

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00c8, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d1, code lost:
        throw r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(byte[] r6, javax.security.auth.kerberos.KerberosKey[] r7) throws jcifs.pac.PACDecodingException {
        /*
            r5 = this;
            java.lang.String r0 = "Malformed Kerberos Ticket"
            r5.<init>()
            int r1 = r6.length
            if (r1 <= 0) goto L_0x00d9
            org.bouncycastle.asn1.s r1 = new org.bouncycastle.asn1.s     // Catch:{ IOException -> 0x00d2 }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ IOException -> 0x00d2 }
            r2.<init>(r6)     // Catch:{ IOException -> 0x00d2 }
            r1.<init>((java.io.InputStream) r2)     // Catch:{ IOException -> 0x00d2 }
            java.lang.Class<org.bouncycastle.asn1.z2> r6 = org.bouncycastle.asn1.z2.class
            org.bouncycastle.asn1.c0 r6 = yl.a.c(r6, r1)     // Catch:{ all -> 0x00c6 }
            org.bouncycastle.asn1.z2 r6 = (org.bouncycastle.asn1.z2) r6     // Catch:{ all -> 0x00c6 }
            r1.close()     // Catch:{ IOException -> 0x00d2 }
            java.util.Enumeration r6 = r6.d0()
        L_0x0021:
            boolean r1 = r6.hasMoreElements()
            if (r1 == 0) goto L_0x00c5
            java.lang.Class<org.bouncycastle.asn1.n0> r1 = org.bouncycastle.asn1.n0.class
            java.lang.Object r2 = r6.nextElement()
            java.lang.Object r1 = yl.a.a(r1, r2)
            org.bouncycastle.asn1.n0 r1 = (org.bouncycastle.asn1.n0) r1
            int r2 = r1.n()
            java.lang.Class<org.bouncycastle.asn1.t> r3 = org.bouncycastle.asn1.t.class
            if (r2 == 0) goto L_0x00a4
            r4 = 1
            if (r2 == r4) goto L_0x0084
            r3 = 2
            if (r2 == r3) goto L_0x0072
            r3 = 3
            if (r2 == r3) goto L_0x0050
            r1 = 4
            if (r2 != r1) goto L_0x0048
            goto L_0x0021
        L_0x0048:
            jcifs.pac.PACDecodingException r6 = new jcifs.pac.PACDecodingException
            java.lang.String r7 = "Invalid field in kerberos ticket"
            r6.<init>((java.lang.String) r7)
            throw r6
        L_0x0050:
            java.lang.Class<org.bouncycastle.asn1.s1> r2 = org.bouncycastle.asn1.s1.class
            org.bouncycastle.asn1.c0 r1 = yl.a.d(r2, r1)
            org.bouncycastle.asn1.s1 r1 = (org.bouncycastle.asn1.s1) r1
            boolean r2 = r1.h0()
            if (r2 == 0) goto L_0x006c
            zl.h r2 = new zl.h
            byte[] r1 = r1.a0()
            byte r3 = r5.f98591a
            r2.<init>(r1, r3, r7)
            r5.f98592b = r2
            goto L_0x0021
        L_0x006c:
            jcifs.pac.PACDecodingException r6 = new jcifs.pac.PACDecodingException
            r6.<init>((java.lang.String) r0)
            throw r6
        L_0x0072:
            java.lang.Class<org.bouncycastle.asn1.u1> r2 = org.bouncycastle.asn1.u1.class
            org.bouncycastle.asn1.c0 r1 = yl.a.d(r2, r1)
            org.bouncycastle.asn1.u1 r1 = (org.bouncycastle.asn1.u1) r1
            byte[] r1 = r1.Z()
            r2 = 0
            byte r1 = r1[r2]
            r5.f98591a = r1
            goto L_0x0021
        L_0x0084:
            org.bouncycastle.asn1.c0 r1 = yl.a.d(r3, r1)
            org.bouncycastle.asn1.t r1 = (org.bouncycastle.asn1.t) r1
            java.math.BigInteger r1 = r1.c0()
            java.math.BigInteger r2 = new java.math.BigInteger
            java.lang.String r3 = "14"
            r2.<init>(r3)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x009c
            goto L_0x0021
        L_0x009c:
            jcifs.pac.PACDecodingException r6 = new jcifs.pac.PACDecodingException
            java.lang.String r7 = "Invalid kerberos request"
            r6.<init>((java.lang.String) r7)
            throw r6
        L_0x00a4:
            org.bouncycastle.asn1.c0 r1 = yl.a.d(r3, r1)
            org.bouncycastle.asn1.t r1 = (org.bouncycastle.asn1.t) r1
            java.math.BigInteger r1 = r1.c0()
            java.math.BigInteger r2 = new java.math.BigInteger
            java.lang.String r3 = "5"
            r2.<init>(r3)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00bd
            goto L_0x0021
        L_0x00bd:
            jcifs.pac.PACDecodingException r6 = new jcifs.pac.PACDecodingException
            java.lang.String r7 = "Invalid kerberos version"
            r6.<init>((java.lang.String) r7)
            throw r6
        L_0x00c5:
            return
        L_0x00c6:
            r6 = move-exception
            throw r6     // Catch:{ all -> 0x00c8 }
        L_0x00c8:
            r7 = move-exception
            r1.close()     // Catch:{ all -> 0x00cd }
            goto L_0x00d1
        L_0x00cd:
            r1 = move-exception
            r6.addSuppressed(r1)     // Catch:{ IOException -> 0x00d2 }
        L_0x00d1:
            throw r7     // Catch:{ IOException -> 0x00d2 }
        L_0x00d2:
            r6 = move-exception
            jcifs.pac.PACDecodingException r7 = new jcifs.pac.PACDecodingException
            r7.<init>(r0, r6)
            throw r7
        L_0x00d9:
            jcifs.pac.PACDecodingException r6 = new jcifs.pac.PACDecodingException
            java.lang.String r7 = "Empty kerberos ApReq"
            r6.<init>((java.lang.String) r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: zl.a.<init>(byte[], javax.security.auth.kerberos.KerberosKey[]):void");
    }

    public byte a() {
        return this.f98591a;
    }

    public h b() {
        return this.f98592b;
    }
}
