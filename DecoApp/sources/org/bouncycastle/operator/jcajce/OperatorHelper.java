package org.bouncycastle.operator.jcajce;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.a0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jcajce.util.f;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.m;
import org.bouncycastle.util.j;

class OperatorHelper {

    /* renamed from: b  reason: collision with root package name */
    private static final Map f101063b;

    /* renamed from: c  reason: collision with root package name */
    private static final Map f101064c;

    /* renamed from: d  reason: collision with root package name */
    private static final Map f101065d;

    /* renamed from: e  reason: collision with root package name */
    private static final Map f101066e;

    /* renamed from: f  reason: collision with root package name */
    private static final Map f101067f;

    /* renamed from: g  reason: collision with root package name */
    private static m f101068g = new m();

    /* renamed from: a  reason: collision with root package name */
    private d f101069a;

    private static class OpCertificateException extends CertificateException {
        private Throwable cause;

        public OpCertificateException(String str, Throwable th2) {
            super(str);
            this.cause = th2;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f101063b = hashMap;
        HashMap hashMap2 = new HashMap();
        f101064c = hashMap2;
        HashMap hashMap3 = new HashMap();
        f101065d = hashMap3;
        HashMap hashMap4 = new HashMap();
        f101066e = hashMap4;
        HashMap hashMap5 = new HashMap();
        f101067f = hashMap5;
        hashMap.put(b.f96700i, "SHA1");
        hashMap.put(org.bouncycastle.asn1.nist.d.f96592f, "SHA224");
        hashMap.put(org.bouncycastle.asn1.nist.d.f96586c, "SHA256");
        hashMap.put(org.bouncycastle.asn1.nist.d.f96588d, "SHA384");
        hashMap.put(org.bouncycastle.asn1.nist.d.f96590e, "SHA512");
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97009c, "RIPEMD128");
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97008b, "RIPEMD160");
        hashMap.put(org.bouncycastle.asn1.teletrust.b.f97010d, "RIPEMD256");
        hashMap2.put(s.Z4, "RSA/ECB/PKCS1Padding");
        hashMap2.put(a.f96035m, "ECGOST3410");
        y yVar = s.W7;
        hashMap3.put(yVar, "DESEDEWrap");
        hashMap3.put(s.X7, "RC2Wrap");
        y yVar2 = org.bouncycastle.asn1.nist.d.B;
        hashMap3.put(yVar2, "AESWrap");
        y yVar3 = org.bouncycastle.asn1.nist.d.J;
        hashMap3.put(yVar3, "AESWrap");
        y yVar4 = org.bouncycastle.asn1.nist.d.R;
        hashMap3.put(yVar4, "AESWrap");
        y yVar5 = un.a.f98375d;
        hashMap3.put(yVar5, "CamelliaWrap");
        y yVar6 = un.a.f98376e;
        hashMap3.put(yVar6, "CamelliaWrap");
        y yVar7 = un.a.f98377f;
        hashMap3.put(yVar7, "CamelliaWrap");
        y yVar8 = qn.a.f98243d;
        hashMap3.put(yVar8, "SEEDWrap");
        y yVar9 = s.B5;
        hashMap3.put(yVar9, "DESede");
        hashMap5.put(yVar, j.g(192));
        hashMap5.put(yVar2, j.g(128));
        hashMap5.put(yVar3, j.g(192));
        hashMap5.put(yVar4, j.g(256));
        hashMap5.put(yVar5, j.g(128));
        hashMap5.put(yVar6, j.g(192));
        hashMap5.put(yVar7, j.g(256));
        hashMap5.put(yVar8, j.g(128));
        hashMap5.put(yVar9, j.g(192));
        hashMap4.put(org.bouncycastle.asn1.nist.d.f96617w, "AES");
        hashMap4.put(org.bouncycastle.asn1.nist.d.f96619y, "AES");
        hashMap4.put(org.bouncycastle.asn1.nist.d.G, "AES");
        hashMap4.put(org.bouncycastle.asn1.nist.d.O, "AES");
        hashMap4.put(yVar9, "DESede");
        hashMap4.put(s.C5, "RC2");
    }

    OperatorHelper(d dVar) {
        this.f101069a = dVar;
    }

    static String l(y yVar) {
        String a10 = f.a(yVar);
        int indexOf = a10.indexOf(45);
        if (indexOf <= 0 || a10.startsWith("SHA3")) {
            return a10;
        }
        return a10.substring(0, indexOf) + a10.substring(indexOf + 1);
    }

    private static String o(org.bouncycastle.asn1.x509.b bVar) {
        return f101068g.a(bVar);
    }

    private boolean q(f0 f0Var) throws GeneralSecurityException {
        if (f0Var == null || f0Var.size() == 0) {
            return false;
        }
        a0 K = a0.K(f0Var);
        if (!K.L().J().T(s.f96810g5) || !K.J().equals(org.bouncycastle.asn1.x509.b.K(K.L().Q()))) {
            return true;
        }
        return K.Q().intValue() != f(K.J()).getDigestLength();
    }

    public X509Certificate a(X509CertificateHolder x509CertificateHolder) throws CertificateException {
        try {
            return (X509Certificate) this.f101069a.l("X.509").generateCertificate(new ByteArrayInputStream(x509CertificateHolder.getEncoded()));
        } catch (IOException e10) {
            throw new OpCertificateException("cannot get encoded form of certificate: " + e10.getMessage(), e10);
        } catch (NoSuchProviderException e11) {
            throw new OpCertificateException("cannot find factory provider: " + e11.getMessage(), e11);
        }
    }

    public PublicKey b(c1 c1Var) throws OperatorCreationException {
        try {
            return this.f101069a.b(c1Var.J().J().d0()).generatePublic(new X509EncodedKeySpec(c1Var.getEncoded()));
        } catch (IOException e10) {
            throw new OperatorCreationException("cannot get encoded form of key: " + e10.getMessage(), e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new OperatorCreationException("cannot create key factory: " + e11.getMessage(), e11);
        } catch (NoSuchProviderException e12) {
            throw new OperatorCreationException("cannot find factory provider: " + e12.getMessage(), e12);
        } catch (InvalidKeySpecException e13) {
            throw new OperatorCreationException("cannot create key factory: " + e13.getMessage(), e13);
        }
    }

    /* access modifiers changed from: package-private */
    public AlgorithmParameters c(org.bouncycastle.asn1.x509.b bVar) throws OperatorCreationException {
        if (bVar.J().T(s.Z4)) {
            return null;
        }
        try {
            AlgorithmParameters v10 = this.f101069a.v(bVar.J().d0());
            try {
                v10.init(bVar.Q().o().getEncoded());
                return v10;
            } catch (IOException e10) {
                throw new OperatorCreationException("cannot initialise algorithm parameters: " + e10.getMessage(), e10);
            }
        } catch (NoSuchAlgorithmException unused) {
            return null;
        } catch (NoSuchProviderException e11) {
            throw new OperatorCreationException("cannot create algorithm parameters: " + e11.getMessage(), e11);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0032 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.crypto.Cipher d(org.bouncycastle.asn1.y r3, java.util.Map r4) throws org.bouncycastle.operator.OperatorCreationException {
        /*
            r2 = this;
            boolean r0 = r4.isEmpty()     // Catch:{ GeneralSecurityException -> 0x003d }
            if (r0 != 0) goto L_0x000d
            java.lang.Object r4 = r4.get(r3)     // Catch:{ GeneralSecurityException -> 0x003d }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ GeneralSecurityException -> 0x003d }
            goto L_0x000e
        L_0x000d:
            r4 = 0
        L_0x000e:
            if (r4 != 0) goto L_0x0018
            java.util.Map r4 = f101064c     // Catch:{ GeneralSecurityException -> 0x003d }
            java.lang.Object r4 = r4.get(r3)     // Catch:{ GeneralSecurityException -> 0x003d }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ GeneralSecurityException -> 0x003d }
        L_0x0018:
            if (r4 == 0) goto L_0x0032
            org.bouncycastle.jcajce.util.d r0 = r2.f101069a     // Catch:{ NoSuchAlgorithmException -> 0x0021 }
            javax.crypto.Cipher r3 = r0.e(r4)     // Catch:{ NoSuchAlgorithmException -> 0x0021 }
            return r3
        L_0x0021:
            java.lang.String r0 = "RSA/ECB/PKCS1Padding"
            boolean r4 = r4.equals(r0)     // Catch:{ GeneralSecurityException -> 0x003d }
            if (r4 == 0) goto L_0x0032
            org.bouncycastle.jcajce.util.d r4 = r2.f101069a     // Catch:{ NoSuchAlgorithmException -> 0x0032 }
            java.lang.String r0 = "RSA/NONE/PKCS1Padding"
            javax.crypto.Cipher r3 = r4.e(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0032 }
            return r3
        L_0x0032:
            org.bouncycastle.jcajce.util.d r4 = r2.f101069a     // Catch:{ GeneralSecurityException -> 0x003d }
            java.lang.String r3 = r3.d0()     // Catch:{ GeneralSecurityException -> 0x003d }
            javax.crypto.Cipher r3 = r4.e(r3)     // Catch:{ GeneralSecurityException -> 0x003d }
            return r3
        L_0x003d:
            r3 = move-exception
            org.bouncycastle.operator.OperatorCreationException r4 = new org.bouncycastle.operator.OperatorCreationException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "cannot create cipher: "
            r0.append(r1)
            java.lang.String r1 = r3.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.operator.jcajce.OperatorHelper.d(org.bouncycastle.asn1.y, java.util.Map):javax.crypto.Cipher");
    }

    /* access modifiers changed from: package-private */
    public Cipher e(y yVar) throws OperatorCreationException {
        try {
            return this.f101069a.e(yVar.d0());
        } catch (GeneralSecurityException e10) {
            throw new OperatorCreationException("cannot create cipher: " + e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public MessageDigest f(org.bouncycastle.asn1.x509.b bVar) throws GeneralSecurityException {
        d dVar;
        String a10;
        try {
            if (bVar.J().T(org.bouncycastle.asn1.nist.d.f96614t)) {
                dVar = this.f101069a;
                a10 = "SHAKE256-" + t.Z(bVar.Q()).c0();
            } else if (bVar.J().T(org.bouncycastle.asn1.nist.d.f96613s)) {
                dVar = this.f101069a;
                a10 = "SHAKE128-" + t.Z(bVar.Q()).c0();
            } else {
                dVar = this.f101069a;
                a10 = f.a(bVar.J());
            }
            return dVar.c(a10);
        } catch (NoSuchAlgorithmException e10) {
            Map map = f101063b;
            if (map.get(bVar.J()) != null) {
                return this.f101069a.c((String) map.get(bVar.J()));
            }
            throw e10;
        }
    }

    /* access modifiers changed from: package-private */
    public KeyAgreement g(y yVar) throws OperatorCreationException {
        try {
            return this.f101069a.g(yVar.d0());
        } catch (GeneralSecurityException e10) {
            throw new OperatorCreationException("cannot create key agreement: " + e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public KeyPairGenerator h(y yVar) throws CMSException {
        try {
            return this.f101069a.q(yVar.d0());
        } catch (GeneralSecurityException e10) {
            throw new CMSException("cannot create key agreement: " + e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public Signature i(org.bouncycastle.asn1.x509.b bVar) {
        try {
            String o10 = o(bVar);
            String str = "NONE" + o10.substring(o10.indexOf("WITH"));
            Signature a10 = this.f101069a.a(str);
            if (bVar.J().T(s.f96816i5)) {
                AlgorithmParameters v10 = this.f101069a.v(str);
                org.bouncycastle.jcajce.util.a.b(v10, bVar.Q());
                a10.setParameter((PSSParameterSpec) v10.getParameterSpec(PSSParameterSpec.class));
            }
            return a10;
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public Signature j(org.bouncycastle.asn1.x509.b bVar) throws GeneralSecurityException {
        Signature signature;
        String o10 = o(bVar);
        try {
            signature = this.f101069a.a(o10);
        } catch (NoSuchAlgorithmException e10) {
            if (o10.endsWith("WITHRSAANDMGF1")) {
                signature = this.f101069a.a(o10.substring(0, o10.indexOf(87)) + "WITHRSASSA-PSS");
            } else {
                throw e10;
            }
        }
        if (bVar.J().T(s.f96816i5)) {
            f0 a02 = f0.a0(bVar.Q());
            if (q(a02)) {
                try {
                    AlgorithmParameters v10 = this.f101069a.v("PSS");
                    v10.init(a02.getEncoded());
                    signature.setParameter(v10.getParameterSpec(PSSParameterSpec.class));
                } catch (IOException e11) {
                    throw new GeneralSecurityException("unable to process PSS parameters: " + e11.getMessage());
                }
            }
        }
        return signature;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0011 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.crypto.Cipher k(org.bouncycastle.asn1.y r4) throws org.bouncycastle.operator.OperatorCreationException {
        /*
            r3 = this;
            java.util.Map r0 = f101065d     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ GeneralSecurityException -> 0x001c }
            if (r0 == 0) goto L_0x0011
            org.bouncycastle.jcajce.util.d r1 = r3.f101069a     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            javax.crypto.Cipher r4 = r1.e(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0011 }
            return r4
        L_0x0011:
            org.bouncycastle.jcajce.util.d r0 = r3.f101069a     // Catch:{ GeneralSecurityException -> 0x001c }
            java.lang.String r4 = r4.d0()     // Catch:{ GeneralSecurityException -> 0x001c }
            javax.crypto.Cipher r4 = r0.e(r4)     // Catch:{ GeneralSecurityException -> 0x001c }
            return r4
        L_0x001c:
            r4 = move-exception
            org.bouncycastle.operator.OperatorCreationException r0 = new org.bouncycastle.operator.OperatorCreationException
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.operator.jcajce.OperatorHelper.k(org.bouncycastle.asn1.y):javax.crypto.Cipher");
    }

    /* access modifiers changed from: package-private */
    public String m(y yVar) {
        String str = (String) f101066e.get(yVar);
        return str != null ? str : yVar.d0();
    }

    /* access modifiers changed from: package-private */
    public int n(y yVar) {
        return ((Integer) f101067f.get(yVar)).intValue();
    }

    /* access modifiers changed from: package-private */
    public String p(y yVar) {
        return (String) f101065d.get(yVar);
    }
}
