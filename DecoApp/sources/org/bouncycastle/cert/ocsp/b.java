package org.bouncycastle.cert.ocsp;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.ocsp.c;
import org.bouncycastle.asn1.ocsp.l;
import org.bouncycastle.asn1.ocsp.m;
import org.bouncycastle.asn1.ocsp.p;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.x509.z;
import org.bouncycastle.asn1.z1;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.f;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private List f97969a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private z f97970b = null;

    /* renamed from: c  reason: collision with root package name */
    private l f97971c;

    private class a {

        /* renamed from: a  reason: collision with root package name */
        c f97972a;

        /* renamed from: b  reason: collision with root package name */
        c f97973b;

        /* renamed from: c  reason: collision with root package name */
        o f97974c;

        /* renamed from: d  reason: collision with root package name */
        o f97975d;

        /* renamed from: e  reason: collision with root package name */
        z f97976e;

        public a(c cVar, d dVar, Date date, Date date2, z zVar) {
            c cVar2;
            this.f97972a = cVar;
            z1 z1Var = null;
            if (dVar == null) {
                cVar2 = new c();
            } else if (dVar instanceof o) {
                cVar2 = new c(2, d2.f96091b);
            } else {
                m mVar = (m) dVar;
                cVar2 = mVar.c() ? new c(new m(new o(mVar.b()), org.bouncycastle.asn1.x509.m.L(mVar.a()))) : new c(new m(new o(mVar.b()), (org.bouncycastle.asn1.x509.m) null));
            }
            this.f97973b = cVar2;
            this.f97974c = new z1(date);
            this.f97975d = date2 != null ? new z1(date2) : z1Var;
            this.f97976e = zVar;
        }

        public p a() throws Exception {
            return new p(this.f97972a.h(), this.f97973b, this.f97974c, this.f97975d, this.f97976e);
        }
    }

    public b(c1 c1Var, org.bouncycastle.operator.o oVar) throws OCSPException {
        this.f97971c = new l(c1Var, oVar);
    }

    public b(l lVar) {
        this.f97971c = lVar;
    }

    public b a(c cVar, d dVar) {
        c(cVar, dVar, new Date(), (Date) null, (z) null);
        return this;
    }

    public b b(c cVar, d dVar, Date date, Date date2) {
        c(cVar, dVar, date, date2, (z) null);
        return this;
    }

    public b c(c cVar, d dVar, Date date, Date date2, z zVar) {
        this.f97969a.add(new a(cVar, dVar, date, date2, zVar));
        return this;
    }

    public b d(c cVar, d dVar, Date date, z zVar) {
        c(cVar, dVar, new Date(), date, zVar);
        return this;
    }

    public b e(c cVar, d dVar, z zVar) {
        c(cVar, dVar, new Date(), (Date) null, zVar);
        return this;
    }

    public a f(f fVar, X509CertificateHolder[] x509CertificateHolderArr, Date date) throws OCSPException {
        j2 j2Var;
        i iVar = new i();
        for (a a10 : this.f97969a) {
            try {
                iVar.a(a10.a());
            } catch (Exception e10) {
                throw new OCSPException("exception creating Request", e10);
            }
        }
        l lVar = new l(this.f97971c.a(), new o(date), (f0) new j2(iVar), this.f97970b);
        try {
            OutputStream outputStream = fVar.getOutputStream();
            outputStream.write(lVar.G(j.f96487a));
            outputStream.close();
            u1 u1Var = new u1(fVar.getSignature());
            org.bouncycastle.asn1.x509.b a11 = fVar.a();
            if (x509CertificateHolderArr == null || x509CertificateHolderArr.length <= 0) {
                j2Var = null;
            } else {
                i iVar2 = new i();
                for (int i10 = 0; i10 != x509CertificateHolderArr.length; i10++) {
                    iVar2.a(x509CertificateHolderArr[i10].toASN1Structure());
                }
                j2Var = new j2(iVar2);
            }
            return new a(new org.bouncycastle.asn1.ocsp.a(lVar, a11, u1Var, j2Var));
        } catch (Exception e11) {
            throw new OCSPException("exception processing TBSRequest: " + e11.getMessage(), e11);
        }
    }

    public b g(z zVar) {
        this.f97970b = zVar;
        return this;
    }
}
