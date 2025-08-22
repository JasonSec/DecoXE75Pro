package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.PKIXParameters;
import java.security.cert.PKIXRevocationChecker;
import java.security.cert.PolicyNode;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.x509.e1;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.jcajce.j;
import org.bouncycastle.jcajce.k;
import org.bouncycastle.jcajce.util.b;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.x509.f;
import po.a;

public class u extends CertPathValidatorSpi {

    /* renamed from: a  reason: collision with root package name */
    private final d f99762a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f99763b;

    public u() {
        this(false);
    }

    public u(boolean z10) {
        this.f99762a = new b();
        this.f99763b = z10;
    }

    static void a(X509Certificate x509Certificate) throws AnnotatedException {
        if (x509Certificate instanceof a) {
            try {
                if (((a) x509Certificate).f() == null) {
                    e = null;
                    throw new AnnotatedException("unable to process TBSCertificate", e);
                }
            } catch (RuntimeException e10) {
                e = e10;
            }
        } else {
            try {
                e1.L(x509Certificate.getTBSCertificate());
            } catch (CertificateEncodingException e11) {
                throw new AnnotatedException("unable to process TBSCertificate", e11);
            } catch (IllegalArgumentException e12) {
                throw new AnnotatedException(e12.getMessage());
            }
        }
    }

    /* renamed from: b */
    public PKIXCertPathChecker engineGetRevocationChecker() {
        return new a0(this.f99762a);
    }

