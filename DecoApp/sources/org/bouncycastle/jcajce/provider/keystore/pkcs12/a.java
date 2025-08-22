package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.e1;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.i1;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.l2;
import org.bouncycastle.asn1.pkcs.b0;
import org.bouncycastle.asn1.pkcs.p;
import org.bouncycastle.asn1.pkcs.q;
import org.bouncycastle.asn1.pkcs.r;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.t;
import org.bouncycastle.asn1.t1;
import org.bouncycastle.asn1.x509.b1;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.z1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cms.a0;
import org.bouncycastle.crypto.n;
import org.bouncycastle.jcajce.PKCS12Key;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.j;

public class a extends KeyStoreSpi implements s, z1, to.a {

    /* renamed from: n  reason: collision with root package name */
    static final String f99209n = "org.bouncycastle.pkcs12.max_it_count";

    /* renamed from: o  reason: collision with root package name */
    private static final int f99210o = 20;

    /* renamed from: p  reason: collision with root package name */
    private static final int f99211p = 51200;

    /* renamed from: q  reason: collision with root package name */
    private static final g f99212q = new g();

    /* renamed from: r  reason: collision with root package name */
    static final int f99213r = 0;

    /* renamed from: s  reason: collision with root package name */
    static final int f99214s = 1;

    /* renamed from: t  reason: collision with root package name */
    static final int f99215t = 2;

    /* renamed from: u  reason: collision with root package name */
    static final int f99216u = 3;

    /* renamed from: v  reason: collision with root package name */
    static final int f99217v = 4;

    /* renamed from: w  reason: collision with root package name */
    static final int f99218w = 0;

    /* renamed from: x  reason: collision with root package name */
    static final int f99219x = 1;

    /* renamed from: y  reason: collision with root package name */
    static final int f99220y = 2;

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.jcajce.util.d f99221a = new org.bouncycastle.jcajce.util.b();

    /* renamed from: b  reason: collision with root package name */
    private h f99222b = new h();

    /* renamed from: c  reason: collision with root package name */
    private h f99223c = new h();

    /* renamed from: d  reason: collision with root package name */
    private h f99224d = new h();

    /* renamed from: e  reason: collision with root package name */
    private Hashtable f99225e = new Hashtable();

    /* renamed from: f  reason: collision with root package name */
    private Hashtable f99226f = new Hashtable();

    /* renamed from: g  reason: collision with root package name */
    protected SecureRandom f99227g = n.f();

    /* renamed from: h  reason: collision with root package name */
    private CertificateFactory f99228h;

    /* renamed from: i  reason: collision with root package name */
    private y f99229i;

    /* renamed from: j  reason: collision with root package name */
    private y f99230j;

    /* renamed from: k  reason: collision with root package name */
    private org.bouncycastle.asn1.x509.b f99231k = new org.bouncycastle.asn1.x509.b(org.bouncycastle.asn1.oiw.b.f96700i, d2.f96091b);

    /* renamed from: l  reason: collision with root package name */
    private int f99232l = 102400;

    /* renamed from: m  reason: collision with root package name */
    private int f99233m = 20;

    public static class b extends org.bouncycastle.jcajce.provider.keystore.util.a {
        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public b() {
            /*
                r4 = this;
                org.bouncycastle.jcajce.util.b r0 = new org.bouncycastle.jcajce.util.b
                r0.<init>()
                org.bouncycastle.jcajce.provider.keystore.pkcs12.a r1 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.a
                org.bouncycastle.jcajce.util.b r2 = new org.bouncycastle.jcajce.util.b
                r2.<init>()
                org.bouncycastle.asn1.y r3 = org.bouncycastle.asn1.pkcs.s.Q7
                r1.<init>(r2, r3, r3)
                r4.<init>(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.a.b.<init>():void");
        }
    }

    public static class c extends org.bouncycastle.jcajce.provider.keystore.util.a {
        public c() {
            super(new org.bouncycastle.jcajce.util.b(), new a(new org.bouncycastle.jcajce.util.b(), s.Q7, s.U7));
        }
    }

    private class d {

        /* renamed from: a  reason: collision with root package name */
        byte[] f99234a;

        d(PublicKey publicKey) {
            this.f99234a = a.this.f(publicKey).Q();
        }

        d(byte[] bArr) {
            this.f99234a = bArr;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            return org.bouncycastle.util.a.g(this.f99234a, ((d) obj).f99234a);
        }

        public int hashCode() {
            return org.bouncycastle.util.a.s0(this.f99234a);
        }
    }

    public static class e extends org.bouncycastle.jcajce.provider.keystore.util.a {
        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public e() {
            /*
                r4 = this;
                org.bouncycastle.jcajce.util.c r0 = new org.bouncycastle.jcajce.util.c
                r0.<init>()
                org.bouncycastle.jcajce.provider.keystore.pkcs12.a r1 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.a
                org.bouncycastle.jcajce.util.c r2 = new org.bouncycastle.jcajce.util.c
                r2.<init>()
                org.bouncycastle.asn1.y r3 = org.bouncycastle.asn1.pkcs.s.Q7
                r1.<init>(r2, r3, r3)
                r4.<init>(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.a.e.<init>():void");
        }
    }

    public static class f extends org.bouncycastle.jcajce.provider.keystore.util.a {
        public f() {
            super(new org.bouncycastle.jcajce.util.c(), new a(new org.bouncycastle.jcajce.util.c(), s.Q7, s.U7));
        }
    }

    private static class g {

        /* renamed from: a  reason: collision with root package name */
        private final Map f99236a;

        g() {
            HashMap hashMap = new HashMap();
            hashMap.put(new y(a0.f21711g), j.g(128));
            hashMap.put(s.B5, j.g(192));
            hashMap.put(org.bouncycastle.asn1.nist.d.f96619y, j.g(128));
            hashMap.put(org.bouncycastle.asn1.nist.d.G, j.g(192));
            hashMap.put(org.bouncycastle.asn1.nist.d.O, j.g(256));
            hashMap.put(un.a.f98372a, j.g(128));
            hashMap.put(un.a.f98373b, j.g(192));
            hashMap.put(un.a.f98374c, j.g(256));
            hashMap.put(org.bouncycastle.asn1.cryptopro.a.f96028f, j.g(256));
            this.f99236a = Collections.unmodifiableMap(hashMap);
        }

        public int a(org.bouncycastle.asn1.x509.b bVar) {
            Integer num = (Integer) this.f99236a.get(bVar.J());
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
    }

    private static class h {

        /* renamed from: a  reason: collision with root package name */
        private Hashtable f99237a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public Hashtable f99238b;

        private h() {
            this.f99237a = new Hashtable();
            this.f99238b = new Hashtable();
        }

        public Enumeration b() {
            return this.f99237a.elements();
        }

        public Object c(String str) {
            String str2 = (String) this.f99238b.get(str == null ? null : Strings.k(str));
            if (str2 == null) {
                return null;
            }
            return this.f99237a.get(str2);
        }

        public Enumeration d() {
            return this.f99237a.keys();
        }

        public void e(String str, Object obj) {
            String k10 = str == null ? null : Strings.k(str);
            String str2 = (String) this.f99238b.get(k10);
            if (str2 != null) {
                this.f99237a.remove(str2);
            }
            this.f99238b.put(k10, str);
            this.f99237a.put(str, obj);
        }

        public Object f(String str) {
            String str2 = (String) this.f99238b.remove(str == null ? null : Strings.k(str));
            if (str2 == null) {
                return null;
            }
            return this.f99237a.remove(str2);
        }

        public int g() {
            return this.f99237a.size();
        }
    }

    public a(org.bouncycastle.jcajce.util.d dVar, y yVar, y yVar2) {
        this.f99229i = yVar;
        this.f99230j = yVar2;
        try {
            this.f99228h = dVar.l("X.509");
        } catch (Exception e10) {
            throw new IllegalArgumentException("can't create cert factory - " + e10.toString());
        }
    }

    private byte[] c(y yVar, byte[] bArr, int i10, char[] cArr, boolean z10, byte[] bArr2) throws Exception {
        PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, i10);
        Mac u10 = this.f99221a.u(yVar.d0());
        u10.init(new PKCS12Key(cArr, z10), pBEParameterSpec);
        u10.update(bArr2);
        return u10.doFinal();
    }

