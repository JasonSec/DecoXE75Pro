package org.bouncycastle.jce.provider;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.net.URI;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateParsingException;
import java.security.cert.PolicyQualifierInfo;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import no.a;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.s0;
import org.bouncycastle.asn1.x509.v;
import org.bouncycastle.asn1.x509.w;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.jcajce.d;
import org.bouncycastle.jcajce.e;
import org.bouncycastle.jcajce.g;
import org.bouncycastle.jcajce.h;
import org.bouncycastle.jcajce.i;
import org.bouncycastle.jcajce.j;
import org.bouncycastle.jcajce.k;
import org.bouncycastle.jce.exception.ExtCertPathBuilderException;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.p;
import org.bouncycastle.util.s;
import org.bouncycastle.x509.l;

class e {

    /* renamed from: a  reason: collision with root package name */
    protected static final String f99673a = y.f97642t.d0();

    /* renamed from: b  reason: collision with root package name */
    protected static final String f99674b = y.f97632j.d0();

    /* renamed from: c  reason: collision with root package name */
    protected static final String f99675c = y.f97643u.d0();

    /* renamed from: d  reason: collision with root package name */
    protected static final String f99676d = y.f97630h.d0();

    /* renamed from: e  reason: collision with root package name */
    protected static final String f99677e = y.f97640r.d0();

    /* renamed from: f  reason: collision with root package name */
    protected static final String f99678f = y.f97628f.d0();

    /* renamed from: g  reason: collision with root package name */
    protected static final String f99679g = y.f97648z.d0();

    /* renamed from: h  reason: collision with root package name */
    protected static final String f99680h = y.f97638p.d0();

    /* renamed from: i  reason: collision with root package name */
    protected static final String f99681i = y.f97637o.d0();

    /* renamed from: j  reason: collision with root package name */
    protected static final String f99682j = y.f97645w.d0();

    /* renamed from: k  reason: collision with root package name */
    protected static final String f99683k = y.f97647y.d0();

    /* renamed from: l  reason: collision with root package name */
    protected static final String f99684l = y.f97641s.d0();

    /* renamed from: m  reason: collision with root package name */
    protected static final String f99685m = y.f97644v.d0();

    /* renamed from: n  reason: collision with root package name */
    protected static final String f99686n = "2.5.29.32.0";

    /* renamed from: o  reason: collision with root package name */
    protected static final String f99687o = y.f97633k.d0();

    /* renamed from: p  reason: collision with root package name */
    protected static final int f99688p = 5;

    /* renamed from: q  reason: collision with root package name */
    protected static final int f99689q = 6;

    /* renamed from: r  reason: collision with root package name */
    protected static final String[] f99690r = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    e() {
    }

    protected static boolean A(int i10, List[] listArr, org.bouncycastle.asn1.y yVar, Set set) {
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

    protected static void B(int i10, List[] listArr, org.bouncycastle.asn1.y yVar, Set set) {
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

    protected static w C(w wVar, List[] listArr, w wVar2) {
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
        D(listArr, wVar2);
        return wVar;
    }

    private static void D(List[] listArr, w wVar) {
        listArr[wVar.getDepth()].remove(wVar);
        if (wVar.c()) {
            Iterator children = wVar.getChildren();
            while (children.hasNext()) {
                D(listArr, (w) children.next());
            }
        }
    }

    protected static void E(X509Certificate x509Certificate, PublicKey publicKey, String str) throws GeneralSecurityException {
        if (str == null) {
            x509Certificate.verify(publicKey);
        } else {
            x509Certificate.verify(publicKey, str);
        }
    }

    static void a(g gVar, Set set, Object obj) throws RecoverableCertPathValidatorException {
        if (!set.isEmpty()) {
            return;
        }
        if (obj instanceof l) {
            throw new RecoverableCertPathValidatorException("No CRLs found for issuer \"" + ((l) obj).g().b()[0] + "\"", (Throwable) null, gVar.a(), gVar.b());
        }
        throw new RecoverableCertPathValidatorException("No CRLs found for issuer \"" + org.bouncycastle.asn1.x500.style.e.V.h(x.e((X509Certificate) obj)) + "\"", (Throwable) null, gVar.a(), gVar.b());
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

    static Collection c(X509Certificate x509Certificate, List<CertStore> list, List<h> list2) throws AnnotatedException {
        byte[] T;
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(x.e(x509Certificate).getEncoded());
            try {
                byte[] extensionValue = x509Certificate.getExtensionValue(f99685m);
                if (!(extensionValue == null || (T = org.bouncycastle.asn1.x509.i.Q(z.Z(extensionValue).b0()).T()) == null)) {
                    x509CertSelector.setSubjectKeyIdentifier(new f2(T).getEncoded());
                }
            } catch (Exception unused) {
            }
            i<? extends Certificate> a10 = new i.b(x509CertSelector).a();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                b(linkedHashSet, a10, list);
                b(linkedHashSet, a10, list2);
                return linkedHashSet;
            } catch (AnnotatedException e10) {
                throw new AnnotatedException("Issuer certificate cannot be searched.", e10);
            }
        } catch (Exception e11) {
            throw new AnnotatedException("Subject criteria for certificate selector to find issuer certificate could not be set.", e11);
        }
    }

    static Collection d(j jVar) throws CertPathBuilderException {
        k a10 = jVar.a();
        i w10 = a10.w();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            b(linkedHashSet, w10, a10.p());
            b(linkedHashSet, w10, a10.o());
            if (!linkedHashSet.isEmpty()) {
                return linkedHashSet;
            }
            Certificate b10 = w10.b();
            if (b10 != null) {
                return Collections.singleton(b10);
            }
            throw new CertPathBuilderException("No certificate found matching targetConstraints.");
        } catch (AnnotatedException e10) {
            throw new ExtCertPathBuilderException("Error finding target certificate.", e10);
        }
    }

