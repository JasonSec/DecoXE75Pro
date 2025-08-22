package org.bouncycastle.x509;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.cert.CRLException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.PKIXParameters;
import java.security.cert.PolicyQualifierInfo;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.i0;
import org.bouncycastle.asn1.x509.s0;
import org.bouncycastle.asn1.x509.t1;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.jcajce.i;
import org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.jce.provider.AnnotatedException;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.provider.w;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.g;
import org.bouncycastle.util.s;

class c {

    /* renamed from: a  reason: collision with root package name */
    protected static final String f102470a = y.f97642t.d0();

    /* renamed from: b  reason: collision with root package name */
    protected static final String f102471b = y.f97632j.d0();

    /* renamed from: c  reason: collision with root package name */
    protected static final String f102472c = y.f97643u.d0();

    /* renamed from: d  reason: collision with root package name */
    protected static final String f102473d = y.f97630h.d0();

    /* renamed from: e  reason: collision with root package name */
    protected static final String f102474e = y.f97640r.d0();

    /* renamed from: f  reason: collision with root package name */
    protected static final String f102475f = y.f97628f.d0();

    /* renamed from: g  reason: collision with root package name */
    protected static final String f102476g = y.f97648z.d0();

    /* renamed from: h  reason: collision with root package name */
    protected static final String f102477h = y.f97638p.d0();

    /* renamed from: i  reason: collision with root package name */
    protected static final String f102478i = y.f97637o.d0();

    /* renamed from: j  reason: collision with root package name */
    protected static final String f102479j = y.f97645w.d0();

    /* renamed from: k  reason: collision with root package name */
    protected static final String f102480k = y.f97633k.d0();

    /* renamed from: l  reason: collision with root package name */
    protected static final String f102481l = "2.5.29.32.0";

    /* renamed from: m  reason: collision with root package name */
    protected static final int f102482m = 5;

    /* renamed from: n  reason: collision with root package name */
    protected static final int f102483n = 6;

    /* renamed from: o  reason: collision with root package name */
    protected static final String[] f102484o = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    c() {
    }

    protected static Collection a(i iVar, List list) throws AnnotatedException {
        HashSet hashSet = new HashSet();
        for (Object next : list) {
            if (next instanceof s) {
                try {
                    hashSet.addAll(((s) next).b(iVar));
                } catch (StoreException e10) {
                    throw new AnnotatedException("Problem while picking certificates from X.509 store.", e10);
                }
            } else {
                try {
                    hashSet.addAll(i.d(iVar, (CertStore) next));
                } catch (CertStoreException e11) {
                    throw new AnnotatedException("Problem while picking certificates from certificate store.", e11);
                }
            }
        }
        return hashSet;
    }

    protected static Collection b(k kVar, List list) throws AnnotatedException {
        HashSet hashSet = new HashSet();
        for (Object next : list) {
            if (next instanceof r) {
                try {
                    hashSet.addAll(((r) next).b(kVar));
                } catch (StoreException e10) {
                    throw new AnnotatedException("Problem while picking certificates from X.509 store.", e10);
                }
            }
        }
        return hashSet;
    }

    protected static Collection c(o oVar, List list) throws AnnotatedException {
        HashSet hashSet = new HashSet();
        CertificateFactory certificateFactory = new CertificateFactory();
        for (Object next : list) {
            if (next instanceof s) {
                try {
                    for (Object next2 : ((s) next).b(oVar)) {
                        if (next2 instanceof g) {
                            next2 = certificateFactory.engineGenerateCertificate(new ByteArrayInputStream(((g) next2).getEncoded()));
                        } else if (!(next2 instanceof Certificate)) {
                            throw new AnnotatedException("Unknown object found in certificate store.");
                        }
                        hashSet.add(next2);
                    }
                    continue;
                } catch (StoreException e10) {
                    throw new AnnotatedException("Problem while picking certificates from X.509 store.", e10);
                } catch (IOException e11) {
                    throw new AnnotatedException("Problem while extracting certificates from X.509 store.", e11);
                } catch (CertificateException e12) {
                    throw new AnnotatedException("Problem while extracting certificates from X.509 store.", e12);
                }
            } else {
                try {
                    hashSet.addAll(((CertStore) next).getCertificates(oVar));
                } catch (CertStoreException e13) {
                    throw new AnnotatedException("Problem while picking certificates from certificate store.", e13);
                }
            }
        }
        return hashSet;
    }

    protected static b d(PublicKey publicKey) throws CertPathValidatorException {
        try {
            return c1.L(new org.bouncycastle.asn1.s(publicKey.getEncoded()).r()).K();
        } catch (Exception e10) {
            throw new ExtCertPathValidatorException("Subject public key cannot be decoded.", e10);
        }
    }

