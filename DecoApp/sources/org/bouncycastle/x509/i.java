package org.bouncycastle.x509;

import androidx.webkit.ProxyConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXParameters;
import java.security.cert.PolicyNode;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.e0;
import org.bouncycastle.asn1.x509.h;
import org.bouncycastle.asn1.x509.j;
import org.bouncycastle.asn1.x509.k;
import org.bouncycastle.asn1.x509.m0;
import org.bouncycastle.asn1.x509.qualified.b;
import org.bouncycastle.asn1.x509.qualified.d;
import org.bouncycastle.asn1.x509.qualified.f;
import org.bouncycastle.asn1.x509.w;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.i18n.a;
import org.bouncycastle.i18n.filter.e;
import org.bouncycastle.jce.provider.AnnotatedException;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.provider.PKIXNameConstraintValidatorException;
import org.bouncycastle.jce.provider.v;

public class i extends c {
    private static final String B = y.E.d0();
    private static final String C = y.f97641s.d0();
    private static final String D = y.A.d0();
    private static final String E = "org.bouncycastle.x509.CertPathReviewerMessages";
    private boolean A;

    /* renamed from: p  reason: collision with root package name */
    protected CertPath f102503p;

    /* renamed from: q  reason: collision with root package name */
    protected PKIXParameters f102504q;

    /* renamed from: r  reason: collision with root package name */
    protected Date f102505r;

    /* renamed from: s  reason: collision with root package name */
    protected Date f102506s;

    /* renamed from: t  reason: collision with root package name */
    protected List f102507t;

    /* renamed from: u  reason: collision with root package name */
    protected int f102508u;

    /* renamed from: v  reason: collision with root package name */
    protected List[] f102509v;

    /* renamed from: w  reason: collision with root package name */
    protected List[] f102510w;

    /* renamed from: x  reason: collision with root package name */
    protected TrustAnchor f102511x;

    /* renamed from: y  reason: collision with root package name */
    protected PublicKey f102512y;

    /* renamed from: z  reason: collision with root package name */
    protected PolicyNode f102513z;

    public i() {
    }

    public i(CertPath certPath, PKIXParameters pKIXParameters) throws CertPathReviewerException {
        Y(certPath, pKIXParameters);
    }

    private void E() {
        int size;
        List<PKIXCertPathChecker> certPathCheckers = this.f102504q.getCertPathCheckers();
        for (PKIXCertPathChecker init : certPathCheckers) {
            try {
                init.init(false);
            } catch (CertPathValidatorException e10) {
                throw new CertPathReviewerException(new a(E, "CertPathReviewer.certPathCheckerError", new Object[]{e10.getMessage(), e10, e10.getClass().getName()}), e10);
            } catch (CertPathValidatorException e11) {
                throw new CertPathReviewerException(new a(E, "CertPathReviewer.criticalExtensionError", new Object[]{e11.getMessage(), e11, e11.getClass().getName()}), e11.getCause(), this.f102503p, size);
            } catch (CertPathReviewerException e12) {
                A(e12.getErrorMessage(), e12.getIndex());
                return;
            }
        }
        size = this.f102507t.size() - 1;
        while (size >= 0) {
            X509Certificate x509Certificate = (X509Certificate) this.f102507t.get(size);
            Set<String> criticalExtensionOIDs = x509Certificate.getCriticalExtensionOIDs();
            if (criticalExtensionOIDs != null) {
                if (!criticalExtensionOIDs.isEmpty()) {
                    criticalExtensionOIDs.remove(c.f102475f);
                    criticalExtensionOIDs.remove(c.f102470a);
                    criticalExtensionOIDs.remove(c.f102472c);
                    criticalExtensionOIDs.remove(c.f102476g);
                    criticalExtensionOIDs.remove(c.f102477h);
                    criticalExtensionOIDs.remove(c.f102478i);
                    criticalExtensionOIDs.remove(c.f102479j);
                    criticalExtensionOIDs.remove(c.f102471b);
                    criticalExtensionOIDs.remove(c.f102473d);
                    criticalExtensionOIDs.remove(c.f102474e);
                    if (size == 0) {
                        criticalExtensionOIDs.remove(y.f97646x.d0());
                    }
                    String str = B;
                    if (criticalExtensionOIDs.contains(str) && a0(x509Certificate, size)) {
                        criticalExtensionOIDs.remove(str);
                    }
                    for (PKIXCertPathChecker check : certPathCheckers) {
                        check.check(x509Certificate, criticalExtensionOIDs);
                    }
                    if (!criticalExtensionOIDs.isEmpty()) {
                        for (String yVar : criticalExtensionOIDs) {
                            A(new a(E, "CertPathReviewer.unknownCriticalExt", new Object[]{new org.bouncycastle.asn1.y(yVar)}), size);
                        }
                    }
                }
            }
            size--;
        }
    }

    private void F() {
        b0 K;
        v vVar = new v();
        for (int size = this.f102507t.size() - 1; size > 0; size--) {
            X509Certificate x509Certificate = (X509Certificate) this.f102507t.get(size);
            if (!c.q(x509Certificate)) {
                X500Principal m10 = c.m(x509Certificate);
                try {
                    f0 f0Var = (f0) new s((InputStream) new ByteArrayInputStream(m10.getEncoded())).r();
                    vVar.e(f0Var);
                    vVar.c(f0Var);
                    f0 f0Var2 = (f0) c.g(x509Certificate, c.f102473d);
                    if (f0Var2 != null) {
                        for (int i10 = 0; i10 < f0Var2.size(); i10++) {
                            K = b0.K(f0Var2.c0(i10));
                            vVar.d(K);
                            vVar.b(K);
                        }
                    }
                } catch (AnnotatedException e10) {
                    throw new CertPathReviewerException(new a(E, "CertPathReviewer.ncExtError"), e10, this.f102503p, size);
                } catch (IOException e11) {
                    throw new CertPathReviewerException(new a(E, "CertPathReviewer.ncSubjectNameError", new Object[]{new e(m10)}), e11, this.f102503p, size);
                } catch (PKIXNameConstraintValidatorException e12) {
                    throw new CertPathReviewerException(new a(E, "CertPathReviewer.notPermittedDN", new Object[]{new e(m10.getName())}), e12, this.f102503p, size);
                } catch (PKIXNameConstraintValidatorException e13) {
                    throw new CertPathReviewerException(new a(E, "CertPathReviewer.excludedDN", new Object[]{new e(m10.getName())}), e13, this.f102503p, size);
                } catch (AnnotatedException e14) {
                    throw new CertPathReviewerException(new a(E, "CertPathReviewer.subjAltNameExtError"), e14, this.f102503p, size);
                } catch (PKIXNameConstraintValidatorException e15) {
                    throw new CertPathReviewerException(new a(E, "CertPathReviewer.notPermittedEmail", new Object[]{new e(K)}), e15, this.f102503p, size);
                } catch (CertPathReviewerException e16) {
                    A(e16.getErrorMessage(), e16.getIndex());
                    return;
                }
            }
            f0 f0Var3 = (f0) c.g(x509Certificate, c.f102474e);
            if (f0Var3 != null) {
                m0 Q = m0.Q(f0Var3);
                e0[] S = Q.S();
                if (S != null) {
                    vVar.h(S);
                }
                e0[] L = Q.L();
                if (L != null) {
                    for (int i11 = 0; i11 != L.length; i11++) {
                        vVar.a(L[i11]);
                    }
                }
            }
        }
    }

