package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.util.HashSet;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.c1;
import org.bouncycastle.operator.f0;
import org.bouncycastle.operator.k;
import org.bouncycastle.util.o;

public abstract class y implements c1 {

    /* renamed from: h  reason: collision with root package name */
    private static final Set f22071h;

    /* renamed from: i  reason: collision with root package name */
    private static l0 f22072i = new a();

    /* renamed from: j  reason: collision with root package name */
    private static l0 f22073j = new b();

    /* renamed from: k  reason: collision with root package name */
    private static l0 f22074k = new o0();

    /* renamed from: c  reason: collision with root package name */
    private PrivateKey f22075c;

    /* renamed from: d  reason: collision with root package name */
    protected c f22076d;

    /* renamed from: e  reason: collision with root package name */
    protected c f22077e;

    /* renamed from: f  reason: collision with root package name */
    private f0 f22078f = new k();

    /* renamed from: g  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b f22079g = null;

    static class a implements l0 {
        a() {
        }

        public byte[] a(org.bouncycastle.asn1.x509.b bVar, int i10, byte[] bArr) {
            try {
                return new fn.a(new org.bouncycastle.asn1.x509.b(bVar.J(), d2.f96091b), bArr, o.k(i10)).G(j.f96487a);
            } catch (IOException e10) {
                throw new IllegalStateException("Unable to create KDF material: " + e10);
            }
        }
    }

    static class b implements l0 {
        b() {
        }

        public byte[] a(org.bouncycastle.asn1.x509.b bVar, int i10, byte[] bArr) {
            return bArr;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f22071h = hashSet;
        hashSet.add(r.H9);
        hashSet.add(r.J9);
    }

    public y(PrivateKey privateKey) {
        c cVar = new c(new b());
        this.f22076d = cVar;
        this.f22077e = cVar;
        this.f22075c = a.a(privateKey);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: byte[]} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.security.spec.AlgorithmParameterSpec] */
    /* JADX WARNING: type inference failed for: r2v10 */
    /* JADX WARNING: type inference failed for: r2v11 */
    /* JADX WARNING: type inference failed for: r2v12 */
    /* JADX WARNING: type inference failed for: r2v13 */
    /* JADX WARNING: type inference failed for: r2v16 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private javax.crypto.SecretKey g(org.bouncycastle.asn1.x509.b r6, org.bouncycastle.asn1.x509.b r7, java.security.PublicKey r8, org.bouncycastle.asn1.z r9, java.security.PrivateKey r10, org.bouncycastle.cms.jcajce.l0 r11) throws org.bouncycastle.cms.CMSException, java.security.GeneralSecurityException, java.io.IOException {
        /*
            r5 = this;
            java.security.PrivateKey r10 = org.bouncycastle.cms.jcajce.a.a(r10)
            org.bouncycastle.asn1.y r0 = r6.J()
            boolean r0 = org.bouncycastle.cms.jcajce.a.i(r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0082
            byte[] r9 = r9.b0()
            fn.b r9 = fn.b.L(r9)
            org.bouncycastle.asn1.x509.c1 r0 = new org.bouncycastle.asn1.x509.c1
            org.bouncycastle.asn1.x509.b r3 = r5.f()
            org.bouncycastle.asn1.cms.h0 r4 = r9.K()
            org.bouncycastle.asn1.u1 r4 = r4.Q()
            byte[] r4 = r4.Z()
            r0.<init>((org.bouncycastle.asn1.x509.b) r3, (byte[]) r4)
            java.security.spec.X509EncodedKeySpec r3 = new java.security.spec.X509EncodedKeySpec
            byte[] r0 = r0.getEncoded()
            r3.<init>(r0)
            org.bouncycastle.cms.jcajce.c r0 = r5.f22076d
            org.bouncycastle.asn1.y r4 = r6.J()
            java.security.KeyFactory r0 = r0.j(r4)
            java.security.PublicKey r0 = r0.generatePublic(r3)
            org.bouncycastle.cms.jcajce.c r3 = r5.f22076d
            org.bouncycastle.asn1.y r6 = r6.J()
            javax.crypto.KeyAgreement r6 = r3.i(r6)
            org.bouncycastle.asn1.z r3 = r9.J()
            if (r3 == 0) goto L_0x005c
            org.bouncycastle.asn1.z r9 = r9.J()
            byte[] r2 = r9.b0()
        L_0x005c:
            org.bouncycastle.cms.jcajce.l0 r9 = f22072i
            if (r11 != r9) goto L_0x006a
            org.bouncycastle.operator.f0 r11 = r5.f22078f
            int r11 = r11.b(r7)
            byte[] r2 = r9.a(r7, r11, r2)
        L_0x006a:
            org.bouncycastle.jcajce.spec.n r9 = new org.bouncycastle.jcajce.spec.n
            r9.<init>((java.security.PrivateKey) r10, (java.security.PublicKey) r0, (byte[]) r2)
            r6.init(r10, r9)
            r6.doPhase(r8, r1)
            org.bouncycastle.asn1.y r7 = r7.J()
            java.lang.String r7 = r7.d0()
            javax.crypto.SecretKey r6 = r6.generateSecret(r7)
            return r6
        L_0x0082:
            org.bouncycastle.cms.jcajce.c r0 = r5.f22076d
            org.bouncycastle.asn1.y r3 = r6.J()
            javax.crypto.KeyAgreement r0 = r0.i(r3)
            org.bouncycastle.asn1.y r3 = r6.J()
            boolean r3 = org.bouncycastle.cms.jcajce.a.g(r3)
            if (r3 == 0) goto L_0x00b6
            org.bouncycastle.operator.f0 r6 = r5.f22078f
            int r6 = r6.b(r7)
            if (r9 == 0) goto L_0x00ac
            byte[] r9 = r9.b0()
            byte[] r6 = r11.a(r7, r6, r9)
            org.bouncycastle.jcajce.spec.w r2 = new org.bouncycastle.jcajce.spec.w
            r2.<init>(r6)
            goto L_0x00e1
        L_0x00ac:
            byte[] r6 = r11.a(r7, r6, r2)
            org.bouncycastle.jcajce.spec.w r2 = new org.bouncycastle.jcajce.spec.w
            r2.<init>(r6)
            goto L_0x00e1
        L_0x00b6:
            org.bouncycastle.asn1.y r11 = r6.J()
            boolean r11 = org.bouncycastle.cms.jcajce.a.j(r11)
            if (r11 == 0) goto L_0x00cc
            if (r9 == 0) goto L_0x00e1
            org.bouncycastle.jcajce.spec.w r2 = new org.bouncycastle.jcajce.spec.w
            byte[] r6 = r9.b0()
            r2.<init>(r6)
            goto L_0x00e1
        L_0x00cc:
            org.bouncycastle.asn1.y r11 = r6.J()
            boolean r11 = org.bouncycastle.cms.jcajce.a.h(r11)
            if (r11 == 0) goto L_0x00f4
            if (r9 == 0) goto L_0x00e1
            org.bouncycastle.jcajce.spec.w r2 = new org.bouncycastle.jcajce.spec.w
            byte[] r6 = r9.b0()
            r2.<init>(r6)
        L_0x00e1:
            r0.init(r10, r2)
            r0.doPhase(r8, r1)
            org.bouncycastle.asn1.y r6 = r7.J()
            java.lang.String r6 = r6.d0()
            javax.crypto.SecretKey r6 = r0.generateSecret(r6)
            return r6
        L_0x00f4:
            org.bouncycastle.cms.CMSException r7 = new org.bouncycastle.cms.CMSException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Unknown key agreement algorithm: "
            r8.append(r9)
            org.bouncycastle.asn1.y r6 = r6.J()
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r7.<init>(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.y.g(org.bouncycastle.asn1.x509.b, org.bouncycastle.asn1.x509.b, java.security.PublicKey, org.bouncycastle.asn1.z, java.security.PrivateKey, org.bouncycastle.cms.jcajce.l0):javax.crypto.SecretKey");
    }

    public org.bouncycastle.asn1.x509.b f() {
        if (this.f22079g == null) {
            this.f22079g = u.K(this.f22075c.getEncoded()).S();
        }
        return this.f22079g;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0099, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x009a, code lost:
        r8 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00a5, code lost:
        if (f22071h.contains(r10.J()) != false) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00c0, code lost:
        return n(r0.J(), g(r10, r0, r12, r13, r9.f22075c, f22072i), r11.J(), r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00c1, code lost:
        if (r13 != null) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00dc, code lost:
        return n(r0.J(), g(r10, r0, r12, r13, r9.f22075c, f22073j), r11.J(), r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00de, code lost:
        throw r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00df, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00e7, code lost:
        throw new org.bouncycastle.cms.CMSException("originator key invalid.", r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00e8, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00f0, code lost:
        throw new org.bouncycastle.cms.CMSException("required padding not supported.", r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00f1, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00f9, code lost:
        throw new org.bouncycastle.cms.CMSException("originator key spec invalid.", r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00fa, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0102, code lost:
        throw new org.bouncycastle.cms.CMSException("key invalid in message.", r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0103, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x010b, code lost:
        throw new org.bouncycastle.cms.CMSException("can't find algorithm.", r10);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x00dd */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00df A[ExcHandler: Exception (r10v5 'e' java.lang.Exception A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00e8 A[ExcHandler: NoSuchPaddingException (r10v4 'e' javax.crypto.NoSuchPaddingException A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00f1 A[ExcHandler: InvalidKeySpecException (r10v3 'e' java.security.spec.InvalidKeySpecException A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0103 A[ExcHandler: NoSuchAlgorithmException (r10v1 'e' java.security.NoSuchAlgorithmException A[CUSTOM_DECLARE]), Splitter:B:0:0x0000] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.security.Key h(org.bouncycastle.asn1.x509.b r10, org.bouncycastle.asn1.x509.b r11, org.bouncycastle.asn1.x509.c1 r12, org.bouncycastle.asn1.z r13, byte[] r14) throws org.bouncycastle.cms.CMSException {
        /*
            r9 = this;
            org.bouncycastle.asn1.h r0 = r10.Q()     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.x509.b r0 = org.bouncycastle.asn1.x509.b.K(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            java.security.spec.X509EncodedKeySpec r1 = new java.security.spec.X509EncodedKeySpec     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            byte[] r2 = r12.getEncoded()     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            r1.<init>(r2)     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.cms.jcajce.c r2 = r9.f22076d     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.x509.b r12 = r12.J()     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r12 = r12.J()     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            java.security.KeyFactory r12 = r2.j(r12)     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            java.security.PublicKey r12 = r12.generatePublic(r1)     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            java.security.PrivateKey r6 = r9.f22075c     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.cms.jcajce.l0 r7 = f22074k     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            r1 = r9
            r2 = r10
            r3 = r0
            r4 = r12
            r5 = r13
            javax.crypto.SecretKey r1 = r1.g(r2, r3, r4, r5, r6, r7)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r2 = r0.J()     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r3 = org.bouncycastle.asn1.cryptopro.a.f96026d     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            boolean r2 = r2.T(r3)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            if (r2 != 0) goto L_0x0056
            org.bouncycastle.asn1.y r2 = r0.J()     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r3 = org.bouncycastle.asn1.cryptopro.a.f96027e     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            boolean r2 = r2.T(r3)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            if (r2 == 0) goto L_0x0049
            goto L_0x0056
        L_0x0049:
            org.bouncycastle.asn1.y r2 = r0.J()     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r3 = r11.J()     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            java.security.Key r10 = r9.n(r2, r1, r3, r14)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            return r10
        L_0x0056:
            org.bouncycastle.asn1.cryptopro.h r2 = org.bouncycastle.asn1.cryptopro.h.K(r14)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.h r3 = r0.Q()     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.cryptopro.i r3 = org.bouncycastle.asn1.cryptopro.i.K(r3)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.cms.jcajce.c r4 = r9.f22076d     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r5 = r0.J()     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            javax.crypto.Cipher r4 = r4.f(r5)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.jcajce.spec.k r5 = new org.bouncycastle.jcajce.spec.k     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r3 = r3.J()     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            byte[] r6 = r13.b0()     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            r5.<init>((org.bouncycastle.asn1.y) r3, (byte[]) r6)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            r3 = 4
            r4.init(r3, r1, r5)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            byte[] r1 = r2.J()     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            byte[] r2 = r2.L()     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            byte[] r1 = org.bouncycastle.util.a.B(r1, r2)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.cms.jcajce.c r2 = r9.f22076d     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r3 = r11.J()     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            java.lang.String r2 = r2.u(r3)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            r3 = 3
            java.security.Key r10 = r4.unwrap(r1, r2, r3)     // Catch:{ InvalidKeyException -> 0x0099, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            return r10
        L_0x0099:
            r1 = move-exception
            r8 = r1
            java.util.Set r1 = f22071h     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r2 = r10.J()     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            boolean r1 = r1.contains(r2)     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            if (r1 == 0) goto L_0x00c1
            java.security.PrivateKey r6 = r9.f22075c     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.cms.jcajce.l0 r7 = f22072i     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            r1 = r9
            r2 = r10
            r3 = r0
            r4 = r12
            r5 = r13
            javax.crypto.SecretKey r10 = r1.g(r2, r3, r4, r5, r6, r7)     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r12 = r0.J()     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r11 = r11.J()     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            java.security.Key r10 = r9.n(r12, r10, r11, r14)     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            return r10
        L_0x00c1:
            if (r13 == 0) goto L_0x00de
            java.security.PrivateKey r6 = r9.f22075c     // Catch:{ InvalidKeyException -> 0x00dd, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.cms.jcajce.l0 r7 = f22073j     // Catch:{ InvalidKeyException -> 0x00dd, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            r1 = r9
            r2 = r10
            r3 = r0
            r4 = r12
            r5 = r13
            javax.crypto.SecretKey r10 = r1.g(r2, r3, r4, r5, r6, r7)     // Catch:{ InvalidKeyException -> 0x00dd, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r12 = r0.J()     // Catch:{ InvalidKeyException -> 0x00dd, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            org.bouncycastle.asn1.y r11 = r11.J()     // Catch:{ InvalidKeyException -> 0x00dd, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            java.security.Key r10 = r9.n(r12, r10, r11, r14)     // Catch:{ InvalidKeyException -> 0x00dd, NoSuchAlgorithmException -> 0x0103, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
            return r10
        L_0x00dd:
            throw r8     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
        L_0x00de:
            throw r8     // Catch:{ NoSuchAlgorithmException -> 0x0103, InvalidKeyException -> 0x00fa, InvalidKeySpecException -> 0x00f1, NoSuchPaddingException -> 0x00e8, Exception -> 0x00df }
        L_0x00df:
            r10 = move-exception
            org.bouncycastle.cms.CMSException r11 = new org.bouncycastle.cms.CMSException
            java.lang.String r12 = "originator key invalid."
            r11.<init>(r12, r10)
            throw r11
        L_0x00e8:
            r10 = move-exception
            org.bouncycastle.cms.CMSException r11 = new org.bouncycastle.cms.CMSException
            java.lang.String r12 = "required padding not supported."
            r11.<init>(r12, r10)
            throw r11
        L_0x00f1:
            r10 = move-exception
            org.bouncycastle.cms.CMSException r11 = new org.bouncycastle.cms.CMSException
            java.lang.String r12 = "originator key spec invalid."
            r11.<init>(r12, r10)
            throw r11
        L_0x00fa:
            r10 = move-exception
            org.bouncycastle.cms.CMSException r11 = new org.bouncycastle.cms.CMSException
            java.lang.String r12 = "key invalid in message."
            r11.<init>(r12, r10)
            throw r11
        L_0x0103:
            r10 = move-exception
            org.bouncycastle.cms.CMSException r11 = new org.bouncycastle.cms.CMSException
            java.lang.String r12 = "can't find algorithm."
            r11.<init>(r12, r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.y.h(org.bouncycastle.asn1.x509.b, org.bouncycastle.asn1.x509.b, org.bouncycastle.asn1.x509.c1, org.bouncycastle.asn1.z, byte[]):java.security.Key");
    }

    public y i(String str) {
        this.f22077e = a.b(str);
        return this;
    }

    public y j(Provider provider) {
        this.f22077e = a.c(provider);
        return this;
    }

    public y k(org.bouncycastle.asn1.x509.b bVar) {
        this.f22079g = bVar;
        return this;
    }

    public y l(String str) {
        c cVar = new c(new m0(str));
        this.f22076d = cVar;
        this.f22077e = cVar;
        return this;
    }

    public y m(Provider provider) {
        c cVar = new c(new n0(provider));
        this.f22076d = cVar;
        this.f22077e = cVar;
        return this;
    }

    /* access modifiers changed from: protected */
    public Key n(org.bouncycastle.asn1.y yVar, SecretKey secretKey, org.bouncycastle.asn1.y yVar2, byte[] bArr) throws CMSException, InvalidKeyException, NoSuchAlgorithmException {
        Cipher f10 = this.f22076d.f(yVar);
        f10.init(4, secretKey);
        return f10.unwrap(bArr, this.f22076d.u(yVar2), 3);
    }
}
