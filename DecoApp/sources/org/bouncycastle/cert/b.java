package org.bouncycastle.cert;

import java.util.ArrayList;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.c;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.n1;
import org.bouncycastle.util.q;

public class b implements q {

    /* renamed from: a  reason: collision with root package name */
    final h f97807a;

    public b(d dVar) {
        this.f97807a = new n1(new c0(new b0(dVar)));
    }

    public b(c cVar) {
        this.f97807a = cVar.L();
    }

    private boolean b(d dVar, c0 c0Var) {
        b0[] S = c0Var.S();
        for (int i10 = 0; i10 != S.length; i10++) {
            b0 b0Var = S[i10];
            if (b0Var.n() == 4 && d.L(b0Var.Q()).equals(dVar)) {
                return true;
            }
        }
        return false;
    }

    public d[] a() {
        h hVar = this.f97807a;
        b0[] S = (hVar instanceof n1 ? ((n1) hVar).Q() : (c0) hVar).S();
        ArrayList arrayList = new ArrayList(S.length);
        for (int i10 = 0; i10 != S.length; i10++) {
            if (S[i10].n() == 4) {
                arrayList.add(d.L(S[i10].Q()));
            }
        }
        return (d[]) arrayList.toArray(new d[arrayList.size()]);
    }

    public Object clone() {
        return new b(c.J(this.f97807a));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f97807a.equals(((b) obj).f97807a);
    }

    public boolean h8(Object obj) {
        if (!(obj instanceof X509CertificateHolder)) {
            return false;
        }
        X509CertificateHolder x509CertificateHolder = (X509CertificateHolder) obj;
        h hVar = this.f97807a;
        if (hVar instanceof n1) {
            n1 n1Var = (n1) hVar;
            if (n1Var.J() != null) {
                return n1Var.J().S().f0(x509CertificateHolder.getSerialNumber()) && b(x509CertificateHolder.getIssuer(), n1Var.J().L());
            }
            if (b(x509CertificateHolder.getSubject(), n1Var.Q())) {
                return true;
            }
        } else {
            if (b(x509CertificateHolder.getSubject(), (c0) hVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f97807a.hashCode();
    }
}
