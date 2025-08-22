package org.bouncycastle.dvcs;

import in.a;
import in.h;
import in.j;
import in.k;
import in.m;
import in.n;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.cert.X509CertificateHolder;

public class o extends g {

    /* renamed from: d  reason: collision with root package name */
    private List f67759d = new ArrayList();

    public o() {
        super(new h(m.f87865d));
    }

    public void i(y yVar) {
        this.f67759d.add(new n(new a(yVar)));
    }

    public void j(X509CertificateHolder x509CertificateHolder) {
        this.f67759d.add(new n(new a(0, x509CertificateHolder.toASN1Structure())));
    }

    public void k(n nVar) {
        this.f67759d.add(nVar.a());
    }

    public f l() throws DVCSException {
        List list = this.f67759d;
        return b(new k((n[]) list.toArray(new n[list.size()])));
    }

    public void m(Date date) {
        this.f67751c.i(new j(date));
    }
}
