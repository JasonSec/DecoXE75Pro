package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.X509CRL;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.k0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x500.c;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.e0;
import org.bouncycastle.asn1.x509.i0;
import org.bouncycastle.asn1.x509.j;
import org.bouncycastle.asn1.x509.m0;
import org.bouncycastle.asn1.x509.s0;
import org.bouncycastle.asn1.x509.v;
import org.bouncycastle.asn1.x509.w;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.jcajce.f;
import org.bouncycastle.jcajce.g;
import org.bouncycastle.jcajce.i;
import org.bouncycastle.jcajce.j;
import org.bouncycastle.jcajce.k;
import org.bouncycastle.jcajce.provider.symmetric.util.i;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.util.a;

class b0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Class f99638a = i.a(b0.class, "java.security.cert.PKIXRevocationChecker");

    /* renamed from: b  reason: collision with root package name */
    public static final String f99639b = y.f97642t.d0();

    /* renamed from: c  reason: collision with root package name */
    public static final String f99640c = y.f97643u.d0();

    /* renamed from: d  reason: collision with root package name */
    public static final String f99641d = y.f97648z.d0();

    /* renamed from: e  reason: collision with root package name */
    public static final String f99642e = y.f97638p.d0();

    /* renamed from: f  reason: collision with root package name */
    public static final String f99643f = y.f97647y.d0();

    /* renamed from: g  reason: collision with root package name */
    public static final String f99644g = y.f97637o.d0();

    /* renamed from: h  reason: collision with root package name */
    public static final String f99645h = y.f97645w.d0();

    /* renamed from: i  reason: collision with root package name */
    public static final String f99646i = y.f97632j.d0();

    /* renamed from: j  reason: collision with root package name */
    public static final String f99647j = y.f97641s.d0();

    /* renamed from: k  reason: collision with root package name */
    public static final String f99648k = y.f97630h.d0();

    /* renamed from: l  reason: collision with root package name */
    public static final String f99649l = y.f97640r.d0();

    /* renamed from: m  reason: collision with root package name */
    public static final String f99650m = y.f97644v.d0();

    /* renamed from: n  reason: collision with root package name */
    public static final String f99651n = y.f97628f.d0();

    /* renamed from: o  reason: collision with root package name */
    public static final String f99652o = y.f97633k.d0();

    /* renamed from: p  reason: collision with root package name */
    public static final String f99653p = "2.5.29.32.0";

    /* renamed from: q  reason: collision with root package name */
    protected static final int f99654q = 5;

    /* renamed from: r  reason: collision with root package name */
    protected static final int f99655r = 6;

    /* renamed from: s  reason: collision with root package name */
    protected static final String[] f99656s = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    b0() {
    }

    protected static void A(CertPath certPath, int i10, v vVar, boolean z10) throws CertPathValidatorException {
        List<? extends Certificate> certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i10);
        int size = certificates.size();
        int i11 = size - i10;
        if (!e.x(x509Certificate) || (i11 >= size && !z10)) {
            try {
                f0 a02 = f0.a0(x.f(x509Certificate));
                try {
                    vVar.e(a02);
                    vVar.c(a02);
                    try {
                        c0 L = c0.L(e.n(x509Certificate, f99648k));
                        c[] V = d.L(a02).V(org.bouncycastle.asn1.x500.style.c.I);
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 != V.length) {
                            org.bouncycastle.asn1.x509.b0 b0Var = new org.bouncycastle.asn1.x509.b0(1, ((k0) V[i13].L().L()).getString());
                            try {
                                vVar.d(b0Var);
                                vVar.b(b0Var);
                                i13++;
                            } catch (PKIXNameConstraintValidatorException e10) {
                                throw new CertPathValidatorException("Subtree check for certificate subject alternative email failed.", e10, certPath, i10);
                            }
                        }
                        if (L != null) {
                            try {
                                org.bouncycastle.asn1.x509.b0[] S = L.S();
                                while (i12 < S.length) {
                                    try {
                                        vVar.d(S[i12]);
                                        vVar.b(S[i12]);
                                        i12++;
                                    } catch (PKIXNameConstraintValidatorException e11) {
                                        throw new CertPathValidatorException("Subtree check for certificate subject alternative name failed.", e11, certPath, i10);
                                    }
                                }
                            } catch (Exception e12) {
                                throw new CertPathValidatorException("Subject alternative name contents could not be decoded.", e12, certPath, i10);
                            }
                        }
                    } catch (Exception e13) {
                        throw new CertPathValidatorException("Subject alternative name extension could not be decoded.", e13, certPath, i10);
                    }
                } catch (PKIXNameConstraintValidatorException e14) {
                    throw new CertPathValidatorException("Subtree check for certificate subject failed.", e14, certPath, i10);
                }
            } catch (Exception e15) {
                throw new CertPathValidatorException("Exception extracting subject name when checking subtrees.", e15, certPath, i10);
            }
        }
    }

    protected static w B(CertPath certPath, int i10, Set set, w wVar, List[] listArr, int i11, boolean z10) throws CertPathValidatorException {
        String d02;
        CertPath certPath2 = certPath;
        int i12 = i10;
        Set set2 = set;
        List[] listArr2 = listArr;
        List<? extends Certificate> certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i12);
        int size = certificates.size();
        int i13 = size - i12;
        try {
            f0 a02 = f0.a0(e.n(x509Certificate, f99639b));
            if (a02 == null || wVar == null) {
                return null;
            }
            Enumeration d03 = a02.d0();
            HashSet hashSet = new HashSet();
            while (d03.hasMoreElements()) {
                s0 J = s0.J(d03.nextElement());
                org.bouncycastle.asn1.y K = J.K();
                hashSet.add(K.d0());
                if (!f99653p.equals(K.d0())) {
                    try {
                        Set q10 = e.q(J.L());
                        if (!e.A(i13, listArr2, K, q10)) {
                            e.B(i13, listArr2, K, q10);
                        }
                    } catch (CertPathValidatorException e10) {
                        throw new ExtCertPathValidatorException("Policy qualifier info set could not be build.", e10, certPath2, i12);
                    }
                }
            }
            if (set.isEmpty() || set2.contains(f99653p)) {
                set.clear();
                set2.addAll(hashSet);
            } else {
                HashSet hashSet2 = new HashSet();
                for (Object next : set) {
                    if (hashSet.contains(next)) {
                        hashSet2.add(next);
                    }
                }
                set.clear();
                set2.addAll(hashSet2);
            }
            if (i11 > 0 || ((i13 < size || z10) && e.x(x509Certificate))) {
                Enumeration d04 = a02.d0();
                while (true) {
                    if (!d04.hasMoreElements()) {
                        break;
                    }
                    s0 J2 = s0.J(d04.nextElement());
                    if (f99653p.equals(J2.K().d0())) {
                        Set q11 = e.q(J2.L());
                        List list = listArr2[i13 - 1];
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            w wVar2 = (w) list.get(i14);
                            for (Object next2 : wVar2.getExpectedPolicies()) {
                                if (next2 instanceof String) {
                                    d02 = (String) next2;
                                } else if (next2 instanceof org.bouncycastle.asn1.y) {
                                    d02 = ((org.bouncycastle.asn1.y) next2).d0();
                                }
                                String str = d02;
                                Iterator children = wVar2.getChildren();
                                boolean z11 = false;
                                while (children.hasNext()) {
                                    if (str.equals(((w) children.next()).getValidPolicy())) {
                                        z11 = true;
                                    }
                                }
                                if (!z11) {
                                    HashSet hashSet3 = new HashSet();
                                    hashSet3.add(str);
                                    w wVar3 = r6;
                                    w wVar4 = new w(new ArrayList(), i13, hashSet3, wVar2, q11, str, false);
                                    wVar2.a(wVar3);
                                    listArr2[i13].add(wVar3);
                                }
                            }
                        }
                    }
                }
            }
            w wVar5 = wVar;
            for (int i15 = i13 - 1; i15 >= 0; i15--) {
                List list2 = listArr2[i15];
                for (int i16 = 0; i16 < list2.size(); i16++) {
                    w wVar6 = (w) list2.get(i16);
                    if (!wVar6.c() && (wVar5 = e.C(wVar5, listArr2, wVar6)) == null) {
                        break;
                    }
                }
            }
            Set<String> criticalExtensionOIDs = x509Certificate.getCriticalExtensionOIDs();
            if (criticalExtensionOIDs != null) {
                boolean contains = criticalExtensionOIDs.contains(f99639b);
                List list3 = listArr2[i13];
                for (int i17 = 0; i17 < list3.size(); i17++) {
                    ((w) list3.get(i17)).e(contains);
                }
            }
            return wVar5;
        } catch (AnnotatedException e11) {
            throw new ExtCertPathValidatorException("Could not read certificate policies extension from certificate.", e11, certPath2, i12);
        }
    }

    protected static w C(CertPath certPath, int i10, w wVar) throws CertPathValidatorException {
        try {
            if (f0.a0(e.n((X509Certificate) certPath.getCertificates().get(i10), f99639b)) == null) {
                return null;
            }
            return wVar;
        } catch (AnnotatedException e10) {
            throw new ExtCertPathValidatorException("Could not read certificate policies extension from certificate.", e10, certPath, i10);
        }
    }

    protected static void D(CertPath certPath, int i10, w wVar, int i11) throws CertPathValidatorException {
        if (i11 <= 0 && wVar == null) {
            throw new ExtCertPathValidatorException("No valid policy tree found when one expected.", (Throwable) null, certPath, i10);
        }
    }

    protected static int E(int i10, X509Certificate x509Certificate) {
        return (e.x(x509Certificate) || i10 == 0) ? i10 : i10 - 1;
    }

    protected static int F(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        try {
            f0 a02 = f0.a0(e.n((X509Certificate) certPath.getCertificates().get(i10), f99645h));
            if (a02 != null) {
                Enumeration d02 = a02.d0();
                while (d02.hasMoreElements()) {
                    n0 n0Var = (n0) d02.nextElement();
                    if (n0Var.n() == 0) {
                        try {
                            if (t.a0(n0Var, false).i0() == 0) {
                                return 0;
                            }
                        } catch (Exception e10) {
                            throw new ExtCertPathValidatorException("Policy constraints requireExplicitPolicy field could not be decoded.", e10, certPath, i10);
                        }
                    }
                }
            }
            return i11;
        } catch (AnnotatedException e11) {
            throw new ExtCertPathValidatorException("Policy constraints could not be decoded.", e11, certPath, i10);
        }
    }

    protected static void G(CertPath certPath, int i10, List list, Set set) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i10);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            try {
                ((PKIXCertPathChecker) it2.next()).check(x509Certificate, set);
            } catch (CertPathValidatorException e10) {
                throw new ExtCertPathValidatorException(e10.getMessage(), e10, certPath, i10);
            } catch (Exception e11) {
                throw new CertPathValidatorException("Additional certificate path checker failed.", e11, certPath, i10);
            }
        }
        if (!set.isEmpty()) {
            throw new ExtCertPathValidatorException("Certificate has unsupported critical extension: " + set, (Throwable) null, certPath, i10);
        }
    }

    protected static w H(CertPath certPath, k kVar, Set set, int i10, List[] listArr, w wVar, Set set2) throws CertPathValidatorException {
        int size = certPath.getCertificates().size();
        if (wVar != null) {
            if (!e.u(set)) {
                HashSet<w> hashSet = new HashSet<>();
                for (List list : listArr) {
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        w wVar2 = (w) list.get(i11);
                        if (f99653p.equals(wVar2.getValidPolicy())) {
                            Iterator children = wVar2.getChildren();
                            while (children.hasNext()) {
                                w wVar3 = (w) children.next();
                                if (!f99653p.equals(wVar3.getValidPolicy())) {
                                    hashSet.add(wVar3);
                                }
                            }
                        }
                    }
                }
                for (w wVar4 : hashSet) {
                    if (!set.contains(wVar4.getValidPolicy())) {
                        wVar = e.C(wVar, listArr, wVar4);
                    }
                }
                if (wVar != null) {
                    for (int i12 = size - 1; i12 >= 0; i12--) {
                        List list2 = listArr[i12];
                        for (int i13 = 0; i13 < list2.size(); i13++) {
                            w wVar5 = (w) list2.get(i13);
                            if (!wVar5.c()) {
                                wVar = e.C(wVar, listArr, wVar5);
                            }
                        }
                    }
                }
            } else if (kVar.B()) {
                if (!set2.isEmpty()) {
                    HashSet<w> hashSet2 = new HashSet<>();
                    for (List list3 : listArr) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            w wVar6 = (w) list3.get(i14);
                            if (f99653p.equals(wVar6.getValidPolicy())) {
                                Iterator children2 = wVar6.getChildren();
                                while (children2.hasNext()) {
                                    hashSet2.add(children2.next());
                                }
                            }
                        }
                    }
                    for (w validPolicy : hashSet2) {
                        set2.contains(validPolicy.getValidPolicy());
                    }
                    for (int i15 = size - 1; i15 >= 0; i15--) {
                        List list4 = listArr[i15];
                        for (int i16 = 0; i16 < list4.size(); i16++) {
                            w wVar7 = (w) list4.get(i16);
                            if (!wVar7.c()) {
                                wVar = e.C(wVar, listArr, wVar7);
                            }
                        }
                    }
                } else {
                    throw new ExtCertPathValidatorException("Explicit policy requested but none available.", (Throwable) null, certPath, i10);
                }
            }
            return wVar;
        } else if (!kVar.B()) {
            return null;
        } else {
            throw new ExtCertPathValidatorException("Explicit policy requested but none available.", (Throwable) null, certPath, i10);
        }
    }

    private static void a(g gVar, v vVar, k kVar, Date date, Date date2, X509Certificate x509Certificate, X509Certificate x509Certificate2, PublicKey publicKey, f fVar, d0 d0Var, List list, org.bouncycastle.jcajce.util.d dVar) throws AnnotatedException, RecoverableCertPathValidatorException {
        Iterator it2;
        X509CRL x509crl;
        Set<String> criticalExtensionOIDs;
        v vVar2 = vVar;
        k kVar2 = kVar;
        Date date3 = date2;
        X509Certificate x509Certificate3 = x509Certificate;
        f fVar2 = fVar;
        d0 d0Var2 = d0Var;
        if (date2.getTime() <= date.getTime()) {
            Iterator it3 = e.l(gVar, vVar2, x509Certificate3, kVar2, date3).iterator();
            boolean z10 = false;
            e = null;
            while (it3.hasNext() && fVar.a() == 11 && !d0Var.e()) {
                try {
                    X509CRL x509crl2 = (X509CRL) it3.next();
                    d0 t10 = t(x509crl2, vVar2);
                    if (!t10.c(d0Var2)) {
                        continue;
                    } else {
                        d0 d0Var3 = t10;
                        it2 = it3;
                        X509CRL x509crl3 = x509crl2;
                        AnnotatedException annotatedException = e;
                        try {
                            PublicKey v10 = v(x509crl3, u(x509crl2, x509Certificate, x509Certificate2, publicKey, kVar, list, dVar));
                            if (kVar.E()) {
                                try {
                                    x509crl = w(e.m(date3, x509crl3, kVar.o(), kVar.l(), dVar), v10);
                                } catch (AnnotatedException e10) {
                                    e = e10;
                                    it3 = it2;
                                }
                            } else {
                                org.bouncycastle.jcajce.util.d dVar2 = dVar;
                                x509crl = null;
                            }
                            if (kVar.z() != 1) {
                                if (x509Certificate.getNotAfter().getTime() < x509crl3.getThisUpdate().getTime()) {
                                    throw new AnnotatedException("No valid CRL for current time found.");
                                }
                            }
                            q(vVar2, x509Certificate3, x509crl3);
                            r(vVar2, x509Certificate3, x509crl3);
                            s(x509crl, x509crl3, kVar2);
                            x(date3, x509crl, x509Certificate3, fVar2, kVar2);
                            y(date3, x509crl3, x509Certificate3, fVar2);
                            if (fVar.a() == 8) {
                                fVar2.c(11);
                            }
                            d0Var2.a(d0Var3);
                            Set<String> criticalExtensionOIDs2 = x509crl3.getCriticalExtensionOIDs();
                            if (criticalExtensionOIDs2 != null) {
                                HashSet hashSet = new HashSet(criticalExtensionOIDs2);
                                hashSet.remove(y.f97638p.d0());
                                hashSet.remove(y.f97637o.d0());
                                if (!hashSet.isEmpty()) {
                                    throw new AnnotatedException("CRL contains unsupported critical extensions.");
                                }
                            }
                            if (!(x509crl == null || (criticalExtensionOIDs = x509crl.getCriticalExtensionOIDs()) == null)) {
                                HashSet hashSet2 = new HashSet(criticalExtensionOIDs);
                                hashSet2.remove(y.f97638p.d0());
                                hashSet2.remove(y.f97637o.d0());
                                if (!hashSet2.isEmpty()) {
                                    throw new AnnotatedException("Delta CRL contains unsupported critical extension.");
                                }
                            }
                            it3 = it2;
                            z10 = true;
                            e = annotatedException;
                        } catch (AnnotatedException e11) {
                            e = e11;
                            org.bouncycastle.jcajce.util.d dVar3 = dVar;
                            it3 = it2;
                        }
                    }
                } catch (AnnotatedException e12) {
                    e = e12;
                    org.bouncycastle.jcajce.util.d dVar4 = dVar;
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

    /* JADX WARNING: Removed duplicated region for block: B:50:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0116  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static void b(org.bouncycastle.jcajce.g r23, org.bouncycastle.jcajce.k r24, java.util.Date r25, java.util.Date r26, java.security.cert.X509Certificate r27, java.security.cert.X509Certificate r28, java.security.PublicKey r29, java.util.List r30, org.bouncycastle.jcajce.util.d r31) throws org.bouncycastle.jce.provider.AnnotatedException, org.bouncycastle.jce.provider.RecoverableCertPathValidatorException {
        /*
            java.lang.String r0 = f99647j     // Catch:{ Exception -> 0x0197 }
            r13 = r27
            org.bouncycastle.asn1.c0 r0 = org.bouncycastle.jce.provider.e.n(r13, r0)     // Catch:{ Exception -> 0x0197 }
            org.bouncycastle.asn1.x509.k r0 = org.bouncycastle.asn1.x509.k.L(r0)     // Catch:{ Exception -> 0x0197 }
            org.bouncycastle.jcajce.k$b r1 = new org.bouncycastle.jcajce.k$b
            r14 = r24
            r1.<init>((org.bouncycastle.jcajce.k) r14)
            java.util.Map r2 = r24.s()     // Catch:{ AnnotatedException -> 0x018e }
            r15 = r26
            r12 = r31
            java.util.List r2 = org.bouncycastle.jce.provider.e.h(r0, r2, r15, r12)     // Catch:{ AnnotatedException -> 0x018e }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ AnnotatedException -> 0x018e }
        L_0x0023:
            boolean r3 = r2.hasNext()     // Catch:{ AnnotatedException -> 0x018e }
            if (r3 == 0) goto L_0x0033
            java.lang.Object r3 = r2.next()     // Catch:{ AnnotatedException -> 0x018e }
            org.bouncycastle.jcajce.d r3 = (org.bouncycastle.jcajce.d) r3     // Catch:{ AnnotatedException -> 0x018e }
            r1.m(r3)     // Catch:{ AnnotatedException -> 0x018e }
            goto L_0x0023
        L_0x0033:
            org.bouncycastle.jce.provider.f r11 = new org.bouncycastle.jce.provider.f
            r11.<init>()
            org.bouncycastle.jce.provider.d0 r16 = new org.bouncycastle.jce.provider.d0
            r16.<init>()
            org.bouncycastle.jcajce.k r17 = r1.q()
            r18 = 1
            r10 = 0
            r9 = 11
            r8 = 0
            if (r0 == 0) goto L_0x00ad
            org.bouncycastle.asn1.x509.v[] r7 = r0.K()     // Catch:{ Exception -> 0x00a3 }
            if (r7 == 0) goto L_0x00ad
            r0 = r8
            r6 = r10
            r19 = r6
        L_0x0053:
            int r1 = r7.length
            if (r6 >= r1) goto L_0x009f
            int r1 = r11.a()
            if (r1 != r9) goto L_0x009f
            boolean r1 = r16.e()
            if (r1 != 0) goto L_0x009f
            r2 = r7[r6]     // Catch:{ AnnotatedException -> 0x0089 }
            r1 = r23
            r3 = r17
            r4 = r25
            r5 = r26
            r20 = r6
            r6 = r27
            r21 = r7
            r7 = r28
            r13 = r8
            r8 = r29
            r13 = r9
            r9 = r11
            r10 = r16
            r22 = r11
            r11 = r30
            r12 = r31
            a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch:{ AnnotatedException -> 0x0087 }
            r19 = r18
            goto L_0x0091
        L_0x0087:
            r0 = move-exception
            goto L_0x0091
        L_0x0089:
            r0 = move-exception
            r20 = r6
            r21 = r7
            r13 = r9
            r22 = r11
        L_0x0091:
            int r6 = r20 + 1
            r12 = r31
            r9 = r13
            r7 = r21
            r11 = r22
            r8 = 0
            r10 = 0
            r13 = r27
            goto L_0x0053
        L_0x009f:
            r13 = r9
            r22 = r11
            goto L_0x00b3
        L_0x00a3:
            r0 = move-exception
            r1 = r0
            org.bouncycastle.jce.provider.AnnotatedException r0 = new org.bouncycastle.jce.provider.AnnotatedException
            java.lang.String r2 = "Distribution points could not be read."
            r0.<init>(r2, r1)
            throw r0
        L_0x00ad:
            r13 = r9
            r22 = r11
            r0 = 0
            r19 = 0
        L_0x00b3:
            int r1 = r22.a()
            if (r1 != r13) goto L_0x0105
            boolean r1 = r16.e()
            if (r1 != 0) goto L_0x0105
            org.bouncycastle.asn1.x500.d r1 = org.bouncycastle.jce.provider.x.e(r27)     // Catch:{ RuntimeException -> 0x00fb }
            org.bouncycastle.asn1.x509.v r2 = new org.bouncycastle.asn1.x509.v     // Catch:{ AnnotatedException -> 0x00f9 }
            org.bouncycastle.asn1.x509.w r3 = new org.bouncycastle.asn1.x509.w     // Catch:{ AnnotatedException -> 0x00f9 }
            org.bouncycastle.asn1.x509.c0 r4 = new org.bouncycastle.asn1.x509.c0     // Catch:{ AnnotatedException -> 0x00f9 }
            org.bouncycastle.asn1.x509.b0 r5 = new org.bouncycastle.asn1.x509.b0     // Catch:{ AnnotatedException -> 0x00f9 }
            r6 = 4
            r5.<init>((int) r6, (org.bouncycastle.asn1.h) r1)     // Catch:{ AnnotatedException -> 0x00f9 }
            r4.<init>((org.bouncycastle.asn1.x509.b0) r5)     // Catch:{ AnnotatedException -> 0x00f9 }
            r1 = 0
            r3.<init>(r1, r4)     // Catch:{ AnnotatedException -> 0x00f9 }
            r1 = 0
            r2.<init>(r3, r1, r1)     // Catch:{ AnnotatedException -> 0x00f9 }
            java.lang.Object r1 = r24.clone()     // Catch:{ AnnotatedException -> 0x00f9 }
            r3 = r1
            org.bouncycastle.jcajce.k r3 = (org.bouncycastle.jcajce.k) r3     // Catch:{ AnnotatedException -> 0x00f9 }
            r1 = r23
            r4 = r25
            r5 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r9 = r22
            r10 = r16
            r11 = r30
            r12 = r31
            a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch:{ AnnotatedException -> 0x00f9 }
            goto L_0x0107
        L_0x00f9:
            r0 = move-exception
            goto L_0x0105
        L_0x00fb:
            r0 = move-exception
            r1 = r0
            org.bouncycastle.jce.provider.AnnotatedException r0 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch:{ AnnotatedException -> 0x00f9 }
            java.lang.String r2 = "Issuer from certificate for CRL could not be reencoded."
            r0.<init>(r2, r1)     // Catch:{ AnnotatedException -> 0x00f9 }
            throw r0     // Catch:{ AnnotatedException -> 0x00f9 }
        L_0x0105:
            r18 = r19
        L_0x0107:
            if (r18 != 0) goto L_0x0116
            boolean r1 = r0 instanceof org.bouncycastle.jce.provider.AnnotatedException
            if (r1 == 0) goto L_0x010e
            throw r0
        L_0x010e:
            org.bouncycastle.jce.provider.AnnotatedException r1 = new org.bouncycastle.jce.provider.AnnotatedException
            java.lang.String r2 = "No valid CRL found."
            r1.<init>(r2, r0)
            throw r1
        L_0x0116:
            int r0 = r22.a()
            if (r0 != r13) goto L_0x0141
            boolean r0 = r16.e()
            r1 = 12
            if (r0 != 0) goto L_0x0130
            int r0 = r22.a()
            if (r0 != r13) goto L_0x0130
            r2 = r22
            r2.c(r1)
            goto L_0x0132
        L_0x0130:
            r2 = r22
        L_0x0132:
            int r0 = r2.a()
            if (r0 == r1) goto L_0x0139
            return
        L_0x0139:
            org.bouncycastle.jce.provider.AnnotatedException r0 = new org.bouncycastle.jce.provider.AnnotatedException
            java.lang.String r1 = "Certificate status could not be determined."
            r0.<init>(r1)
            throw r0
        L_0x0141:
            r2 = r22
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd HH:mm:ss Z"
            r0.<init>(r1)
            java.lang.String r1 = "UTC"
            java.util.TimeZone r1 = java.util.TimeZone.getTimeZone(r1)
            r0.setTimeZone(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Certificate revocation after "
            r1.append(r3)
            java.util.Date r3 = r2.b()
            java.lang.String r0 = r0.format(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = ", reason: "
            r1.append(r0)
            java.lang.String[] r0 = f99656s
            int r2 = r2.a()
            r0 = r0[r2]
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            org.bouncycastle.jce.provider.AnnotatedException r1 = new org.bouncycastle.jce.provider.AnnotatedException
            r1.<init>(r0)
            throw r1
        L_0x018e:
            r0 = move-exception
            org.bouncycastle.jce.provider.AnnotatedException r1 = new org.bouncycastle.jce.provider.AnnotatedException
            java.lang.String r2 = "No additional CRL locations could be decoded from CRL distribution point extension."
            r1.<init>(r2, r0)
            throw r1
        L_0x0197:
            r0 = move-exception
            org.bouncycastle.jce.provider.AnnotatedException r1 = new org.bouncycastle.jce.provider.AnnotatedException
            java.lang.String r2 = "CRL distribution point extension could not be read."
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.b0.b(org.bouncycastle.jcajce.g, org.bouncycastle.jcajce.k, java.util.Date, java.util.Date, java.security.cert.X509Certificate, java.security.cert.X509Certificate, java.security.PublicKey, java.util.List, org.bouncycastle.jcajce.util.d):void");
    }

    protected static w c(CertPath certPath, int i10, List[] listArr, w wVar, int i11) throws CertPathValidatorException {
        boolean z10;
        Set set;
        CertPath certPath2 = certPath;
        int i12 = i10;
        List[] listArr2 = listArr;
        List<? extends Certificate> certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i12);
        int size = certificates.size() - i12;
        try {
            f0 a02 = f0.a0(e.n(x509Certificate, f99640c));
            if (a02 == null) {
                return wVar;
            }
            HashMap hashMap = new HashMap();
            HashSet<String> hashSet = new HashSet<>();
            boolean z11 = false;
            for (int i13 = 0; i13 < a02.size(); i13++) {
                f0 f0Var = (f0) a02.c0(i13);
                String d02 = ((org.bouncycastle.asn1.y) f0Var.c0(0)).d0();
                String d03 = ((org.bouncycastle.asn1.y) f0Var.c0(1)).d0();
                if (!hashMap.containsKey(d02)) {
                    HashSet hashSet2 = new HashSet();
                    hashSet2.add(d03);
                    hashMap.put(d02, hashSet2);
                    hashSet.add(d02);
                } else {
                    ((Set) hashMap.get(d02)).add(d03);
                }
            }
            w wVar2 = wVar;
            for (String str : hashSet) {
                if (i11 > 0) {
                    Iterator it2 = listArr2[size].iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z10 = z11;
                            break;
                        }
                        w wVar3 = (w) it2.next();
                        if (wVar3.getValidPolicy().equals(str)) {
                            wVar3.f99768c = (Set) hashMap.get(str);
                            z10 = true;
                            break;
                        }
                    }
                    if (!z10) {
                        Iterator it3 = listArr2[size].iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            w wVar4 = (w) it3.next();
                            if (f99653p.equals(wVar4.getValidPolicy())) {
                                try {
                                    Enumeration d04 = ((f0) e.n(x509Certificate, f99639b)).d0();
                                    while (true) {
                                        if (!d04.hasMoreElements()) {
                                            set = null;
                                            break;
                                        }
                                        try {
                                            s0 J = s0.J(d04.nextElement());
                                            if (f99653p.equals(J.K().d0())) {
                                                try {
                                                    set = e.q(J.L());
                                                    break;
                                                } catch (CertPathValidatorException e10) {
                                                    throw new ExtCertPathValidatorException("Policy qualifier info set could not be decoded.", e10, certPath2, i12);
                                                }
                                            }
                                        } catch (Exception e11) {
                                            throw new CertPathValidatorException("Policy information could not be decoded.", e11, certPath2, i12);
                                        }
                                    }
                                    Set set2 = set;
                                    boolean contains = x509Certificate.getCriticalExtensionOIDs() != null ? x509Certificate.getCriticalExtensionOIDs().contains(f99639b) : z11;
                                    w wVar5 = (w) wVar4.getParent();
                                    if (f99653p.equals(wVar5.getValidPolicy())) {
                                        w wVar6 = r5;
                                        w wVar7 = new w(new ArrayList(), size, (Set) hashMap.get(str), wVar5, set2, str, contains);
                                        wVar5.a(wVar6);
                                        listArr2[size].add(wVar6);
                                    }
                                } catch (AnnotatedException e12) {
                                    throw new ExtCertPathValidatorException("Certificate policies extension could not be decoded.", e12, certPath2, i12);
                                }
                            }
                        }
                    }
                } else if (i11 <= 0) {
                    Iterator it4 = listArr2[size].iterator();
                    while (it4.hasNext()) {
                        w wVar8 = (w) it4.next();
                        if (wVar8.getValidPolicy().equals(str)) {
                            ((w) wVar8.getParent()).d(wVar8);
                            it4.remove();
                            for (int i14 = size - 1; i14 >= 0; i14--) {
                                List list = listArr2[i14];
                                w wVar9 = wVar2;
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    w wVar10 = (w) list.get(i15);
                                    if (!wVar10.c() && (wVar9 = e.C(wVar9, listArr2, wVar10)) == null) {
                                        break;
                                    }
                                }
                                wVar2 = wVar9;
                            }
                        }
                    }
                }
                z11 = false;
            }
            return wVar2;
        } catch (AnnotatedException e13) {
            throw new ExtCertPathValidatorException("Policy mappings extension could not be decoded.", e13, certPath2, i12);
        }
    }

    protected static void d(CertPath certPath, int i10) throws CertPathValidatorException {
        try {
            f0 a02 = f0.a0(e.n((X509Certificate) certPath.getCertificates().get(i10), f99640c));
            if (a02 != null) {
                int i11 = 0;
                while (i11 < a02.size()) {
                    try {
                        f0 a03 = f0.a0(a02.c0(i11));
                        org.bouncycastle.asn1.y e02 = org.bouncycastle.asn1.y.e0(a03.c0(0));
                        org.bouncycastle.asn1.y e03 = org.bouncycastle.asn1.y.e0(a03.c0(1));
                        if (f99653p.equals(e02.d0())) {
                            throw new CertPathValidatorException("IssuerDomainPolicy is anyPolicy", (Throwable) null, certPath, i10);
                        } else if (!f99653p.equals(e03.d0())) {
                            i11++;
                        } else {
                            throw new CertPathValidatorException("SubjectDomainPolicy is anyPolicy", (Throwable) null, certPath, i10);
                        }
                    } catch (Exception e10) {
                        throw new ExtCertPathValidatorException("Policy mappings extension contents could not be decoded.", e10, certPath, i10);
                    }
                }
            }
        } catch (AnnotatedException e11) {
            throw new ExtCertPathValidatorException("Policy mappings extension could not be decoded.", e11, certPath, i10);
        }
    }

    protected static void e(CertPath certPath, int i10, v vVar) throws CertPathValidatorException {
        try {
            f0 a02 = f0.a0(e.n((X509Certificate) certPath.getCertificates().get(i10), f99649l));
            m0 Q = a02 != null ? m0.Q(a02) : null;
            if (Q != null) {
                e0[] S = Q.S();
                if (S != null) {
                    try {
                        vVar.h(S);
                    } catch (Exception e10) {
                        throw new ExtCertPathValidatorException("Permitted subtrees cannot be build from name constraints extension.", e10, certPath, i10);
                    }
                }
                e0[] L = Q.L();
                if (L != null) {
                    int i11 = 0;
                    while (i11 != L.length) {
                        try {
                            vVar.a(L[i11]);
                            i11++;
                        } catch (Exception e11) {
                            throw new ExtCertPathValidatorException("Excluded subtrees cannot be build from name constraints extension.", e11, certPath, i10);
                        }
                    }
                }
            }
        } catch (Exception e12) {
            throw new ExtCertPathValidatorException("Name constraints extension could not be decoded.", e12, certPath, i10);
        }
    }

    protected static int f(CertPath certPath, int i10, int i11) {
        return (e.x((X509Certificate) certPath.getCertificates().get(i10)) || i11 == 0) ? i11 : i11 - 1;
    }

    protected static int g(CertPath certPath, int i10, int i11) {
        return (e.x((X509Certificate) certPath.getCertificates().get(i10)) || i11 == 0) ? i11 : i11 - 1;
    }

    protected static int h(CertPath certPath, int i10, int i11) {
        return (e.x((X509Certificate) certPath.getCertificates().get(i10)) || i11 == 0) ? i11 : i11 - 1;
    }

    protected static int i(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        try {
            f0 a02 = f0.a0(e.n((X509Certificate) certPath.getCertificates().get(i10), f99645h));
            if (a02 != null) {
                Enumeration d02 = a02.d0();
                while (true) {
                    if (!d02.hasMoreElements()) {
                        break;
                    }
                    try {
                        n0 k02 = n0.k0(d02.nextElement());
                        if (k02.n() == 0) {
                            int i02 = t.a0(k02, false).i0();
                            if (i02 < i11) {
                                return i02;
                            }
                        }
                    } catch (IllegalArgumentException e10) {
                        throw new ExtCertPathValidatorException("Policy constraints extension contents cannot be decoded.", e10, certPath, i10);
                    }
                }
            }
            return i11;
        } catch (Exception e11) {
            throw new ExtCertPathValidatorException("Policy constraints extension cannot be decoded.", e11, certPath, i10);
        }
    }

    protected static int j(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        try {
            f0 a02 = f0.a0(e.n((X509Certificate) certPath.getCertificates().get(i10), f99645h));
            if (a02 != null) {
                Enumeration d02 = a02.d0();
                while (true) {
                    if (!d02.hasMoreElements()) {
                        break;
                    }
                    try {
                        n0 k02 = n0.k0(d02.nextElement());
                        if (k02.n() == 1) {
                            int i02 = t.a0(k02, false).i0();
                            if (i02 < i11) {
                                return i02;
                            }
                        }
                    } catch (IllegalArgumentException e10) {
                        throw new ExtCertPathValidatorException("Policy constraints extension contents cannot be decoded.", e10, certPath, i10);
                    }
                }
            }
            return i11;
        } catch (Exception e11) {
            throw new ExtCertPathValidatorException("Policy constraints extension cannot be decoded.", e11, certPath, i10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0016, code lost:
        r2 = r2.i0();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static int k(java.security.cert.CertPath r2, int r3, int r4) throws java.security.cert.CertPathValidatorException {
        /*
            java.util.List r0 = r2.getCertificates()
            java.lang.Object r0 = r0.get(r3)
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            java.lang.String r1 = f99641d     // Catch:{ Exception -> 0x001e }
            org.bouncycastle.asn1.c0 r0 = org.bouncycastle.jce.provider.e.n(r0, r1)     // Catch:{ Exception -> 0x001e }
            org.bouncycastle.asn1.t r2 = org.bouncycastle.asn1.t.Z(r0)     // Catch:{ Exception -> 0x001e }
            if (r2 == 0) goto L_0x001d
            int r2 = r2.i0()
            if (r2 >= r4) goto L_0x001d
            return r2
        L_0x001d:
            return r4
        L_0x001e:
            r4 = move-exception
            org.bouncycastle.jce.exception.ExtCertPathValidatorException r0 = new org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r1 = "Inhibit any-policy extension cannot be decoded."
            r0.<init>(r1, r4, r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.b0.k(java.security.cert.CertPath, int, int):int");
    }

    protected static void l(CertPath certPath, int i10) throws CertPathValidatorException {
        try {
            j K = j.K(e.n((X509Certificate) certPath.getCertificates().get(i10), f99646i));
            if (K == null) {
                throw new CertPathValidatorException("Intermediate certificate lacks BasicConstraints", (Throwable) null, certPath, i10);
            } else if (!K.S()) {
                throw new CertPathValidatorException("Not a CA certificate", (Throwable) null, certPath, i10);
            }
        } catch (Exception e10) {
            throw new ExtCertPathValidatorException("Basic constraints extension cannot be decoded.", e10, certPath, i10);
        }
    }

    protected static int m(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        if (e.x((X509Certificate) certPath.getCertificates().get(i10))) {
            return i11;
        }
        if (i11 > 0) {
            return i11 - 1;
        }
        throw new ExtCertPathValidatorException("Max path length not greater than zero", (Throwable) null, certPath, i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001c, code lost:
        r2 = (r2 = r2.Q()).intValue();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static int n(java.security.cert.CertPath r2, int r3, int r4) throws java.security.cert.CertPathValidatorException {
        /*
            java.util.List r0 = r2.getCertificates()
            java.lang.Object r0 = r0.get(r3)
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0
            java.lang.String r1 = f99646i     // Catch:{ Exception -> 0x0024 }
            org.bouncycastle.asn1.c0 r0 = org.bouncycastle.jce.provider.e.n(r0, r1)     // Catch:{ Exception -> 0x0024 }
            org.bouncycastle.asn1.x509.j r2 = org.bouncycastle.asn1.x509.j.K(r0)     // Catch:{ Exception -> 0x0024 }
            if (r2 == 0) goto L_0x0023
            java.math.BigInteger r2 = r2.Q()
            if (r2 == 0) goto L_0x0023
            int r2 = r2.intValue()
            if (r2 >= r4) goto L_0x0023
            return r2
        L_0x0023:
            return r4
        L_0x0024:
            r4 = move-exception
            org.bouncycastle.jce.exception.ExtCertPathValidatorException r0 = new org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r1 = "Basic constraints extension cannot be decoded."
            r0.<init>(r1, r4, r2, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.b0.n(java.security.cert.CertPath, int, int):int");
    }

    protected static void o(CertPath certPath, int i10) throws CertPathValidatorException {
        boolean[] keyUsage = ((X509Certificate) certPath.getCertificates().get(i10)).getKeyUsage();
        if (keyUsage == null) {
            return;
        }
        if (keyUsage.length <= 5 || !keyUsage[5]) {
            throw new ExtCertPathValidatorException("Issuer certificate keyusage extension is critical and does not permit key signing.", (Throwable) null, certPath, i10);
        }
    }

    protected static void p(CertPath certPath, int i10, Set set, List list) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i10);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            try {
                ((PKIXCertPathChecker) it2.next()).check(x509Certificate, set);
            } catch (CertPathValidatorException e10) {
                throw new CertPathValidatorException(e10.getMessage(), e10.getCause(), certPath, i10);
            }
        }
        if (!set.isEmpty()) {
            throw new ExtCertPathValidatorException("Certificate has unsupported critical extension: " + set, (Throwable) null, certPath, i10);
        }
    }

    protected static void q(v vVar, Object obj, X509CRL x509crl) throws AnnotatedException {
        org.bouncycastle.asn1.c0 n10 = e.n(x509crl, f99642e);
        boolean z10 = true;
        boolean z11 = n10 != null && i0.Q(n10).V();
        try {
            byte[] encoded = x.d(x509crl).getEncoded();
            if (vVar.K() != null) {
                org.bouncycastle.asn1.x509.b0[] S = vVar.K().S();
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
            } else if (!x.d(x509crl).equals(x.c(obj))) {
                z10 = false;
            }
            if (!z10) {
                throw new AnnotatedException("Cannot find matching CRL issuer for certificate.");
            }
        } catch (IOException e11) {
            throw new AnnotatedException("Exception encoding CRL issuer: " + e11.getMessage(), e11);
        }
    }

    protected static void r(v vVar, Object obj, X509CRL x509crl) throws AnnotatedException {
        org.bouncycastle.asn1.x509.b0[] b0VarArr;
        try {
            i0 Q = i0.Q(e.n(x509crl, f99642e));
            if (Q != null) {
                if (Q.L() != null) {
                    w L = i0.Q(Q).L();
                    ArrayList arrayList = new ArrayList();
                    boolean z10 = false;
                    if (L.S() == 0) {
                        org.bouncycastle.asn1.x509.b0[] S = c0.L(L.Q()).S();
                        for (org.bouncycastle.asn1.x509.b0 add : S) {
                            arrayList.add(add);
                        }
                    }
                    if (L.S() == 1) {
                        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i();
                        try {
                            Enumeration d02 = f0.a0(x.d(x509crl)).d0();
                            while (d02.hasMoreElements()) {
                                iVar.a((h) d02.nextElement());
                            }
                            iVar.a(L.Q());
                            arrayList.add(new org.bouncycastle.asn1.x509.b0(d.L(new j2(iVar))));
                        } catch (Exception e10) {
                            throw new AnnotatedException("Could not read CRL issuer.", e10);
                        }
                    }
                    if (vVar.L() != null) {
                        w L2 = vVar.L();
                        org.bouncycastle.asn1.x509.b0[] S2 = L2.S() == 0 ? c0.L(L2.Q()).S() : null;
                        if (L2.S() == 1) {
                            if (vVar.K() != null) {
                                b0VarArr = vVar.K().S();
                            } else {
                                b0VarArr = new org.bouncycastle.asn1.x509.b0[1];
                                try {
                                    b0VarArr[0] = new org.bouncycastle.asn1.x509.b0(x.c(obj));
                                } catch (Exception e11) {
                                    throw new AnnotatedException("Could not read certificate issuer.", e11);
                                }
                            }
                            S2 = b0VarArr;
                            for (int i10 = 0; i10 < S2.length; i10++) {
                                Enumeration d03 = f0.a0(S2[i10].Q().o()).d0();
                                org.bouncycastle.asn1.i iVar2 = new org.bouncycastle.asn1.i();
                                while (d03.hasMoreElements()) {
                                    iVar2.a((h) d03.nextElement());
                                }
                                iVar2.a(L2.Q());
                                S2[i10] = new org.bouncycastle.asn1.x509.b0(d.L(new j2(iVar2)));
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
                        org.bouncycastle.asn1.x509.b0[] S3 = vVar.K().S();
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
                    j K = j.K(e.n((X509Extension) obj, f99646i));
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

    protected static void s(X509CRL x509crl, X509CRL x509crl2, k kVar) throws AnnotatedException {
        if (x509crl != null) {
            if (!x509crl.hasUnsupportedCriticalExtension()) {
                try {
                    String str = f99642e;
                    i0 Q = i0.Q(e.n(x509crl2, str));
                    if (!kVar.E()) {
                        return;
                    }
                    if (x.d(x509crl).equals(x.d(x509crl2))) {
                        try {
                            i0 Q2 = i0.Q(e.n(x509crl, str));
                            boolean z10 = true;
                            if (Q != null ? !Q.equals(Q2) : Q2 != null) {
                                z10 = false;
                            }
                            if (z10) {
                                try {
                                    String str2 = f99650m;
                                    org.bouncycastle.asn1.c0 n10 = e.n(x509crl2, str2);
                                    try {
                                        org.bouncycastle.asn1.c0 n11 = e.n(x509crl, str2);
                                        if (n10 == null) {
                                            throw new AnnotatedException("CRL authority key identifier is null.");
                                        } else if (n11 == null) {
                                            throw new AnnotatedException("Delta CRL authority key identifier is null.");
                                        } else if (!n10.T(n11)) {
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
                        throw new AnnotatedException("Complete CRL issuer does not match delta CRL issuer.");
                    }
                } catch (Exception e13) {
                    throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e13);
                }
            } else {
                throw new AnnotatedException("delta CRL has unsupported critical extensions");
            }
        }
    }

    protected static d0 t(X509CRL x509crl, v vVar) throws AnnotatedException {
        try {
            i0 Q = i0.Q(e.n(x509crl, f99642e));
            if (Q != null && Q.T() != null && vVar.T() != null) {
                return new d0(vVar.T()).d(new d0(Q.T()));
            }
            if ((Q == null || Q.T() == null) && vVar.T() == null) {
                return d0.f99671b;
            }
            return (vVar.T() == null ? d0.f99671b : new d0(vVar.T())).d(Q == null ? d0.f99671b : new d0(Q.T()));
        } catch (Exception e10) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e10);
        }
    }

    protected static Set u(X509CRL x509crl, Object obj, X509Certificate x509Certificate, PublicKey publicKey, k kVar, List list, org.bouncycastle.jcajce.util.d dVar) throws AnnotatedException {
        int i10;
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(x.d(x509crl).getEncoded());
            org.bouncycastle.jcajce.i<? extends Certificate> a10 = new i.b(x509CertSelector).a();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                e.b(linkedHashSet, a10, kVar.p());
                e.b(linkedHashSet, a10, kVar.o());
                linkedHashSet.add(x509Certificate);
                Iterator it2 = linkedHashSet.iterator();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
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
                            CertPathBuilderSpi sVar = f99638a != null ? new s(true) : new r(true);
                            X509CertSelector x509CertSelector2 = new X509CertSelector();
                            x509CertSelector2.setCertificate(x509Certificate2);
                            k.b s10 = new k.b(kVar).s(new i.b(x509CertSelector2).a());
                            if (list.contains(x509Certificate2)) {
                                s10.r(false);
                            } else {
                                s10.r(true);
                            }
                            List<? extends Certificate> certificates = sVar.engineBuild(new j.b(s10.q()).e()).getCertPath().getCertificates();
                            arrayList.add(x509Certificate2);
                            arrayList2.add(e.o(certificates, 0, dVar));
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
            throw new AnnotatedException("Subject criteria for certificate selector to find issuer certificate for CRL could not be set.", e14);
        }
    }

    protected static PublicKey v(X509CRL x509crl, Set set) throws AnnotatedException {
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

    protected static X509CRL w(Set set, PublicKey publicKey) throws AnnotatedException {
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

    protected static void x(Date date, X509CRL x509crl, Object obj, f fVar, k kVar) throws AnnotatedException {
        if (kVar.E() && x509crl != null) {
            e.k(date, x509crl, obj, fVar);
        }
    }

    protected static void y(Date date, X509CRL x509crl, Object obj, f fVar) throws AnnotatedException {
        if (fVar.a() == 11) {
            e.k(date, x509crl, obj, fVar);
        }
    }

    protected static void z(CertPath certPath, k kVar, Date date, f fVar, int i10, PublicKey publicKey, boolean z10, d dVar, X509Certificate x509Certificate) throws CertPathValidatorException {
        CertPath certPath2 = certPath;
        f fVar2 = fVar;
        int i11 = i10;
        d dVar2 = dVar;
        X509Certificate x509Certificate2 = (X509Certificate) certPath.getCertificates().get(i11);
        if (!z10) {
            try {
                e.E(x509Certificate2, publicKey, kVar.v());
            } catch (GeneralSecurityException e10) {
                throw new ExtCertPathValidatorException("Could not validate certificate signature.", e10, certPath, i11);
            }
        } else {
            PublicKey publicKey2 = publicKey;
        }
        try {
            Date date2 = date;
            Date s10 = e.s(date, kVar.z(), certPath, i11);
            try {
                x509Certificate2.checkValidity(s10);
                if (fVar2 != null) {
                    fVar2.a(new g(kVar, s10, certPath, i10, x509Certificate, publicKey));
                    fVar2.check(x509Certificate2);
                }
                d e11 = x.e(x509Certificate2);
                if (!e11.equals(dVar2)) {
                    throw new ExtCertPathValidatorException("IssuerName(" + e11 + ") does not match SubjectName(" + dVar2 + ") of signing certificate.", (Throwable) null, certPath, i11);
                }
            } catch (CertificateExpiredException e12) {
                CertificateExpiredException certificateExpiredException = e12;
                throw new ExtCertPathValidatorException("Could not validate certificate: " + certificateExpiredException.getMessage(), certificateExpiredException, certPath, i11);
            } catch (CertificateNotYetValidException e13) {
                CertificateNotYetValidException certificateNotYetValidException = e13;
                throw new ExtCertPathValidatorException("Could not validate certificate: " + certificateNotYetValidException.getMessage(), certificateNotYetValidException, certPath, i11);
            }
        } catch (AnnotatedException e14) {
            throw new ExtCertPathValidatorException("Could not validate time of certificate.", e14, certPath, i11);
        }
    }
}
