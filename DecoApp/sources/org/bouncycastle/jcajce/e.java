package org.bouncycastle.jcajce;

import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.util.Collection;
import org.bouncycastle.util.q;

public class e<T extends CRL> implements q<T> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final CRLSelector f22267a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f22268b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f22269c;

    /* renamed from: d  reason: collision with root package name */
    private final BigInteger f22270d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f22271e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f22272f;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final CRLSelector f22273a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f22274b = false;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public boolean f22275c = false;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public BigInteger f22276d = null;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public byte[] f22277e = null;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public boolean f22278f = false;

        public b(CRLSelector cRLSelector) {
            this.f22273a = (CRLSelector) cRLSelector.clone();
        }

        public e<? extends CRL> g() {
            return new e<>(this);
        }

        public b h(boolean z10) {
            this.f22275c = z10;
            return this;
        }

        public b i(boolean z10) {
            this.f22274b = z10;
            return this;
        }

        public void j(byte[] bArr) {
            this.f22277e = org.bouncycastle.util.a.p(bArr);
        }

        public void k(boolean z10) {
            this.f22278f = z10;
        }

        public void l(BigInteger bigInteger) {
            this.f22276d = bigInteger;
        }
    }

    private static class c extends X509CRLSelector {

        /* renamed from: a  reason: collision with root package name */
        private final e f22279a;

        c(e eVar) {
            this.f22279a = eVar;
            if (eVar.f22267a instanceof X509CRLSelector) {
                X509CRLSelector x509CRLSelector = (X509CRLSelector) eVar.f22267a;
                setCertificateChecking(x509CRLSelector.getCertificateChecking());
                setDateAndTime(x509CRLSelector.getDateAndTime());
                setIssuers(x509CRLSelector.getIssuers());
                setMinCRLNumber(x509CRLSelector.getMinCRL());
                setMaxCRLNumber(x509CRLSelector.getMaxCRL());
            }
        }

        public boolean match(CRL crl) {
            e eVar = this.f22279a;
            return eVar == null ? crl != null : eVar.h8(crl);
        }
    }

    private e(b bVar) {
        this.f22267a = bVar.f22273a;
        this.f22268b = bVar.f22274b;
        this.f22269c = bVar.f22275c;
        this.f22270d = bVar.f22276d;
        this.f22271e = bVar.f22277e;
        this.f22272f = bVar.f22278f;
    }

    public static Collection<? extends CRL> b(e eVar, CertStore certStore) throws CertStoreException {
        return certStore.getCRLs(new c(eVar));
    }

    public Object clone() {
        return this;
    }

    public X509Certificate d() {
        CRLSelector cRLSelector = this.f22267a;
        if (cRLSelector instanceof X509CRLSelector) {
            return ((X509CRLSelector) cRLSelector).getCertificateChecking();
        }
        return null;
    }

    public byte[] e() {
        return org.bouncycastle.util.a.p(this.f22271e);
    }

    public BigInteger f() {
        return this.f22270d;
    }

    public boolean g() {
        return this.f22269c;
    }

    public boolean h() {
        return this.f22268b;
    }

    public boolean i() {
        return this.f22272f;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0068, code lost:
        if (org.bouncycastle.util.a.g(r0, r2) == false) goto L_0x006a;
     */
    /* renamed from: match */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean h8(java.security.cert.CRL r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof java.security.cert.X509CRL
            if (r0 != 0) goto L_0x000b
        L_0x0004:
            java.security.cert.CRLSelector r0 = r4.f22267a
            boolean r5 = r0.match(r5)
            return r5
        L_0x000b:
            r0 = r5
            java.security.cert.X509CRL r0 = (java.security.cert.X509CRL) r0
            r1 = 0
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.x509.y.f97637o     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = r2.d0()     // Catch:{ Exception -> 0x006a }
            byte[] r2 = r0.getExtensionValue(r2)     // Catch:{ Exception -> 0x006a }
            if (r2 == 0) goto L_0x0028
            org.bouncycastle.asn1.z r2 = org.bouncycastle.asn1.z.Z(r2)     // Catch:{ Exception -> 0x006a }
            byte[] r2 = r2.b0()     // Catch:{ Exception -> 0x006a }
            org.bouncycastle.asn1.t r2 = org.bouncycastle.asn1.t.Z(r2)     // Catch:{ Exception -> 0x006a }
            goto L_0x0029
        L_0x0028:
            r2 = 0
        L_0x0029:
            boolean r3 = r4.h()
            if (r3 == 0) goto L_0x0032
            if (r2 != 0) goto L_0x0032
            return r1
        L_0x0032:
            boolean r3 = r4.g()
            if (r3 == 0) goto L_0x003b
            if (r2 == 0) goto L_0x003b
            return r1
        L_0x003b:
            if (r2 == 0) goto L_0x004f
            java.math.BigInteger r3 = r4.f22270d
            if (r3 == 0) goto L_0x004f
            java.math.BigInteger r2 = r2.b0()
            java.math.BigInteger r3 = r4.f22270d
            int r2 = r2.compareTo(r3)
            r3 = 1
            if (r2 != r3) goto L_0x004f
            return r1
        L_0x004f:
            boolean r2 = r4.f22272f
            if (r2 == 0) goto L_0x0004
            org.bouncycastle.asn1.y r2 = org.bouncycastle.asn1.x509.y.f97638p
            java.lang.String r2 = r2.d0()
            byte[] r0 = r0.getExtensionValue(r2)
            byte[] r2 = r4.f22271e
            if (r2 != 0) goto L_0x0064
            if (r0 == 0) goto L_0x0004
            return r1
        L_0x0064:
            boolean r0 = org.bouncycastle.util.a.g(r0, r2)
            if (r0 != 0) goto L_0x0004
        L_0x006a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.e.h8(java.security.cert.CRL):boolean");
    }
}