    private void G() {
        j jVar;
        BigInteger Q;
        int intValue;
        int i10 = this.f102508u;
        int i11 = 0;
        for (int size = this.f102507t.size() - 1; size > 0; size--) {
            X509Certificate x509Certificate = (X509Certificate) this.f102507t.get(size);
            if (!c.q(x509Certificate)) {
                if (i10 <= 0) {
                    z(new a(E, "CertPathReviewer.pathLengthExtended"));
                }
                i10--;
                i11++;
            }
            try {
                jVar = j.K(c.g(x509Certificate, c.f102471b));
            } catch (AnnotatedException unused) {
                A(new a(E, "CertPathReviewer.processLengthConstError"), size);
                jVar = null;
            }
            if (!(jVar == null || (Q = jVar.Q()) == null || (intValue = Q.intValue()) >= i10)) {
                i10 = intValue;
            }
        }
        B(new a(E, "CertPathReviewer.totalPathLength", new Object[]{org.bouncycastle.util.j.g(i11)}));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:215:0x03fd, code lost:
        throw new org.bouncycastle.x509.CertPathReviewerException(new org.bouncycastle.i18n.a(E, "CertPathReviewer.policyInhibitExtError"), r1.f102503p, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:?, code lost:
        r0 = org.bouncycastle.x509.c.k(r2.L());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:?, code lost:
        r2 = r5[r4 - 1];
        r30 = r13;
        r15 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0166, code lost:
        if (r15 >= r2.size()) goto L_0x01fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0168, code lost:
        r13 = (org.bouncycastle.jce.provider.w) r2.get(r15);
        r31 = r13.getExpectedPolicies().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x017a, code lost:
        if (r31.hasNext() == false) goto L_0x01f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x017c, code lost:
        r32 = r2;
        r2 = r31.next();
        r33 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0186, code lost:
        if ((r2 instanceof java.lang.String) == false) goto L_0x018b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0188, code lost:
        r2 = (java.lang.String) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x018d, code lost:
        if ((r2 instanceof org.bouncycastle.asn1.y) == false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x018f, code lost:
        r2 = ((org.bouncycastle.asn1.y) r2).d0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0195, code lost:
        r10 = r13.getChildren();
        r17 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x019f, code lost:
        if (r10.hasNext() == false) goto L_0x01b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01a1, code lost:
        r19 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01b1, code lost:
        if (r2.equals(((org.bouncycastle.jce.provider.w) r10.next()).getValidPolicy()) == false) goto L_0x01b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01b3, code lost:
        r17 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01b5, code lost:
        r10 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01b8, code lost:
        if (r17 != false) goto L_0x01e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01ba, code lost:
        r10 = new java.util.HashSet();
        r10.add(r2);
        r34 = r11;
        r17 = new org.bouncycastle.jce.provider.w(new java.util.ArrayList(), r4, r10, r13, r0, r2, false);
        r13.a(r17);
        r5[r4].add(r17);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01e5, code lost:
        r34 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01e7, code lost:
        r2 = r32;
        r10 = r33;
        r11 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01ee, code lost:
        r2 = r32;
        r10 = r33;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01f3, code lost:
        r32 = r2;
        r33 = r10;
        r34 = r11;
        r15 = r15 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01fd, code lost:
        r33 = r10;
        r34 = r11;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:213:0x03ef */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0216 A[Catch:{ AnnotatedException -> 0x05ea, AnnotatedException -> 0x0433, AnnotatedException -> 0x040d, AnnotatedException -> 0x03fe, AnnotatedException -> 0x0362, CertPathValidatorException -> 0x0353, CertPathValidatorException -> 0x0202, CertPathValidatorException -> 0x00e0, CertPathReviewerException -> 0x05f7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x023f A[Catch:{ AnnotatedException -> 0x05ea, AnnotatedException -> 0x0433, AnnotatedException -> 0x040d, AnnotatedException -> 0x03fe, AnnotatedException -> 0x0362, CertPathValidatorException -> 0x0353, CertPathValidatorException -> 0x0202, CertPathValidatorException -> 0x00e0, CertPathReviewerException -> 0x05f7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:350:0x012b A[EDGE_INSN: B:350:0x012b->B:62:0x012b ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0120 A[Catch:{ AnnotatedException -> 0x05ea, AnnotatedException -> 0x0433, AnnotatedException -> 0x040d, AnnotatedException -> 0x03fe, AnnotatedException -> 0x0362, CertPathValidatorException -> 0x0353, CertPathValidatorException -> 0x0202, CertPathValidatorException -> 0x00e0, CertPathReviewerException -> 0x05f7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x013d A[Catch:{ AnnotatedException -> 0x05ea, AnnotatedException -> 0x0433, AnnotatedException -> 0x040d, AnnotatedException -> 0x03fe, AnnotatedException -> 0x0362, CertPathValidatorException -> 0x0353, CertPathValidatorException -> 0x0202, CertPathValidatorException -> 0x00e0, CertPathReviewerException -> 0x05f7 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void H() {
        /*
            r35 = this;
            r1 = r35
            java.lang.String r2 = "CertPathReviewer.policyExtError"
            java.security.cert.PKIXParameters r0 = r1.f102504q
            java.util.Set r0 = r0.getInitialPolicies()
            int r3 = r1.f102508u
            r4 = 1
            int r3 = r3 + r4
            java.util.ArrayList[] r5 = new java.util.ArrayList[r3]
            r6 = 0
            r7 = r6
        L_0x0012:
            if (r7 >= r3) goto L_0x001e
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r5[r7] = r8
            int r7 = r7 + 1
            goto L_0x0012
        L_0x001e:
            java.util.HashSet r11 = new java.util.HashSet
            r11.<init>()
            java.lang.String r7 = "2.5.29.32.0"
            r11.add(r7)
            org.bouncycastle.jce.provider.w r15 = new org.bouncycastle.jce.provider.w
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r10 = 0
            r12 = 0
            java.util.HashSet r13 = new java.util.HashSet
            r13.<init>()
            java.lang.String r14 = "2.5.29.32.0"
            r16 = 0
            r8 = r15
            r4 = r15
            r15 = r16
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r8 = r5[r6]
            r8.add(r4)
            java.security.cert.PKIXParameters r8 = r1.f102504q
            boolean r8 = r8.isExplicitPolicyRequired()
            if (r8 == 0) goto L_0x0051
            r8 = r6
            r9 = 1
            goto L_0x0055
        L_0x0051:
            int r8 = r1.f102508u
            r9 = 1
            int r8 = r8 + r9
        L_0x0055:
            java.security.cert.PKIXParameters r10 = r1.f102504q
            boolean r10 = r10.isAnyPolicyInhibited()
            if (r10 == 0) goto L_0x005f
            r10 = r6
            goto L_0x0062
        L_0x005f:
            int r10 = r1.f102508u
            int r10 = r10 + r9
        L_0x0062:
            java.security.cert.PKIXParameters r11 = r1.f102504q
            boolean r11 = r11.isPolicyMappingInhibited()
            if (r11 == 0) goto L_0x006c
            r11 = r6
            goto L_0x006f
        L_0x006c:
            int r11 = r1.f102508u
            int r11 = r11 + r9
        L_0x006f:
            java.util.List r12 = r1.f102507t     // Catch:{ CertPathReviewerException -> 0x05f7 }
            int r12 = r12.size()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            int r12 = r12 - r9
            r15 = r4
            r4 = 0
            r13 = 0
        L_0x0079:
            java.lang.String r14 = "CertPathReviewer.policyConstExtError"
            java.lang.String r9 = "org.bouncycastle.x509.CertPathReviewerMessages"
            if (r12 < 0) goto L_0x0442
            int r4 = r1.f102508u     // Catch:{ CertPathReviewerException -> 0x05f7 }
            int r4 = r4 - r12
            java.util.List r6 = r1.f102507t     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.Object r6 = r6.get(r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r25 = r3
            java.lang.String r3 = org.bouncycastle.x509.c.f102470a     // Catch:{ AnnotatedException -> 0x0433 }
            org.bouncycastle.asn1.c0 r3 = org.bouncycastle.x509.c.g(r6, r3)     // Catch:{ AnnotatedException -> 0x0433 }
            org.bouncycastle.asn1.f0 r3 = (org.bouncycastle.asn1.f0) r3     // Catch:{ AnnotatedException -> 0x0433 }
            r26 = r14
            java.lang.String r14 = "CertPathReviewer.policyQualifierError"
            if (r3 == 0) goto L_0x025d
            if (r15 == 0) goto L_0x025d
            java.util.Enumeration r17 = r3.d0()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r27 = r0
            java.util.HashSet r0 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.<init>()     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x00a7:
            boolean r18 = r17.hasMoreElements()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r18 == 0) goto L_0x00f3
            java.lang.Object r18 = r17.nextElement()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.asn1.x509.s0 r18 = org.bouncycastle.asn1.x509.s0.J(r18)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r28 = r15
            org.bouncycastle.asn1.y r15 = r18.K()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r29 = r2
            java.lang.String r2 = r15.d0()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.add(r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r2 = r15.d0()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r2 = r7.equals(r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r2 != 0) goto L_0x00ee
            org.bouncycastle.asn1.f0 r2 = r18.L()     // Catch:{ CertPathValidatorException -> 0x00e0 }
            java.util.Set r2 = org.bouncycastle.x509.c.k(r2)     // Catch:{ CertPathValidatorException -> 0x00e0 }
            boolean r18 = org.bouncycastle.x509.c.t(r4, r5, r15, r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r18 != 0) goto L_0x00ee
            org.bouncycastle.x509.c.u(r4, r5, r15, r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            goto L_0x00ee
        L_0x00e0:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r9, r14)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r4 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r3.<init>(r2, r0, r4, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x00ee:
            r15 = r28
            r2 = r29
            goto L_0x00a7
        L_0x00f3:
            r29 = r2
            r28 = r15
            if (r13 == 0) goto L_0x011d
            boolean r2 = r13.contains(r7)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r2 == 0) goto L_0x0100
            goto L_0x011d
        L_0x0100:
            java.util.Iterator r2 = r13.iterator()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.util.HashSet r13 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r13.<init>()     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x0109:
            boolean r15 = r2.hasNext()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r15 == 0) goto L_0x011e
            java.lang.Object r15 = r2.next()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r17 = r0.contains(r15)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r17 == 0) goto L_0x0109
            r13.add(r15)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            goto L_0x0109
        L_0x011d:
            r13 = r0
        L_0x011e:
            if (r10 > 0) goto L_0x0133
            int r0 = r1.f102508u     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r4 >= r0) goto L_0x012b
            boolean r0 = org.bouncycastle.x509.c.q(r6)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r0 == 0) goto L_0x012b
            goto L_0x0133
        L_0x012b:
            r33 = r10
            r34 = r11
            r30 = r13
            goto L_0x0210
        L_0x0133:
            java.util.Enumeration r0 = r3.d0()     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x0137:
            boolean r2 = r0.hasMoreElements()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r2 == 0) goto L_0x012b
            java.lang.Object r2 = r0.nextElement()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.asn1.x509.s0 r2 = org.bouncycastle.asn1.x509.s0.J(r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.asn1.y r15 = r2.K()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r15 = r15.d0()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r15 = r7.equals(r15)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r15 == 0) goto L_0x0137
            org.bouncycastle.asn1.f0 r0 = r2.L()     // Catch:{ CertPathValidatorException -> 0x0202 }
            java.util.Set r0 = org.bouncycastle.x509.c.k(r0)     // Catch:{ CertPathValidatorException -> 0x0202 }
            int r2 = r4 + -1
            r2 = r5[r2]     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r30 = r13
            r15 = 0
        L_0x0162:
            int r13 = r2.size()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r15 >= r13) goto L_0x01fd
            java.lang.Object r13 = r2.get(r15)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.jce.provider.w r13 = (org.bouncycastle.jce.provider.w) r13     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.util.Set r17 = r13.getExpectedPolicies()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.util.Iterator r31 = r17.iterator()     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x0176:
            boolean r17 = r31.hasNext()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r17 == 0) goto L_0x01f3
            r32 = r2
            java.lang.Object r2 = r31.next()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r33 = r10
            boolean r10 = r2 instanceof java.lang.String     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r10 == 0) goto L_0x018b
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
            goto L_0x0195
        L_0x018b:
            boolean r10 = r2 instanceof org.bouncycastle.asn1.y     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r10 == 0) goto L_0x01ee
            org.bouncycastle.asn1.y r2 = (org.bouncycastle.asn1.y) r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r2 = r2.d0()     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x0195:
            java.util.Iterator r10 = r13.getChildren()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r17 = 0
        L_0x019b:
            boolean r18 = r10.hasNext()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r18 == 0) goto L_0x01b8
            java.lang.Object r18 = r10.next()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.jce.provider.w r18 = (org.bouncycastle.jce.provider.w) r18     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r19 = r10
            java.lang.String r10 = r18.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r10 = r2.equals(r10)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r10 == 0) goto L_0x01b5
            r17 = 1
        L_0x01b5:
            r10 = r19
            goto L_0x019b
        L_0x01b8:
            if (r17 != 0) goto L_0x01e5
            java.util.HashSet r10 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r10.<init>()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r10.add(r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r34 = r11
            org.bouncycastle.jce.provider.w r11 = new org.bouncycastle.jce.provider.w     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.util.ArrayList r18 = new java.util.ArrayList     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r18.<init>()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r24 = 0
            r17 = r11
            r19 = r4
            r20 = r10
            r21 = r13
            r22 = r0
            r23 = r2
            r17.<init>(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r13.a(r11)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2 = r5[r4]     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.add(r11)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            goto L_0x01e7
        L_0x01e5:
            r34 = r11
        L_0x01e7:
            r2 = r32
            r10 = r33
            r11 = r34
            goto L_0x0176
        L_0x01ee:
            r2 = r32
            r10 = r33
            goto L_0x0176
        L_0x01f3:
            r32 = r2
            r33 = r10
            r34 = r11
            int r15 = r15 + 1
            goto L_0x0162
        L_0x01fd:
            r33 = r10
            r34 = r11
            goto L_0x0210
        L_0x0202:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r9, r14)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r4 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r3.<init>(r2, r0, r4, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x0210:
            int r0 = r4 + -1
            r15 = r28
        L_0x0214:
            if (r0 < 0) goto L_0x0239
            r2 = r5[r0]     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r10 = 0
        L_0x0219:
            int r11 = r2.size()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r10 >= r11) goto L_0x0236
            java.lang.Object r11 = r2.get(r10)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.jce.provider.w r11 = (org.bouncycastle.jce.provider.w) r11     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r13 = r11.c()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r13 != 0) goto L_0x0233
            org.bouncycastle.jce.provider.w r11 = org.bouncycastle.x509.c.v(r15, r5, r11)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r15 = r11
            if (r11 != 0) goto L_0x0233
            goto L_0x0236
        L_0x0233:
            int r10 = r10 + 1
            goto L_0x0219
        L_0x0236:
            int r0 = r0 + -1
            goto L_0x0214
        L_0x0239:
            java.util.Set r0 = r6.getCriticalExtensionOIDs()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r0 == 0) goto L_0x025a
            java.lang.String r2 = org.bouncycastle.x509.c.f102470a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r0 = r0.contains(r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2 = r5[r4]     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r10 = 0
        L_0x0248:
            int r11 = r2.size()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r10 >= r11) goto L_0x025a
            java.lang.Object r11 = r2.get(r10)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.jce.provider.w r11 = (org.bouncycastle.jce.provider.w) r11     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r11.e(r0)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            int r10 = r10 + 1
            goto L_0x0248
        L_0x025a:
            r13 = r30
            goto L_0x0269
        L_0x025d:
            r27 = r0
            r29 = r2
            r33 = r10
            r34 = r11
            r28 = r15
            r15 = r28
        L_0x0269:
            if (r3 != 0) goto L_0x026c
            r15 = 0
        L_0x026c:
            if (r8 > 0) goto L_0x027e
            if (r15 == 0) goto L_0x0271
            goto L_0x027e
        L_0x0271:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r2 = "CertPathReviewer.noValidPolicyTree"
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x027e:
            int r0 = r1.f102508u     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r4 == r0) goto L_0x041d
            java.lang.String r0 = org.bouncycastle.x509.c.f102472c     // Catch:{ AnnotatedException -> 0x040d }
            org.bouncycastle.asn1.c0 r0 = org.bouncycastle.x509.c.g(r6, r0)     // Catch:{ AnnotatedException -> 0x040d }
            if (r0 == 0) goto L_0x02df
            r2 = r0
            org.bouncycastle.asn1.f0 r2 = (org.bouncycastle.asn1.f0) r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r3 = 0
        L_0x028e:
            int r10 = r2.size()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r3 >= r10) goto L_0x02df
            org.bouncycastle.asn1.h r10 = r2.c0(r3)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.asn1.f0 r10 = (org.bouncycastle.asn1.f0) r10     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r11 = 0
            org.bouncycastle.asn1.h r17 = r10.c0(r11)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.asn1.y r17 = (org.bouncycastle.asn1.y) r17     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r11 = 1
            org.bouncycastle.asn1.h r10 = r10.c0(r11)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.asn1.y r10 = (org.bouncycastle.asn1.y) r10     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r11 = r17.d0()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r11 = r7.equals(r11)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r17 = r2
            java.lang.String r2 = "CertPathReviewer.invalidPolicyMapping"
            if (r11 != 0) goto L_0x02d2
            java.lang.String r10 = r10.d0()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r10 = r7.equals(r10)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r10 != 0) goto L_0x02c5
            int r3 = r3 + 1
            r2 = r17
            goto L_0x028e
        L_0x02c5:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r3 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r0, r3, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x02d2:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r3 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r0, r3, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x02df:
            if (r0 == 0) goto L_0x037e
            org.bouncycastle.asn1.f0 r0 = (org.bouncycastle.asn1.f0) r0     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.util.HashMap r2 = new java.util.HashMap     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.util.HashSet r3 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r3.<init>()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r10 = 0
        L_0x02ee:
            int r11 = r0.size()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r10 >= r11) goto L_0x0339
            org.bouncycastle.asn1.h r11 = r0.c0(r10)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.asn1.f0 r11 = (org.bouncycastle.asn1.f0) r11     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r17 = r0
            r0 = 0
            org.bouncycastle.asn1.h r18 = r11.c0(r0)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.asn1.y r18 = (org.bouncycastle.asn1.y) r18     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r0 = r18.d0()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r18 = r13
            r13 = 1
            org.bouncycastle.asn1.h r11 = r11.c0(r13)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.asn1.y r11 = (org.bouncycastle.asn1.y) r11     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r11 = r11.d0()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r13 = r2.containsKey(r0)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r13 != 0) goto L_0x0329
            java.util.HashSet r13 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r13.<init>()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r13.add(r11)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.put(r0, r13)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r3.add(r0)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            goto L_0x0332
        L_0x0329:
            java.lang.Object r0 = r2.get(r0)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.util.Set r0 = (java.util.Set) r0     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.add(r11)     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x0332:
            int r10 = r10 + 1
            r0 = r17
            r13 = r18
            goto L_0x02ee
        L_0x0339:
            r18 = r13
            java.util.Iterator r0 = r3.iterator()     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x033f:
            boolean r3 = r0.hasNext()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r3 == 0) goto L_0x0380
            java.lang.Object r3 = r0.next()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r34 <= 0) goto L_0x0373
            org.bouncycastle.x509.c.r(r4, r5, r3, r2, r6)     // Catch:{ AnnotatedException -> 0x0362, CertPathValidatorException -> 0x0353 }
            r10 = r29
            goto L_0x037b
        L_0x0353:
            r0 = move-exception
            r2 = r0
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.<init>(r9, r14)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r4 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r3.<init>(r0, r2, r4, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x0362:
            r0 = move-exception
            r2 = r0
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r10 = r29
            r0.<init>(r9, r10)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r4 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r3.<init>(r0, r2, r4, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x0373:
            r10 = r29
            if (r34 > 0) goto L_0x037b
            org.bouncycastle.jce.provider.w r15 = org.bouncycastle.x509.c.s(r4, r5, r3, r15)     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x037b:
            r29 = r10
            goto L_0x033f
        L_0x037e:
            r18 = r13
        L_0x0380:
            r10 = r29
            boolean r0 = org.bouncycastle.x509.c.q(r6)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r0 != 0) goto L_0x039b
            if (r8 == 0) goto L_0x038c
            int r8 = r8 + -1
        L_0x038c:
            if (r34 == 0) goto L_0x0391
            int r11 = r34 + -1
            goto L_0x0393
        L_0x0391:
            r11 = r34
        L_0x0393:
            if (r33 == 0) goto L_0x0398
            int r0 = r33 + -1
            goto L_0x039f
        L_0x0398:
            r0 = r33
            goto L_0x039f
        L_0x039b:
            r0 = r33
            r11 = r34
        L_0x039f:
            java.lang.String r2 = org.bouncycastle.x509.c.f102479j     // Catch:{ AnnotatedException -> 0x03fe }
            org.bouncycastle.asn1.c0 r2 = org.bouncycastle.x509.c.g(r6, r2)     // Catch:{ AnnotatedException -> 0x03fe }
            org.bouncycastle.asn1.f0 r2 = (org.bouncycastle.asn1.f0) r2     // Catch:{ AnnotatedException -> 0x03fe }
            if (r2 == 0) goto L_0x03dd
            java.util.Enumeration r2 = r2.d0()     // Catch:{ AnnotatedException -> 0x03fe }
        L_0x03ad:
            boolean r3 = r2.hasMoreElements()     // Catch:{ AnnotatedException -> 0x03fe }
            if (r3 == 0) goto L_0x03dd
            java.lang.Object r3 = r2.nextElement()     // Catch:{ AnnotatedException -> 0x03fe }
            org.bouncycastle.asn1.n0 r3 = (org.bouncycastle.asn1.n0) r3     // Catch:{ AnnotatedException -> 0x03fe }
            int r4 = r3.n()     // Catch:{ AnnotatedException -> 0x03fe }
            if (r4 == 0) goto L_0x03d0
            r13 = 1
            if (r4 == r13) goto L_0x03c3
            goto L_0x03ad
        L_0x03c3:
            r4 = 0
            org.bouncycastle.asn1.t r3 = org.bouncycastle.asn1.t.a0(r3, r4)     // Catch:{ AnnotatedException -> 0x03fe }
            int r3 = r3.i0()     // Catch:{ AnnotatedException -> 0x03fe }
            if (r3 >= r11) goto L_0x03ad
            r11 = r3
            goto L_0x03ad
        L_0x03d0:
            r4 = 0
            org.bouncycastle.asn1.t r3 = org.bouncycastle.asn1.t.a0(r3, r4)     // Catch:{ AnnotatedException -> 0x03fe }
            int r3 = r3.i0()     // Catch:{ AnnotatedException -> 0x03fe }
            if (r3 >= r8) goto L_0x03ad
            r8 = r3
            goto L_0x03ad
        L_0x03dd:
            java.lang.String r2 = org.bouncycastle.x509.c.f102476g     // Catch:{ AnnotatedException -> 0x03ef }
            org.bouncycastle.asn1.c0 r2 = org.bouncycastle.x509.c.g(r6, r2)     // Catch:{ AnnotatedException -> 0x03ef }
            org.bouncycastle.asn1.t r2 = (org.bouncycastle.asn1.t) r2     // Catch:{ AnnotatedException -> 0x03ef }
            if (r2 == 0) goto L_0x0425
            int r2 = r2.i0()     // Catch:{ AnnotatedException -> 0x03ef }
            if (r2 >= r0) goto L_0x0425
            r0 = r2
            goto L_0x0425
        L_0x03ef:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r2 = "CertPathReviewer.policyInhibitExtError"
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r3 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r0, r3, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x03fe:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2 = r26
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r3 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r0, r3, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x040d:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r3 = "CertPathReviewer.policyMapExtError"
            r2.<init>(r9, r3)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r4 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r3.<init>(r2, r0, r4, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x041d:
            r18 = r13
            r10 = r29
            r0 = r33
            r11 = r34
        L_0x0425:
            int r12 = r12 + -1
            r4 = r6
            r2 = r10
            r13 = r18
            r3 = r25
            r6 = 0
            r10 = r0
            r0 = r27
            goto L_0x0079
        L_0x0433:
            r0 = move-exception
            r10 = r2
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r9, r10)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r4 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r3.<init>(r2, r0, r4, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x0442:
            r27 = r0
            r25 = r3
            r2 = r14
            r28 = r15
            boolean r0 = org.bouncycastle.x509.c.q(r4)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r0 != 0) goto L_0x0453
            if (r8 <= 0) goto L_0x0453
            int r8 = r8 + -1
        L_0x0453:
            java.lang.String r0 = org.bouncycastle.x509.c.f102479j     // Catch:{ AnnotatedException -> 0x05ea }
            org.bouncycastle.asn1.c0 r0 = org.bouncycastle.x509.c.g(r4, r0)     // Catch:{ AnnotatedException -> 0x05ea }
            org.bouncycastle.asn1.f0 r0 = (org.bouncycastle.asn1.f0) r0     // Catch:{ AnnotatedException -> 0x05ea }
            if (r0 == 0) goto L_0x0486
            java.util.Enumeration r0 = r0.d0()     // Catch:{ AnnotatedException -> 0x05ea }
            r11 = r8
        L_0x0462:
            boolean r3 = r0.hasMoreElements()     // Catch:{ AnnotatedException -> 0x05ea }
            if (r3 == 0) goto L_0x0483
            java.lang.Object r3 = r0.nextElement()     // Catch:{ AnnotatedException -> 0x05ea }
            org.bouncycastle.asn1.n0 r3 = (org.bouncycastle.asn1.n0) r3     // Catch:{ AnnotatedException -> 0x05ea }
            int r4 = r3.n()     // Catch:{ AnnotatedException -> 0x05ea }
            if (r4 == 0) goto L_0x0476
            r4 = 0
            goto L_0x0462
        L_0x0476:
            r4 = 0
            org.bouncycastle.asn1.t r3 = org.bouncycastle.asn1.t.a0(r3, r4)     // Catch:{ AnnotatedException -> 0x05ea }
            int r3 = r3.i0()     // Catch:{ AnnotatedException -> 0x05ea }
            if (r3 != 0) goto L_0x0462
            r11 = r4
            goto L_0x0462
        L_0x0483:
            r4 = 0
            r8 = r11
            goto L_0x0487
        L_0x0486:
            r4 = 0
        L_0x0487:
            java.lang.String r0 = "CertPathReviewer.explicitPolicy"
            if (r28 != 0) goto L_0x04a3
            java.security.cert.PKIXParameters r2 = r1.f102504q     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r2 = r2.isExplicitPolicyRequired()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r2 != 0) goto L_0x0496
            r15 = 0
            goto L_0x05d8
        L_0x0496:
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r9, r0)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r0 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r3 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.<init>(r2, r3, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r0     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x04a3:
            boolean r2 = org.bouncycastle.x509.c.o(r27)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r2 == 0) goto L_0x0544
            java.security.cert.PKIXParameters r2 = r1.f102504q     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r2 = r2.isExplicitPolicyRequired()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r2 == 0) goto L_0x0540
            boolean r2 = r13.isEmpty()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r2 != 0) goto L_0x0533
            java.util.HashSet r0 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.<init>()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r11 = r4
        L_0x04bd:
            r3 = r25
            if (r11 >= r3) goto L_0x04f4
            r2 = r5[r11]     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r6 = r4
        L_0x04c4:
            int r10 = r2.size()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r6 >= r10) goto L_0x04ef
            java.lang.Object r10 = r2.get(r6)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.jce.provider.w r10 = (org.bouncycastle.jce.provider.w) r10     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r12 = r10.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r12 = r7.equals(r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r12 == 0) goto L_0x04ec
            java.util.Iterator r10 = r10.getChildren()     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x04de:
            boolean r12 = r10.hasNext()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r12 == 0) goto L_0x04ec
            java.lang.Object r12 = r10.next()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.add(r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            goto L_0x04de
        L_0x04ec:
            int r6 = r6 + 1
            goto L_0x04c4
        L_0x04ef:
            int r11 = r11 + 1
            r25 = r3
            goto L_0x04bd
        L_0x04f4:
            java.util.Iterator r0 = r0.iterator()     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x04f8:
            boolean r2 = r0.hasNext()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r2 == 0) goto L_0x050c
            java.lang.Object r2 = r0.next()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.jce.provider.w r2 = (org.bouncycastle.jce.provider.w) r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r2 = r2.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r13.contains(r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            goto L_0x04f8
        L_0x050c:
            int r0 = r1.f102508u     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2 = 1
            int r0 = r0 - r2
            r15 = r28
        L_0x0512:
            if (r0 < 0) goto L_0x05d8
            r2 = r5[r0]     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r11 = r4
        L_0x0517:
            int r3 = r2.size()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r11 >= r3) goto L_0x0530
            java.lang.Object r3 = r2.get(r11)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.jce.provider.w r3 = (org.bouncycastle.jce.provider.w) r3     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r6 = r3.c()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r6 != 0) goto L_0x052d
            org.bouncycastle.jce.provider.w r15 = org.bouncycastle.x509.c.v(r15, r5, r3)     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x052d:
            int r11 = r11 + 1
            goto L_0x0517
        L_0x0530:
            int r0 = r0 + -1
            goto L_0x0512
        L_0x0533:
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r9, r0)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r0 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r3 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.<init>(r2, r3, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r0     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x0540:
            r15 = r28
            goto L_0x05d8
        L_0x0544:
            r3 = r25
            java.util.HashSet r0 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.<init>()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r11 = r4
        L_0x054c:
            if (r11 >= r3) goto L_0x058b
            r2 = r5[r11]     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r6 = r4
        L_0x0551:
            int r10 = r2.size()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r6 >= r10) goto L_0x0588
            java.lang.Object r10 = r2.get(r6)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.jce.provider.w r10 = (org.bouncycastle.jce.provider.w) r10     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r12 = r10.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r12 = r7.equals(r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r12 == 0) goto L_0x0585
            java.util.Iterator r10 = r10.getChildren()     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x056b:
            boolean r12 = r10.hasNext()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r12 == 0) goto L_0x0585
            java.lang.Object r12 = r10.next()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.jce.provider.w r12 = (org.bouncycastle.jce.provider.w) r12     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r13 = r12.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r13 = r7.equals(r13)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r13 != 0) goto L_0x056b
            r0.add(r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            goto L_0x056b
        L_0x0585:
            int r6 = r6 + 1
            goto L_0x0551
        L_0x0588:
            int r11 = r11 + 1
            goto L_0x054c
        L_0x058b:
            java.util.Iterator r0 = r0.iterator()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r15 = r28
        L_0x0591:
            boolean r2 = r0.hasNext()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r2 == 0) goto L_0x05b1
            java.lang.Object r2 = r0.next()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.jce.provider.w r2 = (org.bouncycastle.jce.provider.w) r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r3 = r2.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r6 = r27
            boolean r3 = r6.contains(r3)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r3 != 0) goto L_0x05ae
            org.bouncycastle.jce.provider.w r2 = org.bouncycastle.x509.c.v(r15, r5, r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r15 = r2
        L_0x05ae:
            r27 = r6
            goto L_0x0591
        L_0x05b1:
            if (r15 == 0) goto L_0x05d8
            int r0 = r1.f102508u     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2 = 1
            int r0 = r0 - r2
        L_0x05b7:
            if (r0 < 0) goto L_0x05d8
            r2 = r5[r0]     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r11 = r4
        L_0x05bc:
            int r3 = r2.size()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r11 >= r3) goto L_0x05d5
            java.lang.Object r3 = r2.get(r11)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.jce.provider.w r3 = (org.bouncycastle.jce.provider.w) r3     // Catch:{ CertPathReviewerException -> 0x05f7 }
            boolean r6 = r3.c()     // Catch:{ CertPathReviewerException -> 0x05f7 }
            if (r6 != 0) goto L_0x05d2
            org.bouncycastle.jce.provider.w r15 = org.bouncycastle.x509.c.v(r15, r5, r3)     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x05d2:
            int r11 = r11 + 1
            goto L_0x05bc
        L_0x05d5:
            int r0 = r0 + -1
            goto L_0x05b7
        L_0x05d8:
            if (r8 > 0) goto L_0x0603
            if (r15 == 0) goto L_0x05dd
            goto L_0x0603
        L_0x05dd:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.lang.String r2 = "CertPathReviewer.invalidPolicy"
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x05ea:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x05f7 }
            java.security.cert.CertPath r3 = r1.f102503p     // Catch:{ CertPathReviewerException -> 0x05f7 }
            r2.<init>(r0, r3, r12)     // Catch:{ CertPathReviewerException -> 0x05f7 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x05f7 }
        L_0x05f7:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = r0.getErrorMessage()
            int r0 = r0.getIndex()
            r1.A(r2, r0)
        L_0x0603:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.x509.i.H():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00c5, code lost:
        r0 = th;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x00ba */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x02aa A[Catch:{ AnnotatedException -> 0x02af }] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02cc A[LOOP:1: B:105:0x02c6->B:107:0x02cc, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x02f0 A[LOOP:2: B:109:0x02ea->B:111:0x02f0, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0333  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0347  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0367  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x036d  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x03cb  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00c5 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:15:0x00b0] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0166  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0176  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0288 A[SYNTHETIC, Splitter:B:90:0x0288] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void J() {
        /*
            r19 = this;
            r10 = r19
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            r11 = 2
            java.lang.Object[] r1 = new java.lang.Object[r11]
            org.bouncycastle.i18n.filter.d r2 = new org.bouncycastle.i18n.filter.d
            java.util.Date r3 = r10.f102506s
            r2.<init>(r3)
            r12 = 0
            r1[r12] = r2
            org.bouncycastle.i18n.filter.d r2 = new org.bouncycastle.i18n.filter.d
            java.util.Date r3 = r10.f102505r
            r2.<init>(r3)
            r13 = 1
            r1[r13] = r2
            java.lang.String r14 = "org.bouncycastle.x509.CertPathReviewerMessages"
            java.lang.String r2 = "CertPathReviewer.certPathValidDate"
            r0.<init>((java.lang.String) r14, (java.lang.String) r2, (java.lang.Object[]) r1)
            r10.B(r0)
            java.util.List r0 = r10.f102507t     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            int r1 = r0.size()     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            int r1 = r1 - r13
            java.lang.Object r0 = r0.get(r1)     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.security.cert.PKIXParameters r1 = r10.f102504q     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.util.Set r1 = r1.getTrustAnchors()     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.util.Collection r1 = r10.X(r0, r1)     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            int r2 = r1.size()     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            if (r2 <= r13) goto L_0x0064
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.lang.String r3 = "CertPathReviewer.conflictingTrustAnchors"
            java.lang.Object[] r4 = new java.lang.Object[r11]     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            int r1 = r1.size()     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.lang.Integer r1 = org.bouncycastle.util.j.g(r1)     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            r4[r12] = r1     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            org.bouncycastle.i18n.filter.e r1 = new org.bouncycastle.i18n.filter.e     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            javax.security.auth.x500.X500Principal r0 = r0.getIssuerX500Principal()     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            r1.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            r4[r13] = r1     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            r2.<init>((java.lang.String) r14, (java.lang.String) r3, (java.lang.Object[]) r4)     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            r10.z(r2)     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            goto L_0x0091
        L_0x0064:
            boolean r2 = r1.isEmpty()     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            if (r2 == 0) goto L_0x0093
            org.bouncycastle.i18n.a r1 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.lang.String r2 = "CertPathReviewer.noTrustAnchorFound"
            java.lang.Object[] r3 = new java.lang.Object[r11]     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            org.bouncycastle.i18n.filter.e r4 = new org.bouncycastle.i18n.filter.e     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            javax.security.auth.x500.X500Principal r0 = r0.getIssuerX500Principal()     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            r4.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            r3[r12] = r4     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.security.cert.PKIXParameters r0 = r10.f102504q     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.util.Set r0 = r0.getTrustAnchors()     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            int r0 = r0.size()     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.lang.Integer r0 = org.bouncycastle.util.j.g(r0)     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            r3[r13] = r0     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            r1.<init>((java.lang.String) r14, (java.lang.String) r2, (java.lang.Object[]) r3)     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            r10.z(r1)     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
        L_0x0091:
            r1 = 0
            goto L_0x00f3
        L_0x0093:
            java.util.Iterator r1 = r1.iterator()     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.lang.Object r1 = r1.next()     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.security.cert.TrustAnchor r1 = (java.security.cert.TrustAnchor) r1     // Catch:{ CertPathReviewerException -> 0x00ea, all -> 0x00c9 }
            java.security.cert.X509Certificate r2 = r1.getTrustedCert()     // Catch:{ CertPathReviewerException -> 0x00c7, all -> 0x00c5 }
            if (r2 == 0) goto L_0x00ac
            java.security.cert.X509Certificate r2 = r1.getTrustedCert()     // Catch:{ CertPathReviewerException -> 0x00c7, all -> 0x00c5 }
            java.security.PublicKey r2 = r2.getPublicKey()     // Catch:{ CertPathReviewerException -> 0x00c7, all -> 0x00c5 }
            goto L_0x00b0
        L_0x00ac:
            java.security.PublicKey r2 = r1.getCAPublicKey()     // Catch:{ CertPathReviewerException -> 0x00c7, all -> 0x00c5 }
        L_0x00b0:
            java.security.cert.PKIXParameters r3 = r10.f102504q     // Catch:{ SignatureException -> 0x00ba, Exception -> 0x00f3, all -> 0x00c5 }
            java.lang.String r3 = r3.getSigProvider()     // Catch:{ SignatureException -> 0x00ba, Exception -> 0x00f3, all -> 0x00c5 }
            org.bouncycastle.x509.c.x(r0, r2, r3)     // Catch:{ SignatureException -> 0x00ba, Exception -> 0x00f3, all -> 0x00c5 }
            goto L_0x00f3
        L_0x00ba:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x00c7, all -> 0x00c5 }
            java.lang.String r2 = "CertPathReviewer.trustButInvalidCert"
            r0.<init>(r14, r2)     // Catch:{ CertPathReviewerException -> 0x00c7, all -> 0x00c5 }
            r10.z(r0)     // Catch:{ CertPathReviewerException -> 0x00c7, all -> 0x00c5 }
            goto L_0x00f3
        L_0x00c5:
            r0 = move-exception
            goto L_0x00cb
        L_0x00c7:
            r0 = move-exception
            goto L_0x00ec
        L_0x00c9:
            r0 = move-exception
            r1 = 0
        L_0x00cb:
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            java.lang.Object[] r3 = new java.lang.Object[r11]
            org.bouncycastle.i18n.filter.e r4 = new org.bouncycastle.i18n.filter.e
            java.lang.String r5 = r0.getMessage()
            r4.<init>(r5)
            r3[r12] = r4
            org.bouncycastle.i18n.filter.e r4 = new org.bouncycastle.i18n.filter.e
            r4.<init>(r0)
            r3[r13] = r4
            java.lang.String r0 = "CertPathReviewer.unknown"
            r2.<init>((java.lang.String) r14, (java.lang.String) r0, (java.lang.Object[]) r3)
            r10.z(r2)
            goto L_0x00f3
        L_0x00ea:
            r0 = move-exception
            r1 = 0
        L_0x00ec:
            org.bouncycastle.i18n.a r0 = r0.getErrorMessage()
            r10.z(r0)
        L_0x00f3:
            r9 = r1
            r8 = 5
            if (r9 == 0) goto L_0x013e
            java.security.cert.X509Certificate r0 = r9.getTrustedCert()
            if (r0 == 0) goto L_0x0102
            javax.security.auth.x500.X500Principal r1 = org.bouncycastle.x509.c.m(r0)     // Catch:{ IllegalArgumentException -> 0x010c }
            goto L_0x0124
        L_0x0102:
            javax.security.auth.x500.X500Principal r1 = new javax.security.auth.x500.X500Principal     // Catch:{ IllegalArgumentException -> 0x010c }
            java.lang.String r2 = r9.getCAName()     // Catch:{ IllegalArgumentException -> 0x010c }
            r1.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x010c }
            goto L_0x0124
        L_0x010c:
            org.bouncycastle.i18n.a r1 = new org.bouncycastle.i18n.a
            java.lang.Object[] r2 = new java.lang.Object[r13]
            org.bouncycastle.i18n.filter.e r3 = new org.bouncycastle.i18n.filter.e
            java.lang.String r4 = r9.getCAName()
            r3.<init>(r4)
            r2[r12] = r3
            java.lang.String r3 = "CertPathReviewer.trustDNInvalid"
            r1.<init>((java.lang.String) r14, (java.lang.String) r3, (java.lang.Object[]) r2)
            r10.z(r1)
            r1 = 0
        L_0x0124:
            if (r0 == 0) goto L_0x013f
            boolean[] r0 = r0.getKeyUsage()
            if (r0 == 0) goto L_0x013f
            int r2 = r0.length
            if (r2 <= r8) goto L_0x0133
            boolean r0 = r0[r8]
            if (r0 != 0) goto L_0x013f
        L_0x0133:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.trustKeyUsage"
            r0.<init>(r14, r2)
            r10.B(r0)
            goto L_0x013f
        L_0x013e:
            r1 = 0
        L_0x013f:
            if (r9 == 0) goto L_0x0166
            java.security.cert.X509Certificate r0 = r9.getTrustedCert()
            if (r0 == 0) goto L_0x014c
            java.security.PublicKey r2 = r0.getPublicKey()
            goto L_0x0150
        L_0x014c:
            java.security.PublicKey r2 = r9.getCAPublicKey()
        L_0x0150:
            org.bouncycastle.asn1.x509.b r3 = org.bouncycastle.x509.c.d(r2)     // Catch:{ CertPathValidatorException -> 0x015b }
            r3.J()     // Catch:{ CertPathValidatorException -> 0x015b }
            r3.Q()     // Catch:{ CertPathValidatorException -> 0x015b }
            goto L_0x0168
        L_0x015b:
            org.bouncycastle.i18n.a r3 = new org.bouncycastle.i18n.a
            java.lang.String r4 = "CertPathReviewer.trustPubKeyError"
            r3.<init>(r14, r4)
            r10.z(r3)
            goto L_0x0168
        L_0x0166:
            r0 = 0
            r2 = 0
        L_0x0168:
            java.util.List r3 = r10.f102507t
            int r3 = r3.size()
            int r3 = r3 - r13
            r16 = r0
            r7 = r1
            r6 = r2
            r5 = r3
        L_0x0174:
            if (r5 < 0) goto L_0x03fb
            int r0 = r10.f102508u
            int r4 = r0 - r5
            java.util.List r0 = r10.f102507t
            java.lang.Object r0 = r0.get(r5)
            r3 = r0
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3
            java.lang.String r1 = "CertPathReviewer.signatureNotVerified"
            r2 = 3
            if (r6 == 0) goto L_0x01b2
            java.security.cert.PKIXParameters r0 = r10.f102504q     // Catch:{ GeneralSecurityException -> 0x0192 }
            java.lang.String r0 = r0.getSigProvider()     // Catch:{ GeneralSecurityException -> 0x0192 }
            org.bouncycastle.x509.c.x(r3, r6, r0)     // Catch:{ GeneralSecurityException -> 0x0192 }
            goto L_0x01af
        L_0x0192:
            r0 = move-exception
            org.bouncycastle.i18n.a r15 = new org.bouncycastle.i18n.a
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r17 = r0.getMessage()
            r2[r12] = r17
            r2[r13] = r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            r2[r11] = r0
            r15.<init>((java.lang.String) r14, (java.lang.String) r1, (java.lang.Object[]) r2)
        L_0x01ac:
            r10.A(r15, r5)
        L_0x01af:
            r11 = r8
            goto L_0x024e
        L_0x01b2:
            boolean r0 = org.bouncycastle.x509.c.q(r3)
            if (r0 == 0) goto L_0x01eb
            java.security.PublicKey r0 = r3.getPublicKey()     // Catch:{ GeneralSecurityException -> 0x01d0 }
            java.security.cert.PKIXParameters r15 = r10.f102504q     // Catch:{ GeneralSecurityException -> 0x01d0 }
            java.lang.String r15 = r15.getSigProvider()     // Catch:{ GeneralSecurityException -> 0x01d0 }
            org.bouncycastle.x509.c.x(r3, r0, r15)     // Catch:{ GeneralSecurityException -> 0x01d0 }
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ GeneralSecurityException -> 0x01d0 }
            java.lang.String r15 = "CertPathReviewer.rootKeyIsValidButNotATrustAnchor"
            r0.<init>(r14, r15)     // Catch:{ GeneralSecurityException -> 0x01d0 }
            r10.A(r0, r5)     // Catch:{ GeneralSecurityException -> 0x01d0 }
            goto L_0x01af
        L_0x01d0:
            r0 = move-exception
            org.bouncycastle.i18n.a r15 = new org.bouncycastle.i18n.a
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r17 = r0.getMessage()
            r2[r12] = r17
            r2[r13] = r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            r2[r11] = r0
            r15.<init>((java.lang.String) r14, (java.lang.String) r1, (java.lang.Object[]) r2)
            goto L_0x01ac
        L_0x01eb:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r1 = "CertPathReviewer.NoIssuerPublicKey"
            r0.<init>(r14, r1)
            org.bouncycastle.asn1.y r1 = org.bouncycastle.asn1.x509.y.f97644v
            java.lang.String r1 = r1.d0()
            byte[] r1 = r3.getExtensionValue(r1)
            if (r1 == 0) goto L_0x024a
            org.bouncycastle.asn1.z r1 = org.bouncycastle.asn1.z.Z(r1)
            byte[] r1 = r1.b0()
            org.bouncycastle.asn1.x509.i r1 = org.bouncycastle.asn1.x509.i.Q(r1)
            org.bouncycastle.asn1.x509.c0 r15 = r1.K()
            if (r15 == 0) goto L_0x024a
            org.bouncycastle.asn1.x509.b0[] r15 = r15.S()
            r15 = r15[r12]
            java.math.BigInteger r1 = r1.L()
            if (r1 == 0) goto L_0x024a
            r8 = 7
            java.lang.Object[] r8 = new java.lang.Object[r8]
            org.bouncycastle.i18n.b r2 = new org.bouncycastle.i18n.b
            java.lang.String r11 = "missingIssuer"
            r2.<init>(r14, r11)
            r8[r12] = r2
            java.lang.String r2 = " \""
            r8[r13] = r2
            r2 = 2
            r8[r2] = r15
            java.lang.String r2 = "\" "
            r11 = 3
            r8[r11] = r2
            org.bouncycastle.i18n.b r2 = new org.bouncycastle.i18n.b
            java.lang.String r11 = "missingSerial"
            r2.<init>(r14, r11)
            r11 = 4
            r8[r11] = r2
            java.lang.String r2 = " "
            r11 = 5
            r8[r11] = r2
            r2 = 6
            r8[r2] = r1
            r0.l(r8)
            goto L_0x024b
        L_0x024a:
            r11 = r8
        L_0x024b:
            r10.A(r0, r5)
        L_0x024e:
            java.util.Date r0 = r10.f102506s     // Catch:{ CertificateNotYetValidException -> 0x0269, CertificateExpiredException -> 0x0254 }
            r3.checkValidity(r0)     // Catch:{ CertificateNotYetValidException -> 0x0269, CertificateExpiredException -> 0x0254 }
            goto L_0x0280
        L_0x0254:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.Object[] r1 = new java.lang.Object[r13]
            org.bouncycastle.i18n.filter.d r2 = new org.bouncycastle.i18n.filter.d
            java.util.Date r8 = r3.getNotAfter()
            r2.<init>(r8)
            r1[r12] = r2
            java.lang.String r2 = "CertPathReviewer.certificateExpired"
            r0.<init>((java.lang.String) r14, (java.lang.String) r2, (java.lang.Object[]) r1)
            goto L_0x027d
        L_0x0269:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.Object[] r1 = new java.lang.Object[r13]
            org.bouncycastle.i18n.filter.d r2 = new org.bouncycastle.i18n.filter.d
            java.util.Date r8 = r3.getNotBefore()
            r2.<init>(r8)
            r1[r12] = r2
            java.lang.String r2 = "CertPathReviewer.certificateNotYetValid"
            r0.<init>((java.lang.String) r14, (java.lang.String) r2, (java.lang.Object[]) r1)
        L_0x027d:
            r10.A(r0, r5)
        L_0x0280:
            java.security.cert.PKIXParameters r0 = r10.f102504q
            boolean r0 = r0.isRevocationEnabled()
            if (r0 == 0) goto L_0x0333
            java.lang.String r0 = C     // Catch:{ AnnotatedException -> 0x0297 }
            org.bouncycastle.asn1.c0 r0 = org.bouncycastle.x509.c.g(r3, r0)     // Catch:{ AnnotatedException -> 0x0297 }
            if (r0 == 0) goto L_0x0295
            org.bouncycastle.asn1.x509.k r0 = org.bouncycastle.asn1.x509.k.L(r0)     // Catch:{ AnnotatedException -> 0x0297 }
            goto L_0x02a2
        L_0x0295:
            r0 = 0
            goto L_0x02a2
        L_0x0297:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r1 = "CertPathReviewer.crlDistPtExtError"
            r0.<init>(r14, r1)
            r10.A(r0, r5)
            goto L_0x0295
        L_0x02a2:
            java.lang.String r1 = D     // Catch:{ AnnotatedException -> 0x02af }
            org.bouncycastle.asn1.c0 r1 = org.bouncycastle.x509.c.g(r3, r1)     // Catch:{ AnnotatedException -> 0x02af }
            if (r1 == 0) goto L_0x02b9
            org.bouncycastle.asn1.x509.h r1 = org.bouncycastle.asn1.x509.h.Q(r1)     // Catch:{ AnnotatedException -> 0x02af }
            goto L_0x02ba
        L_0x02af:
            org.bouncycastle.i18n.a r1 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.crlAuthInfoAccError"
            r1.<init>(r14, r2)
            r10.A(r1, r5)
        L_0x02b9:
            r1 = 0
        L_0x02ba:
            java.util.Vector r0 = r10.M(r0)
            java.util.Vector r8 = r10.T(r1)
            java.util.Iterator r1 = r0.iterator()
        L_0x02c6:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x02e6
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            java.lang.Object[] r15 = new java.lang.Object[r13]
            org.bouncycastle.i18n.filter.f r11 = new org.bouncycastle.i18n.filter.f
            java.lang.Object r13 = r1.next()
            r11.<init>(r13)
            r15[r12] = r11
            java.lang.String r11 = "CertPathReviewer.crlDistPoint"
            r2.<init>((java.lang.String) r14, (java.lang.String) r11, (java.lang.Object[]) r15)
            r10.C(r2, r5)
            r11 = 5
            r13 = 1
            goto L_0x02c6
        L_0x02e6:
            java.util.Iterator r1 = r8.iterator()
        L_0x02ea:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0309
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            r11 = 1
            java.lang.Object[] r13 = new java.lang.Object[r11]
            org.bouncycastle.i18n.filter.f r11 = new org.bouncycastle.i18n.filter.f
            java.lang.Object r15 = r1.next()
            r11.<init>(r15)
            r13[r12] = r11
            java.lang.String r11 = "CertPathReviewer.ocspLocation"
            r2.<init>((java.lang.String) r14, (java.lang.String) r11, (java.lang.Object[]) r13)
            r10.C(r2, r5)
            goto L_0x02ea
        L_0x0309:
            java.security.cert.PKIXParameters r2 = r10.f102504q     // Catch:{ CertPathReviewerException -> 0x0322 }
            java.util.Date r11 = r10.f102506s     // Catch:{ CertPathReviewerException -> 0x0322 }
            r1 = r19
            r13 = r3
            r15 = r4
            r4 = r11
            r11 = r5
            r5 = r16
            r16 = r6
            r12 = r7
            r7 = r0
            r18 = r9
            r9 = r11
            r1.I(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ CertPathReviewerException -> 0x0320 }
            goto L_0x033b
        L_0x0320:
            r0 = move-exception
            goto L_0x032b
        L_0x0322:
            r0 = move-exception
            r13 = r3
            r15 = r4
            r11 = r5
            r16 = r6
            r12 = r7
            r18 = r9
        L_0x032b:
            org.bouncycastle.i18n.a r0 = r0.getErrorMessage()
            r10.A(r0, r11)
            goto L_0x033b
        L_0x0333:
            r13 = r3
            r15 = r4
            r11 = r5
            r16 = r6
            r12 = r7
            r18 = r9
        L_0x033b:
            if (r12 == 0) goto L_0x0367
            javax.security.auth.x500.X500Principal r0 = r13.getIssuerX500Principal()
            boolean r0 = r0.equals(r12)
            if (r0 != 0) goto L_0x0367
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = r12.getName()
            r4 = 0
            r2[r4] = r3
            javax.security.auth.x500.X500Principal r3 = r13.getIssuerX500Principal()
            java.lang.String r3 = r3.getName()
            r5 = 1
            r2[r5] = r3
            java.lang.String r3 = "CertPathReviewer.certWrongIssuer"
            r0.<init>((java.lang.String) r14, (java.lang.String) r3, (java.lang.Object[]) r2)
            r10.A(r0, r11)
            goto L_0x0369
        L_0x0367:
            r1 = 2
            r4 = 0
        L_0x0369:
            int r0 = r10.f102508u
            if (r15 == r0) goto L_0x03cb
            java.lang.String r0 = "CertPathReviewer.noCACert"
            if (r13 == 0) goto L_0x0381
            int r2 = r13.getVersion()
            r3 = 1
            if (r2 != r3) goto L_0x0382
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            r2.<init>(r14, r0)
            r10.A(r2, r11)
            goto L_0x0382
        L_0x0381:
            r3 = 1
        L_0x0382:
            java.lang.String r2 = org.bouncycastle.x509.c.f102471b     // Catch:{ AnnotatedException -> 0x03a8 }
            org.bouncycastle.asn1.c0 r2 = org.bouncycastle.x509.c.g(r13, r2)     // Catch:{ AnnotatedException -> 0x03a8 }
            org.bouncycastle.asn1.x509.j r2 = org.bouncycastle.asn1.x509.j.K(r2)     // Catch:{ AnnotatedException -> 0x03a8 }
            if (r2 == 0) goto L_0x039d
            boolean r2 = r2.S()     // Catch:{ AnnotatedException -> 0x03a8 }
            if (r2 != 0) goto L_0x03b2
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a     // Catch:{ AnnotatedException -> 0x03a8 }
            r2.<init>(r14, r0)     // Catch:{ AnnotatedException -> 0x03a8 }
            r10.A(r2, r11)     // Catch:{ AnnotatedException -> 0x03a8 }
            goto L_0x03b2
        L_0x039d:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ AnnotatedException -> 0x03a8 }
            java.lang.String r2 = "CertPathReviewer.noBasicConstraints"
            r0.<init>(r14, r2)     // Catch:{ AnnotatedException -> 0x03a8 }
            r10.A(r0, r11)     // Catch:{ AnnotatedException -> 0x03a8 }
            goto L_0x03b2
        L_0x03a8:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.errorProcesingBC"
            r0.<init>(r14, r2)
            r10.A(r0, r11)
        L_0x03b2:
            boolean[] r0 = r13.getKeyUsage()
            if (r0 == 0) goto L_0x03cc
            int r2 = r0.length
            r5 = 5
            if (r2 <= r5) goto L_0x03c0
            boolean r0 = r0[r5]
            if (r0 != 0) goto L_0x03cd
        L_0x03c0:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.noCertSign"
            r0.<init>(r14, r2)
            r10.A(r0, r11)
            goto L_0x03cd
        L_0x03cb:
            r3 = 1
        L_0x03cc:
            r5 = 5
        L_0x03cd:
            javax.security.auth.x500.X500Principal r7 = r13.getSubjectX500Principal()
            java.util.List r0 = r10.f102507t     // Catch:{ CertPathValidatorException -> 0x03e2 }
            java.security.PublicKey r6 = org.bouncycastle.x509.c.i(r0, r11)     // Catch:{ CertPathValidatorException -> 0x03e2 }
            org.bouncycastle.asn1.x509.b r0 = org.bouncycastle.x509.c.d(r6)     // Catch:{ CertPathValidatorException -> 0x03e4 }
            r0.J()     // Catch:{ CertPathValidatorException -> 0x03e4 }
            r0.Q()     // Catch:{ CertPathValidatorException -> 0x03e4 }
            goto L_0x03ee
        L_0x03e2:
            r6 = r16
        L_0x03e4:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.pubKeyError"
            r0.<init>(r14, r2)
            r10.A(r0, r11)
        L_0x03ee:
            int r0 = r11 + -1
            r11 = r1
            r12 = r4
            r8 = r5
            r16 = r13
            r9 = r18
            r5 = r0
            r13 = r3
            goto L_0x0174
        L_0x03fb:
            r16 = r6
            r2 = r9
            r10.f102511x = r2
            r2 = r16
            r10.f102512y = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.x509.i.J():void");
    }

    private X509CRL L(String str) throws CertPathReviewerException {
        try {
            URL url = new URL(str);
            if (!url.getProtocol().equals(ProxyConfig.f15134c)) {
                if (!url.getProtocol().equals("https")) {
                    return null;
                }
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() == 200) {
                return (X509CRL) CertificateFactory.getInstance("X.509", BouncyCastleProvider.PROVIDER_NAME).generateCRL(httpURLConnection.getInputStream());
            }
            throw new Exception(httpURLConnection.getResponseMessage());
        } catch (Exception e10) {
            throw new CertPathReviewerException(new a(E, "CertPathReviewer.loadCrlDistPointError", new Object[]{new e(str), e10.getMessage(), e10, e10.getClass().getName()}));
        }
    }

    private boolean a0(X509Certificate x509Certificate, int i10) {
        a aVar;
        a aVar2;
        int i11 = i10;
        try {
            f0 f0Var = (f0) c.g(x509Certificate, B);
            boolean z10 = false;
            for (int i12 = 0; i12 < f0Var.size(); i12++) {
                org.bouncycastle.asn1.x509.qualified.e J = org.bouncycastle.asn1.x509.qualified.e.J(f0Var.c0(i12));
                if (b.f97485z8.T(J.K())) {
                    aVar2 = new a(E, "CertPathReviewer.QcEuCompliance");
                } else {
                    if (!f.I8.T(J.K())) {
                        if (b.C8.T(J.K())) {
                            aVar2 = new a(E, "CertPathReviewer.QcSSCD");
                        } else if (b.A8.T(J.K())) {
                            d Q = d.Q(J.L());
                            Q.K();
                            double doubleValue = Q.J().doubleValue() * Math.pow(10.0d, Q.L().doubleValue());
                            if (Q.K().Q()) {
                                aVar = new a(E, "CertPathReviewer.QcLimitValueAlpha", new Object[]{Q.K().J(), new org.bouncycastle.i18n.filter.d(new Double(doubleValue)), Q});
                            } else {
                                aVar = new a(E, "CertPathReviewer.QcLimitValueNum", new Object[]{org.bouncycastle.util.j.g(Q.K().L()), new org.bouncycastle.i18n.filter.d(new Double(doubleValue)), Q});
                            }
                            C(aVar, i11);
                        } else {
                            C(new a(E, "CertPathReviewer.QcUnknownStatement", new Object[]{J.K(), new e(J)}), i11);
                            z10 = true;
                        }
                    }
                }
                C(aVar2, i11);
            }
            return true ^ z10;
        } catch (AnnotatedException unused) {
            A(new a(E, "CertPathReviewer.QcStatementExtError"), i11);
            return false;
        }
    }

    private String y(byte[] bArr) {
        try {
            return InetAddress.getByAddress(bArr).getHostAddress();
        } catch (Exception unused) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i10 = 0; i10 != bArr.length; i10++) {
                stringBuffer.append(Integer.toHexString(bArr[i10] & 255));
                stringBuffer.append(' ');
            }
            return stringBuffer.toString();
        }
    }

    /* access modifiers changed from: protected */
    public void A(a aVar, int i10) {
        if (i10 < -1 || i10 >= this.f102508u) {
            throw new IndexOutOfBoundsException();
        }
        this.f102510w[i10 + 1].add(aVar);
    }

    /* access modifiers changed from: protected */
    public void B(a aVar) {
        this.f102509v[0].add(aVar);
    }

    /* access modifiers changed from: protected */
    public void C(a aVar, int i10) {
        if (i10 < -1 || i10 >= this.f102508u) {
            throw new IndexOutOfBoundsException();
        }
        this.f102509v[i10 + 1].add(aVar);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x025d  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x027a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void D(java.security.cert.PKIXParameters r21, java.security.cert.X509Certificate r22, java.util.Date r23, java.security.cert.X509Certificate r24, java.security.PublicKey r25, java.util.Vector r26, int r27) throws org.bouncycastle.x509.CertPathReviewerException {
        /*
            r20 = this;
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r25
            r6 = r27
            java.lang.String r7 = "CertPathReviewer.distrPtExtError"
            java.lang.String r8 = "CertPathReviewer.crlExtractionError"
            java.lang.String r9 = "CertPathReviewer.crlIssuerException"
            java.lang.String r10 = "org.bouncycastle.x509.CertPathReviewerMessages"
            org.bouncycastle.x509.m r0 = new org.bouncycastle.x509.m
            r0.<init>()
            javax.security.auth.x500.X500Principal r11 = org.bouncycastle.x509.c.f(r22)     // Catch:{ IOException -> 0x041b }
            byte[] r11 = r11.getEncoded()     // Catch:{ IOException -> 0x041b }
            r0.addIssuerName(r11)     // Catch:{ IOException -> 0x041b }
            r0.setCertificateChecking(r3)
            r11 = 3
            java.util.Set r15 = org.bouncycastle.x509.h.a(r0, r2)     // Catch:{ AnnotatedException -> 0x0089 }
            java.util.Iterator r16 = r15.iterator()     // Catch:{ AnnotatedException -> 0x0089 }
            boolean r15 = r15.isEmpty()     // Catch:{ AnnotatedException -> 0x0089 }
            if (r15 == 0) goto L_0x00bf
            org.bouncycastle.x509.m r15 = new org.bouncycastle.x509.m     // Catch:{ AnnotatedException -> 0x0089 }
            r15.<init>()     // Catch:{ AnnotatedException -> 0x0089 }
            java.util.Set r15 = org.bouncycastle.x509.h.a(r15, r2)     // Catch:{ AnnotatedException -> 0x0089 }
            java.util.Iterator r15 = r15.iterator()     // Catch:{ AnnotatedException -> 0x0089 }
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ AnnotatedException -> 0x0089 }
            r12.<init>()     // Catch:{ AnnotatedException -> 0x0089 }
        L_0x0048:
            boolean r17 = r15.hasNext()     // Catch:{ AnnotatedException -> 0x0089 }
            if (r17 == 0) goto L_0x005c
            java.lang.Object r17 = r15.next()     // Catch:{ AnnotatedException -> 0x0089 }
            java.security.cert.X509CRL r17 = (java.security.cert.X509CRL) r17     // Catch:{ AnnotatedException -> 0x0089 }
            javax.security.auth.x500.X500Principal r14 = r17.getIssuerX500Principal()     // Catch:{ AnnotatedException -> 0x0089 }
            r12.add(r14)     // Catch:{ AnnotatedException -> 0x0089 }
            goto L_0x0048
        L_0x005c:
            int r14 = r12.size()     // Catch:{ AnnotatedException -> 0x0089 }
            org.bouncycastle.i18n.a r15 = new org.bouncycastle.i18n.a     // Catch:{ AnnotatedException -> 0x0089 }
            java.lang.String r13 = "CertPathReviewer.noCrlInCertstore"
            java.lang.Object[] r3 = new java.lang.Object[r11]     // Catch:{ AnnotatedException -> 0x0089 }
            org.bouncycastle.i18n.filter.e r11 = new org.bouncycastle.i18n.filter.e     // Catch:{ AnnotatedException -> 0x0089 }
            java.util.Collection r0 = r0.getIssuerNames()     // Catch:{ AnnotatedException -> 0x0089 }
            r11.<init>(r0)     // Catch:{ AnnotatedException -> 0x0089 }
            r17 = 0
            r3[r17] = r11     // Catch:{ AnnotatedException -> 0x0089 }
            org.bouncycastle.i18n.filter.e r0 = new org.bouncycastle.i18n.filter.e     // Catch:{ AnnotatedException -> 0x0089 }
            r0.<init>(r12)     // Catch:{ AnnotatedException -> 0x0089 }
            r11 = 1
            r3[r11] = r0     // Catch:{ AnnotatedException -> 0x0089 }
            java.lang.Integer r0 = org.bouncycastle.util.j.g(r14)     // Catch:{ AnnotatedException -> 0x0089 }
            r11 = 2
            r3[r11] = r0     // Catch:{ AnnotatedException -> 0x0089 }
            r15.<init>((java.lang.String) r10, (java.lang.String) r13, (java.lang.Object[]) r3)     // Catch:{ AnnotatedException -> 0x0089 }
            r1.C(r15, r6)     // Catch:{ AnnotatedException -> 0x0089 }
            goto L_0x00bf
        L_0x0089:
            r0 = move-exception
            org.bouncycastle.i18n.a r3 = new org.bouncycastle.i18n.a
            r11 = 3
            java.lang.Object[] r12 = new java.lang.Object[r11]
            java.lang.Throwable r11 = r0.getCause()
            java.lang.String r11 = r11.getMessage()
            r13 = 0
            r12[r13] = r11
            java.lang.Throwable r11 = r0.getCause()
            r13 = 1
            r12[r13] = r11
            java.lang.Throwable r0 = r0.getCause()
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            r11 = 2
            r12[r11] = r0
            r3.<init>((java.lang.String) r10, (java.lang.String) r8, (java.lang.Object[]) r12)
            r1.A(r3, r6)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r16 = r0.iterator()
        L_0x00bf:
            r0 = 0
        L_0x00c0:
            boolean r11 = r16.hasNext()
            if (r11 == 0) goto L_0x0108
            java.lang.Object r0 = r16.next()
            java.security.cert.X509CRL r0 = (java.security.cert.X509CRL) r0
            java.util.Date r11 = r0.getThisUpdate()
            java.util.Date r12 = r0.getNextUpdate()
            r13 = 2
            java.lang.Object[] r14 = new java.lang.Object[r13]
            org.bouncycastle.i18n.filter.d r13 = new org.bouncycastle.i18n.filter.d
            r13.<init>(r11)
            r11 = 0
            r14[r11] = r13
            org.bouncycastle.i18n.filter.d r11 = new org.bouncycastle.i18n.filter.d
            r11.<init>(r12)
            r13 = 1
            r14[r13] = r11
            if (r12 == 0) goto L_0x00fb
            boolean r11 = r4.before(r12)
            if (r11 == 0) goto L_0x00f0
            goto L_0x00fb
        L_0x00f0:
            org.bouncycastle.i18n.a r11 = new org.bouncycastle.i18n.a
            java.lang.String r12 = "CertPathReviewer.localInvalidCRL"
            r11.<init>((java.lang.String) r10, (java.lang.String) r12, (java.lang.Object[]) r14)
            r1.C(r11, r6)
            goto L_0x00c0
        L_0x00fb:
            org.bouncycastle.i18n.a r11 = new org.bouncycastle.i18n.a
            java.lang.String r12 = "CertPathReviewer.localValidCRL"
            r11.<init>((java.lang.String) r10, (java.lang.String) r12, (java.lang.Object[]) r14)
            r1.C(r11, r6)
            r11 = r0
            r0 = 1
            goto L_0x010a
        L_0x0108:
            r11 = r0
            r0 = 0
        L_0x010a:
            if (r0 != 0) goto L_0x01e1
            javax.security.auth.x500.X500Principal r12 = r22.getIssuerX500Principal()
            java.util.Iterator r13 = r26.iterator()
            r14 = r0
        L_0x0115:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L_0x01da
            java.lang.Object r0 = r13.next()     // Catch:{ CertPathReviewerException -> 0x01c6 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ CertPathReviewerException -> 0x01c6 }
            java.security.cert.X509CRL r15 = r1.L(r0)     // Catch:{ CertPathReviewerException -> 0x01c6 }
            if (r15 == 0) goto L_0x01b8
            javax.security.auth.x500.X500Principal r3 = r15.getIssuerX500Principal()     // Catch:{ CertPathReviewerException -> 0x01c6 }
            boolean r18 = r12.equals(r3)     // Catch:{ CertPathReviewerException -> 0x01c6 }
            if (r18 != 0) goto L_0x0167
            org.bouncycastle.i18n.a r15 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x01c6 }
            r18 = r11
            java.lang.String r11 = "CertPathReviewer.onlineCRLWrongCA"
            r26 = r13
            r19 = r14
            r13 = 3
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ CertPathReviewerException -> 0x01b4 }
            org.bouncycastle.i18n.filter.e r13 = new org.bouncycastle.i18n.filter.e     // Catch:{ CertPathReviewerException -> 0x01b4 }
            java.lang.String r3 = r3.getName()     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r13.<init>(r3)     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r3 = 0
            r14[r3] = r13     // Catch:{ CertPathReviewerException -> 0x01b4 }
            org.bouncycastle.i18n.filter.e r3 = new org.bouncycastle.i18n.filter.e     // Catch:{ CertPathReviewerException -> 0x01b4 }
            java.lang.String r13 = r12.getName()     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r3.<init>(r13)     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r13 = 1
            r14[r13] = r3     // Catch:{ CertPathReviewerException -> 0x01b4 }
            org.bouncycastle.i18n.filter.f r3 = new org.bouncycastle.i18n.filter.f     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r3.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r13 = 2
            r14[r13] = r3     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r15.<init>((java.lang.String) r10, (java.lang.String) r11, (java.lang.Object[]) r14)     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r1.C(r15, r6)     // Catch:{ CertPathReviewerException -> 0x01b4 }
            goto L_0x01be
        L_0x0165:
            r0 = move-exception
            goto L_0x01c9
        L_0x0167:
            r18 = r11
            r26 = r13
            r19 = r14
            java.util.Date r3 = r15.getThisUpdate()     // Catch:{ CertPathReviewerException -> 0x01b4 }
            java.util.Date r11 = r15.getNextUpdate()     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r13 = 3
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ CertPathReviewerException -> 0x01b4 }
            org.bouncycastle.i18n.filter.d r13 = new org.bouncycastle.i18n.filter.d     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r13.<init>(r3)     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r3 = 0
            r14[r3] = r13     // Catch:{ CertPathReviewerException -> 0x01b4 }
            org.bouncycastle.i18n.filter.d r3 = new org.bouncycastle.i18n.filter.d     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r3.<init>(r11)     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r13 = 1
            r14[r13] = r3     // Catch:{ CertPathReviewerException -> 0x01b4 }
            org.bouncycastle.i18n.filter.f r3 = new org.bouncycastle.i18n.filter.f     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r3.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r13 = 2
            r14[r13] = r3     // Catch:{ CertPathReviewerException -> 0x01b4 }
            if (r11 == 0) goto L_0x01a4
            boolean r0 = r4.before(r11)     // Catch:{ CertPathReviewerException -> 0x01b4 }
            if (r0 == 0) goto L_0x0199
            goto L_0x01a4
        L_0x0199:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x01b4 }
            java.lang.String r3 = "CertPathReviewer.onlineInvalidCRL"
            r0.<init>((java.lang.String) r10, (java.lang.String) r3, (java.lang.Object[]) r14)     // Catch:{ CertPathReviewerException -> 0x01b4 }
            r1.C(r0, r6)     // Catch:{ CertPathReviewerException -> 0x01b4 }
            goto L_0x01be
        L_0x01a4:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a     // Catch:{ CertPathReviewerException -> 0x01b1 }
            java.lang.String r3 = "CertPathReviewer.onlineValidCRL"
            r0.<init>((java.lang.String) r10, (java.lang.String) r3, (java.lang.Object[]) r14)     // Catch:{ CertPathReviewerException -> 0x01b1 }
            r1.C(r0, r6)     // Catch:{ CertPathReviewerException -> 0x01b1 }
            r11 = r15
            r0 = 1
            goto L_0x01e3
        L_0x01b1:
            r0 = move-exception
            r14 = 1
            goto L_0x01cd
        L_0x01b4:
            r0 = move-exception
            r14 = r19
            goto L_0x01cd
        L_0x01b8:
            r18 = r11
            r26 = r13
            r19 = r14
        L_0x01be:
            r13 = r26
            r11 = r18
            r14 = r19
            goto L_0x0115
        L_0x01c6:
            r0 = move-exception
            r18 = r11
        L_0x01c9:
            r26 = r13
            r19 = r14
        L_0x01cd:
            org.bouncycastle.i18n.a r0 = r0.getErrorMessage()
            r1.C(r0, r6)
            r13 = r26
            r11 = r18
            goto L_0x0115
        L_0x01da:
            r18 = r11
            r19 = r14
            r0 = r19
            goto L_0x01e3
        L_0x01e1:
            r18 = r11
        L_0x01e3:
            if (r11 == 0) goto L_0x040b
            if (r24 == 0) goto L_0x0203
            boolean[] r3 = r24.getKeyUsage()
            if (r3 == 0) goto L_0x0203
            int r12 = r3.length
            r13 = 6
            if (r12 <= r13) goto L_0x01f6
            boolean r3 = r3[r13]
            if (r3 == 0) goto L_0x01f6
            goto L_0x0203
        L_0x01f6:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.noCrlSigningPermited"
            r0.<init>(r10, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x0203:
            if (r5 == 0) goto L_0x03fe
            java.lang.String r3 = "BC"
            r11.verify(r5, r3)     // Catch:{ Exception -> 0x03f0 }
            java.math.BigInteger r3 = r22.getSerialNumber()
            java.security.cert.X509CRLEntry r3 = r11.getRevokedCertificate(r3)
            if (r3 == 0) goto L_0x0299
            boolean r5 = r3.hasExtensions()
            if (r5 == 0) goto L_0x0243
            org.bouncycastle.asn1.y r5 = org.bouncycastle.asn1.x509.y.f97634l     // Catch:{ AnnotatedException -> 0x0235 }
            java.lang.String r5 = r5.d0()     // Catch:{ AnnotatedException -> 0x0235 }
            org.bouncycastle.asn1.c0 r5 = org.bouncycastle.x509.c.g(r3, r5)     // Catch:{ AnnotatedException -> 0x0235 }
            org.bouncycastle.asn1.k r5 = org.bouncycastle.asn1.k.Z(r5)     // Catch:{ AnnotatedException -> 0x0235 }
            if (r5 == 0) goto L_0x0243
            java.lang.String[] r12 = org.bouncycastle.x509.c.f102484o
            int r5 = r5.e0()
            r5 = r12[r5]
            r16 = r5
            goto L_0x0245
        L_0x0235:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            java.lang.String r3 = "CertPathReviewer.crlReasonExtError"
            r2.<init>(r10, r3)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x0243:
            r16 = 0
        L_0x0245:
            if (r16 != 0) goto L_0x024c
            java.lang.String[] r5 = org.bouncycastle.x509.c.f102484o
            r12 = 7
            r16 = r5[r12]
        L_0x024c:
            r5 = r16
            org.bouncycastle.i18n.b r12 = new org.bouncycastle.i18n.b
            r12.<init>(r10, r5)
            java.util.Date r5 = r3.getRevocationDate()
            boolean r5 = r4.before(r5)
            if (r5 == 0) goto L_0x027a
            org.bouncycastle.i18n.a r5 = new org.bouncycastle.i18n.a
            r13 = 2
            java.lang.Object[] r13 = new java.lang.Object[r13]
            org.bouncycastle.i18n.filter.d r14 = new org.bouncycastle.i18n.filter.d
            java.util.Date r3 = r3.getRevocationDate()
            r14.<init>(r3)
            r15 = 0
            r13[r15] = r14
            r14 = 1
            r13[r14] = r12
            java.lang.String r3 = "CertPathReviewer.revokedAfterValidation"
            r5.<init>((java.lang.String) r10, (java.lang.String) r3, (java.lang.Object[]) r13)
            r1.C(r5, r6)
            goto L_0x02a3
        L_0x027a:
            r13 = 2
            r14 = 1
            r15 = 0
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.Object[] r2 = new java.lang.Object[r13]
            org.bouncycastle.i18n.filter.d r4 = new org.bouncycastle.i18n.filter.d
            java.util.Date r3 = r3.getRevocationDate()
            r4.<init>(r3)
            r2[r15] = r4
            r2[r14] = r12
            java.lang.String r3 = "CertPathReviewer.certRevoked"
            r0.<init>((java.lang.String) r10, (java.lang.String) r3, (java.lang.Object[]) r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x0299:
            org.bouncycastle.i18n.a r3 = new org.bouncycastle.i18n.a
            java.lang.String r5 = "CertPathReviewer.notRevoked"
            r3.<init>(r10, r5)
            r1.C(r3, r6)
        L_0x02a3:
            java.util.Date r3 = r11.getNextUpdate()
            if (r3 == 0) goto L_0x02c5
            boolean r4 = r4.before(r3)
            if (r4 != 0) goto L_0x02c5
            org.bouncycastle.i18n.a r4 = new org.bouncycastle.i18n.a
            r5 = 1
            java.lang.Object[] r12 = new java.lang.Object[r5]
            org.bouncycastle.i18n.filter.d r13 = new org.bouncycastle.i18n.filter.d
            r13.<init>(r3)
            r3 = 0
            r12[r3] = r13
            java.lang.String r13 = "CertPathReviewer.crlUpdateAvailable"
            r4.<init>((java.lang.String) r10, (java.lang.String) r13, (java.lang.Object[]) r12)
            r1.C(r4, r6)
            goto L_0x02c7
        L_0x02c5:
            r3 = 0
            r5 = 1
        L_0x02c7:
            java.lang.String r4 = org.bouncycastle.x509.c.f102477h     // Catch:{ AnnotatedException -> 0x03e5 }
            org.bouncycastle.asn1.c0 r4 = org.bouncycastle.x509.c.g(r11, r4)     // Catch:{ AnnotatedException -> 0x03e5 }
            java.lang.String r6 = org.bouncycastle.x509.c.f102478i     // Catch:{ AnnotatedException -> 0x03d8 }
            org.bouncycastle.asn1.c0 r6 = org.bouncycastle.x509.c.g(r11, r6)     // Catch:{ AnnotatedException -> 0x03d8 }
            if (r6 == 0) goto L_0x036c
            org.bouncycastle.x509.m r12 = new org.bouncycastle.x509.m
            r12.<init>()
            javax.security.auth.x500.X500Principal r13 = org.bouncycastle.x509.c.h(r11)     // Catch:{ IOException -> 0x0360 }
            byte[] r13 = r13.getEncoded()     // Catch:{ IOException -> 0x0360 }
            r12.addIssuerName(r13)     // Catch:{ IOException -> 0x0360 }
            org.bouncycastle.asn1.t r6 = (org.bouncycastle.asn1.t) r6
            java.math.BigInteger r6 = r6.b0()
            r12.setMinCRLNumber(r6)
            java.lang.String r6 = org.bouncycastle.x509.c.f102480k     // Catch:{ AnnotatedException -> 0x0352 }
            org.bouncycastle.asn1.c0 r6 = org.bouncycastle.x509.c.g(r11, r6)     // Catch:{ AnnotatedException -> 0x0352 }
            org.bouncycastle.asn1.t r6 = (org.bouncycastle.asn1.t) r6     // Catch:{ AnnotatedException -> 0x0352 }
            java.math.BigInteger r6 = r6.b0()     // Catch:{ AnnotatedException -> 0x0352 }
            r13 = 1
            java.math.BigInteger r9 = java.math.BigInteger.valueOf(r13)     // Catch:{ AnnotatedException -> 0x0352 }
            java.math.BigInteger r6 = r6.subtract(r9)     // Catch:{ AnnotatedException -> 0x0352 }
            r12.setMaxCRLNumber(r6)     // Catch:{ AnnotatedException -> 0x0352 }
            java.util.Set r2 = org.bouncycastle.x509.h.a(r12, r2)     // Catch:{ AnnotatedException -> 0x0346 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ AnnotatedException -> 0x0346 }
        L_0x030f:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L_0x0335
            java.lang.Object r6 = r2.next()
            java.security.cert.X509CRL r6 = (java.security.cert.X509CRL) r6
            java.lang.String r8 = org.bouncycastle.x509.c.f102477h     // Catch:{ AnnotatedException -> 0x0329 }
            org.bouncycastle.asn1.c0 r6 = org.bouncycastle.x509.c.g(r6, r8)     // Catch:{ AnnotatedException -> 0x0329 }
            boolean r6 = org.bouncycastle.util.n.a(r4, r6)
            if (r6 == 0) goto L_0x030f
            r13 = r5
            goto L_0x0336
        L_0x0329:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            r2.<init>(r10, r7)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x0335:
            r13 = r3
        L_0x0336:
            if (r13 == 0) goto L_0x0339
            goto L_0x036c
        L_0x0339:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.noBaseCRL"
            r0.<init>(r10, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x0346:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            r2.<init>(r10, r8)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x0352:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            java.lang.String r3 = "CertPathReviewer.crlNbrExtError"
            r2.<init>(r10, r3)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x0360:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            r2.<init>(r10, r9)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x036c:
            if (r4 == 0) goto L_0x040b
            org.bouncycastle.asn1.x509.i0 r2 = org.bouncycastle.asn1.x509.i0.Q(r4)
            java.lang.String r3 = org.bouncycastle.x509.c.f102471b     // Catch:{ AnnotatedException -> 0x03ca }
            r4 = r22
            org.bouncycastle.asn1.c0 r3 = org.bouncycastle.x509.c.g(r4, r3)     // Catch:{ AnnotatedException -> 0x03ca }
            org.bouncycastle.asn1.x509.j r3 = org.bouncycastle.asn1.x509.j.K(r3)     // Catch:{ AnnotatedException -> 0x03ca }
            boolean r4 = r2.Y()
            if (r4 == 0) goto L_0x039a
            if (r3 == 0) goto L_0x039a
            boolean r4 = r3.S()
            if (r4 != 0) goto L_0x038d
            goto L_0x039a
        L_0x038d:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.crlOnlyUserCert"
            r0.<init>(r10, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x039a:
            boolean r4 = r2.X()
            if (r4 == 0) goto L_0x03b6
            if (r3 == 0) goto L_0x03a9
            boolean r3 = r3.S()
            if (r3 == 0) goto L_0x03a9
            goto L_0x03b6
        L_0x03a9:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.crlOnlyCaCert"
            r0.<init>(r10, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x03b6:
            boolean r2 = r2.W()
            if (r2 != 0) goto L_0x03bd
            goto L_0x040b
        L_0x03bd:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.crlOnlyAttrCert"
            r0.<init>(r10, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x03ca:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            java.lang.String r3 = "CertPathReviewer.crlBCExtError"
            r2.<init>(r10, r3)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x03d8:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.deltaCrlExtError"
            r0.<init>(r10, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x03e5:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            r0.<init>(r10, r7)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x03f0:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            java.lang.String r3 = "CertPathReviewer.crlVerifyFailed"
            r2.<init>(r10, r3)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x03fe:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.crlNoIssuerPublicKey"
            r0.<init>(r10, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x040b:
            if (r0 == 0) goto L_0x040e
            return
        L_0x040e:
            org.bouncycastle.i18n.a r0 = new org.bouncycastle.i18n.a
            java.lang.String r2 = "CertPathReviewer.noValidCrlFound"
            r0.<init>(r10, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x041b:
            r0 = move-exception
            org.bouncycastle.i18n.a r2 = new org.bouncycastle.i18n.a
            r2.<init>(r10, r9)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.x509.i.D(java.security.cert.PKIXParameters, java.security.cert.X509Certificate, java.util.Date, java.security.cert.X509Certificate, java.security.PublicKey, java.util.Vector, int):void");
    }

    /* access modifiers changed from: protected */
    public void I(PKIXParameters pKIXParameters, X509Certificate x509Certificate, Date date, X509Certificate x509Certificate2, PublicKey publicKey, Vector vector, Vector vector2, int i10) throws CertPathReviewerException {
        D(pKIXParameters, x509Certificate, date, x509Certificate2, publicKey, vector, i10);
    }

    /* access modifiers changed from: protected */
    public void K() {
        if (!this.A) {
            throw new IllegalStateException("Object not initialized. Call init() first.");
        } else if (this.f102509v == null) {
            int i10 = this.f102508u;
            this.f102509v = new List[(i10 + 1)];
            this.f102510w = new List[(i10 + 1)];
            int i11 = 0;
            while (true) {
                List[] listArr = this.f102509v;
                if (i11 < listArr.length) {
                    listArr[i11] = new ArrayList();
                    this.f102510w[i11] = new ArrayList();
                    i11++;
                } else {
                    J();
                    F();
                    G();
                    H();
                    E();
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public Vector M(k kVar) {
        Vector vector = new Vector();
        if (kVar != null) {
            org.bouncycastle.asn1.x509.v[] K = kVar.K();
            for (org.bouncycastle.asn1.x509.v L : K) {
                w L2 = L.L();
                if (L2.S() == 0) {
                    b0[] S = c0.L(L2.Q()).S();
                    for (int i10 = 0; i10 < S.length; i10++) {
                        if (S[i10].n() == 6) {
                            vector.add(((r) S[i10].Q()).getString());
                        }
                    }
                }
            }
        }
        return vector;
    }

    public CertPath N() {
        return this.f102503p;
    }

    public int O() {
        return this.f102508u;
    }

    public List P(int i10) {
        K();
        return this.f102510w[i10 + 1];
    }

    public List[] Q() {
        K();
        return this.f102510w;
    }

    public List R(int i10) {
        K();
        return this.f102509v[i10 + 1];
    }

    public List[] S() {
        K();
        return this.f102509v;
    }

    /* access modifiers changed from: protected */
    public Vector T(h hVar) {
        Vector vector = new Vector();
        if (hVar != null) {
            org.bouncycastle.asn1.x509.a[] L = hVar.L();
            for (int i10 = 0; i10 < L.length; i10++) {
                if (L[i10].K().T(org.bouncycastle.asn1.x509.a.f97209d)) {
                    b0 J = L[i10].J();
                    if (J.n() == 6) {
                        vector.add(((r) J.Q()).getString());
                    }
                }
            }
        }
        return vector;
    }

    public PolicyNode U() {
        K();
        return this.f102513z;
    }

    public PublicKey V() {
        K();
        return this.f102512y;
    }

    public TrustAnchor W() {
        K();
        return this.f102511x;
    }

    /* access modifiers changed from: protected */
    public Collection X(X509Certificate x509Certificate, Set set) throws CertPathReviewerException {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = set.iterator();
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(c.f(x509Certificate).getEncoded());
            byte[] extensionValue = x509Certificate.getExtensionValue(y.f97644v.d0());
            if (extensionValue != null) {
                org.bouncycastle.asn1.x509.i Q = org.bouncycastle.asn1.x509.i.Q(org.bouncycastle.asn1.c0.V(((z) org.bouncycastle.asn1.c0.V(extensionValue)).b0()));
                if (Q.L() != null) {
                    x509CertSelector.setSerialNumber(Q.L());
                }
            }
            while (it2.hasNext()) {
                TrustAnchor trustAnchor = (TrustAnchor) it2.next();
                if (trustAnchor.getTrustedCert() != null) {
                    if (!x509CertSelector.match(trustAnchor.getTrustedCert())) {
                    }
                } else if (trustAnchor.getCAName() != null) {
                    if (trustAnchor.getCAPublicKey() != null) {
                        if (!c.f(x509Certificate).equals(new X500Principal(trustAnchor.getCAName()))) {
                        }
                    }
                }
                arrayList.add(trustAnchor);
            }
            return arrayList;
        } catch (IOException unused) {
            throw new CertPathReviewerException(new a(E, "CertPathReviewer.trustAnchorIssuerError"));
        }
    }

    public void Y(CertPath certPath, PKIXParameters pKIXParameters) throws CertPathReviewerException {
        if (!this.A) {
            this.A = true;
            if (certPath != null) {
                this.f102503p = certPath;
                List<? extends Certificate> certificates = certPath.getCertificates();
                this.f102507t = certificates;
                this.f102508u = certificates.size();
                if (!this.f102507t.isEmpty()) {
                    this.f102504q = (PKIXParameters) pKIXParameters.clone();
                    Date date = new Date();
                    this.f102505r = date;
                    this.f102506s = c.n(this.f102504q, date);
                    this.f102509v = null;
                    this.f102510w = null;
                    this.f102511x = null;
                    this.f102512y = null;
                    this.f102513z = null;
                    return;
                }
                throw new CertPathReviewerException(new a(E, "CertPathReviewer.emptyCertPath"));
            }
            throw new NullPointerException("certPath was null");
        }
        throw new IllegalStateException("object is already initialized!");
    }

    public boolean Z() {
        K();
        int i10 = 0;
        while (true) {
            List[] listArr = this.f102510w;
            if (i10 >= listArr.length) {
                return true;
            }
            if (!listArr[i10].isEmpty()) {
                return false;
            }
            i10++;
        }
    }

    /* access modifiers changed from: protected */
    public void z(a aVar) {
        this.f102510w[0].add(aVar);
    }
}