    protected static void e(Date date, X509CRL x509crl, Object obj, d dVar) throws AnnotatedException {
        X509CRLEntry x509CRLEntry;
        k kVar;
        try {
            if (p(x509crl)) {
                x509CRLEntry = x509crl.getRevokedCertificate(l(obj));
                if (x509CRLEntry != null) {
                    X500Principal certificateIssuer = x509CRLEntry.getCertificateIssuer();
                    if (certificateIssuer == null) {
                        certificateIssuer = h(x509crl);
                    }
                    if (!f(obj).equals(certificateIssuer)) {
                        return;
                    }
                } else {
                    return;
                }
            } else if (!f(obj).equals(h(x509crl)) || (x509CRLEntry = x509crl.getRevokedCertificate(l(obj))) == null) {
                return;
            }
            if (x509CRLEntry.hasExtensions()) {
                try {
                    kVar = k.Z(g(x509CRLEntry, t1.f97524k.d0()));
                } catch (Exception e10) {
                    throw new AnnotatedException("Reason code CRL entry extension could not be decoded.", e10);
                }
            } else {
                kVar = null;
            }
            int e02 = kVar == null ? 0 : kVar.e0();
            if (date.getTime() >= x509CRLEntry.getRevocationDate().getTime() || e02 == 0 || e02 == 1 || e02 == 2 || e02 == 10) {
                dVar.c(e02);
                dVar.d(x509CRLEntry.getRevocationDate());
            }
        } catch (CRLException e11) {
            throw new AnnotatedException("Failed check for indirect CRL.", e11);
        }
    }

    protected static X500Principal f(Object obj) {
        return obj instanceof X509Certificate ? ((X509Certificate) obj).getIssuerX500Principal() : (X500Principal) ((l) obj).g().b()[0];
    }

    protected static c0 g(X509Extension x509Extension, String str) throws AnnotatedException {
        byte[] extensionValue = x509Extension.getExtensionValue(str);
        if (extensionValue == null) {
            return null;
        }
        return j(str, extensionValue);
    }

    protected static X500Principal h(X509CRL x509crl) {
        return x509crl.getIssuerX500Principal();
    }

