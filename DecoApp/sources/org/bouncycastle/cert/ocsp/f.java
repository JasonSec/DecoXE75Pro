package org.bouncycastle.cert.ocsp;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.ocsp.i;
import org.bouncycastle.asn1.ocsp.o;
import org.bouncycastle.asn1.ocsp.q;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.cert.X509CertificateHolder;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private List f97984a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private b0 f97985b = null;

    /* renamed from: c  reason: collision with root package name */
    private z f97986c = null;

    private class a {

        /* renamed from: a  reason: collision with root package name */
        c f97987a;

        /* renamed from: b  reason: collision with root package name */
        z f97988b;

        public a(c cVar, z zVar) {
            this.f97987a = cVar;
            this.f97988b = zVar;
        }

        public i a() throws Exception {
            return new i(this.f97987a.h(), this.f97988b);
        }
    }

    private e e(org.bouncycastle.operator.f fVar, X509CertificateHolder[] x509CertificateHolderArr) throws OCSPException {
        o oVar;
        org.bouncycastle.asn1.i iVar = new org.bouncycastle.asn1.i();
        for (a a10 : this.f97984a) {
            try {
                iVar.a(a10.a());
            } catch (Exception e10) {
                throw new OCSPException("exception creating Request", e10);
            }
        }
        q qVar = new q(this.f97985b, (f0) new j2(iVar), this.f97986c);
        if (fVar == null) {
            oVar = null;
        } else if (this.f97985b != null) {
            try {
                OutputStream outputStream = fVar.getOutputStream();
                outputStream.write(qVar.G(j.f96487a));
                outputStream.close();
                u1 u1Var = new u1(fVar.getSignature());
                b a11 = fVar.a();
                if (x509CertificateHolderArr == null || x509CertificateHolderArr.length <= 0) {
                    oVar = new o(a11, u1Var);
                } else {
                    org.bouncycastle.asn1.i iVar2 = new org.bouncycastle.asn1.i();
                    for (int i10 = 0; i10 != x509CertificateHolderArr.length; i10++) {
                        iVar2.a(x509CertificateHolderArr[i10].toASN1Structure());
                    }
                    oVar = new o(a11, u1Var, new j2(iVar2));
                }
            } catch (Exception e11) {
                throw new OCSPException("exception processing TBSRequest: " + e11, e11);
            }
        } else {
            throw new OCSPException("requestorName must be specified if request is signed.");
        }
        return new e(new org.bouncycastle.asn1.ocsp.f(qVar, oVar));
    }

    public f a(c cVar) {
        this.f97984a.add(new a(cVar, (z) null));
        return this;
    }

    public f b(c cVar, z zVar) {
        this.f97984a.add(new a(cVar, zVar));
        return this;
    }

    public e c() throws OCSPException {
        return e((org.bouncycastle.operator.f) null, (X509CertificateHolder[]) null);
    }

    public e d(org.bouncycastle.operator.f fVar, X509CertificateHolder[] x509CertificateHolderArr) throws OCSPException, IllegalArgumentException {
        if (fVar != null) {
            return e(fVar, x509CertificateHolderArr);
        }
        throw new IllegalArgumentException("no signer specified");
    }

    public f f(z zVar) {
        this.f97986c = zVar;
        return this;
    }

    public f g(d dVar) {
        this.f97985b = new b0(4, (h) dVar);
        return this;
    }

    public f h(b0 b0Var) {
        this.f97985b = b0Var;
        return this;
    }
}
