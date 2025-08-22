package org.bouncycastle.pkix.jcajce;

import java.io.IOException;
import java.security.PublicKey;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.i0;
import org.bouncycastle.asn1.x509.j;
import org.bouncycastle.asn1.x509.v;
import org.bouncycastle.asn1.x509.w;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.jcajce.e;
import org.bouncycastle.jcajce.i;
import org.bouncycastle.jcajce.j;
import org.bouncycastle.jcajce.k;
import org.bouncycastle.util.a;

class d {

    /* renamed from: a  reason: collision with root package name */
    public static final String f101252a = y.f97638p.d0();

    /* renamed from: b  reason: collision with root package name */
    public static final String f101253b = y.f97647y.d0();

    /* renamed from: c  reason: collision with root package name */
    public static final String f101254c = y.f97637o.d0();

    /* renamed from: d  reason: collision with root package name */
    public static final String f101255d = y.f97632j.d0();

    /* renamed from: e  reason: collision with root package name */
    public static final String f101256e = y.f97644v.d0();

    /* renamed from: f  reason: collision with root package name */
    protected static final int f101257f = 5;

    /* renamed from: g  reason: collision with root package name */
    protected static final int f101258g = 6;

    d() {
    }

    static void a(v vVar, k kVar, Date date, Date date2, X509Certificate x509Certificate, X509Certificate x509Certificate2, PublicKey publicKey, a aVar, e eVar, List list, org.bouncycastle.jcajce.util.d dVar) throws AnnotatedException, CRLNotFoundException {
        Iterator it2;
        Set<String> criticalExtensionOIDs;
        v vVar2 = vVar;
        k kVar2 = kVar;
        Date date3 = date2;
        X509Certificate x509Certificate3 = x509Certificate;
        a aVar2 = aVar;
        e eVar2 = eVar;
        if (date2.getTime() <= date.getTime()) {
            Iterator it3 = f.f(vVar2, x509Certificate3, date3, kVar.o(), kVar.l()).iterator();
            boolean z10 = false;
            e = null;
            while (it3.hasNext() && aVar.a() == 11 && !eVar.e()) {
                try {
                    X509CRL x509crl = (X509CRL) it3.next();
                    e g10 = g(x509crl, vVar2);
                    if (!g10.c(eVar2)) {
                        continue;
                    } else {
                        e eVar3 = g10;
                        it2 = it3;
                        X509CRL x509crl2 = x509crl;
                        AnnotatedException annotatedException = e;
                        try {
                            X509CRL j10 = kVar.E() ? j(f.g(date3, x509crl2, kVar.o(), kVar.l()), i(x509crl2, h(x509crl, x509Certificate, x509Certificate2, publicKey, kVar, list, dVar))) : null;
                            if (kVar.z() != 1) {
                                if (x509Certificate.getNotAfter().getTime() < x509crl2.getThisUpdate().getTime()) {
                                    throw new AnnotatedException("No valid CRL for current time found.");
                                }
                            }
                            d(vVar2, x509Certificate3, x509crl2);
                            e(vVar2, x509Certificate3, x509crl2);
                            f(j10, x509crl2, kVar2);
                            k(date3, j10, x509Certificate3, aVar2, kVar2);
                            l(date3, x509crl2, x509Certificate3, aVar2);
                            if (aVar.a() == 8) {
                                aVar2.c(11);
                            }
                            eVar2.a(eVar3);
                            Set<String> criticalExtensionOIDs2 = x509crl2.getCriticalExtensionOIDs();
                            if (criticalExtensionOIDs2 != null) {
                                HashSet hashSet = new HashSet(criticalExtensionOIDs2);
                                hashSet.remove(y.f97638p.d0());
                                hashSet.remove(y.f97637o.d0());
                                if (!hashSet.isEmpty()) {
                                    throw new AnnotatedException("CRL contains unsupported critical extensions.");
                                }
                            }
                            if (!(j10 == null || (criticalExtensionOIDs = j10.getCriticalExtensionOIDs()) == null)) {
                                HashSet hashSet2 = new HashSet(criticalExtensionOIDs);
                                hashSet2.remove(y.f97638p.d0());
                                hashSet2.remove(y.f97637o.d0());
                                if (!hashSet2.isEmpty()) {
                                    throw new AnnotatedException("Delta CRL contains unsupported critical extension.");
                                }
                            }
                            z10 = true;
                            it3 = it2;
                            e = annotatedException;
                        } catch (AnnotatedException e10) {
                            e = e10;
                            it3 = it2;
                        }
                    }
                } catch (AnnotatedException e11) {
                    e = e11;
                    it2 = it3;
                    it3 = it2;
                }
            }
            AnnotatedException annotatedException2 = e;
            if (!z10) {
                throw annotatedException2;
            }
            return;
        }
        throw new AnnotatedException("Validation time is in future.");
    }