    protected static PublicKey i(List list, int i10) throws CertPathValidatorException {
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
            return KeyFactory.getInstance("DSA", BouncyCastleProvider.PROVIDER_NAME).generatePublic(new DSAPublicKeySpec(dSAPublicKey2.getY(), params.getP(), params.getQ(), params.getG()));
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    private static c0 j(String str, byte[] bArr) throws AnnotatedException {
        try {
            return new org.bouncycastle.asn1.s(((z) new org.bouncycastle.asn1.s(bArr).r()).b0()).r();
        } catch (Exception e10) {
            throw new AnnotatedException("exception processing extension " + str, e10);
        }
    }

    protected static final Set k(f0 f0Var) throws CertPathValidatorException {
        HashSet hashSet = new HashSet();
        if (f0Var == null) {
            return hashSet;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b0 b10 = b0.b(byteArrayOutputStream);
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            try {
                b10.x((h) d02.nextElement());
                hashSet.add(new PolicyQualifierInfo(byteArrayOutputStream.toByteArray()));
                byteArrayOutputStream.reset();
            } catch (IOException e10) {
                throw new ExtCertPathValidatorException("Policy qualifier info cannot be decoded.", e10);
            }
        }
        return hashSet;
    }

    private static BigInteger l(Object obj) {
        return obj instanceof X509Certificate ? ((X509Certificate) obj).getSerialNumber() : ((l) obj).getSerialNumber();
    }

    protected static X500Principal m(X509Certificate x509Certificate) {
        return x509Certificate.getSubjectX500Principal();
    }

    protected static Date n(PKIXParameters pKIXParameters, Date date) {
        Date date2 = pKIXParameters.getDate();
        return date2 == null ? date : date2;
    }

    protected static boolean o(Set set) {
        return set == null || set.contains("2.5.29.32.0") || set.isEmpty();
    }

    static boolean p(X509CRL x509crl) throws CRLException {
        try {
            byte[] extensionValue = x509crl.getExtensionValue(y.f97638p.d0());
            return extensionValue != null && i0.Q(z.Z(extensionValue).b0()).V();
        } catch (Exception e10) {
            throw new CRLException("Exception reading IssuingDistributionPoint: " + e10);
        }
    }

    protected static boolean q(X509Certificate x509Certificate) {
        return x509Certificate.getSubjectDN().equals(x509Certificate.getIssuerDN());
    }

    protected static void r(int i10, List[] listArr, String str, Map map, X509Certificate x509Certificate) throws AnnotatedException, CertPathValidatorException {
        boolean z10;
        Set set;
        Iterator it2 = listArr[i10].iterator();
        while (true) {
            if (!it2.hasNext()) {
                z10 = false;
                break;
            }
            w wVar = (w) it2.next();
            if (wVar.getValidPolicy().equals(str)) {
                wVar.f((Set) map.get(str));
                z10 = true;
                break;
            }
        }
        if (!z10) {
            for (w wVar2 : listArr[i10]) {
                if ("2.5.29.32.0".equals(wVar2.getValidPolicy())) {
                    try {
                        Enumeration d02 = f0.a0(g(x509Certificate, f102470a)).d0();
                        while (true) {
                            if (!d02.hasMoreElements()) {
                                set = null;
                                break;
                            }
                            try {
                                s0 J = s0.J(d02.nextElement());
                                if ("2.5.29.32.0".equals(J.K().d0())) {
                                    try {
                                        set = k(J.L());
                                        break;
                                    } catch (CertPathValidatorException e10) {
                                        throw new ExtCertPathValidatorException("Policy qualifier info set could not be built.", e10);
                                    }
                                }
                            } catch (Exception e11) {
                                throw new AnnotatedException("Policy information cannot be decoded.", e11);
                            }
                        }
                        Set set2 = set;
                        boolean contains = x509Certificate.getCriticalExtensionOIDs() != null ? x509Certificate.getCriticalExtensionOIDs().contains(f102470a) : false;
                        w wVar3 = (w) wVar2.getParent();
                        if ("2.5.29.32.0".equals(wVar3.getValidPolicy())) {
                            w wVar4 = new w(new ArrayList(), i10, (Set) map.get(str), wVar3, set2, str, contains);
                            wVar3.a(wVar4);
                            listArr[i10].add(wVar4);
                            return;
                        }
                        return;
                    } catch (Exception e12) {
                        throw new AnnotatedException("Certificate policies cannot be decoded.", e12);
                    }
                }
            }
        }
    }

    protected static w s(int i10, List[] listArr, String str, w wVar) {
        Iterator it2 = listArr[i10].iterator();
        while (it2.hasNext()) {
            w wVar2 = (w) it2.next();
            if (wVar2.getValidPolicy().equals(str)) {
                ((w) wVar2.getParent()).d(wVar2);
                it2.remove();
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    List list = listArr[i11];
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        w wVar3 = (w) list.get(i12);
                        if (!wVar3.c() && (wVar = v(wVar, listArr, wVar3)) == null) {
                            break;
                        }
                    }
                }
            }
        }
        return wVar;
    }

    protected static boolean t(int i10, List[] listArr, org.bouncycastle.asn1.y yVar, Set set) {
        List list = listArr[i10 - 1];
        for (int i11 = 0; i11 < list.size(); i11++) {
            w wVar = (w) list.get(i11);
            if (wVar.getExpectedPolicies().contains(yVar.d0())) {
                HashSet hashSet = new HashSet();
                hashSet.add(yVar.d0());
                w wVar2 = new w(new ArrayList(), i10, hashSet, wVar, set, yVar.d0(), false);
                wVar.a(wVar2);
                listArr[i10].add(wVar2);
                return true;
            }
        }
        return false;
    }

    protected static void u(int i10, List[] listArr, org.bouncycastle.asn1.y yVar, Set set) {
        List list = listArr[i10 - 1];
        for (int i11 = 0; i11 < list.size(); i11++) {
            w wVar = (w) list.get(i11);
            if ("2.5.29.32.0".equals(wVar.getValidPolicy())) {
                HashSet hashSet = new HashSet();
                hashSet.add(yVar.d0());
                w wVar2 = new w(new ArrayList(), i10, hashSet, wVar, set, yVar.d0(), false);
                wVar.a(wVar2);
                listArr[i10].add(wVar2);
                return;
            }
        }
    }

    protected static w v(w wVar, List[] listArr, w wVar2) {
        w wVar3 = (w) wVar2.getParent();
        if (wVar == null) {
            return null;
        }
        if (wVar3 == null) {
            for (int i10 = 0; i10 < listArr.length; i10++) {
                listArr[i10] = new ArrayList();
            }
            return null;
        }
        wVar3.d(wVar2);
        w(listArr, wVar2);
        return wVar;
    }

    private static void w(List[] listArr, w wVar) {
        listArr[wVar.getDepth()].remove(wVar);
        if (wVar.c()) {
            Iterator children = wVar.getChildren();
            while (children.hasNext()) {
                w(listArr, (w) children.next());
            }
        }
    }

    protected static void x(X509Certificate x509Certificate, PublicKey publicKey, String str) throws GeneralSecurityException {
        if (str == null) {
            x509Certificate.verify(publicKey);
        } else {
            x509Certificate.verify(publicKey, str);
        }
    }
}
