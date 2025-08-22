package org.bouncycastle.tsp.ers;

import java.io.IOException;
import java.util.Collection;
import java.util.Date;
import org.bouncycastle.asn1.tsp.b;
import org.bouncycastle.asn1.tsp.i;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.f2;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.o;
import org.bouncycastle.operator.p;
import org.bouncycastle.tsp.TSPException;
import org.bouncycastle.tsp.h;
import org.bouncycastle.util.a;
import org.bouncycastle.util.s;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final b f102313a;

    /* renamed from: b  reason: collision with root package name */
    private final o f102314b;

    /* renamed from: c  reason: collision with root package name */
    private final h f102315c;

    /* renamed from: d  reason: collision with root package name */
    private n f102316d;

    c(b bVar, o oVar, n nVar) throws TSPException, ERSException {
        this.f102316d = new a();
        try {
            this.f102313a = bVar;
            this.f102315c = new h(bVar.S());
            this.f102314b = oVar;
            this.f102316d = nVar;
        } catch (IOException e10) {
            throw new ERSException(e10.getMessage(), e10);
        }
    }

    public c(b bVar, p pVar) throws TSPException, ERSException {
        this.f102316d = new a();
        try {
            this.f102313a = bVar;
            this.f102315c = new h(bVar.S());
            this.f102314b = pVar.a(bVar.K());
        } catch (IOException e10) {
            throw new ERSException(e10.getMessage(), e10);
        } catch (OperatorCreationException e11) {
            throw new ERSException(e11.getMessage(), e11);
        }
    }

    public c(byte[] bArr, p pVar) throws TSPException, ERSException {
        this(b.L(bArr), pVar);
    }

    /* access modifiers changed from: package-private */
    public void a(byte[] bArr, o oVar) throws ArchiveTimeStampValidationException {
        i[] Q = this.f102313a.Q();
        if (Q != null) {
            int i10 = 0;
            while (i10 != Q.length) {
                i iVar = Q[i10];
                if (!iVar.J(bArr)) {
                    if (iVar.L() <= 1 || !a.g(bArr, o.d(oVar, iVar.Q()))) {
                        i10++;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            throw new ArchiveTimeStampValidationException("object hash not found");
        } else if (!a.g(bArr, this.f102315c.i().h())) {
            throw new ArchiveTimeStampValidationException("object hash not found in wrapped timestamp");
        }
    }

    /* access modifiers changed from: package-private */
    public void b(h hVar, byte[] bArr) throws ArchiveTimeStampValidationException {
        if (bArr != null && !a.g(bArr, hVar.i().h())) {
            throw new ArchiveTimeStampValidationException("timestamp hash does not match root");
        }
    }

    public org.bouncycastle.asn1.x509.b c() {
        return this.f102313a.K();
    }

    public byte[] d() throws IOException {
        return this.f102313a.getEncoded();
    }

    public Date e() {
        X509CertificateHolder g10 = g();
        if (g10 != null) {
            return g10.getNotAfter();
        }
        return null;
    }

    public Date f() {
        return this.f102315c.i().d();
    }

    public X509CertificateHolder g() {
        s<X509CertificateHolder> c10 = this.f102315c.c();
        if (c10 == null) {
            return null;
        }
        Collection<X509CertificateHolder> b10 = c10.b(this.f102315c.f());
        if (!b10.isEmpty()) {
            return b10.iterator().next();
        }
        return null;
    }

    public h h() {
        return this.f102315c;
    }

    public b i() {
        return this.f102313a;
    }

    public void j(f2 f2Var) throws TSPException {
        this.f102315c.m(f2Var);
    }

    public void k(g gVar, Date date) throws ERSException, OperatorCreationException {
        l(gVar.a(this.f102314b), date);
    }

    public void l(byte[] bArr, Date date) throws ERSException, OperatorCreationException {
        if (!this.f102315c.i().d().after(date)) {
            a(bArr, this.f102314b);
            if (this.f102313a.Q() != null) {
                bArr = this.f102316d.a(this.f102314b, this.f102313a.Q());
            }
            b(this.f102315c, bArr);
            return;
        }
        throw new ArchiveTimeStampValidationException("timestamp generation time is in the future");
    }
}
