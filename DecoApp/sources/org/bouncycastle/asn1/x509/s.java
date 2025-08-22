package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class s extends w {

    /* renamed from: a  reason: collision with root package name */
    t f97508a;

    /* renamed from: b  reason: collision with root package name */
    t f97509b;

    /* renamed from: c  reason: collision with root package name */
    t f97510c;

    public s(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f97508a = new t(bigInteger);
        this.f97509b = new t(bigInteger2);
        this.f97510c = new t(bigInteger3);
    }

    private s(f0 f0Var) {
        if (f0Var.size() == 3) {
            Enumeration d02 = f0Var.d0();
            this.f97508a = t.Z(d02.nextElement());
            this.f97509b = t.Z(d02.nextElement());
            this.f97510c = t.Z(d02.nextElement());
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public static s K(Object obj) {
        if (obj instanceof s) {
            return (s) obj;
        }
        if (obj != null) {
            return new s(f0.a0(obj));
        }
        return null;
    }

    public static s L(n0 n0Var, boolean z10) {
        return K(f0.b0(n0Var, z10));
    }

    public BigInteger J() {
        return this.f97510c.b0();
    }

    public BigInteger Q() {
        return this.f97508a.b0();
    }

    public BigInteger S() {
        return this.f97509b.b0();
    }

    public c0 o() {
        i iVar = new i(3);
        iVar.a(this.f97508a);
        iVar.a(this.f97509b);
        iVar.a(this.f97510c);
        return new j2(iVar);
    }
}