    public CertPathValidatorResult engineValidate(CertPath certPath, CertPathParameters certPathParameters) throws CertPathValidatorException, InvalidAlgorithmParameterException {
        k kVar;
        List<? extends Certificate> list;
        int i10;
        PublicKey publicKey;
        org.bouncycastle.asn1.x500.d dVar;
        HashSet hashSet;
        ArrayList arrayList;
        int i11;
        int i12;
        HashSet hashSet2;
        CertPath certPath2 = certPath;
        CertPathParameters certPathParameters2 = certPathParameters;
        if (certPathParameters2 instanceof PKIXParameters) {
            k.b bVar = new k.b((PKIXParameters) certPathParameters2);
            if (certPathParameters2 instanceof f) {
                f fVar = (f) certPathParameters2;
                bVar.v(fVar.p());
                bVar.w(fVar.n());
            }
            kVar = bVar.q();
        } else if (certPathParameters2 instanceof j) {
            kVar = ((j) certPathParameters2).a();
        } else if (certPathParameters2 instanceof k) {
            kVar = (k) certPathParameters2;
        } else {
            throw new InvalidAlgorithmParameterException("Parameters must be a " + PKIXParameters.class.getName() + " instance.");
        }
        if (kVar.x() != null) {
            List<? extends Certificate> certificates = certPath.getCertificates();
            int size = certificates.size();
            if (!certificates.isEmpty()) {
                Date t10 = e.t(kVar, new Date());
                Set r10 = kVar.r();
                try {
                    TrustAnchor f10 = e.f((X509Certificate) certificates.get(certificates.size() - 1), kVar.x(), kVar.v());
                    if (f10 != null) {
                        a(f10.getTrustedCert());
                        k q10 = new k.b(kVar).t(f10).q();
                        ArrayList arrayList2 = new ArrayList();
                        org.bouncycastle.jcajce.f fVar2 = null;
                        for (PKIXCertPathChecker pKIXCertPathChecker : q10.n()) {
                            pKIXCertPathChecker.init(false);
                            if (!(pKIXCertPathChecker instanceof PKIXRevocationChecker)) {
                                arrayList2.add(pKIXCertPathChecker);
                            } else if (fVar2 == null) {
                                fVar2 = pKIXCertPathChecker instanceof org.bouncycastle.jcajce.f ? (org.bouncycastle.jcajce.f) pKIXCertPathChecker : new e0(pKIXCertPathChecker);
                            } else {
                                throw new CertPathValidatorException("only one PKIXRevocationChecker allowed");
                            }
                        }
                        if (q10.D() && fVar2 == null) {
                            fVar2 = new a0(this.f99762a);
                        }
                        org.bouncycastle.jcajce.f fVar3 = fVar2;
                        int i13 = size + 1;
                        ArrayList[] arrayListArr = new ArrayList[i13];
                        for (int i14 = 0; i14 < i13; i14++) {
                            arrayListArr[i14] = new ArrayList();
                        }
                        HashSet hashSet3 = new HashSet();
                        hashSet3.add(b0.f99653p);
                        w wVar = new w(new ArrayList(), 0, hashSet3, (PolicyNode) null, new HashSet(), b0.f99653p, false);
                        arrayListArr[0].add(wVar);
                        v vVar = new v();
                        HashSet hashSet4 = new HashSet();
                        int i15 = q10.B() ? 0 : i13;
                        int i16 = q10.A() ? 0 : i13;
                        if (q10.C()) {
                            i13 = 0;
                        }
                        X509Certificate trustedCert = f10.getTrustedCert();
                        if (trustedCert != null) {
                            try {
                                dVar = x.f(trustedCert);
                                publicKey = trustedCert.getPublicKey();
                            } catch (RuntimeException e10) {
                                throw new ExtCertPathValidatorException("Subject of trust anchor could not be (re)encoded.", e10, certPath2, -1);
                            }
                        } else {
                            dVar = x.a(f10);
                            publicKey = f10.getCAPublicKey();
                        }
                        try {
                            org.bouncycastle.asn1.x509.b i17 = e.i(publicKey);
                            i17.J();
                            i17.Q();
                            if (q10.w() == null || q10.w().h8((X509Certificate) certificates.get(0))) {
                                boolean z10 = true;
                                int size2 = certificates.size() - 1;
                                int i18 = size;
                                X509Certificate x509Certificate = null;
                                int i19 = i16;
                                int i20 = i13;
                                int i21 = i15;
                                w wVar2 = wVar;
                                while (size2 >= 0) {
                                    int i22 = size - size2;
                                    int i23 = size;
                                    X509Certificate x509Certificate2 = (X509Certificate) certificates.get(size2);
                                    boolean z11 = size2 == certificates.size() + -1 ? z10 : false;
                                    try {
                                        a(x509Certificate2);
                                        int i24 = size2;
                                        List<? extends Certificate> list2 = certificates;
                                        v vVar2 = vVar;
                                        Date date = t10;
                                        Date date2 = t10;
                                        ArrayList[] arrayListArr2 = arrayListArr;
                                        k kVar2 = q10;
                                        int i25 = i21;
                                        ArrayList arrayList3 = arrayList2;
                                        boolean z12 = z11;
                                        TrustAnchor trustAnchor = f10;
                                        int i26 = i20;
                                        boolean z13 = z10;
                                        b0.z(certPath, q10, date, fVar3, i24, publicKey, z12, dVar, trustedCert);
                                        int i27 = i24;
                                        b0.A(certPath2, i27, vVar2, this.f99763b);
                                        w C = b0.C(certPath2, i27, b0.B(certPath, i27, hashSet4, wVar2, arrayListArr2, i19, this.f99763b));
                                        b0.D(certPath2, i27, C, i25);
                                        int i28 = i23;
                                        if (i22 != i28) {
                                            if (x509Certificate2 == null || x509Certificate2.getVersion() != z13) {
                                                b0.d(certPath2, i27);
                                                arrayListArr = arrayListArr2;
                                                int i29 = i26;
                                                w c10 = b0.c(certPath2, i27, arrayListArr, C, i29);
                                                b0.e(certPath2, i27, vVar2);
                                                int f11 = b0.f(certPath2, i27, i25);
                                                int g10 = b0.g(certPath2, i27, i29);
                                                int h10 = b0.h(certPath2, i27, i19);
                                                i25 = b0.i(certPath2, i27, f11);
                                                i12 = b0.j(certPath2, i27, g10);
                                                i11 = b0.k(certPath2, i27, h10);
                                                b0.l(certPath2, i27);
                                                i18 = b0.n(certPath2, i27, b0.m(certPath2, i27, i18));
                                                b0.o(certPath2, i27);
                                                Set<String> criticalExtensionOIDs = x509Certificate2.getCriticalExtensionOIDs();
                                                if (criticalExtensionOIDs != null) {
                                                    hashSet2.remove(b0.f99651n);
                                                    hashSet2.remove(b0.f99639b);
                                                    hashSet2.remove(b0.f99640c);
                                                    hashSet2.remove(b0.f99641d);
                                                    hashSet2.remove(b0.f99642e);
                                                    hashSet2.remove(b0.f99644g);
                                                    hashSet2.remove(b0.f99645h);
                                                    hashSet2.remove(b0.f99646i);
                                                    hashSet2.remove(b0.f99648k);
                                                    hashSet2.remove(b0.f99649l);
                                                } else {
                                                    hashSet2 = new HashSet();
                                                }
                                                arrayList = arrayList3;
                                                b0.p(certPath2, i27, hashSet2, arrayList);
                                                org.bouncycastle.asn1.x500.d f12 = x.f(x509Certificate2);
                                                try {
                                                    PublicKey o10 = e.o(certPath.getCertificates(), i27, this.f99762a);
                                                    org.bouncycastle.asn1.x509.b i30 = e.i(o10);
                                                    i30.J();
                                                    i30.Q();
                                                    wVar2 = c10;
                                                    dVar = f12;
                                                    publicKey = o10;
                                                    trustedCert = x509Certificate2;
                                                    i21 = i25;
                                                    int i31 = i27 - 1;
                                                    i19 = i11;
                                                    arrayList2 = arrayList;
                                                    z10 = z13;
                                                    f10 = trustAnchor;
                                                    t10 = date2;
                                                    i20 = i12;
                                                    vVar = vVar2;
                                                    x509Certificate = x509Certificate2;
                                                    certificates = list2;
                                                    size = i28;
                                                    size2 = i31;
                                                    q10 = kVar2;
                                                } catch (CertPathValidatorException e11) {
                                                    throw new CertPathValidatorException("Next working key could not be retrieved.", e11, certPath2, i27);
                                                }
                                            } else if (i22 != z13 || !x509Certificate2.equals(trustAnchor.getTrustedCert())) {
                                                throw new CertPathValidatorException("Version 1 certificates can't be used as CA ones.", (Throwable) null, certPath2, i27);
                                            }
                                        }
                                        i11 = i19;
                                        arrayListArr = arrayListArr2;
                                        arrayList = arrayList3;
                                        i12 = i26;
                                        wVar2 = C;
                                        i18 = i18;
                                        i21 = i25;
                                        int i312 = i27 - 1;
                                        i19 = i11;
                                        arrayList2 = arrayList;
                                        z10 = z13;
                                        f10 = trustAnchor;
                                        t10 = date2;
                                        i20 = i12;
                                        vVar = vVar2;
                                        x509Certificate = x509Certificate2;
                                        certificates = list2;
                                        size = i28;
                                        size2 = i312;
                                        q10 = kVar2;
                                    } catch (AnnotatedException e12) {
                                        AnnotatedException annotatedException = e12;
                                        throw new CertPathValidatorException(annotatedException.getMessage(), annotatedException.getUnderlyingException(), certPath2, size2);
                                    }
                                }
                                k kVar3 = q10;
                                ArrayList arrayList4 = arrayList2;
                                TrustAnchor trustAnchor2 = f10;
                                X509Certificate x509Certificate3 = x509Certificate;
                                int i32 = size2;
                                int i33 = i32 + 1;
                                int F = b0.F(certPath2, i33, b0.E(i21, x509Certificate3));
                                Set<String> criticalExtensionOIDs2 = x509Certificate3.getCriticalExtensionOIDs();
                                if (criticalExtensionOIDs2 != null) {
                                    hashSet.remove(b0.f99651n);
                                    hashSet.remove(b0.f99639b);
                                    hashSet.remove(b0.f99640c);
                                    hashSet.remove(b0.f99641d);
                                    hashSet.remove(b0.f99642e);
                                    hashSet.remove(b0.f99644g);
                                    hashSet.remove(b0.f99645h);
                                    hashSet.remove(b0.f99646i);
                                    hashSet.remove(b0.f99648k);
                                    hashSet.remove(b0.f99649l);
                                    hashSet.remove(b0.f99647j);
                                    hashSet.remove(y.f97646x.d0());
                                } else {
                                    hashSet = new HashSet();
                                }
                                b0.G(certPath2, i33, arrayList4, hashSet);
                                w H = b0.H(certPath, kVar3, r10, i33, arrayListArr, wVar2, hashSet4);
                                if (F > 0 || H != null) {
                                    return new PKIXCertPathValidatorResult(trustAnchor2, H, x509Certificate3.getPublicKey());
                                }
                                throw new CertPathValidatorException("Path processing failed on policy.", (Throwable) null, certPath2, i32);
                            }
                            throw new ExtCertPathValidatorException("Target certificate in certification path does not match targetConstraints.", (Throwable) null, certPath2, 0);
                        } catch (CertPathValidatorException e13) {
                            throw new ExtCertPathValidatorException("Algorithm identifier of public key of trust anchor could not be read.", e13, certPath2, -1);
                        }
                    } else {
                        i10 = 1;
                        list = certificates;
                        try {
                            throw new CertPathValidatorException("Trust anchor for certification path not found.", (Throwable) null, certPath2, -1);
                        } catch (AnnotatedException e14) {
                            e = e14;
                            throw new CertPathValidatorException(e.getMessage(), e.getUnderlyingException(), certPath2, list.size() - i10);
                        }
                    }
                } catch (AnnotatedException e15) {
                    e = e15;
                    i10 = 1;
                    list = certificates;
                    throw new CertPathValidatorException(e.getMessage(), e.getUnderlyingException(), certPath2, list.size() - i10);
                }
            } else {
                throw new CertPathValidatorException("Certification path is empty.", (Throwable) null, certPath2, -1);
            }
        } else {
            throw new InvalidAlgorithmParameterException("trustAnchors is null, this is not allowed for certification path validation.");
        }
    }
}
