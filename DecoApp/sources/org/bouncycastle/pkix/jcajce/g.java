package org.bouncycastle.pkix.jcajce;

import java.lang.ref.WeakReference;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CRL;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.v;
import org.bouncycastle.asn1.x509.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.k;
import org.bouncycastle.jcajce.util.i;
import org.bouncycastle.util.e;
import org.bouncycastle.util.k;
import org.bouncycastle.util.q;
import org.bouncycastle.util.s;

public class g extends PKIXCertPathChecker {

    /* renamed from: o  reason: collision with root package name */
    public static final int f101262o = 0;

    /* renamed from: p  reason: collision with root package name */
    public static final int f101263p = 1;

    /* renamed from: q  reason: collision with root package name */
    private static Logger f101264q = Logger.getLogger(g.class.getName());

    /* renamed from: r  reason: collision with root package name */
    private static final Map<b0, WeakReference<X509CRL>> f101265r = Collections.synchronizedMap(new WeakHashMap());

    /* renamed from: s  reason: collision with root package name */
    protected static final String[] f101266s = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    /* renamed from: a  reason: collision with root package name */
    private final Map<X500Principal, Long> f101267a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<TrustAnchor> f101268b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f101269c;

    /* renamed from: d  reason: collision with root package name */
    private final int f101270d;

    /* renamed from: e  reason: collision with root package name */
    private final List<s<CRL>> f101271e;

    /* renamed from: f  reason: collision with root package name */
    private final List<CertStore> f101272f;

    /* renamed from: g  reason: collision with root package name */
    private final org.bouncycastle.jcajce.util.d f101273g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f101274h;

    /* renamed from: i  reason: collision with root package name */
    private final long f101275i;

    /* renamed from: j  reason: collision with root package name */
    private final long f101276j;

    /* renamed from: k  reason: collision with root package name */
    private Date f101277k;

    /* renamed from: l  reason: collision with root package name */
    private X500Principal f101278l;

    /* renamed from: m  reason: collision with root package name */
    private PublicKey f101279m;

    /* renamed from: n  reason: collision with root package name */
    private X509Certificate f101280n;

    class a extends X509CRLSelector {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f101281a;

        a(List list) {
            this.f101281a = list;
        }

        public boolean match(CRL crl) {
            if (!(crl instanceof X509CRL)) {
                return false;
            }
            this.f101281a.add(((X509CRL) crl).getIssuerX500Principal());
            return false;
        }
    }

    class b implements q<CRL> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f101283a;

        b(List list) {
            this.f101283a = list;
        }

        public Object clone() {
            return this;
        }

