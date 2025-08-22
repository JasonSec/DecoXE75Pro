package org.bouncycastle.asn1.cmp;

import gn.c;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.x509.p;

public class k0 {

    /* renamed from: a  reason: collision with root package name */
    private i f95739a = new i();

    /* renamed from: b  reason: collision with root package name */
    private i f95740b = new i();

    /* renamed from: c  reason: collision with root package name */
    private i f95741c = new i();

    public k0 a(b0 b0Var) {
        this.f95739a.a(b0Var);
        return this;
    }

    public k0 b(b0 b0Var, c cVar) {
        if (this.f95739a.i() == this.f95740b.i()) {
            this.f95739a.a(b0Var);
            this.f95740b.a(cVar);
            return this;
        }
        throw new IllegalStateException("status and revCerts sequence must be in common order");
    }

    public k0 c(p pVar) {
        this.f95741c.a(pVar);
        return this;
    }

    public j0 d() {
        i iVar = new i(3);
        iVar.a(new j2(this.f95739a));
        if (this.f95740b.i() != 0) {
            iVar.a(new n2(true, 0, (h) new j2(this.f95740b)));
        }
        if (this.f95741c.i() != 0) {
            iVar.a(new n2(true, 1, (h) new j2(this.f95741c)));
        }
        return j0.L(new j2(iVar));
    }
}
