package org.bouncycastle.cert;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.x509.c0;
import org.bouncycastle.asn1.x509.d1;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.x509.z;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private d1.b f97918a;

    /* renamed from: b  reason: collision with root package name */
    private c0 f97919b;

    d(d1.b bVar, boolean z10, c0 c0Var) {
        y L;
        this.f97918a = bVar;
        this.f97919b = c0Var;
        if (z10 && bVar.S() && (L = bVar.J().L(y.f97639q)) != null) {
            this.f97919b = c0.L(L.T());
        }
    }

    public c0 a() {
        return this.f97919b;
    }

    public Set b() {
        return c.m(this.f97918a.J());
    }

    public y c(org.bouncycastle.asn1.y yVar) {
        z J = this.f97918a.J();
        if (J != null) {
            return J.L(yVar);
        }
        return null;
    }

    public List d() {
        return c.n(this.f97918a.J());
    }

    public z e() {
        return this.f97918a.J();
    }

    public Set f() {
        return c.o(this.f97918a.J());
    }

    public Date g() {
        return this.f97918a.L().J();
    }

    public BigInteger h() {
        return this.f97918a.Q().c0();
    }

    public boolean i() {
        return this.f97918a.S();
    }
}