        /* renamed from: match */
        public boolean h8(CRL crl) {
            if (!(crl instanceof X509CRL)) {
                return false;
            }
            this.f101283a.add(((X509CRL) crl).getIssuerX500Principal());
            return false;
        }
    }

    public static class c {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public Set<TrustAnchor> f101285a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public List<CertStore> f101286b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public List<s<CRL>> f101287c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public boolean f101288d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f101289e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public Provider f101290f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public String f101291g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public boolean f101292h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public long f101293i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public long f101294j;

        public c(KeyStore keyStore) throws KeyStoreException {
            this.f101286b = new ArrayList();
            this.f101287c = new ArrayList();
            this.f101289e = 0;
            this.f101285a = new HashSet();
            Enumeration<String> aliases = keyStore.aliases();
            while (aliases.hasMoreElements()) {
                String nextElement = aliases.nextElement();
                if (keyStore.isCertificateEntry(nextElement)) {
                    this.f101285a.add(new TrustAnchor((X509Certificate) keyStore.getCertificate(nextElement), (byte[]) null));
                }
            }
        }

        public c(TrustAnchor trustAnchor) {
            this.f101286b = new ArrayList();
            this.f101287c = new ArrayList();
            this.f101289e = 0;
            this.f101285a = Collections.singleton(trustAnchor);
        }

        public c(Set<TrustAnchor> set) {
            this.f101286b = new ArrayList();
            this.f101287c = new ArrayList();
            this.f101289e = 0;
            this.f101285a = new HashSet(set);
        }

        public c k(CertStore certStore) {
            this.f101286b.add(certStore);
            return this;
        }

        public c l(s<CRL> sVar) {
            this.f101287c.add(sVar);
            return this;
        }

        public g m() {
            return new g(this, (a) null);
        }

        public c n(boolean z10) {
            this.f101288d = z10;
            return this;
        }

        public c o(boolean z10, long j10) {
            this.f101292h = z10;
            this.f101293i = j10;
            this.f101294j = -1;
            return this;
        }

        public c p(boolean z10, long j10) {
            this.f101292h = z10;
            this.f101293i = (3 * j10) / 4;
            this.f101294j = j10;
            return this;
        }

        public c q(int i10) {
            this.f101289e = i10;
            return this;
        }

        public c r(String str) {
            this.f101291g = str;
            return this;
        }

        public c s(Provider provider) {
            this.f101290f = provider;
            return this;
        }
    }

    private class d implements org.bouncycastle.jcajce.d<CRL>, k<CRL> {

        /* renamed from: a  reason: collision with root package name */
        private Collection<CRL> f101295a;

        public d(s<CRL> sVar) {
            this.f101295a = new ArrayList(sVar.b((q<CRL>) null));
        }

        public Collection<CRL> b(q<CRL> qVar) {
            if (qVar == null) {
                return new ArrayList(this.f101295a);
            }
            ArrayList arrayList = new ArrayList();
            for (CRL next : this.f101295a) {
                if (qVar.h8(next)) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        }

        public Iterator<CRL> iterator() {
            return b((q<CRL>) null).iterator();
        }
    }

    private g(c cVar) {
        org.bouncycastle.jcajce.util.d gVar;
        this.f101267a = new HashMap();
        this.f101271e = new ArrayList(cVar.f101287c);
        this.f101272f = new ArrayList(cVar.f101286b);
        this.f101269c = cVar.f101288d;
        this.f101270d = cVar.f101289e;
        this.f101268b = cVar.f101285a;
        this.f101274h = cVar.f101292h;
        this.f101275i = cVar.f101293i;
        this.f101276j = cVar.f101294j;
        if (cVar.f101290f != null) {
            gVar = new i(cVar.f101290f);
        } else if (cVar.f101291g != null) {
            gVar = new org.bouncycastle.jcajce.util.g(cVar.f101291g);
        } else {
            this.f101273g = new org.bouncycastle.jcajce.util.c();
            return;
        }
        this.f101273g = gVar;
    }

    /* synthetic */ g(c cVar, a aVar) {
        this(cVar);
    }

    private void a(List<X500Principal> list, CertStore certStore) throws CertStoreException {
        certStore.getCRLs(new a(list));
    }

    private void b(List<X500Principal> list, s<CRL> sVar) {
        sVar.b(new b(list));
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00f6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.security.cert.CRL e(javax.security.auth.x500.X500Principal r17, java.util.Date r18, org.bouncycastle.asn1.c0 r19, org.bouncycastle.jcajce.util.d r20) {
        /*
            r16 = this;
            r1 = r18
            org.bouncycastle.asn1.x509.k r0 = org.bouncycastle.asn1.x509.k.L(r19)
            org.bouncycastle.asn1.x509.v[] r2 = r0.K()
            r4 = 0
        L_0x000b:
            int r0 = r2.length
            r5 = 0
            if (r4 == r0) goto L_0x0127
            r0 = r2[r4]
            org.bouncycastle.asn1.x509.w r0 = r0.L()
            if (r0 == 0) goto L_0x011f
            int r6 = r0.S()
            if (r6 != 0) goto L_0x011f
            org.bouncycastle.asn1.h r0 = r0.Q()
            org.bouncycastle.asn1.x509.c0 r0 = org.bouncycastle.asn1.x509.c0.L(r0)
            org.bouncycastle.asn1.x509.b0[] r6 = r0.S()
            r7 = 0
        L_0x002a:
            int r0 = r6.length
            if (r7 == r0) goto L_0x011f
            r0 = r6[r7]
            int r8 = r0.n()
            r9 = 6
            if (r8 != r9) goto L_0x0117
            java.util.Map<org.bouncycastle.asn1.x509.b0, java.lang.ref.WeakReference<java.security.cert.X509CRL>> r8 = f101265r
            java.lang.Object r9 = r8.get(r0)
            java.lang.ref.WeakReference r9 = (java.lang.ref.WeakReference) r9
            if (r9 == 0) goto L_0x0060
            java.lang.Object r9 = r9.get()
            java.security.cert.X509CRL r9 = (java.security.cert.X509CRL) r9
            if (r9 == 0) goto L_0x005d
            java.util.Date r10 = r9.getThisUpdate()
            boolean r10 = r1.before(r10)
            if (r10 != 0) goto L_0x005d
            java.util.Date r10 = r9.getNextUpdate()
            boolean r10 = r1.after(r10)
            if (r10 != 0) goto L_0x005d
            return r9
        L_0x005d:
            r8.remove(r0)
        L_0x0060:
            java.net.URL r9 = new java.net.URL     // Catch:{ Exception -> 0x00c3 }
            org.bouncycastle.asn1.h r10 = r0.Q()     // Catch:{ Exception -> 0x00c3 }
            java.lang.String r10 = r10.toString()     // Catch:{ Exception -> 0x00c3 }
            r9.<init>(r10)     // Catch:{ Exception -> 0x00c3 }
            java.lang.String r10 = "X.509"
            r11 = r20
            java.security.cert.CertificateFactory r10 = r11.l(r10)     // Catch:{ Exception -> 0x00b9 }
            java.io.InputStream r12 = r9.openStream()     // Catch:{ Exception -> 0x00b9 }
            java.io.BufferedInputStream r13 = new java.io.BufferedInputStream     // Catch:{ Exception -> 0x00b9 }
            r13.<init>(r12)     // Catch:{ Exception -> 0x00b9 }
            java.security.cert.CRL r10 = r10.generateCRL(r13)     // Catch:{ Exception -> 0x00b9 }
            java.security.cert.X509CRL r10 = (java.security.cert.X509CRL) r10     // Catch:{ Exception -> 0x00b9 }
            r12.close()     // Catch:{ Exception -> 0x00b9 }
            java.util.logging.Logger r12 = f101264q     // Catch:{ Exception -> 0x00b9 }
            java.util.logging.Level r13 = java.util.logging.Level.INFO     // Catch:{ Exception -> 0x00b9 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00b9 }
            r14.<init>()     // Catch:{ Exception -> 0x00b9 }
            java.lang.String r15 = "downloaded CRL from CrlDP "
            r14.append(r15)     // Catch:{ Exception -> 0x00b9 }
            r14.append(r9)     // Catch:{ Exception -> 0x00b9 }
            java.lang.String r15 = " for issuer \""
            r14.append(r15)     // Catch:{ Exception -> 0x00b9 }
            r15 = r17
            r14.append(r15)     // Catch:{ Exception -> 0x00b7 }
            java.lang.String r3 = "\""
            r14.append(r3)     // Catch:{ Exception -> 0x00b7 }
            java.lang.String r3 = r14.toString()     // Catch:{ Exception -> 0x00b7 }
            r12.log(r13, r3)     // Catch:{ Exception -> 0x00b7 }
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference     // Catch:{ Exception -> 0x00b7 }
            r3.<init>(r10)     // Catch:{ Exception -> 0x00b7 }
            r8.put(r0, r3)     // Catch:{ Exception -> 0x00b7 }
            return r10
        L_0x00b7:
            r0 = move-exception
            goto L_0x00c9
        L_0x00b9:
            r0 = move-exception
            r15 = r17
            goto L_0x00c9
        L_0x00bd:
            r0 = move-exception
            r15 = r17
            r11 = r20
            goto L_0x00c9
        L_0x00c3:
            r0 = move-exception
            r15 = r17
            r11 = r20
            r9 = r5
        L_0x00c9:
            java.util.logging.Logger r3 = f101264q
            java.util.logging.Level r8 = java.util.logging.Level.FINE
            boolean r3 = r3.isLoggable(r8)
            java.lang.String r10 = " ignored: "
            java.lang.String r12 = "CrlDP "
            if (r3 == 0) goto L_0x00f6
            java.util.logging.Logger r3 = f101264q
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r12)
            r13.append(r9)
            r13.append(r10)
            java.lang.String r9 = r0.getMessage()
            r13.append(r9)
            java.lang.String r9 = r13.toString()
            r3.log(r8, r9, r0)
            goto L_0x011b
        L_0x00f6:
            java.util.logging.Logger r3 = f101264q
            java.util.logging.Level r8 = java.util.logging.Level.INFO
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r12)
            r13.append(r9)
            r13.append(r10)
            java.lang.String r0 = r0.getMessage()
            r13.append(r0)
            java.lang.String r0 = r13.toString()
            r3.log(r8, r0)
            goto L_0x011b
        L_0x0117:
            r15 = r17
            r11 = r20
        L_0x011b:
            int r7 = r7 + 1
            goto L_0x002a
        L_0x011f:
            r15 = r17
            r11 = r20
            int r4 = r4 + 1
            goto L_0x000b
        L_0x0127:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pkix.jcajce.g.e(javax.security.auth.x500.X500Principal, java.util.Date, org.bouncycastle.asn1.c0, org.bouncycastle.jcajce.util.d):java.security.cert.CRL");
    }

    static List<org.bouncycastle.jcajce.d> f(org.bouncycastle.asn1.x509.k kVar, Map<b0, org.bouncycastle.jcajce.d> map) throws AnnotatedException {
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
            throw new AnnotatedException("could not read distribution points could not be read", e10);
        }
    }

    public void check(Certificate certificate, Collection<String> collection) throws CertPathValidatorException {
        Logger logger;
        StringBuilder sb2;
        Level level;
        X509Certificate x509Certificate = (X509Certificate) certificate;
        if (!this.f101269c || x509Certificate.getBasicConstraints() == -1) {
            if (this.f101278l == null) {
                this.f101278l = x509Certificate.getIssuerX500Principal();
                TrustAnchor trustAnchor = null;
                for (TrustAnchor next : this.f101268b) {
                    if (this.f101278l.equals(next.getCA()) || this.f101278l.equals(next.getTrustedCert().getSubjectX500Principal())) {
                        trustAnchor = next;
                    }
                }
                if (trustAnchor != null) {
                    X509Certificate trustedCert = trustAnchor.getTrustedCert();
                    this.f101280n = trustedCert;
                    this.f101279m = trustedCert.getPublicKey();
                } else {
                    throw new CertPathValidatorException("no trust anchor found for " + this.f101278l);
                }
            }
            ArrayList arrayList = new ArrayList();
            try {
                PKIXParameters pKIXParameters = new PKIXParameters(this.f101268b);
                pKIXParameters.setRevocationEnabled(false);
                pKIXParameters.setDate(this.f101277k);
                for (int i10 = 0; i10 != this.f101272f.size(); i10++) {
                    if (f101264q.isLoggable(Level.INFO)) {
                        a(arrayList, this.f101272f.get(i10));
                    }
                    pKIXParameters.addCertStore(this.f101272f.get(i10));
                }
                k.b bVar = new k.b(pKIXParameters);
                bVar.w(this.f101270d);
                for (int i11 = 0; i11 != this.f101271e.size(); i11++) {
                    if (f101264q.isLoggable(Level.INFO)) {
                        b(arrayList, this.f101271e.get(i11));
                    }
                    bVar.m(new d(this.f101271e.get(i11)));
                }
                if (arrayList.isEmpty()) {
                    f101264q.log(Level.INFO, "configured with 0 pre-loaded CRLs");
                } else if (f101264q.isLoggable(Level.FINE)) {
                    for (int i12 = 0; i12 != arrayList.size(); i12++) {
                        f101264q.log(Level.FINE, "configuring with CRL for issuer \"" + arrayList.get(i12) + "\"");
                    }
                } else {
                    f101264q.log(Level.INFO, "configured with " + arrayList.size() + " pre-loaded CRLs");
                }
                org.bouncycastle.jcajce.k q10 = bVar.q();
                try {
                    d(q10, this.f101277k, f.m(q10, this.f101277k), x509Certificate, this.f101280n, this.f101279m, new ArrayList(), this.f101273g);
                } catch (AnnotatedException e10) {
                    throw new CertPathValidatorException(e10.getMessage(), e10.getCause());
                } catch (CRLNotFoundException e11) {
                    y yVar = org.bouncycastle.asn1.x509.y.f97641s;
                    if (x509Certificate.getExtensionValue(yVar.d0()) != null) {
                        try {
                            CRL e12 = e(x509Certificate.getIssuerX500Principal(), this.f101277k, f.h(x509Certificate, yVar), this.f101273g);
                            if (e12 != null) {
                                try {
                                    bVar.m(new d(new e(Collections.singleton(e12))));
                                    org.bouncycastle.jcajce.k q11 = bVar.q();
                                    d(q11, this.f101277k, f.m(q11, this.f101277k), x509Certificate, this.f101280n, this.f101279m, new ArrayList(), this.f101273g);
                                } catch (AnnotatedException e13) {
                                    throw new CertPathValidatorException(e13.getMessage(), e13.getCause());
                                }
                            } else if (this.f101274h) {
                                X500Principal issuerX500Principal = x509Certificate.getIssuerX500Principal();
                                Long l10 = this.f101267a.get(issuerX500Principal);
                                if (l10 != null) {
                                    long currentTimeMillis = System.currentTimeMillis() - l10.longValue();
                                    long j10 = this.f101276j;
                                    if (j10 == -1 || j10 >= currentTimeMillis) {
                                        if (currentTimeMillis < this.f101275i) {
                                            logger = f101264q;
                                            level = Level.WARNING;
                                            sb2 = new StringBuilder();
                                        } else {
                                            logger = f101264q;
                                            level = Level.SEVERE;
                                            sb2 = new StringBuilder();
                                        }
                                        sb2.append("soft failing for issuer: \"");
                                        sb2.append(issuerX500Principal);
                                        sb2.append("\"");
                                        logger.log(level, sb2.toString());
                                    } else {
                                        throw e11;
                                    }
                                } else {
                                    this.f101267a.put(issuerX500Principal, Long.valueOf(System.currentTimeMillis()));
                                }
                            } else {
                                throw e11;
                            }
                        } catch (AnnotatedException e14) {
                            throw new CertPathValidatorException(e14.getMessage(), e14.getCause());
                        }
                    } else {
                        throw e11;
                    }
                }
                this.f101280n = x509Certificate;
                this.f101279m = x509Certificate.getPublicKey();
                this.f101278l = x509Certificate.getSubjectX500Principal();
            } catch (GeneralSecurityException e15) {
                throw new RuntimeException("error setting up baseParams: " + e15.getMessage());
            }
        } else {
            this.f101278l = x509Certificate.getSubjectX500Principal();
            this.f101279m = x509Certificate.getPublicKey();
            this.f101280n = x509Certificate;
        }
    }

    public Object clone() {
        return this;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0116  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(org.bouncycastle.jcajce.k r22, java.util.Date r23, java.util.Date r24, java.security.cert.X509Certificate r25, java.security.cert.X509Certificate r26, java.security.PublicKey r27, java.util.List r28, org.bouncycastle.jcajce.util.d r29) throws org.bouncycastle.pkix.jcajce.AnnotatedException, java.security.cert.CertPathValidatorException {
        /*
            r21 = this;
            org.bouncycastle.asn1.y r0 = org.bouncycastle.asn1.x509.y.f97641s     // Catch:{ Exception -> 0x01ab }
            r12 = r25
            org.bouncycastle.asn1.c0 r0 = org.bouncycastle.pkix.jcajce.f.h(r12, r0)     // Catch:{ Exception -> 0x01ab }
            org.bouncycastle.asn1.x509.k r0 = org.bouncycastle.asn1.x509.k.L(r0)     // Catch:{ Exception -> 0x01ab }
            org.bouncycastle.pkix.jcajce.a r13 = new org.bouncycastle.pkix.jcajce.a
            r13.<init>()
            org.bouncycastle.pkix.jcajce.e r14 = new org.bouncycastle.pkix.jcajce.e
            r14.<init>()
            r11 = 0
            r10 = 0
            r9 = 11
            if (r0 == 0) goto L_0x00af
            org.bouncycastle.asn1.x509.v[] r8 = r0.K()     // Catch:{ Exception -> 0x00a5 }
            if (r8 == 0) goto L_0x00af
            org.bouncycastle.jcajce.k$b r1 = new org.bouncycastle.jcajce.k$b
            r7 = r22
            r1.<init>((org.bouncycastle.jcajce.k) r7)
            java.util.Map r2 = r22.s()     // Catch:{ AnnotatedException -> 0x009c }
            java.util.List r0 = f(r0, r2)     // Catch:{ AnnotatedException -> 0x009c }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ AnnotatedException -> 0x009c }
        L_0x0035:
            boolean r2 = r0.hasNext()     // Catch:{ AnnotatedException -> 0x009c }
            if (r2 == 0) goto L_0x0045
            java.lang.Object r2 = r0.next()     // Catch:{ AnnotatedException -> 0x009c }
            org.bouncycastle.jcajce.d r2 = (org.bouncycastle.jcajce.d) r2     // Catch:{ AnnotatedException -> 0x009c }
            r1.m(r2)     // Catch:{ AnnotatedException -> 0x009c }
            goto L_0x0035
        L_0x0045:
            org.bouncycastle.jcajce.k r6 = r1.q()
            r5 = r23
            java.util.Date r16 = org.bouncycastle.pkix.jcajce.f.m(r6, r5)
            r0 = r10
            r4 = r11
            r17 = r4
        L_0x0053:
            int r1 = r8.length
            if (r4 >= r1) goto L_0x009a
            int r1 = r13.a()
            if (r1 != r9) goto L_0x009a
            boolean r1 = r14.e()
            if (r1 != 0) goto L_0x009a
            r1 = r8[r4]     // Catch:{ AnnotatedException -> 0x0084 }
            r2 = r6
            r3 = r23
            r18 = r4
            r4 = r16
            r5 = r25
            r19 = r6
            r6 = r26
            r7 = r27
            r20 = r8
            r8 = r13
            r15 = r9
            r9 = r14
            r10 = r28
            r11 = r29
            org.bouncycastle.pkix.jcajce.d.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch:{ AnnotatedException -> 0x0082 }
            r17 = 1
            goto L_0x008c
        L_0x0082:
            r0 = move-exception
            goto L_0x008c
        L_0x0084:
            r0 = move-exception
            r18 = r4
            r19 = r6
            r20 = r8
            r15 = r9
        L_0x008c:
            int r4 = r18 + 1
            r7 = r22
            r5 = r23
            r9 = r15
            r6 = r19
            r8 = r20
            r10 = 0
            r11 = 0
            goto L_0x0053
        L_0x009a:
            r15 = r9
            goto L_0x00b3
        L_0x009c:
            r0 = move-exception
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r2 = "no additional CRL locations could be decoded from CRL distribution point extension"
            r1.<init>(r2, r0)
            throw r1
        L_0x00a5:
            r0 = move-exception
            r1 = r0
            org.bouncycastle.pkix.jcajce.AnnotatedException r0 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r2 = "cannot read distribution points"
            r0.<init>(r2, r1)
            throw r0
        L_0x00af:
            r15 = r9
            r0 = 0
            r17 = 0
        L_0x00b3:
            int r1 = r13.a()
            if (r1 != r15) goto L_0x0102
            boolean r1 = r14.e()
            if (r1 != 0) goto L_0x0102
            javax.security.auth.x500.X500Principal r1 = r25.getIssuerX500Principal()     // Catch:{ AnnotatedException -> 0x0101 }
            org.bouncycastle.asn1.x509.v r2 = new org.bouncycastle.asn1.x509.v     // Catch:{ AnnotatedException -> 0x0101 }
            org.bouncycastle.asn1.x509.w r3 = new org.bouncycastle.asn1.x509.w     // Catch:{ AnnotatedException -> 0x0101 }
            org.bouncycastle.asn1.x509.c0 r4 = new org.bouncycastle.asn1.x509.c0     // Catch:{ AnnotatedException -> 0x0101 }
            org.bouncycastle.asn1.x509.b0 r5 = new org.bouncycastle.asn1.x509.b0     // Catch:{ AnnotatedException -> 0x0101 }
            byte[] r1 = r1.getEncoded()     // Catch:{ AnnotatedException -> 0x0101 }
            org.bouncycastle.asn1.x500.d r1 = org.bouncycastle.asn1.x500.d.L(r1)     // Catch:{ AnnotatedException -> 0x0101 }
            r6 = 4
            r5.<init>((int) r6, (org.bouncycastle.asn1.h) r1)     // Catch:{ AnnotatedException -> 0x0101 }
            r4.<init>((org.bouncycastle.asn1.x509.b0) r5)     // Catch:{ AnnotatedException -> 0x0101 }
            r1 = 0
            r3.<init>(r1, r4)     // Catch:{ AnnotatedException -> 0x0101 }
            r1 = 0
            r2.<init>(r3, r1, r1)     // Catch:{ AnnotatedException -> 0x0101 }
            java.lang.Object r1 = r22.clone()     // Catch:{ AnnotatedException -> 0x0101 }
            r3 = r1
            org.bouncycastle.jcajce.k r3 = (org.bouncycastle.jcajce.k) r3     // Catch:{ AnnotatedException -> 0x0101 }
            r1 = r2
            r2 = r3
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r13
            r9 = r14
            r10 = r28
            r11 = r29
            org.bouncycastle.pkix.jcajce.d.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch:{ AnnotatedException -> 0x0101 }
            r17 = 1
            goto L_0x0102
        L_0x0101:
            r0 = move-exception
        L_0x0102:
            if (r17 != 0) goto L_0x0116
            boolean r1 = r0 instanceof org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r2 = "no valid CRL found"
            if (r1 == 0) goto L_0x0110
            org.bouncycastle.pkix.jcajce.CRLNotFoundException r1 = new org.bouncycastle.pkix.jcajce.CRLNotFoundException
            r1.<init>(r2, r0)
            throw r1
        L_0x0110:
            org.bouncycastle.pkix.jcajce.CRLNotFoundException r0 = new org.bouncycastle.pkix.jcajce.CRLNotFoundException
            r0.<init>(r2)
            throw r0
        L_0x0116:
            int r0 = r13.a()
            if (r0 != r15) goto L_0x013c
            boolean r0 = r14.e()
            r1 = 12
            if (r0 != 0) goto L_0x012d
            int r0 = r13.a()
            if (r0 != r15) goto L_0x012d
            r13.c(r1)
        L_0x012d:
            int r0 = r13.a()
            if (r0 == r1) goto L_0x0134
            return
        L_0x0134:
            org.bouncycastle.pkix.jcajce.AnnotatedException r0 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r1 = "certificate status could not be determined"
            r0.<init>(r1)
            throw r0
        L_0x013c:
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd HH:mm:ss Z"
            r0.<init>(r1)
            java.lang.String r1 = "UTC"
            java.util.TimeZone r1 = java.util.TimeZone.getTimeZone(r1)
            r0.setTimeZone(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "certificate [issuer=\""
            r1.append(r2)
            javax.security.auth.x500.X500Principal r2 = r25.getIssuerX500Principal()
            r1.append(r2)
            java.lang.String r2 = "\",serialNumber="
            r1.append(r2)
            java.math.BigInteger r2 = r25.getSerialNumber()
            r1.append(r2)
            java.lang.String r2 = ",subject=\""
            r1.append(r2)
            javax.security.auth.x500.X500Principal r2 = r25.getSubjectX500Principal()
            r1.append(r2)
            java.lang.String r2 = "\"] revoked after "
            r1.append(r2)
            java.util.Date r2 = r13.b()
            java.lang.String r0 = r0.format(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = ", reason: "
            r1.append(r0)
            java.lang.String[] r0 = f101266s
            int r2 = r13.a()
            r0 = r0[r2]
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            r1.<init>(r0)
            throw r1
        L_0x01ab:
            r0 = move-exception
            org.bouncycastle.pkix.jcajce.AnnotatedException r1 = new org.bouncycastle.pkix.jcajce.AnnotatedException
            java.lang.String r2 = "cannot read CRL distribution point extension"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pkix.jcajce.g.d(org.bouncycastle.jcajce.k, java.util.Date, java.util.Date, java.security.cert.X509Certificate, java.security.cert.X509Certificate, java.security.PublicKey, java.util.List, org.bouncycastle.jcajce.util.d):void");
    }

    public Set<String> getSupportedExtensions() {
        return null;
    }

    public void init(boolean z10) throws CertPathValidatorException {
        if (!z10) {
            this.f101277k = new Date();
            this.f101278l = null;
            return;
        }
        throw new IllegalArgumentException("forward processing not supported");
    }

    public boolean isForwardCheckingSupported() {
        return false;
    }
}