    protected static TrustAnchor e(X509Certificate x509Certificate, Set set) throws AnnotatedException {
        return f(x509Certificate, set, (String) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0072 A[SYNTHETIC, Splitter:B:24:0x0072] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0015 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static java.security.cert.TrustAnchor f(java.security.cert.X509Certificate r8, java.util.Set r9, java.lang.String r10) throws org.bouncycastle.jce.provider.AnnotatedException {
        /*
            java.security.cert.X509CertSelector r0 = new java.security.cert.X509CertSelector
            r0.<init>()
            javax.security.auth.x500.X500Principal r1 = r8.getIssuerX500Principal()
            r0.setSubject(r1)
            java.util.Iterator r9 = r9.iterator()
            r2 = 0
            r3 = r2
            r4 = r3
            r5 = r4
            r6 = r5
        L_0x0015:
            boolean r7 = r9.hasNext()
            if (r7 == 0) goto L_0x007a
            if (r3 != 0) goto L_0x007a
            java.lang.Object r3 = r9.next()
            java.security.cert.TrustAnchor r3 = (java.security.cert.TrustAnchor) r3
            java.security.cert.X509Certificate r7 = r3.getTrustedCert()
            if (r7 == 0) goto L_0x003c
            java.security.cert.X509Certificate r7 = r3.getTrustedCert()
            boolean r7 = r0.match(r7)
            if (r7 == 0) goto L_0x006f
            java.security.cert.X509Certificate r6 = r3.getTrustedCert()
            java.security.PublicKey r6 = r6.getPublicKey()
            goto L_0x0070
        L_0x003c:
            javax.security.auth.x500.X500Principal r7 = r3.getCA()
            if (r7 == 0) goto L_0x006f
            java.lang.String r7 = r3.getCAName()
            if (r7 == 0) goto L_0x006f
            java.security.PublicKey r7 = r3.getCAPublicKey()
            if (r7 == 0) goto L_0x006f
            if (r5 != 0) goto L_0x0058
            byte[] r5 = r1.getEncoded()
            org.bouncycastle.asn1.x500.d r5 = org.bouncycastle.asn1.x500.d.L(r5)
        L_0x0058:
            javax.security.auth.x500.X500Principal r7 = r3.getCA()     // Catch:{ IllegalArgumentException -> 0x006f }
            byte[] r7 = r7.getEncoded()     // Catch:{ IllegalArgumentException -> 0x006f }
            org.bouncycastle.asn1.x500.d r7 = org.bouncycastle.asn1.x500.d.L(r7)     // Catch:{ IllegalArgumentException -> 0x006f }
            boolean r7 = r5.equals(r7)     // Catch:{ IllegalArgumentException -> 0x006f }
            if (r7 == 0) goto L_0x006f
            java.security.PublicKey r6 = r3.getCAPublicKey()     // Catch:{ IllegalArgumentException -> 0x006f }
            goto L_0x0070
        L_0x006f:
            r3 = r2
        L_0x0070:
            if (r6 == 0) goto L_0x0015
            E(r8, r6, r10)     // Catch:{ Exception -> 0x0076 }
            goto L_0x0015
        L_0x0076:
            r4 = move-exception
            r3 = r2
            r6 = r3
            goto L_0x0015
        L_0x007a:
            if (r3 != 0) goto L_0x0087
            if (r4 != 0) goto L_0x007f
            goto L_0x0087
        L_0x007f:
            org.bouncycastle.jce.provider.AnnotatedException r8 = new org.bouncycastle.jce.provider.AnnotatedException
            java.lang.String r9 = "TrustAnchor found but certificate validation failed."
            r8.<init>(r9, r4)
            throw r8
        L_0x0087:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.e.f(java.security.cert.X509Certificate, java.util.Set, java.lang.String):java.security.cert.TrustAnchor");
    }

    static List<h> g(byte[] bArr, Map<b0, h> map) throws CertificateParsingException {
        if (bArr == null) {
            return Collections.EMPTY_LIST;
        }
        b0[] S = c0.L(z.Z(bArr).b0()).S();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != S.length; i10++) {
            h hVar = map.get(S[i10]);
            if (hVar != null) {
                arrayList.add(hVar);
            }
        }
        return arrayList;
    }

    static List<d> h(org.bouncycastle.asn1.x509.k kVar, Map<b0, d> map, Date date, org.bouncycastle.jcajce.util.d dVar) throws AnnotatedException {
        if (kVar == null) {
            return Collections.EMPTY_LIST;
        }
        try {
            v[] K = kVar.K();
            ArrayList arrayList = new ArrayList();
            for (v L : K) {
                w L2 = L.L();
                if (L2 != null && L2.S() == 0) {
                    b0[] S = c0.L(L2.Q()).S();
                    for (b0 b0Var : S) {
                        d dVar2 = map.get(b0Var);
                        if (dVar2 != null) {
                            arrayList.add(dVar2);
                        }
                    }
                }
            }
            if (arrayList.isEmpty() && p.d("org.bouncycastle.x509.enableCRLDP")) {
                try {
                    CertificateFactory l10 = dVar.l("X.509");
                    for (int i10 = 0; i10 < K.length; i10++) {
                        w L3 = K[i10].L();
                        if (L3 != null && L3.S() == 0) {
                            b0[] S2 = c0.L(L3.Q()).S();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= S2.length) {
                                    break;
                                }
                                b0 b0Var2 = S2[i10];
                                if (b0Var2.n() == 6) {
                                    try {
                                        d a10 = h.a(l10, date, new URI(((k0) b0Var2.Q()).getString()));
                                        if (a10 != null) {
                                            arrayList.add(a10);
                                        }
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    i11++;
                                }
                            }
                        }
                    }
                } catch (Exception e10) {
                    throw new AnnotatedException("cannot create certificate factory: " + e10.getMessage(), e10);
                }
            }
            return arrayList;
        } catch (Exception e11) {
            throw new AnnotatedException("Distribution points could not be read.", e11);
        }
    }

    protected static b i(PublicKey publicKey) throws CertPathValidatorException {
        try {
            return c1.L(publicKey.getEncoded()).J();
        } catch (Exception e10) {
            throw new ExtCertPathValidatorException("Subject public key cannot be decoded.", e10);
        }
    }

    protected static void j(v vVar, Collection collection, X509CRLSelector x509CRLSelector) throws AnnotatedException {
        ArrayList<org.bouncycastle.asn1.x500.d> arrayList = new ArrayList<>();
        if (vVar.K() != null) {
            b0[] S = vVar.K().S();
            for (int i10 = 0; i10 < S.length; i10++) {
                if (S[i10].n() == 4) {
                    try {
                        arrayList.add(org.bouncycastle.asn1.x500.d.L(S[i10].Q().o().getEncoded()));
                    } catch (IOException e10) {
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
        for (org.bouncycastle.asn1.x500.d encoded : arrayList) {
            try {
                x509CRLSelector.addIssuerName(encoded.getEncoded());
            } catch (IOException e11) {
                throw new AnnotatedException("Cannot decode CRL issuer information.", e11);
            }
        }
    }

    protected static void k(Date date, X509CRL x509crl, Object obj, f fVar) throws AnnotatedException {
        X509CRLEntry x509CRLEntry;
        org.bouncycastle.asn1.k kVar;
        try {
            if (h0.f(x509crl)) {
                x509CRLEntry = x509crl.getRevokedCertificate(r(obj));
                if (x509CRLEntry != null) {
                    X500Principal certificateIssuer = x509CRLEntry.getCertificateIssuer();
                    if (!x.c(obj).equals(certificateIssuer == null ? x.d(x509crl) : x.g(certificateIssuer))) {
                        return;
                    }
                } else {
                    return;
                }
            } else if (!x.c(obj).equals(x.d(x509crl)) || (x509CRLEntry = x509crl.getRevokedCertificate(r(obj))) == null) {
                return;
            }
            if (!x509CRLEntry.hasExtensions()) {
                kVar = null;
            } else if (!x509CRLEntry.hasUnsupportedCriticalExtension()) {
                try {
                    kVar = org.bouncycastle.asn1.k.Z(n(x509CRLEntry, y.f97634l.d0()));
                } catch (Exception e10) {
                    throw new AnnotatedException("Reason code CRL entry extension could not be decoded.", e10);
                }
            } else {
                throw new AnnotatedException("CRL entry has unsupported critical extensions.");
            }
            int e02 = kVar == null ? 0 : kVar.e0();
            if (date.getTime() >= x509CRLEntry.getRevocationDate().getTime() || e02 == 0 || e02 == 1 || e02 == 2 || e02 == 10) {
                fVar.c(e02);
                fVar.d(x509CRLEntry.getRevocationDate());
            }
        } catch (CRLException e11) {
            throw new AnnotatedException("Failed check for indirect CRL.", e11);
        }
    }

    protected static Set l(g gVar, v vVar, Object obj, k kVar, Date date) throws AnnotatedException, RecoverableCertPathValidatorException {
        X509CRLSelector x509CRLSelector = new X509CRLSelector();
        try {
            HashSet hashSet = new HashSet();
            hashSet.add(x.c(obj));
            j(vVar, hashSet, x509CRLSelector);
            if (obj instanceof X509Certificate) {
                x509CRLSelector.setCertificateChecking((X509Certificate) obj);
            }
            Set a10 = q.a(new e.b(x509CRLSelector).h(true).g(), date, kVar.o(), kVar.l());
            a(gVar, a10, obj);
            return a10;
        } catch (AnnotatedException e10) {
            throw new AnnotatedException("Could not get issuer information from distribution point.", e10);
        }
    }

    protected static Set m(Date date, X509CRL x509crl, List<CertStore> list, List<d> list2, org.bouncycastle.jcajce.util.d dVar) throws AnnotatedException {
        X509CRLSelector x509CRLSelector = new X509CRLSelector();
        try {
            x509CRLSelector.addIssuerName(x.d(x509crl).getEncoded());
            try {
                org.bouncycastle.asn1.c0 n10 = n(x509crl, f99687o);
                BigInteger bigInteger = null;
                BigInteger b02 = n10 != null ? t.Z(n10).b0() : null;
                try {
                    byte[] extensionValue = x509crl.getExtensionValue(f99680h);
                    if (b02 != null) {
                        bigInteger = b02.add(BigInteger.valueOf(1));
                    }
                    x509CRLSelector.setMinCRLNumber(bigInteger);
                    e.b bVar = new e.b(x509CRLSelector);
                    bVar.j(extensionValue);
                    bVar.k(true);
                    bVar.l(b02);
                    org.bouncycastle.jcajce.e<? extends CRL> g10 = bVar.g();
                    Set<X509CRL> a10 = q.a(g10, date, list, list2);
                    if (a10.isEmpty() && p.d("org.bouncycastle.x509.enableCRLDP")) {
                        try {
                            CertificateFactory l10 = dVar.l("X.509");
                            v[] K = org.bouncycastle.asn1.x509.k.L(extensionValue).K();
                            for (int i10 = 0; i10 < K.length; i10++) {
                                w L = K[i10].L();
                                if (L != null && L.S() == 0) {
                                    b0[] S = c0.L(L.Q()).S();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= S.length) {
                                            break;
                                        }
                                        b0 b0Var = S[i10];
                                        if (b0Var.n() == 6) {
                                            try {
                                                d a11 = h.a(l10, date, new URI(((k0) b0Var.Q()).getString()));
                                                if (a11 != null) {
                                                    a10 = q.a(g10, date, Collections.EMPTY_LIST, Collections.singletonList(a11));
                                                }
                                            } catch (Exception unused) {
                                            }
                                        } else {
                                            i11++;
                                        }
                                    }
                                }
                            }
                        } catch (Exception e10) {
                            throw new AnnotatedException("cannot create certificate factory: " + e10.getMessage(), e10);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    for (X509CRL x509crl2 : a10) {
                        if (v(x509crl2)) {
                            hashSet.add(x509crl2);
                        }
                    }
                    return hashSet;
                } catch (Exception e11) {
                    throw new AnnotatedException("Issuing distribution point extension value could not be read.", e11);
                }
            } catch (Exception e12) {
                throw new AnnotatedException("CRL number extension could not be extracted from CRL.", e12);
            }
        } catch (IOException e13) {
            throw new AnnotatedException("Cannot extract issuer from CRL.", e13);
        }
    }

    protected static org.bouncycastle.asn1.c0 n(X509Extension x509Extension, String str) throws AnnotatedException {
        byte[] extensionValue = x509Extension.getExtensionValue(str);
        if (extensionValue == null) {
            return null;
        }
        return p(str, extensionValue);
    }

    protected static PublicKey o(List list, int i10, org.bouncycastle.jcajce.util.d dVar) throws CertPathValidatorException {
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

    private static org.bouncycastle.asn1.c0 p(String str, byte[] bArr) throws AnnotatedException {
        try {
            return org.bouncycastle.asn1.c0.V(z.Z(bArr).b0());
        } catch (Exception e10) {
            throw new AnnotatedException("exception processing extension " + str, e10);
        }
    }

    protected static final Set q(f0 f0Var) throws CertPathValidatorException {
        HashSet hashSet = new HashSet();
        if (f0Var == null) {
            return hashSet;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        org.bouncycastle.asn1.b0 b10 = org.bouncycastle.asn1.b0.b(byteArrayOutputStream);
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            try {
                b10.x((org.bouncycastle.asn1.h) d02.nextElement());
                hashSet.add(new PolicyQualifierInfo(byteArrayOutputStream.toByteArray()));
                byteArrayOutputStream.reset();
            } catch (IOException e10) {
                throw new ExtCertPathValidatorException("Policy qualifier info cannot be decoded.", e10);
            }
        }
        return hashSet;
    }

    private static BigInteger r(Object obj) {
        return ((X509Certificate) obj).getSerialNumber();
    }

    protected static Date s(Date date, int i10, CertPath certPath, int i11) throws AnnotatedException {
        if (1 != i10 || i11 <= 0) {
            return date;
        }
        int i12 = i11 - 1;
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i12);
        if (i12 == 0) {
            try {
                byte[] extensionValue = ((X509Certificate) certPath.getCertificates().get(i12)).getExtensionValue(a.f16295e.d0());
                o d02 = extensionValue != null ? o.d0(org.bouncycastle.asn1.c0.V(extensionValue)) : null;
                if (d02 != null) {
                    try {
                        return d02.c0();
                    } catch (ParseException e10) {
                        throw new AnnotatedException("Date from date of cert gen extension could not be parsed.", e10);
                    }
                }
            } catch (IOException unused) {
                throw new AnnotatedException("Date of cert gen extension could not be read.");
            } catch (IllegalArgumentException unused2) {
                throw new AnnotatedException("Date of cert gen extension could not be read.");
            }
        }
        return x509Certificate.getNotBefore();
    }

    protected static Date t(k kVar, Date date) {
        Date y10 = kVar.y();
        return y10 == null ? date : y10;
    }

    protected static boolean u(Set set) {
        return set == null || set.contains("2.5.29.32.0") || set.isEmpty();
    }

    private static boolean v(X509CRL x509crl) {
        Set<String> criticalExtensionOIDs = x509crl.getCriticalExtensionOIDs();
        if (criticalExtensionOIDs == null) {
            return false;
        }
        return criticalExtensionOIDs.contains(b0.f99644g);
    }

    static boolean w(X509Certificate x509Certificate, Set set, String str) throws AnnotatedException {
        try {
            return f(x509Certificate, set, str) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    protected static boolean x(X509Certificate x509Certificate) {
        return x509Certificate.getSubjectDN().equals(x509Certificate.getIssuerDN());
    }

    protected static void y(int i10, List[] listArr, String str, Map map, X509Certificate x509Certificate) throws AnnotatedException, CertPathValidatorException {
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
                wVar.f99768c = (Set) map.get(str);
                z10 = true;
                break;
            }
        }
        if (!z10) {
            for (w wVar2 : listArr[i10]) {
                if ("2.5.29.32.0".equals(wVar2.getValidPolicy())) {
                    try {
                        Enumeration d02 = f0.a0(n(x509Certificate, f99673a)).d0();
                        while (true) {
                            if (!d02.hasMoreElements()) {
                                set = null;
                                break;
                            }
                            try {
                                s0 J = s0.J(d02.nextElement());
                                if ("2.5.29.32.0".equals(J.K().d0())) {
                                    try {
                                        set = q(J.L());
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
                        boolean contains = x509Certificate.getCriticalExtensionOIDs() != null ? x509Certificate.getCriticalExtensionOIDs().contains(f99673a) : false;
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

    protected static w z(int i10, List[] listArr, String str, w wVar) {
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
                        if (!wVar3.c() && (wVar = C(wVar, listArr, wVar3)) == null) {
                            break;
                        }
                    }
                }
            }
        }
        return wVar;
    }
}