    private Cipher d(int i10, char[] cArr, org.bouncycastle.asn1.x509.b bVar) throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, NoSuchProviderException {
        SecretKey secretKey;
        AlgorithmParameterSpec algorithmParameterSpec;
        p K = p.K(bVar.Q());
        q J = q.J(K.L().L());
        org.bouncycastle.asn1.x509.b K2 = org.bouncycastle.asn1.x509.b.K(K.J());
        SecretKeyFactory m10 = this.f99221a.m(K.L().J().d0());
        if (J.T()) {
            secretKey = m10.generateSecret(new PBEKeySpec(cArr, J.S(), l(J.K()), f99212q.a(K2)));
        } else {
            secretKey = m10.generateSecret(new org.bouncycastle.jcajce.spec.q(cArr, J.S(), l(J.K()), f99212q.a(K2), J.Q()));
        }
        Cipher e10 = this.f99221a.e(K.J().J().d0());
        org.bouncycastle.asn1.h L = K.J().L();
        if (L instanceof z) {
            algorithmParameterSpec = new IvParameterSpec(z.Z(L).b0());
        } else {
            org.bouncycastle.asn1.cryptopro.d L2 = org.bouncycastle.asn1.cryptopro.d.L(L);
            algorithmParameterSpec = new org.bouncycastle.jcajce.spec.j(L2.J(), L2.K());
        }
        e10.init(i10, secretKey, algorithmParameterSpec);
        return e10;
    }

    private b0 e(String str, Certificate certificate) throws CertificateEncodingException {
        org.bouncycastle.asn1.pkcs.d dVar = new org.bouncycastle.asn1.pkcs.d(s.f96844r6, new f2(certificate.getEncoded()));
        i iVar = new i();
        boolean z10 = false;
        if (certificate instanceof to.g) {
            to.g gVar = (to.g) certificate;
            y yVar = s.f96832n6;
            org.bouncycastle.asn1.c cVar = (org.bouncycastle.asn1.c) gVar.getBagAttribute(yVar);
            if ((cVar == null || !cVar.getString().equals(str)) && str != null) {
                gVar.setBagAttribute(yVar, new t1(str));
            }
            Enumeration bagAttributeKeys = gVar.getBagAttributeKeys();
            while (bagAttributeKeys.hasMoreElements()) {
                y yVar2 = (y) bagAttributeKeys.nextElement();
                if (!yVar2.T(s.f96835o6)) {
                    i iVar2 = new i();
                    iVar2.a(yVar2);
                    iVar2.a(new l2(gVar.getBagAttribute(yVar2)));
                    iVar.a(new j2(iVar2));
                    z10 = true;
                }
            }
        }
        if (!z10) {
            i iVar3 = new i();
            iVar3.a(s.f96832n6);
            iVar3.a(new l2((org.bouncycastle.asn1.h) new t1(str)));
            iVar.a(new j2(iVar3));
        }
        return new b0(s.I7, dVar.o(), new l2(iVar));
    }

    /* access modifiers changed from: private */
    public b1 f(PublicKey publicKey) {
        try {
            return new b1(i(c1.L(publicKey.getEncoded())));
        } catch (Exception unused) {
            throw new RuntimeException("error creating key");
        }
    }