    protected static Set b(k kVar, Date date, X509Certificate x509Certificate, X509CRL x509crl) throws AnnotatedException {
        HashSet hashSet = new HashSet();
        if (kVar.E()) {
            try {
                org.bouncycastle.asn1.y yVar = y.f97647y;
                org.bouncycastle.asn1.x509.k L = org.bouncycastle.asn1.x509.k.L(f.h(x509Certificate, yVar));
                if (L == null) {
                    try {
                        L = org.bouncycastle.asn1.x509.k.L(f.h(x509crl, yVar));
                    } catch (AnnotatedException e10) {
                        throw new AnnotatedException("Freshest CRL extension could not be decoded from CRL.", e10);
                    }
                }
                if (L != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(kVar.l());
                    try {
                        arrayList.addAll(f.c(L, kVar.s()));
                        try {
                            hashSet.addAll(f.g(date, x509crl, kVar.o(), arrayList));
                        } catch (AnnotatedException e11) {
                            throw new AnnotatedException("Exception obtaining delta CRLs.", e11);
                        }
                    } catch (AnnotatedException e12) {
                        throw new AnnotatedException("No new delta CRL locations could be added from Freshest CRL extension.", e12);
                    }
                }
            } catch (AnnotatedException e13) {
                throw new AnnotatedException("Freshest CRL extension could not be decoded from certificate.", e13);
            }
        }
        return hashSet;
    }

    protected static Set[] c(k kVar, Date date, Date date2, X509Certificate x509Certificate, X509CRL x509crl) throws AnnotatedException {
        X509CRLSelector x509CRLSelector = new X509CRLSelector();
        x509CRLSelector.setCertificateChecking(x509Certificate);
        try {
            x509CRLSelector.addIssuerName(x509crl.getIssuerX500Principal().getEncoded());
            Set a10 = c.a(new e.b(x509CRLSelector).h(true).g(), date2, kVar.o(), kVar.l());
            HashSet hashSet = new HashSet();
            if (kVar.E()) {
                try {
                    hashSet.addAll(f.g(date2, x509crl, kVar.o(), kVar.l()));
                } catch (AnnotatedException e10) {
                    throw new AnnotatedException("Exception obtaining delta CRLs.", e10);
                }
            }
            return new Set[]{a10, hashSet};
        } catch (IOException e11) {
            throw new AnnotatedException("Cannot extract issuer from CRL." + e11, e11);
        }
    }

