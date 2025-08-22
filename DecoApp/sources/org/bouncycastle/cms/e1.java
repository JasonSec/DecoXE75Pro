package org.bouncycastle.cms;

import org.bouncycastle.asn1.cms.c0;
import org.bouncycastle.asn1.cms.f0;
import org.bouncycastle.asn1.cms.h0;
import org.bouncycastle.asn1.cms.o0;
import org.bouncycastle.asn1.cryptopro.a;
import org.bouncycastle.asn1.cryptopro.i;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.operator.q;

public abstract class e1 implements w1 {

    /* renamed from: a  reason: collision with root package name */
    private y f21874a;

    /* renamed from: b  reason: collision with root package name */
    private y f21875b;

    /* renamed from: c  reason: collision with root package name */
    private c1 f21876c;

    protected e1(y yVar, c1 c1Var, y yVar2) {
        this.f21876c = c1Var;
        this.f21874a = yVar;
        this.f21875b = yVar2;
    }

    public o0 a(q qVar) throws CMSException {
        f0 f0Var = new f0(b(this.f21876c));
        b bVar = (t0.n(this.f21875b.d0()) || this.f21875b.T(s.X7)) ? new b(this.f21875b, d2.f96091b) : t0.q(this.f21874a) ? new b(this.f21875b, new i(a.f96030h)) : new b(this.f21875b);
        b bVar2 = new b(this.f21874a, bVar);
        org.bouncycastle.asn1.f0 c10 = c(bVar2, bVar, qVar);
        byte[] d10 = d(bVar2);
        return d10 != null ? new o0(new c0(f0Var, new f2(d10), bVar2, c10)) : new o0(new c0(f0Var, (z) null, bVar2, c10));
    }

    /* access modifiers changed from: protected */
    public h0 b(c1 c1Var) {
        return new h0(c1Var.J(), c1Var.T().Z());
    }

    /* access modifiers changed from: protected */
    public abstract org.bouncycastle.asn1.f0 c(b bVar, b bVar2, q qVar) throws CMSException;

    /* access modifiers changed from: protected */
    public abstract byte[] d(b bVar) throws CMSException;
}
