package org.bouncycastle.jce.provider;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.PKIXRevocationChecker;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.oiw.b;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x9.r;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.f;
import org.bouncycastle.jcajce.g;
import org.bouncycastle.jcajce.util.d;

class a0 extends PKIXRevocationChecker implements f {

    /* renamed from: e  reason: collision with root package name */
    private static final int f99622e = 15000;

    /* renamed from: f  reason: collision with root package name */
    private static final int f99623f = 32768;

    /* renamed from: g  reason: collision with root package name */
    private static final Map f99624g;

    /* renamed from: a  reason: collision with root package name */
    private final d f99625a;

    /* renamed from: b  reason: collision with root package name */
    private final y f99626b;

    /* renamed from: c  reason: collision with root package name */
    private final z f99627c;

    /* renamed from: d  reason: collision with root package name */
    private g f99628d;

    static {
        HashMap hashMap = new HashMap();
        f99624g = hashMap;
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

    public a0(d dVar) {
        this.f99625a = dVar;
        this.f99626b = new y(dVar);
        this.f99627c = new z(this, dVar);
    }

    private boolean b(PKIXRevocationChecker.Option option) {
        return getOptions().contains(option);
    }

    public void a(g gVar) {
        this.f99628d = gVar;
        this.f99626b.a(gVar);
        this.f99627c.a(gVar);
    }

    public void check(Certificate certificate, Collection<String> collection) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certificate;
        if (b(PKIXRevocationChecker.Option.ONLY_END_ENTITY) && x509Certificate.getBasicConstraints() != -1) {
            return;
        }
        if (b(PKIXRevocationChecker.Option.PREFER_CRLS)) {
            try {
                this.f99626b.check(certificate);
            } catch (RecoverableCertPathValidatorException e10) {
                if (!b(PKIXRevocationChecker.Option.NO_FALLBACK)) {
                    this.f99627c.check(certificate);
                    return;
                }
                throw e10;
            }
        } else {
            try {
                this.f99627c.check(certificate);
            } catch (RecoverableCertPathValidatorException e11) {
                if (!b(PKIXRevocationChecker.Option.NO_FALLBACK)) {
                    this.f99626b.check(certificate);
                    return;
                }
                throw e11;
            }
        }
    }

    public List<CertPathValidatorException> getSoftFailExceptions() {
        return this.f99627c.j();
    }

    public Set<String> getSupportedExtensions() {
        return null;
    }

    public void init(boolean z10) throws CertPathValidatorException {
        this.f99628d = null;
        this.f99626b.b(z10);
        this.f99627c.l(z10);
    }

    public boolean isForwardCheckingSupported() {
        return false;
    }

    public void setParameter(String str, Object obj) {
    }
}