    protected static void d(v vVar, Object obj, X509CRL x509crl) throws AnnotatedException {
        c0 h10 = f.h(x509crl, y.f97638p);
        boolean z10 = true;
        boolean z11 = h10 != null && i0.Q(h10).V();
        byte[] encoded = x509crl.getIssuerX500Principal().getEncoded();
        if (vVar.K() != null) {
            b0[] S = vVar.K().S();
            boolean z12 = false;
            for (int i10 = 0; i10 < S.length; i10++) {
                if (S[i10].n() == 4) {
                    try {
                        if (a.g(S[i10].Q().o().getEncoded(), encoded)) {
                            z12 = true;
                        }
                    } catch (IOException e10) {
                        throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", e10);
                    }
                }
            }
            if (z12 && !z11) {
                throw new AnnotatedException("Distribution point contains cRLIssuer field but CRL is not indirect.");
            } else if (z12) {
                z10 = z12;
            } else {
                throw new AnnotatedException("CRL issuer of CRL does not match CRL issuer of distribution point.");
            }
        } else if (!x509crl.getIssuerX500Principal().equals(((X509Certificate) obj).getIssuerX500Principal())) {
            z10 = false;
        }
        if (!z10) {
            throw new AnnotatedException("Cannot find matching CRL issuer for certificate.");
        }
    }