    private void h(OutputStream outputStream, char[] cArr, boolean z10) throws IOException {
        String str;
        boolean z11;
        boolean z12;
        org.bouncycastle.asn1.pkcs.g gVar;
        OutputStream outputStream2 = outputStream;
        char[] cArr2 = cArr;
        int g10 = this.f99222b.g();
        String str2 = org.bouncycastle.asn1.j.f96489c;
        if (g10 == 0) {
            if (cArr2 == null) {
                Enumeration d10 = this.f99224d.d();
                i iVar = new i();
                while (d10.hasMoreElements()) {
                    try {
                        String str3 = (String) d10.nextElement();
                        iVar.a(e(str3, (Certificate) this.f99224d.c(str3)));
                    } catch (CertificateEncodingException e10) {
                        throw new IOException("Error encoding certificate: " + e10.toString());
                    }
                }
                y yVar = s.S5;
                if (z10) {
                    f2 f2Var = new f2(new j2(iVar).getEncoded());
                    new t(new org.bouncycastle.asn1.pkcs.g(yVar, new f2(new j2((org.bouncycastle.asn1.h) gVar).getEncoded())), (org.bouncycastle.asn1.pkcs.n) null).E(outputStream2, org.bouncycastle.asn1.j.f96487a);
                    return;
                }
                gVar = new org.bouncycastle.asn1.pkcs.g(yVar, new e1(new i1(iVar).getEncoded()));
                new t(new org.bouncycastle.asn1.pkcs.g(yVar, new e1(new i1((org.bouncycastle.asn1.h) gVar).getEncoded())), (org.bouncycastle.asn1.pkcs.n) null).E(outputStream2, str2);
                return;
            }
        } else if (cArr2 == null) {
            throw new NullPointerException("no password supplied for PKCS#12 KeyStore");
        }
        i iVar2 = new i();
        Enumeration d11 = this.f99222b.d();
        while (d11.hasMoreElements()) {
            byte[] bArr = new byte[20];
            this.f99227g.nextBytes(bArr);
            String str4 = (String) d11.nextElement();
            PrivateKey privateKey = (PrivateKey) this.f99222b.c(str4);
            r rVar = new r(bArr, f99211p);
            org.bouncycastle.asn1.pkcs.j jVar = new org.bouncycastle.asn1.pkcs.j(new org.bouncycastle.asn1.x509.b(this.f99229i, rVar.o()), m(this.f99229i.d0(), privateKey, rVar, cArr2));
            i iVar3 = new i();
            if (privateKey instanceof to.g) {
                to.g gVar2 = (to.g) privateKey;
                y yVar2 = s.f96832n6;
                org.bouncycastle.asn1.c cVar = (org.bouncycastle.asn1.c) gVar2.getBagAttribute(yVar2);
                if (cVar == null || !cVar.getString().equals(str4)) {
                    gVar2.setBagAttribute(yVar2, new t1(str4));
                }
                y yVar3 = s.f96835o6;
                if (gVar2.getBagAttribute(yVar3) == null) {
                    gVar2.setBagAttribute(yVar3, f(engineGetCertificate(str4).getPublicKey()));
                }
                Enumeration bagAttributeKeys = gVar2.getBagAttributeKeys();
                z12 = false;
                while (bagAttributeKeys.hasMoreElements()) {
                    y yVar4 = (y) bagAttributeKeys.nextElement();
                    i iVar4 = new i();
                    iVar4.a(yVar4);
                    iVar4.a(new l2(gVar2.getBagAttribute(yVar4)));
                    iVar3.a(new j2(iVar4));
                    z12 = true;
                }
            } else {
                z12 = false;
            }
            if (!z12) {
                i iVar5 = new i();
                Certificate engineGetCertificate = engineGetCertificate(str4);
                iVar5.a(s.f96835o6);
                iVar5.a(new l2((org.bouncycastle.asn1.h) f(engineGetCertificate.getPublicKey())));
                iVar3.a(new j2(iVar5));
                i iVar6 = new i();
                iVar6.a(s.f96832n6);
                iVar6.a(new l2((org.bouncycastle.asn1.h) new t1(str4)));
                iVar3.a(new j2(iVar6));
            }
            iVar2.a(new b0(s.H7, jVar.o(), new l2(iVar3)));
        }
        e1 e1Var = new e1(new j2(iVar2).G(org.bouncycastle.asn1.j.f96487a));
        byte[] bArr2 = new byte[20];
        this.f99227g.nextBytes(bArr2);
        i iVar7 = new i();
        org.bouncycastle.asn1.x509.b bVar = new org.bouncycastle.asn1.x509.b(this.f99230j, new r(bArr2, f99211p).o());
        Hashtable hashtable = new Hashtable();
        Enumeration d12 = this.f99222b.d();
        while (d12.hasMoreElements()) {
            try {
                String str5 = (String) d12.nextElement();
                Certificate engineGetCertificate2 = engineGetCertificate(str5);
                Enumeration enumeration = d12;
                org.bouncycastle.asn1.pkcs.d dVar = new org.bouncycastle.asn1.pkcs.d(s.f96844r6, new f2(engineGetCertificate2.getEncoded()));
                i iVar8 = new i();
                if (engineGetCertificate2 instanceof to.g) {
                    to.g gVar3 = (to.g) engineGetCertificate2;
                    y yVar5 = s.f96832n6;
                    org.bouncycastle.asn1.c cVar2 = (org.bouncycastle.asn1.c) gVar3.getBagAttribute(yVar5);
                    if (cVar2 == null || !cVar2.getString().equals(str5)) {
                        gVar3.setBagAttribute(yVar5, new t1(str5));
                    }
                    y yVar6 = s.f96835o6;
                    if (gVar3.getBagAttribute(yVar6) == null) {
                        gVar3.setBagAttribute(yVar6, f(engineGetCertificate2.getPublicKey()));
                    }
                    Enumeration bagAttributeKeys2 = gVar3.getBagAttributeKeys();
                    z11 = false;
                    while (bagAttributeKeys2.hasMoreElements()) {
                        y yVar7 = (y) bagAttributeKeys2.nextElement();
                        Enumeration enumeration2 = bagAttributeKeys2;
                        i iVar9 = new i();
                        iVar9.a(yVar7);
                        iVar9.a(new l2(gVar3.getBagAttribute(yVar7)));
                        iVar8.a(new j2(iVar9));
                        bagAttributeKeys2 = enumeration2;
                        str2 = str2;
                        z11 = true;
                    }
                    str = str2;
                } else {
                    str = str2;
                    z11 = false;
                }
                if (!z11) {
                    i iVar10 = new i();
                    iVar10.a(s.f96835o6);
                    iVar10.a(new l2((org.bouncycastle.asn1.h) f(engineGetCertificate2.getPublicKey())));
                    iVar8.a(new j2(iVar10));
                    i iVar11 = new i();
                    iVar11.a(s.f96832n6);
                    iVar11.a(new l2((org.bouncycastle.asn1.h) new t1(str5)));
                    iVar8.a(new j2(iVar11));
                }
                iVar7.a(new b0(s.I7, dVar.o(), new l2(iVar8)));
                hashtable.put(engineGetCertificate2, engineGetCertificate2);
                char[] cArr3 = cArr;
                d12 = enumeration;
                str2 = str;
            } catch (CertificateEncodingException e11) {
                throw new IOException("Error encoding certificate: " + e11.toString());
            }
        }
        String str6 = str2;
        Enumeration d13 = this.f99224d.d();
        while (d13.hasMoreElements()) {
            try {
                String str7 = (String) d13.nextElement();
                Certificate certificate = (Certificate) this.f99224d.c(str7);
                if (this.f99222b.c(str7) == null) {
                    iVar7.a(e(str7, certificate));
                    hashtable.put(certificate, certificate);
                }
            } catch (CertificateEncodingException e12) {
                throw new IOException("Error encoding certificate: " + e12.toString());
            }
        }
        Set j10 = j();
        Enumeration keys = this.f99225e.keys();
        while (keys.hasMoreElements()) {
            try {
                Certificate certificate2 = (Certificate) this.f99225e.get((d) keys.nextElement());
                if (j10.contains(certificate2)) {
                    if (hashtable.get(certificate2) == null) {
                        org.bouncycastle.asn1.pkcs.d dVar2 = new org.bouncycastle.asn1.pkcs.d(s.f96844r6, new f2(certificate2.getEncoded()));
                        i iVar12 = new i();
                        if (certificate2 instanceof to.g) {
                            to.g gVar4 = (to.g) certificate2;
                            Enumeration bagAttributeKeys3 = gVar4.getBagAttributeKeys();
                            while (bagAttributeKeys3.hasMoreElements()) {
                                y yVar8 = (y) bagAttributeKeys3.nextElement();
                                if (!yVar8.T(s.f96835o6)) {
                                    i iVar13 = new i();
                                    iVar13.a(yVar8);
                                    iVar13.a(new l2(gVar4.getBagAttribute(yVar8)));
                                    iVar12.a(new j2(iVar13));
                                    hashtable = hashtable;
                                }
                            }
                        }
                        Hashtable hashtable2 = hashtable;
                        iVar7.a(new b0(s.I7, dVar2.o(), new l2(iVar12)));
                        hashtable = hashtable2;
                    }
                }
            } catch (CertificateEncodingException e13) {
                throw new IOException("Error encoding certificate: " + e13.toString());
            }
        }
        byte[] g11 = g(true, bVar, cArr, false, new j2(iVar7).G(org.bouncycastle.asn1.j.f96487a));
        y yVar9 = s.S5;
        org.bouncycastle.asn1.pkcs.g gVar5 = new org.bouncycastle.asn1.pkcs.g(yVar9, new e1(new org.bouncycastle.asn1.pkcs.b(new org.bouncycastle.asn1.pkcs.g[]{new org.bouncycastle.asn1.pkcs.g(yVar9, e1Var), new org.bouncycastle.asn1.pkcs.g(s.X5, new org.bouncycastle.asn1.pkcs.i(yVar9, bVar, new e1(g11)).o())}).G(z10 ? org.bouncycastle.asn1.j.f96487a : str6)));
        byte[] bArr3 = new byte[this.f99233m];
        this.f99227g.nextBytes(bArr3);
        try {
            new t(gVar5, new org.bouncycastle.asn1.pkcs.n(new org.bouncycastle.asn1.x509.t(this.f99231k, c(this.f99231k.J(), bArr3, this.f99232l, cArr, false, ((z) gVar5.J()).b0())), bArr3, this.f99232l)).E(outputStream2, z10 ? org.bouncycastle.asn1.j.f96487a : str6);
        } catch (Exception e14) {
            throw new IOException("error constructing MAC: " + e14.toString());
        }
    }

    private static byte[] i(c1 c1Var) {
        org.bouncycastle.crypto.s c10 = org.bouncycastle.crypto.util.f.c();
        byte[] bArr = new byte[c10.e()];
        byte[] Z = c1Var.T().Z();
        c10.update(Z, 0, Z.length);
        c10.doFinal(bArr, 0);
        return bArr;
    }

    private Set j() {
        HashSet hashSet = new HashSet();
        Enumeration d10 = this.f99222b.d();
        while (d10.hasMoreElements()) {
            Certificate[] engineGetCertificateChain = engineGetCertificateChain((String) d10.nextElement());
            for (int i10 = 0; i10 != engineGetCertificateChain.length; i10++) {
                hashSet.add(engineGetCertificateChain[i10]);
            }
        }
        Enumeration d11 = this.f99224d.d();
        while (d11.hasMoreElements()) {
            hashSet.add(engineGetCertificate((String) d11.nextElement()));
        }
        return hashSet;
    }

    private int l(BigInteger bigInteger) {
        int intValue = bigInteger.intValue();
        if (intValue >= 0) {
            BigInteger a10 = org.bouncycastle.util.p.a(f99209n);
            if (a10 == null || a10.intValue() >= intValue) {
                return intValue;
            }
            throw new IllegalStateException("iteration count " + intValue + " greater than " + a10.intValue());
        }
        throw new IllegalStateException("negative iteration count found");
    }

    public void a(SecureRandom secureRandom) {
        this.f99227g = secureRandom;
    }

