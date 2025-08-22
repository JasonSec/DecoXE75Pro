package org.bouncycastle.cert.path;

import org.bouncycastle.cert.X509CertificateHolder;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final X509CertificateHolder[] f98013a;

    public a(X509CertificateHolder[] x509CertificateHolderArr) {
        this.f98013a = a(x509CertificateHolderArr);
    }

    private X509CertificateHolder[] a(X509CertificateHolder[] x509CertificateHolderArr) {
        int length = x509CertificateHolderArr.length;
        X509CertificateHolder[] x509CertificateHolderArr2 = new X509CertificateHolder[length];
        System.arraycopy(x509CertificateHolderArr, 0, x509CertificateHolderArr2, 0, length);
        return x509CertificateHolderArr2;
    }

    public e b(c[] cVarArr) {
        d dVar = new d(b.a(this.f98013a));
        f fVar = new f(dVar);
        for (int i10 = 0; i10 != cVarArr.length; i10++) {
            int length = this.f98013a.length - 1;
            while (length >= 0) {
                try {
                    dVar.e(length == 0);
                    cVarArr[i10].d(dVar, this.f98013a[length]);
                } catch (CertPathValidationException e10) {
                    fVar.a(length, i10, e10);
                }
                length--;
            }
        }
        return fVar.b();
    }

    public X509CertificateHolder[] c() {
        return a(this.f98013a);
    }

    public int d() {
        return this.f98013a.length;
    }

    public e e(c[] cVarArr) {
        d dVar = new d(b.a(this.f98013a));
        for (int i10 = 0; i10 != cVarArr.length; i10++) {
            int length = this.f98013a.length - 1;
            while (length >= 0) {
                try {
                    dVar.e(length == 0);
                    cVarArr[i10].d(dVar, this.f98013a[length]);
                    length--;
                } catch (CertPathValidationException e10) {
                    return new e(dVar, length, i10, e10);
                }
            }
        }
        return new e(dVar);
    }
}
