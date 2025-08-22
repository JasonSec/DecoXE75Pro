package org.bouncycastle.jce.provider;

import com.alibaba.android.arouter.utils.b;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathValidator;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x509.h1;
import org.bouncycastle.asn1.x509.u1;
import org.bouncycastle.asn1.x509.v;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.jcajce.g;
import org.bouncycastle.jcajce.i;
import org.bouncycastle.jcajce.j;
import org.bouncycastle.jcajce.k;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.x509.l;
import org.bouncycastle.x509.o;

class c0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f99660a = y.H.d0();

    /* renamed from: b  reason: collision with root package name */
    private static final String f99661b = y.G.d0();

    /* renamed from: c  reason: collision with root package name */
    private static final String f99662c = y.f97641s.d0();

    /* renamed from: d  reason: collision with root package name */
    private static final String f99663d = y.A.d0();

    c0() {
    }

    protected static void a(l lVar, Set set, Set set2) throws CertPathValidatorException {
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (lVar.b(str) != null) {
                throw new CertPathValidatorException("Attribute certificate contains prohibited attribute: " + str + b.f17338h);
            }
        }
        Iterator it3 = set2.iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            if (lVar.b(str2) == null) {
                throw new CertPathValidatorException("Attribute certificate does not contain necessary attribute: " + str2 + b.f17338h);
            }
        }
    }

    private static void b(v vVar, l lVar, k kVar, Date date, Date date2, X509Certificate x509Certificate, f fVar, d0 d0Var, List list, d dVar) throws AnnotatedException, RecoverableCertPathValidatorException {
        Iterator it2;
        X509CRL x509crl;
        v vVar2 = vVar;
        l lVar2 = lVar;
        k kVar2 = kVar;
        Date date3 = date2;
        f fVar2 = fVar;
        d0 d0Var2 = d0Var;
        if (lVar2.getExtensionValue(u1.F.d0()) == null) {
            if (date2.getTime() <= date.getTime()) {
                Iterator it3 = e.l(new g(kVar, date2, (CertPath) null, -1, x509Certificate, (PublicKey) null), vVar2, lVar2, kVar2, date3).iterator();
                boolean z10 = false;
                AnnotatedException e10 = null;
                while (it3.hasNext() && fVar.a() == 11 && !d0Var.e()) {
                    try {
                        X509CRL x509crl2 = (X509CRL) it3.next();
                        d0 t10 = b0.t(x509crl2, vVar2);
                        if (!t10.c(d0Var2)) {
                            continue;
                        } else {
                            d0 d0Var3 = t10;
                            it2 = it3;
                            try {
                                X509CRL x509crl3 = x509crl2;
                                PublicKey v10 = b0.v(x509crl3, b0.u(x509crl2, lVar, (X509Certificate) null, (PublicKey) null, kVar, list, dVar));
                                if (kVar.E()) {
                                    try {
                                        x509crl = b0.w(e.m(date, x509crl3, kVar.o(), kVar.l(), dVar), v10);
                                    } catch (AnnotatedException e11) {
                                        e10 = e11;
                                    }
                                } else {
                                    Date date4 = date;
                                    d dVar2 = dVar;
                                    x509crl = null;
                                }
                                if (kVar.z() != 1) {
                                    if (lVar.getNotAfter().getTime() < x509crl3.getThisUpdate().getTime()) {
                                        throw new AnnotatedException("No valid CRL for current time found.");
                                    }
                                }
                                b0.q(vVar2, lVar2, x509crl3);
                                b0.r(vVar2, lVar2, x509crl3);
                                b0.s(x509crl, x509crl3, kVar2);
                                b0.x(date3, x509crl, lVar2, fVar2, kVar2);
                                b0.y(date3, x509crl3, lVar2, fVar2);
                                if (fVar.a() == 8) {
                                    fVar2.c(11);
                                }
                                d0Var2.a(d0Var3);
                                z10 = true;
                            } catch (AnnotatedException e12) {
                                e10 = e12;
                                Date date5 = date;
                                d dVar3 = dVar;
                            }
                            it3 = it2;
                        }
                    } catch (AnnotatedException e13) {
                        e10 = e13;
                        Date date6 = date;
                        d dVar4 = dVar;
                        it2 = it3;
                    }
                }
                if (!z10) {
                    throw e10;
                }
                return;
            }
            throw new AnnotatedException("Validation time is in future.");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0173  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected static void c(org.bouncycastle.x509.l r20, org.bouncycastle.jcajce.k r21, java.util.Date r22, java.util.Date r23, java.security.cert.X509Certificate r24, java.util.List r25, org.bouncycastle.jcajce.util.d r26) throws java.security.cert.CertPathValidatorException {
        /*
            r11 = r20
            boolean r0 = r21.D()
            if (r0 == 0) goto L_0x01a6
            java.lang.String r0 = f99661b
            byte[] r0 = r11.getExtensionValue(r0)
            if (r0 != 0) goto L_0x018d
            java.lang.String r0 = f99662c     // Catch:{ AnnotatedException -> 0x0184 }
            org.bouncycastle.asn1.c0 r0 = org.bouncycastle.jce.provider.e.n(r11, r0)     // Catch:{ AnnotatedException -> 0x0184 }
            org.bouncycastle.asn1.x509.k r0 = org.bouncycastle.asn1.x509.k.L(r0)     // Catch:{ AnnotatedException -> 0x0184 }
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Map r2 = r21.s()     // Catch:{ AnnotatedException -> 0x017b }
            r12 = r23
            r13 = r26
            java.util.List r2 = org.bouncycastle.jce.provider.e.h(r0, r2, r12, r13)     // Catch:{ AnnotatedException -> 0x017b }
            r1.addAll(r2)     // Catch:{ AnnotatedException -> 0x017b }
            org.bouncycastle.jcajce.k$b r2 = new org.bouncycastle.jcajce.k$b
            r3 = r21
            r2.<init>((org.bouncycastle.jcajce.k) r3)
            java.util.Iterator r3 = r1.iterator()
        L_0x0039:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0046
            r4 = r1
            org.bouncycastle.jcajce.d r4 = (org.bouncycastle.jcajce.d) r4
            r2.m(r4)
            goto L_0x0039
        L_0x0046:
            org.bouncycastle.jcajce.k r14 = r2.q()
            org.bouncycastle.jce.provider.f r15 = new org.bouncycastle.jce.provider.f
            r15.<init>()
            org.bouncycastle.jce.provider.d0 r16 = new org.bouncycastle.jce.provider.d0
            r16.<init>()
            java.lang.String r10 = "No valid CRL for distribution point found."
            r17 = 1
            r9 = 0
            r8 = 0
            r7 = 11
            if (r0 == 0) goto L_0x00b7
            org.bouncycastle.asn1.x509.v[] r0 = r0.K()     // Catch:{ Exception -> 0x00ad }
            r6 = r9
            r18 = r6
        L_0x0065:
            int r1 = r0.length     // Catch:{ AnnotatedException -> 0x00a4 }
            if (r6 >= r1) goto L_0x00a1
            int r1 = r15.a()     // Catch:{ AnnotatedException -> 0x00a4 }
            if (r1 != r7) goto L_0x00a1
            boolean r1 = r16.e()     // Catch:{ AnnotatedException -> 0x00a4 }
            if (r1 != 0) goto L_0x00a1
            java.lang.Object r1 = r14.clone()     // Catch:{ AnnotatedException -> 0x00a4 }
            r3 = r1
            org.bouncycastle.jcajce.k r3 = (org.bouncycastle.jcajce.k) r3     // Catch:{ AnnotatedException -> 0x00a4 }
            r1 = r0[r6]     // Catch:{ AnnotatedException -> 0x00a4 }
            r2 = r20
            r4 = r22
            r5 = r23
            r19 = r6
            r6 = r24
            r12 = r7
            r7 = r15
            r8 = r16
            r9 = r25
            r12 = r10
            r10 = r26
            b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ AnnotatedException -> 0x009f }
            int r6 = r19 + 1
            r10 = r12
            r18 = r17
            r7 = 11
            r8 = 0
            r9 = 0
            r12 = r23
            goto L_0x0065
        L_0x009f:
            r0 = move-exception
            goto L_0x00a6
        L_0x00a1:
            r12 = r10
            r0 = 0
            goto L_0x00bb
        L_0x00a4:
            r0 = move-exception
            r12 = r10
        L_0x00a6:
            org.bouncycastle.jce.provider.AnnotatedException r8 = new org.bouncycastle.jce.provider.AnnotatedException
            r8.<init>(r12, r0)
            r0 = r8
            goto L_0x00bb
        L_0x00ad:
            r0 = move-exception
            r1 = r0
            org.bouncycastle.jce.exception.ExtCertPathValidatorException r0 = new org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r2 = "Distribution points could not be read."
            r0.<init>(r2, r1)
            throw r0
        L_0x00b7:
            r12 = r10
            r0 = 0
            r18 = 0
        L_0x00bb:
            int r1 = r15.a()
            r2 = 11
            if (r1 != r2) goto L_0x0110
            boolean r1 = r16.e()
            if (r1 != 0) goto L_0x0110
            org.bouncycastle.asn1.x500.d r1 = org.bouncycastle.jce.provider.x.c(r20)     // Catch:{ Exception -> 0x00ff }
            org.bouncycastle.asn1.x509.v r2 = new org.bouncycastle.asn1.x509.v     // Catch:{ AnnotatedException -> 0x0109 }
            org.bouncycastle.asn1.x509.w r3 = new org.bouncycastle.asn1.x509.w     // Catch:{ AnnotatedException -> 0x0109 }
            org.bouncycastle.asn1.x509.c0 r4 = new org.bouncycastle.asn1.x509.c0     // Catch:{ AnnotatedException -> 0x0109 }
            org.bouncycastle.asn1.x509.b0 r5 = new org.bouncycastle.asn1.x509.b0     // Catch:{ AnnotatedException -> 0x0109 }
            r6 = 4
            r5.<init>((int) r6, (org.bouncycastle.asn1.h) r1)     // Catch:{ AnnotatedException -> 0x0109 }
            r4.<init>((org.bouncycastle.asn1.x509.b0) r5)     // Catch:{ AnnotatedException -> 0x0109 }
            r1 = 0
            r3.<init>(r1, r4)     // Catch:{ AnnotatedException -> 0x0109 }
            r1 = 0
            r2.<init>(r3, r1, r1)     // Catch:{ AnnotatedException -> 0x0109 }
            java.lang.Object r1 = r14.clone()     // Catch:{ AnnotatedException -> 0x0109 }
            r3 = r1
            org.bouncycastle.jcajce.k r3 = (org.bouncycastle.jcajce.k) r3     // Catch:{ AnnotatedException -> 0x0109 }
            r1 = r2
            r2 = r20
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r15
            r8 = r16
            r9 = r25
            r10 = r26
            b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ AnnotatedException -> 0x0109 }
            goto L_0x0112
        L_0x00ff:
            r0 = move-exception
            r1 = r0
            org.bouncycastle.jce.provider.AnnotatedException r0 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch:{ AnnotatedException -> 0x0109 }
            java.lang.String r2 = "Issuer from certificate for CRL could not be reencoded."
            r0.<init>(r2, r1)     // Catch:{ AnnotatedException -> 0x0109 }
            throw r0     // Catch:{ AnnotatedException -> 0x0109 }
        L_0x0109:
            r0 = move-exception
            org.bouncycastle.jce.provider.AnnotatedException r1 = new org.bouncycastle.jce.provider.AnnotatedException
            r1.<init>(r12, r0)
            r0 = r1
        L_0x0110:
            r17 = r18
        L_0x0112:
            if (r17 == 0) goto L_0x0173
            int r0 = r15.a()
            r1 = 11
            if (r0 != r1) goto L_0x013c
            boolean r0 = r16.e()
            r2 = 12
            if (r0 != 0) goto L_0x012d
            int r0 = r15.a()
            if (r0 != r1) goto L_0x012d
            r15.c(r2)
        L_0x012d:
            int r0 = r15.a()
            if (r0 == r2) goto L_0x0134
            goto L_0x01a6
        L_0x0134:
            java.security.cert.CertPathValidatorException r0 = new java.security.cert.CertPathValidatorException
            java.lang.String r1 = "Attribute certificate status could not be determined."
            r0.<init>(r1)
            throw r0
        L_0x013c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Attribute certificate revocation after "
            r0.append(r1)
            java.util.Date r1 = r15.b()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = ", reason: "
            r1.append(r0)
            java.lang.String[] r0 = org.bouncycastle.jce.provider.b0.f99656s
            int r2 = r15.a()
            r0 = r0[r2]
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.security.cert.CertPathValidatorException r1 = new java.security.cert.CertPathValidatorException
            r1.<init>(r0)
            throw r1
        L_0x0173:
            org.bouncycastle.jce.exception.ExtCertPathValidatorException r1 = new org.bouncycastle.jce.exception.ExtCertPathValidatorException
            java.lang.String r2 = "No valid CRL found."
            r1.<init>(r2, r0)
            throw r1
        L_0x017b:
            r0 = move-exception
            java.security.cert.CertPathValidatorException r1 = new java.security.cert.CertPathValidatorException
            java.lang.String r2 = "No additional CRL locations could be decoded from CRL distribution point extension."
            r1.<init>(r2, r0)
            throw r1
        L_0x0184:
            r0 = move-exception
            java.security.cert.CertPathValidatorException r1 = new java.security.cert.CertPathValidatorException
            java.lang.String r2 = "CRL distribution point extension could not be read."
            r1.<init>(r2, r0)
            throw r1
        L_0x018d:
            java.lang.String r0 = f99662c
            byte[] r0 = r11.getExtensionValue(r0)
            if (r0 != 0) goto L_0x019e
            java.lang.String r0 = f99663d
            byte[] r0 = r11.getExtensionValue(r0)
            if (r0 != 0) goto L_0x019e
            goto L_0x01a6
        L_0x019e:
            java.security.cert.CertPathValidatorException r0 = new java.security.cert.CertPathValidatorException
            java.lang.String r1 = "No rev avail extension is set, but also an AC revocation pointer."
            r0.<init>(r1)
            throw r0
        L_0x01a6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.c0.c(org.bouncycastle.x509.l, org.bouncycastle.jcajce.k, java.util.Date, java.util.Date, java.security.cert.X509Certificate, java.util.List, org.bouncycastle.jcajce.util.d):void");
    }

    protected static CertPath d(l lVar, k kVar) throws CertPathValidatorException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        if (lVar.a().f() != null) {
            X509CertSelector x509CertSelector = new X509CertSelector();
            x509CertSelector.setSerialNumber(lVar.a().k());
            Principal[] f10 = lVar.a().f();
            int i11 = 0;
            while (i11 < f10.length) {
                try {
                    Principal principal = f10[i11];
                    if (principal instanceof X500Principal) {
                        x509CertSelector.setIssuer(((X500Principal) principal).getEncoded());
                    }
                    e.b(linkedHashSet, new i.b(x509CertSelector).a(), kVar.o());
                    i11++;
                } catch (AnnotatedException e10) {
                    throw new ExtCertPathValidatorException("Public key certificate for attribute certificate cannot be searched.", e10);
                } catch (IOException e11) {
                    throw new ExtCertPathValidatorException("Unable to encode X500 principal.", e11);
                }
            }
            if (linkedHashSet.isEmpty()) {
                throw new CertPathValidatorException("Public key certificate specified in base certificate ID for attribute certificate cannot be found.");
            }
        }
        if (lVar.a().e() != null) {
            o oVar = new o();
            Principal[] e12 = lVar.a().e();
            while (i10 < e12.length) {
                try {
                    Principal principal2 = e12[i10];
                    if (principal2 instanceof X500Principal) {
                        oVar.setIssuer(((X500Principal) principal2).getEncoded());
                    }
                    e.b(linkedHashSet, new i.b(oVar).a(), kVar.o());
                    i10++;
                } catch (AnnotatedException e13) {
                    throw new ExtCertPathValidatorException("Public key certificate for attribute certificate cannot be searched.", e13);
                } catch (IOException e14) {
                    throw new ExtCertPathValidatorException("Unable to encode X500 principal.", e14);
                }
            }
            if (linkedHashSet.isEmpty()) {
                throw new CertPathValidatorException("Public key certificate specified in entity name for attribute certificate cannot be found.");
            }
        }
        k.b bVar = new k.b(kVar);
        Iterator it2 = linkedHashSet.iterator();
        ExtCertPathValidatorException extCertPathValidatorException = null;
        CertPathBuilderResult certPathBuilderResult = null;
        while (it2.hasNext()) {
            o oVar2 = new o();
            oVar2.setCertificate((X509Certificate) it2.next());
            bVar.s(new i.b(oVar2).a());
            try {
                try {
                    certPathBuilderResult = CertPathBuilder.getInstance("PKIX", BouncyCastleProvider.PROVIDER_NAME).build(new j.b(bVar.q()).e());
                } catch (CertPathBuilderException e15) {
                    extCertPathValidatorException = new ExtCertPathValidatorException("Certification path for public key certificate of attribute certificate could not be build.", e15);
                } catch (InvalidAlgorithmParameterException e16) {
                    throw new RuntimeException(e16.getMessage());
                }
            } catch (NoSuchProviderException e17) {
                throw new ExtCertPathValidatorException("Support class could not be created.", e17);
            } catch (NoSuchAlgorithmException e18) {
                throw new ExtCertPathValidatorException("Support class could not be created.", e18);
            }
        }
        if (extCertPathValidatorException == null) {
            return certPathBuilderResult.getCertPath();
        }
        throw extCertPathValidatorException;
    }

    protected static CertPathValidatorResult e(CertPath certPath, k kVar) throws CertPathValidatorException {
        try {
            try {
                return CertPathValidator.getInstance("PKIX", BouncyCastleProvider.PROVIDER_NAME).validate(certPath, kVar);
            } catch (CertPathValidatorException e10) {
                throw new ExtCertPathValidatorException("Certification path for issuer certificate of attribute certificate could not be validated.", e10);
            } catch (InvalidAlgorithmParameterException e11) {
                throw new RuntimeException(e11.getMessage());
            }
        } catch (NoSuchProviderException e12) {
            throw new ExtCertPathValidatorException("Support class could not be created.", e12);
        } catch (NoSuchAlgorithmException e13) {
            throw new ExtCertPathValidatorException("Support class could not be created.", e13);
        }
    }

    protected static void f(X509Certificate x509Certificate, k kVar) throws CertPathValidatorException {
        boolean[] keyUsage = x509Certificate.getKeyUsage();
        if (keyUsage != null && ((keyUsage.length <= 0 || !keyUsage[0]) && (keyUsage.length <= 1 || !keyUsage[1]))) {
            throw new CertPathValidatorException("Attribute certificate issuer public key cannot be used to validate digital signatures.");
        } else if (x509Certificate.getBasicConstraints() != -1) {
            throw new CertPathValidatorException("Attribute certificate issuer is also a public key certificate issuer.");
        }
    }

    protected static void g(X509Certificate x509Certificate, Set set) throws CertPathValidatorException {
        Iterator it2 = set.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            TrustAnchor trustAnchor = (TrustAnchor) it2.next();
            if (x509Certificate.getSubjectX500Principal().getName("RFC2253").equals(trustAnchor.getCAName()) || x509Certificate.equals(trustAnchor.getTrustedCert())) {
                z10 = true;
            }
        }
        if (!z10) {
            throw new CertPathValidatorException("Attribute certificate issuer is not directly trusted.");
        }
    }

    protected static void h(l lVar, Date date) throws CertPathValidatorException {
        try {
            lVar.checkValidity(date);
        } catch (CertificateExpiredException e10) {
            throw new ExtCertPathValidatorException("Attribute certificate is not valid.", e10);
        } catch (CertificateNotYetValidException e11) {
            throw new ExtCertPathValidatorException("Attribute certificate is not valid.", e11);
        }
    }

    protected static void i(l lVar, CertPath certPath, CertPath certPath2, k kVar, Set set) throws CertPathValidatorException {
        Set<String> criticalExtensionOIDs = lVar.getCriticalExtensionOIDs();
        String str = f99660a;
        if (criticalExtensionOIDs.contains(str)) {
            try {
                h1.J(e.n(lVar, str));
            } catch (AnnotatedException e10) {
                throw new ExtCertPathValidatorException("Target information extension could not be read.", e10);
            } catch (IllegalArgumentException e11) {
                throw new ExtCertPathValidatorException("Target information extension could not be read.", e11);
            }
        }
        criticalExtensionOIDs.remove(str);
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            ((org.bouncycastle.x509.g) it2.next()).a(lVar, certPath, certPath2, criticalExtensionOIDs);
        }
        if (!criticalExtensionOIDs.isEmpty()) {
            throw new CertPathValidatorException("Attribute certificate contains unsupported critical extensions: " + criticalExtensionOIDs);
        }
    }
}