    public Enumeration engineAliases() {
        Hashtable hashtable = new Hashtable();
        Enumeration d10 = this.f99224d.d();
        while (d10.hasMoreElements()) {
            hashtable.put(d10.nextElement(), "cert");
        }
        Enumeration d11 = this.f99222b.d();
        while (d11.hasMoreElements()) {
            String str = (String) d11.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.keys();
    }

    public boolean engineContainsAlias(String str) {
        return (this.f99224d.c(str) == null && this.f99222b.c(str) == null) ? false : true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.security.cert.Certificate} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void engineDeleteEntry(java.lang.String r6) throws java.security.KeyStoreException {
        /*
            r5 = this;
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r0 = r5.f99222b
            java.lang.Object r0 = r0.f(r6)
            java.security.Key r0 = (java.security.Key) r0
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r1 = r5.f99224d
            java.lang.Object r1 = r1.f(r6)
            java.security.cert.Certificate r1 = (java.security.cert.Certificate) r1
            if (r1 == 0) goto L_0x0020
            java.util.Hashtable r2 = r5.f99225e
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$d r3 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.a$d
            java.security.PublicKey r4 = r1.getPublicKey()
            r3.<init>((java.security.PublicKey) r4)
            r2.remove(r3)
        L_0x0020:
            if (r0 == 0) goto L_0x0045
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r0 = r5.f99223c
            java.lang.Object r6 = r0.f(r6)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x0035
            java.util.Hashtable r0 = r5.f99226f
            java.lang.Object r6 = r0.remove(r6)
            r1 = r6
            java.security.cert.Certificate r1 = (java.security.cert.Certificate) r1
        L_0x0035:
            if (r1 == 0) goto L_0x0045
            java.util.Hashtable r6 = r5.f99225e
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$d r0 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.a$d
            java.security.PublicKey r1 = r1.getPublicKey()
            r0.<init>((java.security.PublicKey) r1)
            r6.remove(r0)
        L_0x0045:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.a.engineDeleteEntry(java.lang.String):void");
    }

    public Certificate engineGetCertificate(String str) {
        if (str != null) {
            Certificate certificate = (Certificate) this.f99224d.c(str);
            if (certificate != null) {
                return certificate;
            }
            String str2 = (String) this.f99223c.c(str);
            return (Certificate) (str2 != null ? this.f99226f.get(str2) : this.f99226f.get(str));
        }
        throw new IllegalArgumentException("null alias passed to getCertificate.");
    }

    public String engineGetCertificateAlias(Certificate certificate) {
        Enumeration b10 = this.f99224d.b();
        Enumeration d10 = this.f99224d.d();
        while (b10.hasMoreElements()) {
            String str = (String) d10.nextElement();
            if (((Certificate) b10.nextElement()).equals(certificate)) {
                return str;
            }
        }
        Enumeration elements = this.f99226f.elements();
        Enumeration keys = this.f99226f.keys();
        while (elements.hasMoreElements()) {
            String str2 = (String) keys.nextElement();
            if (((Certificate) elements.nextElement()).equals(certificate)) {
                return str2;
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0026, code lost:
        r3 = org.bouncycastle.asn1.x509.i.Q(org.bouncycastle.asn1.z.Z(r3).b0()).T();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.security.cert.Certificate[] engineGetCertificateChain(java.lang.String r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L_0x00a5
            boolean r0 = r8.engineIsKeyEntry(r9)
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            java.security.cert.Certificate r9 = r8.engineGetCertificate(r9)
            if (r9 == 0) goto L_0x00a4
            java.util.Vector r0 = new java.util.Vector
            r0.<init>()
        L_0x0015:
            if (r9 == 0) goto L_0x0090
            r2 = r9
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
            org.bouncycastle.asn1.y r3 = org.bouncycastle.asn1.x509.y.f97644v
            java.lang.String r3 = r3.d0()
            byte[] r3 = r2.getExtensionValue(r3)
            if (r3 == 0) goto L_0x0046
            org.bouncycastle.asn1.z r3 = org.bouncycastle.asn1.z.Z(r3)
            byte[] r3 = r3.b0()
            org.bouncycastle.asn1.x509.i r3 = org.bouncycastle.asn1.x509.i.Q(r3)
            byte[] r3 = r3.T()
            if (r3 == 0) goto L_0x0046
            java.util.Hashtable r4 = r8.f99225e
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$d r5 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.a$d
            r5.<init>((byte[]) r3)
            java.lang.Object r3 = r4.get(r5)
            java.security.cert.Certificate r3 = (java.security.cert.Certificate) r3
            goto L_0x0047
        L_0x0046:
            r3 = r1
        L_0x0047:
            if (r3 != 0) goto L_0x0081
            java.security.Principal r4 = r2.getIssuerDN()
            java.security.Principal r5 = r2.getSubjectDN()
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x0081
            java.util.Hashtable r5 = r8.f99225e
            java.util.Enumeration r5 = r5.keys()
        L_0x005d:
            boolean r6 = r5.hasMoreElements()
            if (r6 == 0) goto L_0x0081
            java.util.Hashtable r6 = r8.f99225e
            java.lang.Object r7 = r5.nextElement()
            java.lang.Object r6 = r6.get(r7)
            java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6
            java.security.Principal r7 = r6.getSubjectDN()
            boolean r7 = r7.equals(r4)
            if (r7 == 0) goto L_0x005d
            java.security.PublicKey r7 = r6.getPublicKey()     // Catch:{ Exception -> 0x005d }
            r2.verify(r7)     // Catch:{ Exception -> 0x005d }
            r3 = r6
        L_0x0081:
            boolean r2 = r0.contains(r9)
            if (r2 == 0) goto L_0x0089
        L_0x0087:
            r9 = r1
            goto L_0x0015
        L_0x0089:
            r0.addElement(r9)
            if (r3 == r9) goto L_0x0087
            r9 = r3
            goto L_0x0015
        L_0x0090:
            int r9 = r0.size()
            java.security.cert.Certificate[] r1 = new java.security.cert.Certificate[r9]
            r2 = 0
        L_0x0097:
            if (r2 == r9) goto L_0x00a4
            java.lang.Object r3 = r0.elementAt(r2)
            java.security.cert.Certificate r3 = (java.security.cert.Certificate) r3
            r1[r2] = r3
            int r2 = r2 + 1
            goto L_0x0097
        L_0x00a4:
            return r1
        L_0x00a5:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "null alias passed to getCertificateChain."
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.a.engineGetCertificateChain(java.lang.String):java.security.cert.Certificate[]");
    }

    public Date engineGetCreationDate(String str) {
        if (str == null) {
            throw new NullPointerException("alias == null");
        } else if (this.f99222b.c(str) == null && this.f99224d.c(str) == null) {
            return null;
        } else {
            return new Date();
        }
    }

    public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        if (str != null) {
            return (Key) this.f99222b.c(str);
        }
        throw new IllegalArgumentException("null alias passed to getKey.");
    }

    public boolean engineIsCertificateEntry(String str) {
        return this.f99224d.c(str) != null && this.f99222b.c(str) == null;
    }

    public boolean engineIsKeyEntry(String str) {
        return this.f99222b.c(str) != null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: org.bouncycastle.asn1.c0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: org.bouncycastle.asn1.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: org.bouncycastle.asn1.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v7, resolved type: org.bouncycastle.asn1.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v16, resolved type: org.bouncycastle.asn1.c0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v24, resolved type: org.bouncycastle.asn1.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v13, resolved type: org.bouncycastle.asn1.c0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v30, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v32, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v33, resolved type: org.bouncycastle.asn1.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v34, resolved type: org.bouncycastle.asn1.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v28, resolved type: org.bouncycastle.asn1.c0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v35, resolved type: org.bouncycastle.asn1.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v36, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v41, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v46, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v39, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v40, resolved type: org.bouncycastle.asn1.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v41, resolved type: org.bouncycastle.asn1.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v42, resolved type: org.bouncycastle.asn1.z} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v43, resolved type: org.bouncycastle.asn1.z} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0497  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x04b6  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0110  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void engineLoad(java.io.InputStream r23, char[] r24) throws java.io.IOException {
        /*
            r22 = this;
            r8 = r22
            r0 = r23
            r9 = r24
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream
            r1.<init>(r0)
            r0 = 10
            r1.mark(r0)
            int r0 = r1.read()
            if (r0 < 0) goto L_0x0628
            r2 = 48
            if (r0 != r2) goto L_0x0620
            r1.reset()
            org.bouncycastle.asn1.s r0 = new org.bouncycastle.asn1.s
            r0.<init>((java.io.InputStream) r1)
            org.bouncycastle.asn1.c0 r0 = r0.r()     // Catch:{ Exception -> 0x0615 }
            org.bouncycastle.asn1.pkcs.t r0 = org.bouncycastle.asn1.pkcs.t.K(r0)     // Catch:{ Exception -> 0x0615 }
            org.bouncycastle.asn1.pkcs.g r10 = r0.J()
            java.util.Vector r11 = new java.util.Vector
            r11.<init>()
            org.bouncycastle.asn1.pkcs.n r1 = r0.L()
            r12 = 1
            r13 = 0
            if (r1 == 0) goto L_0x00da
            if (r9 == 0) goto L_0x00d2
            org.bouncycastle.asn1.pkcs.n r0 = r0.L()
            org.bouncycastle.asn1.x509.t r14 = r0.L()
            org.bouncycastle.asn1.x509.b r1 = r14.J()
            r8.f99231k = r1
            byte[] r15 = r0.Q()
            java.math.BigInteger r0 = r0.K()
            int r0 = r8.l(r0)
            r8.f99232l = r0
            int r0 = r15.length
            r8.f99233m = r0
            org.bouncycastle.asn1.h r0 = r10.J()
            org.bouncycastle.asn1.z r0 = (org.bouncycastle.asn1.z) r0
            byte[] r0 = r0.b0()
            org.bouncycastle.asn1.x509.b r1 = r8.f99231k     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            org.bouncycastle.asn1.y r2 = r1.J()     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            int r4 = r8.f99232l     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            r6 = 0
            r1 = r22
            r3 = r15
            r5 = r24
            r7 = r0
            byte[] r1 = r1.c(r2, r3, r4, r5, r6, r7)     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            byte[] r14 = r14.K()     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            boolean r1 = org.bouncycastle.util.a.I(r1, r14)     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            if (r1 != 0) goto L_0x00f0
            int r1 = r9.length     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            java.lang.String r7 = "PKCS12 key store mac invalid - wrong password or corrupted file."
            if (r1 > 0) goto L_0x00ad
            org.bouncycastle.asn1.x509.b r1 = r8.f99231k     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            org.bouncycastle.asn1.y r2 = r1.J()     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            int r4 = r8.f99232l     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            r6 = 1
            r1 = r22
            r3 = r15
            r5 = r24
            r15 = r7
            r7 = r0
            byte[] r0 = r1.c(r2, r3, r4, r5, r6, r7)     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            boolean r0 = org.bouncycastle.util.a.I(r0, r14)     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            if (r0 == 0) goto L_0x00a7
            r0 = r12
            goto L_0x00f1
        L_0x00a7:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            r0.<init>(r15)     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            throw r0     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
        L_0x00ad:
            r15 = r7
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            r0.<init>(r15)     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
            throw r0     // Catch:{ IOException -> 0x00d0, Exception -> 0x00b4 }
        L_0x00b4:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "error constructing MAC: "
            r2.append(r3)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x00d0:
            r0 = move-exception
            throw r0
        L_0x00d2:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "no password supplied when one expected"
            r0.<init>(r1)
            throw r0
        L_0x00da:
            if (r9 == 0) goto L_0x00f0
            int r0 = r9.length
            if (r0 == 0) goto L_0x00f0
            java.lang.String r0 = "org.bouncycastle.pkcs12.ignore_useless_passwd"
            boolean r0 = org.bouncycastle.util.p.d(r0)
            if (r0 == 0) goto L_0x00e8
            goto L_0x00f0
        L_0x00e8:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "password supplied for keystore that does not require one"
            r0.<init>(r1)
            throw r0
        L_0x00f0:
            r0 = r13
        L_0x00f1:
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r1 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h
            r7 = 0
            r1.<init>()
            r8.f99222b = r1
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r1 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h
            r1.<init>()
            r8.f99223c = r1
            org.bouncycastle.asn1.y r1 = r10.K()
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.pkcs.s.S5
            boolean r1 = r1.T(r2)
            java.lang.String r14 = "unmarked"
            java.lang.String r15 = "attempt to add existing attribute with different value"
            if (r1 == 0) goto L_0x0497
            org.bouncycastle.asn1.h r1 = r10.J()
            org.bouncycastle.asn1.z r1 = org.bouncycastle.asn1.z.Z(r1)
            byte[] r1 = r1.b0()
            org.bouncycastle.asn1.pkcs.b r1 = org.bouncycastle.asn1.pkcs.b.L(r1)
            org.bouncycastle.asn1.pkcs.g[] r10 = r1.K()
            r6 = r13
            r16 = r6
        L_0x0127:
            int r1 = r10.length
            if (r6 == r1) goto L_0x0499
            r1 = r10[r6]
            org.bouncycastle.asn1.y r1 = r1.K()
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.pkcs.s.S5
            boolean r1 = r1.T(r2)
            if (r1 == 0) goto L_0x0261
            r1 = r10[r6]
            org.bouncycastle.asn1.h r1 = r1.J()
            org.bouncycastle.asn1.z r1 = org.bouncycastle.asn1.z.Z(r1)
            byte[] r1 = r1.b0()
            org.bouncycastle.asn1.f0 r1 = org.bouncycastle.asn1.f0.a0(r1)
            r2 = r13
        L_0x014b:
            int r3 = r1.size()
            if (r2 == r3) goto L_0x025c
            org.bouncycastle.asn1.h r3 = r1.c0(r2)
            org.bouncycastle.asn1.pkcs.b0 r3 = org.bouncycastle.asn1.pkcs.b0.Q(r3)
            org.bouncycastle.asn1.y r4 = r3.K()
            org.bouncycastle.asn1.y r5 = org.bouncycastle.asn1.pkcs.s.H7
            boolean r4 = r4.T(r5)
            if (r4 == 0) goto L_0x0222
            org.bouncycastle.asn1.h r4 = r3.L()
            org.bouncycastle.asn1.pkcs.j r4 = org.bouncycastle.asn1.pkcs.j.L(r4)
            org.bouncycastle.asn1.x509.b r5 = r4.K()
            byte[] r4 = r4.J()
            java.security.PrivateKey r4 = r8.k(r5, r4, r9, r0)
            org.bouncycastle.asn1.h0 r5 = r3.J()
            if (r5 == 0) goto L_0x01fa
            org.bouncycastle.asn1.h0 r3 = r3.J()
            java.util.Enumeration r3 = r3.c0()
            r5 = r7
            r17 = r5
        L_0x018a:
            boolean r18 = r3.hasMoreElements()
            if (r18 == 0) goto L_0x01fd
            java.lang.Object r18 = r3.nextElement()
            r7 = r18
            org.bouncycastle.asn1.f0 r7 = (org.bouncycastle.asn1.f0) r7
            org.bouncycastle.asn1.h r18 = r7.c0(r13)
            r13 = r18
            org.bouncycastle.asn1.y r13 = (org.bouncycastle.asn1.y) r13
            org.bouncycastle.asn1.h r7 = r7.c0(r12)
            org.bouncycastle.asn1.h0 r7 = (org.bouncycastle.asn1.h0) r7
            int r18 = r7.size()
            if (r18 <= 0) goto L_0x01d5
            r12 = 0
            org.bouncycastle.asn1.h r7 = r7.b0(r12)
            org.bouncycastle.asn1.c0 r7 = (org.bouncycastle.asn1.c0) r7
            boolean r12 = r4 instanceof to.g
            if (r12 == 0) goto L_0x01d6
            r12 = r4
            to.g r12 = (to.g) r12
            org.bouncycastle.asn1.h r20 = r12.getBagAttribute(r13)
            if (r20 == 0) goto L_0x01d1
            org.bouncycastle.asn1.c0 r12 = r20.o()
            boolean r12 = r12.T(r7)
            if (r12 == 0) goto L_0x01cb
            goto L_0x01d6
        L_0x01cb:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r15)
            throw r0
        L_0x01d1:
            r12.setBagAttribute(r13, r7)
            goto L_0x01d6
        L_0x01d5:
            r7 = 0
        L_0x01d6:
            org.bouncycastle.asn1.y r12 = org.bouncycastle.asn1.pkcs.s.f96832n6
            boolean r12 = r13.T(r12)
            if (r12 == 0) goto L_0x01ea
            org.bouncycastle.asn1.c r7 = (org.bouncycastle.asn1.c) r7
            java.lang.String r5 = r7.getString()
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r7 = r8.f99222b
            r7.e(r5, r4)
            goto L_0x01f6
        L_0x01ea:
            org.bouncycastle.asn1.y r12 = org.bouncycastle.asn1.pkcs.s.f96835o6
            boolean r12 = r13.T(r12)
            if (r12 == 0) goto L_0x01f6
            r17 = r7
            org.bouncycastle.asn1.z r17 = (org.bouncycastle.asn1.z) r17
        L_0x01f6:
            r7 = 0
            r12 = 1
            r13 = 0
            goto L_0x018a
        L_0x01fa:
            r5 = 0
            r17 = 0
        L_0x01fd:
            if (r17 == 0) goto L_0x021a
            java.lang.String r3 = new java.lang.String
            byte[] r7 = r17.b0()
            byte[] r7 = org.bouncycastle.util.encoders.h.h(r7)
            r3.<init>(r7)
            if (r5 != 0) goto L_0x0214
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r5 = r8.f99222b
            r5.e(r3, r4)
            goto L_0x0255
        L_0x0214:
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r4 = r8.f99223c
            r4.e(r5, r3)
            goto L_0x0255
        L_0x021a:
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r3 = r8.f99222b
            r3.e(r14, r4)
            r16 = 1
            goto L_0x0255
        L_0x0222:
            org.bouncycastle.asn1.y r4 = r3.K()
            org.bouncycastle.asn1.y r5 = org.bouncycastle.asn1.pkcs.s.I7
            boolean r4 = r4.T(r5)
            if (r4 == 0) goto L_0x0232
            r11.addElement(r3)
            goto L_0x0255
        L_0x0232:
            java.io.PrintStream r4 = java.lang.System.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "extra in data "
            r5.append(r7)
            org.bouncycastle.asn1.y r7 = r3.K()
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            r4.println(r5)
            java.io.PrintStream r4 = java.lang.System.out
            java.lang.String r3 = org.bouncycastle.asn1.util.a.c(r3)
            r4.println(r3)
        L_0x0255:
            int r2 = r2 + 1
            r7 = 0
            r12 = 1
            r13 = 0
            goto L_0x014b
        L_0x025c:
            r17 = r0
            r13 = r6
            goto L_0x048e
        L_0x0261:
            r1 = r10[r6]
            org.bouncycastle.asn1.y r1 = r1.K()
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.pkcs.s.X5
            boolean r1 = r1.T(r2)
            if (r1 == 0) goto L_0x044d
            r1 = r10[r6]
            org.bouncycastle.asn1.h r1 = r1.J()
            org.bouncycastle.asn1.pkcs.i r1 = org.bouncycastle.asn1.pkcs.i.Q(r1)
            r2 = 0
            org.bouncycastle.asn1.x509.b r3 = r1.L()
            org.bouncycastle.asn1.z r1 = r1.J()
            byte[] r7 = r1.b0()
            r1 = r22
            r4 = r24
            r5 = r0
            r13 = r6
            r6 = r7
            byte[] r1 = r1.g(r2, r3, r4, r5, r6)
            org.bouncycastle.asn1.f0 r1 = org.bouncycastle.asn1.f0.a0(r1)
            r12 = 0
        L_0x0296:
            int r2 = r1.size()
            if (r12 == r2) goto L_0x044a
            org.bouncycastle.asn1.h r2 = r1.c0(r12)
            org.bouncycastle.asn1.pkcs.b0 r2 = org.bouncycastle.asn1.pkcs.b0.Q(r2)
            org.bouncycastle.asn1.y r3 = r2.K()
            org.bouncycastle.asn1.y r4 = org.bouncycastle.asn1.pkcs.s.I7
            boolean r3 = r3.T(r4)
            if (r3 == 0) goto L_0x02b9
            r11.addElement(r2)
            r17 = r0
            r21 = r1
            goto L_0x0442
        L_0x02b9:
            org.bouncycastle.asn1.y r3 = r2.K()
            org.bouncycastle.asn1.y r4 = org.bouncycastle.asn1.pkcs.s.H7
            boolean r3 = r3.T(r4)
            if (r3 == 0) goto L_0x0374
            org.bouncycastle.asn1.h r3 = r2.L()
            org.bouncycastle.asn1.pkcs.j r3 = org.bouncycastle.asn1.pkcs.j.L(r3)
            org.bouncycastle.asn1.x509.b r4 = r3.K()
            byte[] r3 = r3.J()
            java.security.PrivateKey r3 = r8.k(r4, r3, r9, r0)
            r4 = r3
            to.g r4 = (to.g) r4
            org.bouncycastle.asn1.h0 r2 = r2.J()
            java.util.Enumeration r2 = r2.c0()
            r5 = 0
            r6 = 0
        L_0x02e6:
            boolean r7 = r2.hasMoreElements()
            if (r7 == 0) goto L_0x0353
            java.lang.Object r7 = r2.nextElement()
            org.bouncycastle.asn1.f0 r7 = (org.bouncycastle.asn1.f0) r7
            r17 = r0
            r0 = 0
            org.bouncycastle.asn1.h r19 = r7.c0(r0)
            r0 = r19
            org.bouncycastle.asn1.y r0 = (org.bouncycastle.asn1.y) r0
            r21 = r1
            r1 = 1
            org.bouncycastle.asn1.h r7 = r7.c0(r1)
            org.bouncycastle.asn1.h0 r7 = (org.bouncycastle.asn1.h0) r7
            int r1 = r7.size()
            if (r1 <= 0) goto L_0x032e
            r1 = 0
            org.bouncycastle.asn1.h r7 = r7.b0(r1)
            org.bouncycastle.asn1.c0 r7 = (org.bouncycastle.asn1.c0) r7
            org.bouncycastle.asn1.h r1 = r4.getBagAttribute(r0)
            if (r1 == 0) goto L_0x032a
            org.bouncycastle.asn1.c0 r1 = r1.o()
            boolean r1 = r1.T(r7)
            if (r1 == 0) goto L_0x0324
            goto L_0x032f
        L_0x0324:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r15)
            throw r0
        L_0x032a:
            r4.setBagAttribute(r0, r7)
            goto L_0x032f
        L_0x032e:
            r7 = 0
        L_0x032f:
            org.bouncycastle.asn1.y r1 = org.bouncycastle.asn1.pkcs.s.f96832n6
            boolean r1 = r0.T(r1)
            if (r1 == 0) goto L_0x0343
            org.bouncycastle.asn1.c r7 = (org.bouncycastle.asn1.c) r7
            java.lang.String r6 = r7.getString()
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r0 = r8.f99222b
            r0.e(r6, r3)
            goto L_0x034e
        L_0x0343:
            org.bouncycastle.asn1.y r1 = org.bouncycastle.asn1.pkcs.s.f96835o6
            boolean r0 = r0.T(r1)
            if (r0 == 0) goto L_0x034e
            r5 = r7
            org.bouncycastle.asn1.z r5 = (org.bouncycastle.asn1.z) r5
        L_0x034e:
            r0 = r17
            r1 = r21
            goto L_0x02e6
        L_0x0353:
            r17 = r0
            r21 = r1
            java.lang.String r0 = new java.lang.String
            byte[] r1 = r5.b0()
            byte[] r1 = org.bouncycastle.util.encoders.h.h(r1)
            r0.<init>(r1)
            if (r6 != 0) goto L_0x036d
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r1 = r8.f99222b
            r1.e(r0, r3)
            goto L_0x0442
        L_0x036d:
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r1 = r8.f99223c
            r1.e(r6, r0)
            goto L_0x0442
        L_0x0374:
            r17 = r0
            r21 = r1
            org.bouncycastle.asn1.y r0 = r2.K()
            org.bouncycastle.asn1.y r1 = org.bouncycastle.asn1.pkcs.s.G7
            boolean r0 = r0.T(r1)
            if (r0 == 0) goto L_0x041f
            org.bouncycastle.asn1.h r0 = r2.L()
            org.bouncycastle.asn1.pkcs.u r0 = org.bouncycastle.asn1.pkcs.u.K(r0)
            java.security.PrivateKey r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.getPrivateKey(r0)
            r1 = r0
            to.g r1 = (to.g) r1
            org.bouncycastle.asn1.h0 r2 = r2.J()
            java.util.Enumeration r2 = r2.c0()
            r3 = 0
            r4 = 0
        L_0x039d:
            boolean r5 = r2.hasMoreElements()
            if (r5 == 0) goto L_0x0404
            java.lang.Object r5 = r2.nextElement()
            org.bouncycastle.asn1.f0 r5 = org.bouncycastle.asn1.f0.a0(r5)
            r6 = 0
            org.bouncycastle.asn1.h r7 = r5.c0(r6)
            org.bouncycastle.asn1.y r7 = org.bouncycastle.asn1.y.e0(r7)
            r6 = 1
            org.bouncycastle.asn1.h r5 = r5.c0(r6)
            org.bouncycastle.asn1.h0 r5 = org.bouncycastle.asn1.h0.Z(r5)
            int r6 = r5.size()
            if (r6 <= 0) goto L_0x039d
            r6 = 0
            org.bouncycastle.asn1.h r5 = r5.b0(r6)
            org.bouncycastle.asn1.c0 r5 = (org.bouncycastle.asn1.c0) r5
            org.bouncycastle.asn1.h r6 = r1.getBagAttribute(r7)
            if (r6 == 0) goto L_0x03e1
            org.bouncycastle.asn1.c0 r6 = r6.o()
            boolean r6 = r6.T(r5)
            if (r6 == 0) goto L_0x03db
            goto L_0x03e4
        L_0x03db:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r15)
            throw r0
        L_0x03e1:
            r1.setBagAttribute(r7, r5)
        L_0x03e4:
            org.bouncycastle.asn1.y r6 = org.bouncycastle.asn1.pkcs.s.f96832n6
            boolean r6 = r7.T(r6)
            if (r6 == 0) goto L_0x03f8
            org.bouncycastle.asn1.c r5 = (org.bouncycastle.asn1.c) r5
            java.lang.String r4 = r5.getString()
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r5 = r8.f99222b
            r5.e(r4, r0)
            goto L_0x039d
        L_0x03f8:
            org.bouncycastle.asn1.y r6 = org.bouncycastle.asn1.pkcs.s.f96835o6
            boolean r6 = r7.T(r6)
            if (r6 == 0) goto L_0x039d
            r3 = r5
            org.bouncycastle.asn1.z r3 = (org.bouncycastle.asn1.z) r3
            goto L_0x039d
        L_0x0404:
            java.lang.String r1 = new java.lang.String
            byte[] r2 = r3.b0()
            byte[] r2 = org.bouncycastle.util.encoders.h.h(r2)
            r1.<init>(r2)
            if (r4 != 0) goto L_0x0419
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r2 = r8.f99222b
            r2.e(r1, r0)
            goto L_0x0442
        L_0x0419:
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r0 = r8.f99223c
            r0.e(r4, r1)
            goto L_0x0442
        L_0x041f:
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "extra in encryptedData "
            r1.append(r3)
            org.bouncycastle.asn1.y r3 = r2.K()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = org.bouncycastle.asn1.util.a.c(r2)
            r0.println(r1)
        L_0x0442:
            int r12 = r12 + 1
            r0 = r17
            r1 = r21
            goto L_0x0296
        L_0x044a:
            r17 = r0
            goto L_0x048e
        L_0x044d:
            r17 = r0
            r13 = r6
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "extra "
            r1.append(r2)
            r3 = r10[r13]
            org.bouncycastle.asn1.y r3 = r3.K()
            java.lang.String r3 = r3.d0()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r2 = r10[r13]
            org.bouncycastle.asn1.h r2 = r2.J()
            java.lang.String r2 = org.bouncycastle.asn1.util.a.c(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.println(r1)
        L_0x048e:
            int r6 = r13 + 1
            r0 = r17
            r7 = 0
            r12 = 1
            r13 = 0
            goto L_0x0127
        L_0x0497:
            r16 = 0
        L_0x0499:
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r0 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h
            r1 = 0
            r0.<init>()
            r8.f99224d = r0
            java.util.Hashtable r0 = new java.util.Hashtable
            r0.<init>()
            r8.f99225e = r0
            java.util.Hashtable r0 = new java.util.Hashtable
            r0.<init>()
            r8.f99226f = r0
            r12 = 0
        L_0x04b0:
            int r0 = r11.size()
            if (r12 == r0) goto L_0x0614
            java.lang.Object r0 = r11.elementAt(r12)
            org.bouncycastle.asn1.pkcs.b0 r0 = (org.bouncycastle.asn1.pkcs.b0) r0
            org.bouncycastle.asn1.h r2 = r0.L()
            org.bouncycastle.asn1.pkcs.d r2 = org.bouncycastle.asn1.pkcs.d.L(r2)
            org.bouncycastle.asn1.y r3 = r2.J()
            org.bouncycastle.asn1.y r4 = org.bouncycastle.asn1.pkcs.s.f96844r6
            boolean r3 = r3.T(r4)
            if (r3 == 0) goto L_0x05f9
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x05ee }
            org.bouncycastle.asn1.h r2 = r2.K()     // Catch:{ Exception -> 0x05ee }
            org.bouncycastle.asn1.z r2 = (org.bouncycastle.asn1.z) r2     // Catch:{ Exception -> 0x05ee }
            byte[] r2 = r2.b0()     // Catch:{ Exception -> 0x05ee }
            r3.<init>(r2)     // Catch:{ Exception -> 0x05ee }
            java.security.cert.CertificateFactory r2 = r8.f99228h     // Catch:{ Exception -> 0x05ee }
            java.security.cert.Certificate r2 = r2.generateCertificate(r3)     // Catch:{ Exception -> 0x05ee }
            org.bouncycastle.asn1.h0 r3 = r0.J()
            if (r3 == 0) goto L_0x058e
            org.bouncycastle.asn1.h0 r0 = r0.J()
            java.util.Enumeration r0 = r0.c0()
            r3 = r1
            r4 = r3
        L_0x04f5:
            boolean r5 = r0.hasMoreElements()
            if (r5 == 0) goto L_0x058b
            java.lang.Object r5 = r0.nextElement()
            org.bouncycastle.asn1.f0 r5 = org.bouncycastle.asn1.f0.a0(r5)
            r6 = 0
            org.bouncycastle.asn1.h r7 = r5.c0(r6)
            org.bouncycastle.asn1.y r7 = org.bouncycastle.asn1.y.e0(r7)
            r9 = 1
            org.bouncycastle.asn1.h r5 = r5.c0(r9)
            org.bouncycastle.asn1.h0 r5 = org.bouncycastle.asn1.h0.Z(r5)
            int r10 = r5.size()
            if (r10 <= 0) goto L_0x0588
            org.bouncycastle.asn1.h r5 = r5.b0(r6)
            org.bouncycastle.asn1.c0 r5 = (org.bouncycastle.asn1.c0) r5
            boolean r10 = r2 instanceof to.g
            if (r10 == 0) goto L_0x056e
            r10 = r2
            to.g r10 = (to.g) r10
            org.bouncycastle.asn1.h r13 = r10.getBagAttribute(r7)
            if (r13 == 0) goto L_0x056b
            org.bouncycastle.asn1.y r10 = org.bouncycastle.asn1.pkcs.s.f96835o6
            boolean r10 = r7.T(r10)
            if (r10 == 0) goto L_0x055a
            r10 = r5
            org.bouncycastle.asn1.z r10 = (org.bouncycastle.asn1.z) r10
            byte[] r10 = r10.b0()
            java.lang.String r10 = org.bouncycastle.util.encoders.h.j(r10)
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r1 = r8.f99222b
            java.util.Hashtable r1 = r1.f99238b
            boolean r1 = r1.containsKey(r10)
            if (r1 != 0) goto L_0x055a
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r1 = r8.f99223c
            java.util.Hashtable r1 = r1.f99238b
            boolean r1 = r1.containsKey(r10)
            if (r1 != 0) goto L_0x055a
            goto L_0x0588
        L_0x055a:
            org.bouncycastle.asn1.c0 r1 = r13.o()
            boolean r1 = r1.T(r5)
            if (r1 == 0) goto L_0x0565
            goto L_0x056e
        L_0x0565:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r15)
            throw r0
        L_0x056b:
            r10.setBagAttribute(r7, r5)
        L_0x056e:
            org.bouncycastle.asn1.y r1 = org.bouncycastle.asn1.pkcs.s.f96832n6
            boolean r1 = r7.T(r1)
            if (r1 == 0) goto L_0x057d
            org.bouncycastle.asn1.c r5 = (org.bouncycastle.asn1.c) r5
            java.lang.String r3 = r5.getString()
            goto L_0x0588
        L_0x057d:
            org.bouncycastle.asn1.y r1 = org.bouncycastle.asn1.pkcs.s.f96835o6
            boolean r1 = r7.T(r1)
            if (r1 == 0) goto L_0x0588
            r4 = r5
            org.bouncycastle.asn1.z r4 = (org.bouncycastle.asn1.z) r4
        L_0x0588:
            r1 = 0
            goto L_0x04f5
        L_0x058b:
            r6 = 0
            r9 = 1
            goto L_0x0592
        L_0x058e:
            r6 = 0
            r9 = 1
            r3 = 0
            r4 = 0
        L_0x0592:
            java.util.Hashtable r0 = r8.f99225e
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$d r1 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.a$d
            java.security.PublicKey r5 = r2.getPublicKey()
            r1.<init>((java.security.PublicKey) r5)
            r0.put(r1, r2)
            if (r16 == 0) goto L_0x05ce
            java.util.Hashtable r0 = r8.f99226f
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x05e9
            java.lang.String r0 = new java.lang.String
            java.security.PublicKey r1 = r2.getPublicKey()
            org.bouncycastle.asn1.x509.b1 r1 = r8.f(r1)
            byte[] r1 = r1.Q()
            byte[] r1 = org.bouncycastle.util.encoders.h.h(r1)
            r0.<init>(r1)
            java.util.Hashtable r1 = r8.f99226f
            r1.put(r0, r2)
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r1 = r8.f99222b
            java.lang.Object r2 = r1.f(r14)
            r1.e(r0, r2)
            goto L_0x05e9
        L_0x05ce:
            if (r4 == 0) goto L_0x05e2
            java.lang.String r0 = new java.lang.String
            byte[] r1 = r4.b0()
            byte[] r1 = org.bouncycastle.util.encoders.h.h(r1)
            r0.<init>(r1)
            java.util.Hashtable r1 = r8.f99226f
            r1.put(r0, r2)
        L_0x05e2:
            if (r3 == 0) goto L_0x05e9
            org.bouncycastle.jcajce.provider.keystore.pkcs12.a$h r0 = r8.f99224d
            r0.e(r3, r2)
        L_0x05e9:
            int r12 = r12 + 1
            r1 = 0
            goto L_0x04b0
        L_0x05ee:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x05f9:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Unsupported certificate type: "
            r1.append(r3)
            org.bouncycastle.asn1.y r2 = r2.J()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0614:
            return
        L_0x0615:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r0 = r0.getMessage()
            r1.<init>(r0)
            throw r1
        L_0x0620:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "stream does not represent a PKCS12 key store"
            r0.<init>(r1)
            throw r0
        L_0x0628:
            java.io.EOFException r0 = new java.io.EOFException
            java.lang.String r1 = "no data in keystore stream"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.a.engineLoad(java.io.InputStream, char[]):void");
    }

    public void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws IOException, NoSuchAlgorithmException, CertificateException {
        if (loadStoreParameter == null) {
            engineLoad((InputStream) null, (char[]) null);
        } else if (loadStoreParameter instanceof org.bouncycastle.jcajce.b) {
            engineLoad(((org.bouncycastle.jcajce.b) loadStoreParameter).a(), org.bouncycastle.jcajce.provider.keystore.util.c.a(loadStoreParameter));
        } else {
            throw new IllegalArgumentException("no support for 'param' of type " + loadStoreParameter.getClass().getName());
        }
    }

    public boolean engineProbe(InputStream inputStream) throws IOException {
        return false;
    }

    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        if (this.f99222b.c(str) == null) {
            this.f99224d.e(str, certificate);
            this.f99225e.put(new d(certificate.getPublicKey()), certificate);
            return;
        }
        throw new KeyStoreException("There is a key entry with the name " + str + com.alibaba.android.arouter.utils.b.f17338h);
    }

    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        boolean z10 = key instanceof PrivateKey;
        if (!z10) {
            throw new KeyStoreException("PKCS12 does not support non-PrivateKeys");
        } else if (!z10 || certificateArr != null) {
            if (this.f99222b.c(str) != null) {
                engineDeleteEntry(str);
            }
            this.f99222b.e(str, key);
            if (certificateArr != null) {
                this.f99224d.e(str, certificateArr[0]);
                for (int i10 = 0; i10 != certificateArr.length; i10++) {
                    this.f99225e.put(new d(certificateArr[i10].getPublicKey()), certificateArr[i10]);
                }
            }
        } else {
            throw new KeyStoreException("no certificate chain for private key");
        }
    }

    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        throw new RuntimeException("operation not supported");
    }

    public int engineSize() {
        Hashtable hashtable = new Hashtable();
        Enumeration d10 = this.f99224d.d();
        while (d10.hasMoreElements()) {
            hashtable.put(d10.nextElement(), "cert");
        }
        Enumeration d11 = this.f99222b.d();
        while (d11.hasMoreElements()) {
            String str = (String) d11.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.size();
    }

    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
        h(outputStream, cArr, false);
    }

    public void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws IOException, NoSuchAlgorithmException, CertificateException {
        org.bouncycastle.jcajce.c cVar;
        char[] cArr;
        if (loadStoreParameter != null) {
            boolean z10 = loadStoreParameter instanceof org.bouncycastle.jcajce.c;
            if (z10 || (loadStoreParameter instanceof org.bouncycastle.jce.provider.j)) {
                if (z10) {
                    cVar = (org.bouncycastle.jcajce.c) loadStoreParameter;
                } else {
                    org.bouncycastle.jce.provider.j jVar = (org.bouncycastle.jce.provider.j) loadStoreParameter;
                    cVar = new org.bouncycastle.jcajce.c(jVar.a(), loadStoreParameter.getProtectionParameter(), jVar.b());
                }
                KeyStore.ProtectionParameter protectionParameter = loadStoreParameter.getProtectionParameter();
                if (protectionParameter == null) {
                    cArr = null;
                } else if (protectionParameter instanceof KeyStore.PasswordProtection) {
                    cArr = ((KeyStore.PasswordProtection) protectionParameter).getPassword();
                } else {
                    throw new IllegalArgumentException("No support for protection parameter of type " + protectionParameter.getClass().getName());
                }
                h(cVar.a(), cArr, cVar.b());
                return;
            }
            throw new IllegalArgumentException("No support for 'param' of type " + loadStoreParameter.getClass().getName());
        }
        throw new IllegalArgumentException("'param' arg cannot be null");
    }

    /* access modifiers changed from: protected */
    public byte[] g(boolean z10, org.bouncycastle.asn1.x509.b bVar, char[] cArr, boolean z11, byte[] bArr) throws IOException {
        y J = bVar.J();
        int i10 = z10 ? 1 : 2;
        if (J.i0(s.M7)) {
            r K = r.K(bVar.Q());
            try {
                PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(K.J(), K.L().intValue());
                PKCS12Key pKCS12Key = new PKCS12Key(cArr, z11);
                Cipher e10 = this.f99221a.e(J.d0());
                e10.init(i10, pKCS12Key, pBEParameterSpec);
                return e10.doFinal(bArr);
            } catch (Exception e11) {
                throw new IOException("exception decrypting data - " + e11.toString());
            }
        } else if (J.T(s.f96864y5)) {
            try {
                return d(i10, cArr, bVar).doFinal(bArr);
            } catch (Exception e12) {
                throw new IOException("exception decrypting data - " + e12.toString());
            }
        } else {
            throw new IOException("unknown PBE algorithm: " + J);
        }
    }

    /* access modifiers changed from: protected */
    public PrivateKey k(org.bouncycastle.asn1.x509.b bVar, byte[] bArr, char[] cArr, boolean z10) throws IOException {
        y J = bVar.J();
        try {
            if (J.i0(s.M7)) {
                r K = r.K(bVar.Q());
                PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(K.J(), l(K.L()));
                Cipher e10 = this.f99221a.e(J.d0());
                e10.init(4, new PKCS12Key(cArr, z10), pBEParameterSpec);
                return (PrivateKey) e10.unwrap(bArr, "", 2);
            } else if (J.T(s.f96864y5)) {
                return (PrivateKey) d(4, cArr, bVar).unwrap(bArr, "", 2);
            } else {
                throw new IOException("exception unwrapping private key - cannot recognise: " + J);
            }
        } catch (Exception e11) {
            throw new IOException("exception unwrapping private key - " + e11.toString());
        }
    }

    /* access modifiers changed from: protected */
    public byte[] m(String str, Key key, r rVar, char[] cArr) throws IOException {
        PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr);
        try {
            SecretKeyFactory m10 = this.f99221a.m(str);
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(rVar.J(), rVar.L().intValue());
            Cipher e10 = this.f99221a.e(str);
            e10.init(3, m10.generateSecret(pBEKeySpec), pBEParameterSpec);
            return e10.wrap(key);
        } catch (Exception e11) {
            throw new IOException("exception encrypting data - " + e11.toString());
        }
    }
}
