package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.util.Date;
import java.util.Enumeration;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.j;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.y;
import org.bouncycastle.jcajce.provider.asymmetric.util.m;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.util.a;
import to.g;

class X509CertificateObject extends X509CertificateImpl implements g {
    private g attrCarrier = new m();
    private final Object cacheLock = new Object();
    private volatile int hashValue;
    private volatile boolean hashValueSet;
    private X509CertificateInternal internalCertificateValue;
    private X500Principal issuerValue;
    private PublicKey publicKeyValue;
    private X500Principal subjectValue;
    private long[] validityValues;

    private static class X509CertificateEncodingException extends CertificateEncodingException {
        private final Throwable cause;

        X509CertificateEncodingException(Throwable th2) {
            this.cause = th2;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    X509CertificateObject(d dVar, o oVar) throws CertificateParsingException {
        super(dVar, oVar, n(oVar), o(oVar), p(oVar), q(oVar));
    }

    private static j n(o oVar) throws CertificateParsingException {
        try {
            byte[] k10 = X509CertificateImpl.k(oVar, "2.5.29.19");
            if (k10 == null) {
                return null;
            }
            return j.K(c0.V(k10));
        } catch (Exception e10) {
            throw new CertificateParsingException("cannot construct BasicConstraints: " + e10);
        }
    }

    private static boolean[] o(o oVar) throws CertificateParsingException {
        try {
            byte[] k10 = X509CertificateImpl.k(oVar, "2.5.29.15");
            if (k10 == null) {
                return null;
            }
            u1 j02 = u1.j0(c0.V(k10));
            byte[] Z = j02.Z();
            int length = (Z.length * 8) - j02.i();
            int i10 = 9;
            if (length >= 9) {
                i10 = length;
            }
            boolean[] zArr = new boolean[i10];
            for (int i11 = 0; i11 != length; i11++) {
                zArr[i11] = (Z[i11 / 8] & (128 >>> (i11 % 8))) != 0;
            }
            return zArr;
        } catch (Exception e10) {
            throw new CertificateParsingException("cannot construct KeyUsage: " + e10);
        }
    }

    private static String p(o oVar) throws CertificateParsingException {
        try {
            return g.c(oVar.V());
        } catch (Exception e10) {
            throw new CertificateParsingException("cannot construct SigAlgName: " + e10);
        }
    }

    private static byte[] q(o oVar) throws CertificateParsingException {
        try {
            h Q = oVar.V().Q();
            if (Q == null) {
                return null;
            }
            return Q.o().G(org.bouncycastle.asn1.j.f96487a);
        } catch (Exception e10) {
            throw new CertificateParsingException("cannot construct SigAlgParams: " + e10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0013, code lost:
        r11 = null;
        r10 = r12.f99094c.G(org.bouncycastle.asn1.j.f96487a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0016, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0017, code lost:
        r10 = null;
        r11 = new org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.X509CertificateEncodingException(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal r() {
        /*
            r12 = this;
            java.lang.Object r0 = r12.cacheLock
            monitor-enter(r0)
            org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal r1 = r12.internalCertificateValue     // Catch:{ all -> 0x0040 }
            if (r1 == 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            return r1
        L_0x0009:
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            r0 = 0
            org.bouncycastle.asn1.x509.o r1 = r12.f99094c     // Catch:{ IOException -> 0x0016 }
            java.lang.String r2 = "DER"
            byte[] r1 = r1.G(r2)     // Catch:{ IOException -> 0x0016 }
            r11 = r0
            r10 = r1
            goto L_0x001e
        L_0x0016:
            r1 = move-exception
            org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject$X509CertificateEncodingException r2 = new org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject$X509CertificateEncodingException
            r2.<init>(r1)
            r10 = r0
            r11 = r2
        L_0x001e:
            org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal r0 = new org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal
            org.bouncycastle.jcajce.util.d r4 = r12.bcHelper
            org.bouncycastle.asn1.x509.o r5 = r12.f99094c
            org.bouncycastle.asn1.x509.j r6 = r12.basicConstraints
            boolean[] r7 = r12.keyUsage
            java.lang.String r8 = r12.sigAlgName
            byte[] r9 = r12.sigAlgParams
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r12.cacheLock
            monitor-enter(r1)
            org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal r2 = r12.internalCertificateValue     // Catch:{ all -> 0x003d }
            if (r2 != 0) goto L_0x0039
            r12.internalCertificateValue = r0     // Catch:{ all -> 0x003d }
        L_0x0039:
            org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal r0 = r12.internalCertificateValue     // Catch:{ all -> 0x003d }
            monitor-exit(r1)     // Catch:{ all -> 0x003d }
            return r0
        L_0x003d:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x003d }
            throw r0
        L_0x0040:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.r():org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal");
    }

    public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
        long time = date.getTime();
        long[] s10 = s();
        if (time > s10[1]) {
            throw new CertificateExpiredException("certificate expired on " + this.f99094c.J().Q());
        } else if (time < s10[0]) {
            throw new CertificateNotYetValidException("certificate not valid till " + this.f99094c.W().Q());
        }
    }

    public boolean equals(Object obj) {
        X509CertificateInternal r10;
        org.bouncycastle.asn1.d T;
        if (obj == this) {
            return true;
        }
        if (obj instanceof X509CertificateObject) {
            X509CertificateObject x509CertificateObject = (X509CertificateObject) obj;
            if (!this.hashValueSet || !x509CertificateObject.hashValueSet) {
                if ((this.internalCertificateValue == null || x509CertificateObject.internalCertificateValue == null) && (T = this.f99094c.T()) != null && !T.T(x509CertificateObject.f99094c.T())) {
                    return false;
                }
            } else if (this.hashValue != x509CertificateObject.hashValue) {
                return false;
            }
            r10 = r();
            obj = x509CertificateObject.r();
        } else {
            r10 = r();
        }
        return r10.equals(obj);
    }

    public h getBagAttribute(y yVar) {
        return this.attrCarrier.getBagAttribute(yVar);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() throws CertificateEncodingException {
        return a.p(r().getEncoded());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0013, code lost:
        if (r3.issuerValue != null) goto L_0x0017;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0015, code lost:
        r3.issuerValue = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0017, code lost:
        r0 = r3.issuerValue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0019, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001a, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000a, code lost:
        r0 = super.getIssuerX500Principal();
        r1 = r3.cacheLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0010, code lost:
        monitor-enter(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.security.auth.x500.X500Principal getIssuerX500Principal() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.cacheLock
            monitor-enter(r0)
            javax.security.auth.x500.X500Principal r1 = r3.issuerValue     // Catch:{ all -> 0x001e }
            if (r1 == 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return r1
        L_0x0009:
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            javax.security.auth.x500.X500Principal r0 = super.getIssuerX500Principal()
            java.lang.Object r1 = r3.cacheLock
            monitor-enter(r1)
            javax.security.auth.x500.X500Principal r2 = r3.issuerValue     // Catch:{ all -> 0x001b }
            if (r2 != 0) goto L_0x0017
            r3.issuerValue = r0     // Catch:{ all -> 0x001b }
        L_0x0017:
            javax.security.auth.x500.X500Principal r0 = r3.issuerValue     // Catch:{ all -> 0x001b }
            monitor-exit(r1)     // Catch:{ all -> 0x001b }
            return r0
        L_0x001b:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x001b }
            throw r0
        L_0x001e:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getIssuerX500Principal():javax.security.auth.x500.X500Principal");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0010, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0012, code lost:
        r1 = r3.cacheLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0014, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0017, code lost:
        if (r3.publicKeyValue != null) goto L_0x001b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0019, code lost:
        r3.publicKeyValue = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x001b, code lost:
        r0 = r3.publicKeyValue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x001d, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x001e, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000a, code lost:
        r0 = super.getPublicKey();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x000e, code lost:
        if (r0 != null) goto L_0x0012;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.security.PublicKey getPublicKey() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.cacheLock
            monitor-enter(r0)
            java.security.PublicKey r1 = r3.publicKeyValue     // Catch:{ all -> 0x0022 }
            if (r1 == 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x0022 }
            return r1
        L_0x0009:
            monitor-exit(r0)     // Catch:{ all -> 0x0022 }
            java.security.PublicKey r0 = super.getPublicKey()
            if (r0 != 0) goto L_0x0012
            r0 = 0
            return r0
        L_0x0012:
            java.lang.Object r1 = r3.cacheLock
            monitor-enter(r1)
            java.security.PublicKey r2 = r3.publicKeyValue     // Catch:{ all -> 0x001f }
            if (r2 != 0) goto L_0x001b
            r3.publicKeyValue = r0     // Catch:{ all -> 0x001f }
        L_0x001b:
            java.security.PublicKey r0 = r3.publicKeyValue     // Catch:{ all -> 0x001f }
            monitor-exit(r1)     // Catch:{ all -> 0x001f }
            return r0
        L_0x001f:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x001f }
            throw r0
        L_0x0022:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0022 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getPublicKey():java.security.PublicKey");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0013, code lost:
        if (r3.subjectValue != null) goto L_0x0017;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0015, code lost:
        r3.subjectValue = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0017, code lost:
        r0 = r3.subjectValue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0019, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001a, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000a, code lost:
        r0 = super.getSubjectX500Principal();
        r1 = r3.cacheLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0010, code lost:
        monitor-enter(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.security.auth.x500.X500Principal getSubjectX500Principal() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.cacheLock
            monitor-enter(r0)
            javax.security.auth.x500.X500Principal r1 = r3.subjectValue     // Catch:{ all -> 0x001e }
            if (r1 == 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return r1
        L_0x0009:
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            javax.security.auth.x500.X500Principal r0 = super.getSubjectX500Principal()
            java.lang.Object r1 = r3.cacheLock
            monitor-enter(r1)
            javax.security.auth.x500.X500Principal r2 = r3.subjectValue     // Catch:{ all -> 0x001b }
            if (r2 != 0) goto L_0x0017
            r3.subjectValue = r0     // Catch:{ all -> 0x001b }
        L_0x0017:
            javax.security.auth.x500.X500Principal r0 = r3.subjectValue     // Catch:{ all -> 0x001b }
            monitor-exit(r1)     // Catch:{ all -> 0x001b }
            return r0
        L_0x001b:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x001b }
            throw r0
        L_0x001e:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getSubjectX500Principal():javax.security.auth.x500.X500Principal");
    }

    public int hashCode() {
        if (!this.hashValueSet) {
            this.hashValue = r().hashCode();
            this.hashValueSet = true;
        }
        return this.hashValue;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0028, code lost:
        if (r4.validityValues != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002a, code lost:
        r4.validityValues = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002c, code lost:
        r0 = r4.validityValues;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002e, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002f, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000a, code lost:
        r0 = new long[]{super.getNotBefore().getTime(), super.getNotAfter().getTime()};
        r1 = r4.cacheLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0025, code lost:
        monitor-enter(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long[] s() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.cacheLock
            monitor-enter(r0)
            long[] r1 = r4.validityValues     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            return r1
        L_0x0009:
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            r0 = 2
            long[] r0 = new long[r0]
            java.util.Date r1 = super.getNotBefore()
            long r1 = r1.getTime()
            r3 = 0
            r0[r3] = r1
            java.util.Date r1 = super.getNotAfter()
            long r1 = r1.getTime()
            r3 = 1
            r0[r3] = r1
            java.lang.Object r1 = r4.cacheLock
            monitor-enter(r1)
            long[] r2 = r4.validityValues     // Catch:{ all -> 0x0030 }
            if (r2 != 0) goto L_0x002c
            r4.validityValues = r0     // Catch:{ all -> 0x0030 }
        L_0x002c:
            long[] r0 = r4.validityValues     // Catch:{ all -> 0x0030 }
            monitor-exit(r1)     // Catch:{ all -> 0x0030 }
            return r0
        L_0x0030:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0030 }
            throw r0
        L_0x0033:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0033 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.s():long[]");
    }

    public void setBagAttribute(y yVar, h hVar) {
        this.attrCarrier.setBagAttribute(yVar, hVar);
    }

    public int t() {
        try {
            byte[] encoded = r().getEncoded();
            int i10 = 0;
            for (int i11 = 1; i11 < encoded.length; i11++) {
                i10 += encoded[i11] * i11;
            }
            return i10;
        } catch (CertificateEncodingException unused) {
            return 0;
        }
    }
}
