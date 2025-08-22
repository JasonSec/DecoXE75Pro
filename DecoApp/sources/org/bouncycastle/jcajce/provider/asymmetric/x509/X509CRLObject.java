package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CRLException;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.x509.i0;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.util.a;

class X509CRLObject extends e {

    /* renamed from: f  reason: collision with root package name */
    private final Object f99090f = new Object();

    /* renamed from: g  reason: collision with root package name */
    private f f99091g;

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f99092h;

    /* renamed from: i  reason: collision with root package name */
    private volatile int f99093i;

    private static class X509CRLException extends CRLException {
        private final Throwable cause;

        X509CRLException(String str, Throwable th2) {
            super(str);
            this.cause = th2;
        }

        X509CRLException(Throwable th2) {
            this.cause = th2;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    X509CRLObject(d dVar, p pVar) throws CRLException {
        super(dVar, pVar, k(pVar), l(pVar), n(pVar));
    }

    private static String k(p pVar) throws CRLException {
        try {
            return g.c(pVar.W());
        } catch (Exception e10) {
            throw new X509CRLException("CRL contents invalid: " + e10.getMessage(), e10);
        }
    }

    private static byte[] l(p pVar) throws CRLException {
        try {
            h Q = pVar.W().Q();
            if (Q == null) {
                return null;
            }
            return Q.o().G(j.f96487a);
        } catch (Exception e10) {
            throw new CRLException("CRL contents invalid: " + e10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0013, code lost:
        r10 = null;
        r9 = r11.f99109b.G(org.bouncycastle.asn1.j.f96487a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0016, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0017, code lost:
        r9 = null;
        r10 = new org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLObject.X509CRLException(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.bouncycastle.jcajce.provider.asymmetric.x509.f m() {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f99090f
            monitor-enter(r0)
            org.bouncycastle.jcajce.provider.asymmetric.x509.f r1 = r11.f99091g     // Catch:{ all -> 0x003e }
            if (r1 == 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x003e }
            return r1
        L_0x0009:
            monitor-exit(r0)     // Catch:{ all -> 0x003e }
            r0 = 0
            org.bouncycastle.asn1.x509.p r1 = r11.f99109b     // Catch:{ IOException -> 0x0016 }
            java.lang.String r2 = "DER"
            byte[] r1 = r1.G(r2)     // Catch:{ IOException -> 0x0016 }
            r10 = r0
            r9 = r1
            goto L_0x001e
        L_0x0016:
            r1 = move-exception
            org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLObject$X509CRLException r2 = new org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLObject$X509CRLException
            r2.<init>(r1)
            r9 = r0
            r10 = r2
        L_0x001e:
            org.bouncycastle.jcajce.provider.asymmetric.x509.f r0 = new org.bouncycastle.jcajce.provider.asymmetric.x509.f
            org.bouncycastle.jcajce.util.d r4 = r11.f99108a
            org.bouncycastle.asn1.x509.p r5 = r11.f99109b
            java.lang.String r6 = r11.f99110c
            byte[] r7 = r11.f99111d
            boolean r8 = r11.f99112e
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r1 = r11.f99090f
            monitor-enter(r1)
            org.bouncycastle.jcajce.provider.asymmetric.x509.f r2 = r11.f99091g     // Catch:{ all -> 0x003b }
            if (r2 != 0) goto L_0x0037
            r11.f99091g = r0     // Catch:{ all -> 0x003b }
        L_0x0037:
            org.bouncycastle.jcajce.provider.asymmetric.x509.f r0 = r11.f99091g     // Catch:{ all -> 0x003b }
            monitor-exit(r1)     // Catch:{ all -> 0x003b }
            return r0
        L_0x003b:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x003b }
            throw r0
        L_0x003e:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x003e }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLObject.m():org.bouncycastle.jcajce.provider.asymmetric.x509.f");
    }

    private static boolean n(p pVar) throws CRLException {
        try {
            byte[] h10 = e.h(pVar, y.f97638p.d0());
            if (h10 == null) {
                return false;
            }
            return i0.Q(h10).V();
        } catch (Exception e10) {
            throw new ExtCRLException("Exception reading IssuingDistributionPoint", e10);
        }
    }

    public boolean equals(Object obj) {
        f m10;
        org.bouncycastle.asn1.d V;
        if (this == obj) {
            return true;
        }
        if (obj instanceof X509CRLObject) {
            X509CRLObject x509CRLObject = (X509CRLObject) obj;
            if (!this.f99092h || !x509CRLObject.f99092h) {
                if ((this.f99091g == null || x509CRLObject.f99091g == null) && (V = this.f99109b.V()) != null && !V.T(x509CRLObject.f99109b.V())) {
                    return false;
                }
            } else if (this.f99093i != x509CRLObject.f99093i) {
                return false;
            }
            m10 = m();
            obj = x509CRLObject.m();
        } else {
            m10 = m();
        }
        return m10.equals(obj);
    }

    public byte[] getEncoded() throws CRLException {
        return a.p(m().getEncoded());
    }

    public int hashCode() {
        if (!this.f99092h) {
            this.f99093i = m().hashCode();
            this.f99092h = true;
        }
        return this.f99093i;
    }
}
