package org.bouncycastle.jce.provider;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.Extension;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.ocsp.e;
import org.bouncycastle.asn1.ocsp.k;
import org.bouncycastle.asn1.ocsp.l;
import org.bouncycastle.asn1.ocsp.m;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.a0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.h;
import org.bouncycastle.asn1.x509.j0;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.f;
import org.bouncycastle.jcajce.g;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.util.p;

class z implements f {

    /* renamed from: f  reason: collision with root package name */
    private static final int f99776f = 15000;

    /* renamed from: g  reason: collision with root package name */
    private static final int f99777g = 32768;

    /* renamed from: h  reason: collision with root package name */
    private static final Map f99778h;

    /* renamed from: a  reason: collision with root package name */
    private final a0 f99779a;

    /* renamed from: b  reason: collision with root package name */
    private final d f99780b;

    /* renamed from: c  reason: collision with root package name */
    private g f99781c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f99782d;

    /* renamed from: e  reason: collision with root package name */
    private String f99783e;

    static {
        HashMap hashMap = new HashMap();
        f99778h = hashMap;
        hashMap.put(new y("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        hashMap.put(s.f96828m5, "SHA224WITHRSA");
        hashMap.put(s.f96819j5, "SHA256WITHRSA");
        hashMap.put(s.f96822k5, "SHA384WITHRSA");
        hashMap.put(s.f96825l5, "SHA512WITHRSA");
        hashMap.put(a.f96036n, "GOST3411WITHGOST3410");
        hashMap.put(a.f96037o, "GOST3411WITHECGOST3410");
        hashMap.put(vn.a.f98440i, "GOST3411-2012-256WITHECGOST3410-2012-256");
        hashMap.put(vn.a.f98441j, "GOST3411-2012-512WITHECGOST3410-2012-512");
        hashMap.put(ko.a.f16222d, "SHA1WITHPLAIN-ECDSA");
        hashMap.put(ko.a.f16223e, "SHA224WITHPLAIN-ECDSA");
        hashMap.put(ko.a.f16224f, "SHA256WITHPLAIN-ECDSA");
        hashMap.put(ko.a.f16225g, "SHA384WITHPLAIN-ECDSA");
        hashMap.put(ko.a.f16226h, "SHA512WITHPLAIN-ECDSA");
        hashMap.put(ko.a.f16227i, "RIPEMD160WITHPLAIN-ECDSA");
        hashMap.put(mo.a.f16285s, "SHA1WITHCVC-ECDSA");
        hashMap.put(mo.a.f16286t, "SHA224WITHCVC-ECDSA");
        hashMap.put(mo.a.f16287u, "SHA256WITHCVC-ECDSA");
        hashMap.put(mo.a.f16288v, "SHA384WITHCVC-ECDSA");
        hashMap.put(mo.a.f16289w, "SHA512WITHCVC-ECDSA");
        hashMap.put(mn.a.f93015a, "XMSS");
        hashMap.put(mn.a.f93016b, "XMSSMT");
        hashMap.put(new y("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        hashMap.put(new y("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        hashMap.put(new y("1.2.840.10040.4.3"), "SHA1WITHDSA");
        hashMap.put(r.S8, "SHA1WITHECDSA");
        hashMap.put(r.W8, "SHA224WITHECDSA");
        hashMap.put(r.X8, "SHA256WITHECDSA");
        hashMap.put(r.Y8, "SHA384WITHECDSA");
        hashMap.put(r.Z8, "SHA512WITHECDSA");
        hashMap.put(b.f96702k, "SHA1WITHRSA");
        hashMap.put(b.f96701j, "SHA1WITHDSA");
        hashMap.put(org.bouncycastle.asn1.nist.d.X, "SHA224WITHDSA");
        hashMap.put(org.bouncycastle.asn1.nist.d.Y, "SHA256WITHDSA");
    }

    public z(a0 a0Var, d dVar) {
        this.f99779a = a0Var;
        this.f99780b = dVar;
    }

    private static byte[] b(MessageDigest messageDigest, PublicKey publicKey) {
        return messageDigest.digest(c1.L(publicKey.getEncoded()).T().Z());
    }

    private org.bouncycastle.asn1.ocsp.b c(org.bouncycastle.asn1.ocsp.b bVar, o oVar, t tVar) throws CertPathValidatorException {
        return d(bVar.J(), oVar, tVar);
    }

    private org.bouncycastle.asn1.ocsp.b d(org.bouncycastle.asn1.x509.b bVar, o oVar, t tVar) throws CertPathValidatorException {
        try {
            MessageDigest c10 = this.f99780b.c(org.bouncycastle.jcajce.util.f.a(bVar.J()));
            return new org.bouncycastle.asn1.ocsp.b(bVar, new f2(c10.digest(oVar.X().G(j.f96487a))), new f2(c10.digest(oVar.Y().T().Z())), tVar);
        } catch (Exception e10) {
            throw new CertPathValidatorException("problem creating ID: " + e10, e10);
        }
    }

    private o e() throws CertPathValidatorException {
        try {
            return o.K(this.f99781c.d().getEncoded());
        } catch (Exception e10) {
            throw new CertPathValidatorException("cannot process signing cert: " + e10.getMessage(), e10, this.f99781c.a(), this.f99781c.b());
        }
    }

    private static String f(y yVar) {
        String a10 = org.bouncycastle.jcajce.util.f.a(yVar);
        int indexOf = a10.indexOf(45);
        if (indexOf <= 0 || a10.startsWith("SHA3")) {
            return a10;
        }
        return a10.substring(0, indexOf) + a10.substring(indexOf + 1);
    }

    static URI g(X509Certificate x509Certificate) {
        byte[] extensionValue = x509Certificate.getExtensionValue(org.bouncycastle.asn1.x509.y.A.d0());
        if (extensionValue == null) {
            return null;
        }
        org.bouncycastle.asn1.x509.a[] L = h.Q(org.bouncycastle.asn1.z.Z(extensionValue).b0()).L();
        for (int i10 = 0; i10 != L.length; i10++) {
            org.bouncycastle.asn1.x509.a aVar = L[i10];
            if (org.bouncycastle.asn1.x509.a.f97209d.T(aVar.K())) {
                b0 J = aVar.J();
                if (J.n() == 6) {
                    try {
                        return new URI(((k0) J.Q()).getString());
                    } catch (URISyntaxException unused) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private static String h(org.bouncycastle.asn1.x509.b bVar) {
        org.bouncycastle.asn1.h Q = bVar.Q();
        if (Q == null || d2.f96091b.S(Q) || !bVar.J().T(s.f96816i5)) {
            Map map = f99778h;
            boolean containsKey = map.containsKey(bVar.J());
            y J = bVar.J();
            return containsKey ? (String) map.get(J) : J.d0();
        }
        a0 K = a0.K(Q);
        return f(K.J().J()) + "WITHRSAANDMGF1";
    }

    private static X509Certificate i(org.bouncycastle.asn1.ocsp.a aVar, X509Certificate x509Certificate, X509Certificate x509Certificate2, d dVar) throws NoSuchProviderException, NoSuchAlgorithmException {
        org.bouncycastle.asn1.ocsp.j Q = aVar.T().Q();
        byte[] L = Q.L();
        if (L != null) {
            MessageDigest c10 = dVar.c("SHA1");
            if (x509Certificate2 != null && org.bouncycastle.util.a.g(L, b(c10, x509Certificate2.getPublicKey()))) {
                return x509Certificate2;
            }
            if (x509Certificate == null || !org.bouncycastle.util.a.g(L, b(c10, x509Certificate.getPublicKey()))) {
                return null;
            }
            return x509Certificate;
        }
        org.bouncycastle.asn1.x500.f fVar = org.bouncycastle.asn1.x500.style.b.R;
        org.bouncycastle.asn1.x500.d S = org.bouncycastle.asn1.x500.d.S(fVar, Q.Q());
        if (x509Certificate2 != null && S.equals(org.bouncycastle.asn1.x500.d.S(fVar, x509Certificate2.getSubjectX500Principal().getEncoded()))) {
            return x509Certificate2;
        }
        if (x509Certificate == null || !S.equals(org.bouncycastle.asn1.x500.d.S(fVar, x509Certificate.getSubjectX500Principal().getEncoded()))) {
            return null;
        }
        return x509Certificate;
    }

    private static boolean n(org.bouncycastle.asn1.ocsp.j jVar, X509Certificate x509Certificate, d dVar) throws NoSuchProviderException, NoSuchAlgorithmException {
        byte[] L = jVar.L();
        if (L != null) {
            return org.bouncycastle.util.a.g(L, b(dVar.c("SHA1"), x509Certificate.getPublicKey()));
        }
        org.bouncycastle.asn1.x500.f fVar = org.bouncycastle.asn1.x500.style.b.R;
        return org.bouncycastle.asn1.x500.d.S(fVar, jVar.Q()).equals(org.bouncycastle.asn1.x500.d.S(fVar, x509Certificate.getSubjectX500Principal().getEncoded()));
    }

    static boolean o(org.bouncycastle.asn1.ocsp.a aVar, g gVar, byte[] bArr, X509Certificate x509Certificate, d dVar) throws CertPathValidatorException {
        try {
            f0 J = aVar.J();
            Signature a10 = dVar.a(h(aVar.S()));
            X509Certificate i10 = i(aVar, gVar.d(), x509Certificate, dVar);
            if (i10 == null) {
                if (J == null) {
                    throw new CertPathValidatorException("OCSP responder certificate not found");
                }
            }
            if (i10 != null) {
                a10.initVerify(i10.getPublicKey());
            } else {
                X509Certificate x509Certificate2 = (X509Certificate) dVar.l("X.509").generateCertificate(new ByteArrayInputStream(J.c0(0).o().getEncoded()));
                x509Certificate2.verify(gVar.d().getPublicKey());
                x509Certificate2.checkValidity(gVar.e());
                if (n(aVar.T().Q(), x509Certificate2, dVar)) {
                    List<String> extendedKeyUsage = x509Certificate2.getExtendedKeyUsage();
                    if (extendedKeyUsage == null || !extendedKeyUsage.contains(j0.f97336l.J())) {
                        throw new CertPathValidatorException("responder certificate not valid for signing OCSP responses", (Throwable) null, gVar.a(), gVar.b());
                    }
                    a10.initVerify(x509Certificate2);
                } else {
                    throw new CertPathValidatorException("responder certificate does not match responderID", (Throwable) null, gVar.a(), gVar.b());
                }
            }
            a10.update(aVar.T().G(j.f96487a));
            if (!a10.verify(aVar.Q().Z())) {
                return false;
            }
            if (bArr == null) {
                return true;
            }
            if (org.bouncycastle.util.a.g(bArr, aVar.T().S().L(e.f96641c).Q().b0())) {
                return true;
            }
            throw new CertPathValidatorException("nonce mismatch in OCSP response", (Throwable) null, gVar.a(), gVar.b());
        } catch (CertPathValidatorException e10) {
            throw e10;
        } catch (GeneralSecurityException e11) {
            throw new CertPathValidatorException("OCSP response failure: " + e11.getMessage(), e11, gVar.a(), gVar.b());
        } catch (IOException e12) {
            throw new CertPathValidatorException("OCSP response failure: " + e12.getMessage(), e12, gVar.a(), gVar.b());
        }
    }

    public void a(g gVar) {
        this.f99781c = gVar;
        this.f99782d = p.d("ocsp.enable");
        this.f99783e = p.c("ocsp.responderURL");
    }

    public void check(Certificate certificate) throws CertPathValidatorException {
        byte[] bArr;
        boolean z10;
        X509Certificate x509Certificate = (X509Certificate) certificate;
        Map<X509Certificate, byte[]> ocspResponses = this.f99779a.getOcspResponses();
        URI ocspResponder = this.f99779a.getOcspResponder();
        if (ocspResponder == null) {
            if (this.f99783e != null) {
                try {
                    ocspResponder = new URI(this.f99783e);
                } catch (URISyntaxException e10) {
                    throw new CertPathValidatorException("configuration error: " + e10.getMessage(), e10, this.f99781c.a(), this.f99781c.b());
                }
            } else {
                ocspResponder = g(x509Certificate);
            }
        }
        URI uri = ocspResponder;
        if (ocspResponses.get(x509Certificate) != null || uri == null) {
            List<Extension> ocspExtensions = this.f99779a.getOcspExtensions();
            bArr = null;
            for (int i10 = 0; i10 != ocspExtensions.size(); i10++) {
                Extension extension = ocspExtensions.get(i10);
                byte[] value = extension.getValue();
                if (e.f96641c.d0().equals(extension.getId())) {
                    bArr = value;
                }
            }
            z10 = false;
        } else if (this.f99783e == null && this.f99779a.getOcspResponder() == null && !this.f99782d) {
            throw new RecoverableCertPathValidatorException("OCSP disabled by \"ocsp.enable\" setting", (Throwable) null, this.f99781c.a(), this.f99781c.b());
        } else {
            try {
                ocspResponses.put(x509Certificate, l.a(d(new org.bouncycastle.asn1.x509.b(b.f96700i), e(), new t(x509Certificate.getSerialNumber())), this.f99781c, uri, this.f99779a.getOcspResponderCert(), this.f99779a.getOcspExtensions(), this.f99780b).getEncoded());
                z10 = true;
                bArr = null;
            } catch (IOException e11) {
                throw new CertPathValidatorException("unable to encode OCSP response", e11, this.f99781c.a(), this.f99781c.b());
            }
        }
        if (!ocspResponses.isEmpty()) {
            org.bouncycastle.asn1.ocsp.g J = org.bouncycastle.asn1.ocsp.g.J(ocspResponses.get(x509Certificate));
            t tVar = new t(x509Certificate.getSerialNumber());
            if (J == null) {
                throw new RecoverableCertPathValidatorException("no OCSP response found for certificate", (Throwable) null, this.f99781c.a(), this.f99781c.b());
            } else if (J.Q().K() == 0) {
                k J2 = k.J(J.L());
                if (J2.Q().T(e.f96640b)) {
                    try {
                        org.bouncycastle.asn1.ocsp.a K = org.bouncycastle.asn1.ocsp.a.K(J2.L().b0());
                        if (z10 || o(K, this.f99781c, bArr, this.f99779a.getOcspResponderCert(), this.f99780b)) {
                            f0 T = l.J(K.T()).T();
                            org.bouncycastle.asn1.ocsp.b bVar = null;
                            for (int i11 = 0; i11 != T.size(); i11++) {
                                org.bouncycastle.asn1.ocsp.p L = org.bouncycastle.asn1.ocsp.p.L(T.c0(i11));
                                if (tVar.T(L.J().T())) {
                                    org.bouncycastle.asn1.o S = L.S();
                                    if (S != null) {
                                        if (this.f99781c.e().after(S.c0())) {
                                            throw new ExtCertPathValidatorException("OCSP response expired");
                                        }
                                    }
                                    if (bVar == null || !bVar.J().equals(L.J().J())) {
                                        bVar = c(L.J(), e(), tVar);
                                    }
                                    if (bVar.equals(L.J())) {
                                        if (L.K().n() != 0) {
                                            if (L.K().n() == 1) {
                                                m J3 = m.J(L.K().L());
                                                throw new CertPathValidatorException("certificate revoked, reason=(" + J3.L() + "), date=" + J3.Q().c0(), (Throwable) null, this.f99781c.a(), this.f99781c.b());
                                            }
                                            throw new CertPathValidatorException("certificate revoked, details unknown", (Throwable) null, this.f99781c.a(), this.f99781c.b());
                                        }
                                        return;
                                    }
                                }
                            }
                        }
                    } catch (CertPathValidatorException e12) {
                        throw e12;
                    } catch (Exception e13) {
                        throw new CertPathValidatorException("unable to process OCSP response", e13, this.f99781c.a(), this.f99781c.b());
                    }
                }
            } else {
                throw new CertPathValidatorException("OCSP response failed: " + J.Q().L(), (Throwable) null, this.f99781c.a(), this.f99781c.b());
            }
        } else {
            throw new RecoverableCertPathValidatorException("no OCSP response found for any certificate", (Throwable) null, this.f99781c.a(), this.f99781c.b());
        }
    }

    public List<CertPathValidatorException> j() {
        return null;
    }

    public Set<String> k() {
        return null;
    }

    public void l(boolean z10) throws CertPathValidatorException {
        if (!z10) {
            this.f99781c = null;
            this.f99782d = p.d("ocsp.enable");
            this.f99783e = p.c("ocsp.responderURL");
            return;
        }
        throw new CertPathValidatorException("forward checking not supported");
    }

    public boolean m() {
        return false;
    }

    public void setParameter(String str, Object obj) {
    }
}
