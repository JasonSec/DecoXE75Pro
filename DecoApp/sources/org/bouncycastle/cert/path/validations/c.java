package org.bouncycastle.cert.path.validations;

import java.math.BigInteger;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.x509.r0;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.path.CertPathValidationException;
import org.bouncycastle.cert.path.d;
import org.bouncycastle.util.m;

public class c implements org.bouncycastle.cert.path.c {

    /* renamed from: a  reason: collision with root package name */
    private int f98036a;

    /* renamed from: b  reason: collision with root package name */
    private int f98037b;

    /* renamed from: c  reason: collision with root package name */
    private int f98038c;

    c(int i10) {
        this(i10, false, false, false);
    }

    c(int i10, boolean z10, boolean z11, boolean z12) {
        if (z10) {
            this.f98036a = 0;
        } else {
            this.f98036a = i10 + 1;
        }
        if (z11) {
            this.f98038c = 0;
        } else {
            this.f98038c = i10 + 1;
        }
        if (z12) {
            this.f98037b = 0;
        } else {
            this.f98037b = i10 + 1;
        }
    }

    private int a(int i10) {
        if (i10 != 0) {
            return i10 - 1;
        }
        return 0;
    }

    public m copy() {
        return new c(0);
    }

    public void d(d dVar, X509CertificateHolder x509CertificateHolder) throws CertPathValidationException {
        int i02;
        dVar.a(y.f97645w);
        org.bouncycastle.asn1.y yVar = y.f97648z;
        dVar.a(yVar);
        if (!dVar.c() && !g.a(x509CertificateHolder)) {
            this.f98036a = a(this.f98036a);
            this.f98037b = a(this.f98037b);
            this.f98038c = a(this.f98038c);
            r0 J = r0.J(x509CertificateHolder.getExtensions());
            if (J != null) {
                BigInteger Q = J.Q();
                if (Q != null && Q.intValue() < this.f98036a) {
                    this.f98036a = Q.intValue();
                }
                BigInteger K = J.K();
                if (K != null && K.intValue() < this.f98037b) {
                    this.f98037b = K.intValue();
                }
            }
            y extension = x509CertificateHolder.getExtension(yVar);
            if (extension != null && (i02 = t.Z(extension.T()).i0()) < this.f98038c) {
                this.f98038c = i02;
            }
        }
    }

    public void i(m mVar) {
        c cVar = (c) mVar;
    }
}
