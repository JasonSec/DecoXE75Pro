package org.bouncycastle.pkcs;

import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.pkcs.a;
import org.bouncycastle.asn1.pkcs.b0;
import org.bouncycastle.asn1.pkcs.c;
import org.bouncycastle.asn1.pkcs.d;
import org.bouncycastle.asn1.pkcs.j;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.o;
import org.bouncycastle.asn1.x509.p;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;

public class h {

    /* renamed from: b  reason: collision with root package name */
    public static final y f101195b = s.f96832n6;

    /* renamed from: c  reason: collision with root package name */
    public static final y f101196c = s.f96835o6;

    /* renamed from: a  reason: collision with root package name */
    private b0 f101197a;

    public h(b0 b0Var) {
        this.f101197a = b0Var;
    }

    public a[] a() {
        h0 J = this.f101197a.J();
        if (J == null) {
            return null;
        }
        a[] aVarArr = new a[J.size()];
        for (int i10 = 0; i10 != J.size(); i10++) {
            aVarArr[i10] = a.Q(J.b0(i10));
        }
        return aVarArr;
    }

    public Object b() {
        return c().T(s.H7) ? new k(j.L(this.f101197a.L())) : c().T(s.I7) ? new X509CertificateHolder(o.K(z.Z(d.L(this.f101197a.L()).K()).b0())) : c().T(s.G7) ? u.K(this.f101197a.L()) : c().T(s.J7) ? new X509CRLHolder(p.J(z.Z(c.L(this.f101197a.L()).K()).b0())) : this.f101197a.L();
    }

    public y c() {
        return this.f101197a.K();
    }

    public b0 d() {
        return this.f101197a;
    }
}
