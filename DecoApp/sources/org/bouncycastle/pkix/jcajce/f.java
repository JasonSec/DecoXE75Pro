package org.bouncycastle.pkix.jcajce;

import java.io.IOException;
import java.math.BigInteger;
import java.security.PublicKey;
import java.security.cert.CRLException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x500.style.e;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.i0;
import org.bouncycastle.asn1.x509.k;
import org.bouncycastle.asn1.x509.v;
import org.bouncycastle.asn1.x509.w;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.jcajce.e;
import org.bouncycastle.jcajce.i;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.s;

class f {

    /* renamed from: a  reason: collision with root package name */
    protected static final String f101261a = y.f97638p.d0();

    f() {
    }

    static void a(Set set, Object obj) throws CRLNotFoundException {
        if (set.isEmpty()) {
            d j10 = j((X509Certificate) obj);
            throw new CRLNotFoundException("No CRLs found for issuer \"" + e.V.h(j10) + "\"");
        }
    }

    protected static void b(LinkedHashSet linkedHashSet, i iVar, List list) throws AnnotatedException {
        for (Object next : list) {
            if (next instanceof s) {
                try {
                    linkedHashSet.addAll(((s) next).b(iVar));
                } catch (StoreException e10) {
                    throw new AnnotatedException("Problem while picking certificates from X.509 store.", e10);
                }
            } else {
                try {
                    linkedHashSet.addAll(i.d(iVar, (CertStore) next));
                } catch (CertStoreException e11) {
                    throw new AnnotatedException("Problem while picking certificates from certificate store.", e11);
                }
            }
        }
    }

    static List<org.bouncycastle.jcajce.d> c(k kVar, Map<b0, org.bouncycastle.jcajce.d> map) throws AnnotatedException {
        if (kVar == null) {
            return Collections.emptyList();
        }
        try {
            v[] K = kVar.K();
            ArrayList arrayList = new ArrayList();
            for (v L : K) {
                w L2 = L.L();
                if (L2 != null && L2.S() == 0) {
                    b0[] S = c0.L(L2.Q()).S();
                    for (b0 b0Var : S) {
                        org.bouncycastle.jcajce.d dVar = map.get(b0Var);
                        if (dVar != null) {
                            arrayList.add(dVar);
                        }
                    }
                }
            }
            return arrayList;
        } catch (Exception e10) {
            throw new AnnotatedException("Distribution points could not be read.", e10);
        }
    }

    protected static void d(v vVar, Collection collection, X509CRLSelector x509CRLSelector) throws AnnotatedException {
        ArrayList<d> arrayList = new ArrayList<>();
        if (vVar.K() != null) {
            b0[] S = vVar.K().S();
            for (int i10 = 0; i10 < S.length; i10++) {
                if (S[i10].n() == 4) {
                    try {
                        arrayList.add(d.L(S[i10].Q()));
                    } catch (IllegalArgumentException e10) {
                        throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", e10);
                    }
                }
            }
        } else if (vVar.L() != null) {
            for (Object add : collection) {
                arrayList.add(add);
            }
        } else {
            throw new AnnotatedException("CRL issuer is omitted from distribution point but no distributionPoint field present.");
        }
        for (d encoded : arrayList) {
            try {
                x509CRLSelector.addIssuerName(encoded.getEncoded());
            } catch (IOException e11) {
                throw new AnnotatedException("Cannot decode CRL issuer information.", e11);
            }
        }
    }

    protected static void e(Date date, X509CRL x509crl, Object obj, a aVar) throws AnnotatedException {
        X509CRLEntry revokedCertificate;
        try {
            boolean p10 = p(x509crl);
            X509Certificate x509Certificate = (X509Certificate) obj;
            d j10 = j(x509Certificate);
            if ((p10 || j10.equals(i(x509crl))) && (revokedCertificate = x509crl.getRevokedCertificate(x509Certificate.getSerialNumber())) != null) {
                if (p10) {
                    X500Principal certificateIssuer = revokedCertificate.getCertificateIssuer();
                    if (!j10.equals(certificateIssuer == null ? i(x509crl) : n(certificateIssuer))) {
                        return;
                    }
                }
                int i10 = 0;
                if (revokedCertificate.hasExtensions()) {
                    try {
                        org.bouncycastle.asn1.k Z = org.bouncycastle.asn1.k.Z(h(revokedCertificate, y.f97634l));
                        if (Z != null) {
                            i10 = Z.e0();
                        }
                    } catch (Exception e10) {
                        throw new AnnotatedException("Reason code CRL entry extension could not be decoded.", e10);
                    }
                }
                Date revocationDate = revokedCertificate.getRevocationDate();
                if (!date.before(revocationDate) || i10 == 0 || i10 == 1 || i10 == 2 || i10 == 10) {
                    aVar.c(i10);
                    aVar.d(revocationDate);
                }
            }
        } catch (CRLException e11) {
            throw new AnnotatedException("Failed check for indirect CRL.", e11);
        }
    }

