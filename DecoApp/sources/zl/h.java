package zl;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private String f98615a;

    /* renamed from: b  reason: collision with root package name */
    private String f98616b;

    /* renamed from: c  reason: collision with root package name */
    private e f98617c;

    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0198, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x01a1, code lost:
        throw r9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public h(byte[] r8, byte r9, javax.security.auth.kerberos.KerberosKey[] r10) throws jcifs.pac.PACDecodingException {
        /*
            r7 = this;
            java.lang.Class<org.bouncycastle.asn1.z2> r9 = org.bouncycastle.asn1.z2.class
            r7.<init>()
            int r0 = r8.length
            if (r0 <= 0) goto L_0x01ab
            org.bouncycastle.asn1.s r0 = new org.bouncycastle.asn1.s     // Catch:{ IOException -> 0x01a2 }
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch:{ IOException -> 0x01a2 }
            r1.<init>(r8)     // Catch:{ IOException -> 0x01a2 }
            r0.<init>((java.io.InputStream) r1)     // Catch:{ IOException -> 0x01a2 }
            org.bouncycastle.asn1.c0 r8 = yl.a.c(r9, r0)     // Catch:{ all -> 0x0196 }
            org.bouncycastle.asn1.z2 r8 = (org.bouncycastle.asn1.z2) r8     // Catch:{ all -> 0x0196 }
            r0.close()     // Catch:{ IOException -> 0x01a2 }
            java.util.Enumeration r8 = r8.d0()
        L_0x001f:
            boolean r0 = r8.hasMoreElements()
            if (r0 == 0) goto L_0x0195
            java.lang.Class<org.bouncycastle.asn1.n0> r0 = org.bouncycastle.asn1.n0.class
            java.lang.Object r0 = yl.a.b(r0, r8)
            org.bouncycastle.asn1.n0 r0 = (org.bouncycastle.asn1.n0) r0
            int r1 = r0.n()
            java.lang.Class<org.bouncycastle.asn1.t> r2 = org.bouncycastle.asn1.t.class
            if (r1 == 0) goto L_0x0165
            java.lang.Class<org.bouncycastle.asn1.y1> r3 = org.bouncycastle.asn1.y1.class
            r4 = 1
            if (r1 == r4) goto L_0x0157
            r5 = 2
            java.lang.Class<org.bouncycastle.asn1.n2> r6 = org.bouncycastle.asn1.n2.class
            if (r1 == r5) goto L_0x0111
            r3 = 3
            if (r1 != r3) goto L_0x00f6
            org.bouncycastle.asn1.c0 r0 = yl.a.d(r9, r0)
            org.bouncycastle.asn1.z2 r0 = (org.bouncycastle.asn1.z2) r0
            r1 = 0
            org.bouncycastle.asn1.c0 r3 = yl.a.e(r6, r0, r1)
            org.bouncycastle.asn1.n0 r3 = (org.bouncycastle.asn1.n0) r3
            org.bouncycastle.asn1.c0 r2 = yl.a.d(r2, r3)
            org.bouncycastle.asn1.t r2 = (org.bouncycastle.asn1.t) r2
            org.bouncycastle.asn1.c0 r0 = yl.a.e(r6, r0, r5)
            org.bouncycastle.asn1.n0 r0 = (org.bouncycastle.asn1.n0) r0
            java.lang.Class<org.bouncycastle.asn1.f2> r3 = org.bouncycastle.asn1.f2.class
            org.bouncycastle.asn1.c0 r0 = yl.a.d(r3, r0)
            org.bouncycastle.asn1.f2 r0 = (org.bouncycastle.asn1.f2) r0
            byte[] r0 = r0.b0()
            if (r10 != 0) goto L_0x007c
            zl.d r10 = new zl.d     // Catch:{ LoginException -> 0x0073 }
            r10.<init>()     // Catch:{ LoginException -> 0x0073 }
            javax.security.auth.kerberos.KerberosKey[] r10 = r10.b()     // Catch:{ LoginException -> 0x0073 }
            goto L_0x007c
        L_0x0073:
            r8 = move-exception
            jcifs.pac.PACDecodingException r9 = new jcifs.pac.PACDecodingException
            java.lang.String r10 = "Login failure"
            r9.<init>(r10, r8)
            throw r9
        L_0x007c:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            int r4 = r10.length
        L_0x0082:
            if (r1 >= r4) goto L_0x0094
            r5 = r10[r1]
            int r6 = r5.getKeyType()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r3.put(r6, r5)
            int r1 = r1 + 1
            goto L_0x0082
        L_0x0094:
            java.math.BigInteger r1 = r2.c0()
            int r1 = r1.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r3.get(r1)
            javax.security.auth.kerberos.KerberosKey r1 = (javax.security.auth.kerberos.KerberosKey) r1
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L_0x00db
            if (r1 == 0) goto L_0x00db
            int r2 = r1.getKeyType()     // Catch:{ GeneralSecurityException -> 0x00bf }
            byte[] r0 = zl.e.a(r0, r1, r2)     // Catch:{ GeneralSecurityException -> 0x00bf }
            zl.e r2 = new zl.e     // Catch:{ GeneralSecurityException -> 0x00bf }
            r2.<init>(r0, r3)     // Catch:{ GeneralSecurityException -> 0x00bf }
            r7.f98617c = r2     // Catch:{ GeneralSecurityException -> 0x00bf }
            goto L_0x001f
        L_0x00bf:
            r8 = move-exception
            jcifs.pac.PACDecodingException r9 = new jcifs.pac.PACDecodingException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r0 = "Decryption failed "
            r10.append(r0)
            int r0 = r1.getKeyType()
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10, r8)
            throw r9
        L_0x00db:
            jcifs.pac.PACDecodingException r8 = new jcifs.pac.PACDecodingException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Kerberos key not found for eType "
            r9.append(r10)
            java.math.BigInteger r10 = r2.c0()
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>((java.lang.String) r9)
            throw r8
        L_0x00f6:
            jcifs.pac.PACDecodingException r8 = new jcifs.pac.PACDecodingException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Unrecognized field "
            r9.append(r10)
            int r10 = r0.n()
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>((java.lang.String) r9)
            throw r8
        L_0x0111:
            org.bouncycastle.asn1.c0 r0 = yl.a.d(r9, r0)
            org.bouncycastle.asn1.z2 r0 = (org.bouncycastle.asn1.z2) r0
            org.bouncycastle.asn1.c0 r0 = yl.a.e(r6, r0, r4)
            org.bouncycastle.asn1.n0 r0 = (org.bouncycastle.asn1.n0) r0
            org.bouncycastle.asn1.c0 r0 = yl.a.d(r9, r0)
            org.bouncycastle.asn1.z2 r0 = (org.bouncycastle.asn1.z2) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.Enumeration r0 = r0.d0()
        L_0x012c:
            boolean r2 = r0.hasMoreElements()
            if (r2 == 0) goto L_0x014f
            java.lang.Object r2 = r0.nextElement()
            java.lang.Object r2 = yl.a.a(r3, r2)
            org.bouncycastle.asn1.y1 r2 = (org.bouncycastle.asn1.y1) r2
            java.lang.String r2 = r2.getString()
            r1.append(r2)
            boolean r2 = r0.hasMoreElements()
            if (r2 == 0) goto L_0x012c
            r2 = 47
            r1.append(r2)
            goto L_0x012c
        L_0x014f:
            java.lang.String r0 = r1.toString()
            r7.f98615a = r0
            goto L_0x001f
        L_0x0157:
            org.bouncycastle.asn1.c0 r0 = yl.a.d(r3, r0)
            org.bouncycastle.asn1.y1 r0 = (org.bouncycastle.asn1.y1) r0
            java.lang.String r0 = r0.getString()
            r7.f98616b = r0
            goto L_0x001f
        L_0x0165:
            org.bouncycastle.asn1.c0 r0 = yl.a.d(r2, r0)
            org.bouncycastle.asn1.t r0 = (org.bouncycastle.asn1.t) r0
            java.math.BigInteger r1 = r0.c0()
            java.math.BigInteger r2 = new java.math.BigInteger
            java.lang.String r3 = "5"
            r2.<init>(r3)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x017e
            goto L_0x001f
        L_0x017e:
            jcifs.pac.PACDecodingException r8 = new jcifs.pac.PACDecodingException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Invalid kerberos version "
            r9.append(r10)
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            r8.<init>((java.lang.String) r9)
            throw r8
        L_0x0195:
            return
        L_0x0196:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x0198 }
        L_0x0198:
            r9 = move-exception
            r0.close()     // Catch:{ all -> 0x019d }
            goto L_0x01a1
        L_0x019d:
            r10 = move-exception
            r8.addSuppressed(r10)     // Catch:{ IOException -> 0x01a2 }
        L_0x01a1:
            throw r9     // Catch:{ IOException -> 0x01a2 }
        L_0x01a2:
            r8 = move-exception
            jcifs.pac.PACDecodingException r9 = new jcifs.pac.PACDecodingException
            java.lang.String r10 = "Malformed kerberos ticket"
            r9.<init>(r10, r8)
            throw r9
        L_0x01ab:
            jcifs.pac.PACDecodingException r8 = new jcifs.pac.PACDecodingException
            java.lang.String r9 = "Empty kerberos ticket"
            r8.<init>((java.lang.String) r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: zl.h.<init>(byte[], byte, javax.security.auth.kerberos.KerberosKey[]):void");
    }

    public e a() {
        return this.f98617c;
    }

    public String b() {
        return this.f98615a;
    }

    public String c() {
        return this.f98616b;
    }

    public String d() {
        return this.f98617c.g();
    }

    public String e() {
        return this.f98617c.h();
    }
}
