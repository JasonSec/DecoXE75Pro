package org.bouncycastle.cert.crmf.jcajce;

import java.io.IOException;
import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.cms.c;
import org.bouncycastle.jcajce.util.d;

class a {

    /* renamed from: b  reason: collision with root package name */
    protected static final Map f97869b;

    /* renamed from: c  reason: collision with root package name */
    protected static final Map f97870c;

    /* renamed from: d  reason: collision with root package name */
    protected static final Map f97871d;

    /* renamed from: e  reason: collision with root package name */
    protected static final Map f97872e;

    /* renamed from: f  reason: collision with root package name */
    protected static final Map f97873f;

    /* renamed from: a  reason: collision with root package name */
    private d f97874a;

    /* renamed from: org.bouncycastle.cert.crmf.jcajce.a$a  reason: collision with other inner class name */
    class C0614a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ org.bouncycastle.asn1.x509.b f97875a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Key f97876b;

        C0614a(org.bouncycastle.asn1.x509.b bVar, Key key) {
            this.f97875a = bVar;
            this.f97876b = key;
        }

        public Object a() throws CRMFException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
            Cipher c10 = a.this.c(this.f97875a.J());
            c0 c0Var = (c0) this.f97875a.Q();
            y J = this.f97875a.J();
            if (c0Var != null && !(c0Var instanceof u)) {
                try {
                    AlgorithmParameters b10 = a.this.b(this.f97875a.J());
                    org.bouncycastle.jcajce.util.a.b(b10, c0Var);
                    c10.init(2, this.f97876b, b10);
                } catch (IOException e10) {
                    throw new CRMFException("error decoding algorithm parameters.", e10);
                } catch (NoSuchAlgorithmException e11) {
                    if (J.T(c.f21800b) || J.T(c.f21804d) || J.T(c.f21808f) || J.T(c.f21810g) || J.T(c.f21812h)) {
                        c10.init(2, this.f97876b, new IvParameterSpec(z.Z(c0Var).b0()));
                    } else {
                        throw e11;
                    }
                }
            } else if (J.T(c.f21800b) || J.T(c.f21804d) || J.T(c.f21806e)) {
                c10.init(2, this.f97876b, new IvParameterSpec(new byte[8]));
            } else {
                c10.init(2, this.f97876b);
            }
            return c10;
        }
    }

    interface b {
        Object a() throws CRMFException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException;
    }

    static {
        HashMap hashMap = new HashMap();
        f97869b = hashMap;
        HashMap hashMap2 = new HashMap();
        f97870c = hashMap2;
        HashMap hashMap3 = new HashMap();
        f97871d = hashMap3;
        HashMap hashMap4 = new HashMap();
        f97872e = hashMap4;
        HashMap hashMap5 = new HashMap();
        f97873f = hashMap5;
        hashMap.put(s.B5, "DESEDE");
        hashMap.put(org.bouncycastle.asn1.nist.d.f96619y, "AES");
        hashMap.put(org.bouncycastle.asn1.nist.d.G, "AES");
        hashMap.put(org.bouncycastle.asn1.nist.d.O, "AES");
        hashMap2.put(c.f21800b, "DESEDE/CBC/PKCS5Padding");
        hashMap2.put(c.f21808f, "AES/CBC/PKCS5Padding");
        hashMap2.put(c.f21810g, "AES/CBC/PKCS5Padding");
        hashMap2.put(c.f21812h, "AES/CBC/PKCS5Padding");
        y yVar = s.Z4;
        hashMap2.put(new y(yVar.d0()), "RSA/ECB/PKCS1Padding");
        hashMap3.put(org.bouncycastle.asn1.oiw.b.f96700i, "SHA1");
        hashMap3.put(org.bouncycastle.asn1.nist.d.f96592f, "SHA224");
        hashMap3.put(org.bouncycastle.asn1.nist.d.f96586c, "SHA256");
        hashMap3.put(org.bouncycastle.asn1.nist.d.f96588d, "SHA384");
        hashMap3.put(org.bouncycastle.asn1.nist.d.f96590e, "SHA512");
        hashMap5.put(ln.a.f93012o, "HMACSHA1");
        hashMap5.put(s.J5, "HMACSHA1");
        hashMap5.put(s.K5, "HMACSHA224");
        hashMap5.put(s.L5, "HMACSHA256");
        hashMap5.put(s.N5, "HMACSHA384");
        hashMap5.put(s.O5, "HMACSHA512");
        hashMap4.put(yVar, "RSA");
        hashMap4.put(r.E9, "DSA");
    }

    a(d dVar) {
        this.f97874a = dVar;
    }

    static Object i(b bVar) throws CRMFException {
        try {
            return bVar.a();
        } catch (NoSuchAlgorithmException e10) {
            throw new CRMFException("can't find algorithm.", e10);
        } catch (InvalidKeyException e11) {
            throw new CRMFException("key invalid in message.", e11);
        } catch (NoSuchProviderException e12) {
            throw new CRMFException("can't find provider.", e12);
        } catch (NoSuchPaddingException e13) {
            throw new CRMFException("required padding not supported.", e13);
        } catch (InvalidAlgorithmParameterException e14) {
            throw new CRMFException("algorithm parameters invalid.", e14);
        } catch (InvalidParameterSpecException e15) {
            throw new CRMFException("MAC algorithm parameter spec invalid.", e15);
        }
    }

    /* access modifiers changed from: package-private */
    public AlgorithmParameterGenerator a(y yVar) throws GeneralSecurityException {
        String str = (String) f97869b.get(yVar);
        if (str != null) {
            try {
                return this.f97874a.j(str);
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return this.f97874a.j(yVar.d0());
    }

    /* access modifiers changed from: package-private */
    public AlgorithmParameters b(y yVar) throws NoSuchAlgorithmException, NoSuchProviderException {
        String str = (String) f97869b.get(yVar);
        if (str != null) {
            try {
                return this.f97874a.v(str);
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return this.f97874a.v(yVar.d0());
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.crypto.Cipher c(org.bouncycastle.asn1.y r4) throws org.bouncycastle.cert.crmf.CRMFException {
        /*
            r3 = this;
            java.util.Map r0 = f97870c     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.jcajce.util.d r1 = r3.f97874a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            javax.crypto.Cipher r4 = r1.e(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.jcajce.util.d r0 = r3.f97874a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            javax.crypto.Cipher r4 = r0.e(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.cert.crmf.CRMFException r0 = new org.bouncycastle.cert.crmf.CRMFException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot create cipher: "
            r1.append(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.a.c(org.bouncycastle.asn1.y):javax.crypto.Cipher");
    }

    /* access modifiers changed from: package-private */
    public Cipher d(Key key, org.bouncycastle.asn1.x509.b bVar) throws CRMFException {
        return (Cipher) i(new C0614a(bVar, key));
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.security.MessageDigest e(org.bouncycastle.asn1.y r4) throws org.bouncycastle.cert.crmf.CRMFException {
        /*
            r3 = this;
            java.util.Map r0 = f97871d     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.jcajce.util.d r1 = r3.f97874a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            java.security.MessageDigest r4 = r1.c(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.jcajce.util.d r0 = r3.f97874a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            java.security.MessageDigest r4 = r0.c(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.cert.crmf.CRMFException r0 = new org.bouncycastle.cert.crmf.CRMFException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot create cipher: "
            r1.append(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.a.e(org.bouncycastle.asn1.y):java.security.MessageDigest");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.security.KeyFactory f(org.bouncycastle.asn1.y r4) throws org.bouncycastle.cert.crmf.CRMFException {
        /*
            r3 = this;
            java.util.Map r0 = f97872e     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.jcajce.util.d r1 = r3.f97874a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            java.security.KeyFactory r4 = r1.b(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.jcajce.util.d r0 = r3.f97874a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            java.security.KeyFactory r4 = r0.b(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.cert.crmf.CRMFException r0 = new org.bouncycastle.cert.crmf.CRMFException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot create cipher: "
            r1.append(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.a.f(org.bouncycastle.asn1.y):java.security.KeyFactory");
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.crypto.KeyGenerator g(org.bouncycastle.asn1.y r4) throws org.bouncycastle.cert.crmf.CRMFException {
        /*
            r3 = this;
            java.util.Map r0 = f97869b     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.jcajce.util.d r1 = r3.f97874a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            javax.crypto.KeyGenerator r4 = r1.s(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.jcajce.util.d r0 = r3.f97874a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            javax.crypto.KeyGenerator r4 = r0.s(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.cert.crmf.CRMFException r0 = new org.bouncycastle.cert.crmf.CRMFException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot create key generator: "
            r1.append(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.a.g(org.bouncycastle.asn1.y):javax.crypto.KeyGenerator");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.crypto.Mac h(org.bouncycastle.asn1.y r4) throws org.bouncycastle.cert.crmf.CRMFException {
        /*
            r3 = this;
            java.util.Map r0 = f97873f     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.jcajce.util.d r1 = r3.f97874a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            javax.crypto.Mac r4 = r1.u(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.jcajce.util.d r0 = r3.f97874a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            javax.crypto.Mac r4 = r0.u(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.cert.crmf.CRMFException r0 = new org.bouncycastle.cert.crmf.CRMFException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot create mac: "
            r1.append(r2)
            java.lang.String r2 = r4.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.a.h(org.bouncycastle.asn1.y):javax.crypto.Mac");
    }

    /* access modifiers changed from: package-private */
    public AlgorithmParameters j(y yVar, SecretKey secretKey, SecureRandom secureRandom) throws CRMFException {
        try {
            AlgorithmParameterGenerator a10 = a(yVar);
            if (yVar.T(c.f21802c)) {
                byte[] bArr = new byte[8];
                secureRandom.nextBytes(bArr);
                a10.init(new RC2ParameterSpec(secretKey.getEncoded().length * 8, bArr), secureRandom);
            }
            return a10.generateParameters();
        } catch (InvalidAlgorithmParameterException e10) {
            throw new CRMFException("parameters generation error: " + e10, e10);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        } catch (GeneralSecurityException e11) {
            throw new CRMFException("exception creating algorithm parameter generator: " + e11, e11);
        }
    }

    /* access modifiers changed from: package-private */
    public org.bouncycastle.asn1.x509.b k(y yVar, AlgorithmParameters algorithmParameters) throws CRMFException {
        h hVar;
        if (algorithmParameters != null) {
            try {
                hVar = org.bouncycastle.jcajce.util.a.a(algorithmParameters);
            } catch (IOException e10) {
                throw new CRMFException("cannot encode parameters: " + e10.getMessage(), e10);
            }
        } else {
            hVar = d2.f96091b;
        }
        return new org.bouncycastle.asn1.x509.b(yVar, hVar);
    }

    /* access modifiers changed from: package-private */
    public PublicKey l(c1 c1Var) throws CRMFException {
        try {
            return f(c1Var.J().J()).generatePublic(new X509EncodedKeySpec(c1Var.getEncoded()));
        } catch (Exception e10) {
            throw new CRMFException("invalid key: " + e10.getMessage(), e10);
        }
    }
}