    protected static Set f(v vVar, Object obj, Date date, List list, List list2) throws AnnotatedException, CRLNotFoundException {
        X509CRLSelector x509CRLSelector = new X509CRLSelector();
        try {
            HashSet hashSet = new HashSet();
            hashSet.add(j((X509Certificate) obj));
            d(vVar, hashSet, x509CRLSelector);
            if (obj instanceof X509Certificate) {
                x509CRLSelector.setCertificateChecking((X509Certificate) obj);
            }
            Set a10 = c.a(new e.b(x509CRLSelector).h(true).g(), date, list, list2);
            a(a10, obj);
            return a10;
        } catch (AnnotatedException e10) {
            throw new AnnotatedException("Could not get issuer information from distribution point.", e10);
        }
    }

    protected static Set g(Date date, X509CRL x509crl, List<CertStore> list, List<org.bouncycastle.jcajce.d> list2) throws AnnotatedException {
        X509CRLSelector x509CRLSelector = new X509CRLSelector();
        try {
            x509CRLSelector.addIssuerName(x509crl.getIssuerX500Principal().getEncoded());
            try {
                org.bouncycastle.asn1.c0 h10 = h(x509crl, y.f97633k);
                BigInteger bigInteger = null;
                BigInteger b02 = h10 != null ? t.Z(h10).b0() : null;
                try {
                    byte[] extensionValue = x509crl.getExtensionValue(f101261a);
                    if (b02 != null) {
                        bigInteger = b02.add(BigInteger.valueOf(1));
                    }
                    x509CRLSelector.setMinCRLNumber(bigInteger);
                    e.b bVar = new e.b(x509CRLSelector);
                    bVar.j(extensionValue);
                    bVar.k(true);
                    bVar.l(b02);
                    Set<X509CRL> a10 = c.a(bVar.g(), date, list, list2);
                    HashSet hashSet = new HashSet();
                    for (X509CRL x509crl2 : a10) {
                        if (o(x509crl2)) {
                            hashSet.add(x509crl2);
                        }
                    }
                    return hashSet;
                } catch (Exception e10) {
                    throw new AnnotatedException("issuing distribution point extension value could not be read", e10);
                }
            } catch (Exception e11) {
                throw new AnnotatedException("cannot extract CRL number extension from CRL", e11);
            }
        } catch (IOException e12) {
            throw new AnnotatedException("cannot extract issuer from CRL.", e12);
        }
    }

    protected static org.bouncycastle.asn1.c0 h(X509Extension x509Extension, org.bouncycastle.asn1.y yVar) throws AnnotatedException {
        byte[] extensionValue = x509Extension.getExtensionValue(yVar.d0());
        if (extensionValue == null) {
            return null;
        }
        return l(yVar, extensionValue);
    }

    private static d i(X509CRL x509crl) {
        return n(x509crl.getIssuerX500Principal());
    }

    private static d j(X509Certificate x509Certificate) {
        return n(x509Certificate.getIssuerX500Principal());
    }

    protected static PublicKey k(List list, int i10, org.bouncycastle.jcajce.util.d dVar) throws CertPathValidatorException {
        DSAPublicKey dSAPublicKey;
        PublicKey publicKey = ((Certificate) list.get(i10)).getPublicKey();
        if (!(publicKey instanceof DSAPublicKey)) {
            return publicKey;
        }
        DSAPublicKey dSAPublicKey2 = (DSAPublicKey) publicKey;
        if (dSAPublicKey2.getParams() != null) {
            return dSAPublicKey2;
        }
        do {
            i10++;
            if (i10 < list.size()) {
                PublicKey publicKey2 = ((X509Certificate) list.get(i10)).getPublicKey();
                if (publicKey2 instanceof DSAPublicKey) {
                    dSAPublicKey = (DSAPublicKey) publicKey2;
                } else {
                    throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
                }
            } else {
                throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
            }
        } while (dSAPublicKey.getParams() == null);
        DSAParams params = dSAPublicKey.getParams();
        try {
            return dVar.b("DSA").generatePublic(new DSAPublicKeySpec(dSAPublicKey2.getY(), params.getP(), params.getQ(), params.getG()));
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    private static org.bouncycastle.asn1.c0 l(org.bouncycastle.asn1.y yVar, byte[] bArr) throws AnnotatedException {
        try {
            return org.bouncycastle.asn1.c0.V(z.Z(bArr).b0());
        } catch (Exception e10) {
            throw new AnnotatedException("exception processing extension " + yVar, e10);
        }
    }

    protected static Date m(org.bouncycastle.jcajce.k kVar, Date date) {
        Date y10 = kVar.y();
        return y10 == null ? date : y10;
    }

    private static d n(X500Principal x500Principal) {
        return d.L(x500Principal.getEncoded());
    }

    private static boolean o(X509CRL x509crl) {
        Set<String> criticalExtensionOIDs = x509crl.getCriticalExtensionOIDs();
        if (criticalExtensionOIDs == null) {
            return false;
        }
        return criticalExtensionOIDs.contains(d.f101254c);
    }

    public static boolean p(X509CRL x509crl) throws CRLException {
        try {
            byte[] extensionValue = x509crl.getExtensionValue(y.f97638p.d0());
            return extensionValue != null && i0.Q(z.Z(extensionValue).b0()).V();
        } catch (Exception e10) {
            throw new CRLException("exception reading IssuingDistributionPoint", e10);
        }
    }
}