    protected static void e(v vVar, Object obj, X509CRL x509crl) throws AnnotatedException {
        b0[] b0VarArr;
        try {
            i0 Q = i0.Q(f.h(x509crl, y.f97638p));
            if (Q != null) {
                if (Q.L() != null) {
                    w L = i0.Q(Q).L();
                    ArrayList arrayList = new ArrayList();
                    boolean z10 = false;
                    if (L.S() == 0) {
                        b0[] S = org.bouncycastle.asn1.x509.c0.L(L.Q()).S();
                        for (b0 add : S) {
                            arrayList.add(add);
                        }
                    }
                    if (L.S() == 1) {
                        i iVar = new i();
                        try {
                            Enumeration d02 = f0.a0(x509crl.getIssuerX500Principal().getEncoded()).d0();
                            while (d02.hasMoreElements()) {
                                iVar.a((h) d02.nextElement());
                            }
                            iVar.a(L.Q());
                            arrayList.add(new b0(org.bouncycastle.asn1.x500.d.L(new j2(iVar))));
                        } catch (Exception e10) {
                            throw new AnnotatedException("Could not read CRL issuer.", e10);
                        }
                    }
                    if (vVar.L() != null) {
                        w L2 = vVar.L();
                        b0[] S2 = L2.S() == 0 ? org.bouncycastle.asn1.x509.c0.L(L2.Q()).S() : null;
                        if (L2.S() == 1) {
                            if (vVar.K() != null) {
                                b0VarArr = vVar.K().S();
                            } else {
                                b0VarArr = new b0[1];
                                try {
                                    b0VarArr[0] = new b0(org.bouncycastle.asn1.x500.d.L(((X509Certificate) obj).getIssuerX500Principal().getEncoded()));
                                } catch (Exception e11) {
                                    throw new AnnotatedException("Could not read certificate issuer.", e11);
                                }
                            }
                            S2 = b0VarArr;
                            for (int i10 = 0; i10 < S2.length; i10++) {
                                Enumeration d03 = f0.a0(S2[i10].Q().o()).d0();
                                i iVar2 = new i();
                                while (d03.hasMoreElements()) {
                                    iVar2.a((h) d03.nextElement());
                                }
                                iVar2.a(L2.Q());
                                S2[i10] = new b0(org.bouncycastle.asn1.x500.d.L(new j2(iVar2)));
                            }
                        }
                        if (S2 != null) {
                            int i11 = 0;
                            while (true) {
                                if (i11 >= S2.length) {
                                    break;
                                } else if (arrayList.contains(S2[i11])) {
                                    z10 = true;
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                        }
                        if (!z10) {
                            throw new AnnotatedException("No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.");
                        }
                    } else if (vVar.K() != null) {
                        b0[] S3 = vVar.K().S();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= S3.length) {
                                break;
                            } else if (arrayList.contains(S3[i12])) {
                                z10 = true;
                                break;
                            } else {
                                i12++;
                            }
                        }
                        if (!z10) {
                            throw new AnnotatedException("No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.");
                        }
                    } else {
                        throw new AnnotatedException("Either the cRLIssuer or the distributionPoint field must be contained in DistributionPoint.");
                    }
                }
                try {
                    j K = j.K(f.h((X509Extension) obj, y.f97632j));
                    if (obj instanceof X509Certificate) {
                        if (Q.Y() && K != null && K.S()) {
                            throw new AnnotatedException("CA Cert CRL only contains user certificates.");
                        } else if (Q.X() && (K == null || !K.S())) {
                            throw new AnnotatedException("End CRL only contains CA certificates.");
                        }
                    }
                    if (Q.W()) {
                        throw new AnnotatedException("onlyContainsAttributeCerts boolean is asserted.");
                    }
                } catch (Exception e12) {
                    throw new AnnotatedException("Basic constraints extension could not be decoded.", e12);
                }
            }
        } catch (Exception e13) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e13);
        }
    }

    protected static void f(X509CRL x509crl, X509CRL x509crl2, k kVar) throws AnnotatedException {
        if (x509crl != null) {
            try {
                org.bouncycastle.asn1.y yVar = y.f97638p;
                i0 Q = i0.Q(f.h(x509crl2, yVar));
                if (!kVar.E()) {
                    return;
                }
                if (x509crl.getIssuerX500Principal().equals(x509crl2.getIssuerX500Principal())) {
                    try {
                        i0 Q2 = i0.Q(f.h(x509crl, yVar));
                        boolean z10 = true;
                        if (Q != null ? !Q.equals(Q2) : Q2 != null) {
                            z10 = false;
                        }
                        if (z10) {
                            try {
                                org.bouncycastle.asn1.y yVar2 = y.f97644v;
                                c0 h10 = f.h(x509crl2, yVar2);
                                try {
                                    c0 h11 = f.h(x509crl, yVar2);
                                    if (h10 == null) {
                                        throw new AnnotatedException("CRL authority key identifier is null.");
                                    } else if (h11 == null) {
                                        throw new AnnotatedException("Delta CRL authority key identifier is null.");
                                    } else if (!h10.T(h11)) {
                                        throw new AnnotatedException("Delta CRL authority key identifier does not match complete CRL authority key identifier.");
                                    }
                                } catch (AnnotatedException e10) {
                                    throw new AnnotatedException("Authority key identifier extension could not be extracted from delta CRL.", e10);
                                }
                            } catch (AnnotatedException e11) {
                                throw new AnnotatedException("Authority key identifier extension could not be extracted from complete CRL.", e11);
                            }
                        } else {
                            throw new AnnotatedException("Issuing distribution point extension from delta CRL and complete CRL does not match.");
                        }
                    } catch (Exception e12) {
                        throw new AnnotatedException("Issuing distribution point extension from delta CRL could not be decoded.", e12);
                    }
                } else {
                    throw new AnnotatedException("complete CRL issuer does not match delta CRL issuer");
                }
            } catch (Exception e13) {
                throw new AnnotatedException("issuing distribution point extension could not be decoded.", e13);
            }
        }
    }

    protected static e g(X509CRL x509crl, v vVar) throws AnnotatedException {
        try {
            i0 Q = i0.Q(f.h(x509crl, y.f97638p));
            if (Q != null && Q.T() != null && vVar.T() != null) {
                return new e(vVar.T()).d(new e(Q.T()));
            }
            if ((Q == null || Q.T() == null) && vVar.T() == null) {
                return e.f101259b;
            }
            return (vVar.T() == null ? e.f101259b : new e(vVar.T())).d(Q == null ? e.f101259b : new e(Q.T()));
        } catch (Exception e10) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e10);
        }
    }

    protected static Set h(X509CRL x509crl, Object obj, X509Certificate x509Certificate, PublicKey publicKey, k kVar, List list, org.bouncycastle.jcajce.util.d dVar) throws AnnotatedException {
        int i10;
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(x509crl.getIssuerX500Principal().getEncoded());
            org.bouncycastle.jcajce.i<? extends Certificate> a10 = new i.b(x509CertSelector).a();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                f.b(linkedHashSet, a10, kVar.p());
                f.b(linkedHashSet, a10, kVar.o());
                linkedHashSet.add(x509Certificate);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = linkedHashSet.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    X509Certificate x509Certificate2 = (X509Certificate) it2.next();
                    if (x509Certificate2.equals(x509Certificate)) {
                        arrayList.add(x509Certificate2);
                        arrayList2.add(publicKey);
                    } else {
                        try {
                            CertPathBuilder n10 = dVar.n("PKIX");
                            X509CertSelector x509CertSelector2 = new X509CertSelector();
                            x509CertSelector2.setCertificate(x509Certificate2);
                            k.b s10 = new k.b(kVar).s(new i.b(x509CertSelector2).a());
                            if (list.contains(x509Certificate2)) {
                                s10.r(false);
                            } else {
                                s10.r(true);
                            }
                            List<? extends Certificate> certificates = n10.build(new j.b(s10.q()).e()).getCertPath().getCertificates();
                            arrayList.add(x509Certificate2);
                            arrayList2.add(f.k(certificates, 0, dVar));
                        } catch (CertPathBuilderException e10) {
                            throw new AnnotatedException("CertPath for CRL signer failed to validate.", e10);
                        } catch (CertPathValidatorException e11) {
                            throw new AnnotatedException("Public key of issuer certificate of CRL could not be retrieved.", e11);
                        } catch (Exception e12) {
                            throw new AnnotatedException(e12.getMessage());
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                AnnotatedException annotatedException = null;
                for (i10 = 0; i10 < arrayList.size(); i10++) {
                    boolean[] keyUsage = ((X509Certificate) arrayList.get(i10)).getKeyUsage();
                    if (keyUsage == null || (keyUsage.length > 6 && keyUsage[6])) {
                        hashSet.add(arrayList2.get(i10));
                    } else {
                        annotatedException = new AnnotatedException("Issuer certificate key usage extension does not permit CRL signing.");
                    }
                }
                if (hashSet.isEmpty() && annotatedException == null) {
                    throw new AnnotatedException("Cannot find a valid issuer certificate.");
                } else if (!hashSet.isEmpty() || annotatedException == null) {
                    return hashSet;
                } else {
                    throw annotatedException;
                }
            } catch (AnnotatedException e13) {
                throw new AnnotatedException("Issuer certificate for CRL cannot be searched.", e13);
            }
        } catch (IOException e14) {
            throw new AnnotatedException("subject criteria for certificate selector to find issuer certificate for CRL could not be set", e14);
        }
    }

    protected static PublicKey i(X509CRL x509crl, Set set) throws AnnotatedException {
        Iterator it2 = set.iterator();
        Exception e10 = null;
        while (it2.hasNext()) {
            PublicKey publicKey = (PublicKey) it2.next();
            try {
                x509crl.verify(publicKey);
                return publicKey;
            } catch (Exception e11) {
                e10 = e11;
            }
        }
        throw new AnnotatedException("Cannot verify CRL.", e10);
    }

    protected static X509CRL j(Set set, PublicKey publicKey) throws AnnotatedException {
        Iterator it2 = set.iterator();
        Exception e10 = null;
        while (it2.hasNext()) {
            X509CRL x509crl = (X509CRL) it2.next();
            try {
                x509crl.verify(publicKey);
                return x509crl;
            } catch (Exception e11) {
                e10 = e11;
            }
        }
        if (e10 == null) {
            return null;
        }
        throw new AnnotatedException("Cannot verify delta CRL.", e10);
    }

    protected static void k(Date date, X509CRL x509crl, Object obj, a aVar, k kVar) throws AnnotatedException {
        if (kVar.E() && x509crl != null) {
            f.e(date, x509crl, obj, aVar);
        }
    }

    protected static void l(Date date, X509CRL x509crl, Object obj, a aVar) throws AnnotatedException {
        if (aVar.a() == 11) {
            f.e(date, x509crl, obj, aVar);
        }
    }
}
