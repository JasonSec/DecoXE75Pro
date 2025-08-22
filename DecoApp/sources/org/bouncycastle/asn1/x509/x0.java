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

public class x0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f97624a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f97625b;

    public x0(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f97624a = bigInteger;
        this.f97625b = bigInteger2;
    }

    public x0(f0 f0Var) {
        if (f0Var.size() == 2) {
            Enumeration d02 = f0Var.d0();
            this.f97624a = t.Z(d02.nextElement()).b0();
            this.f97625b = t.Z(d02.nextElement()).b0();
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public static x0 J(Object obj) {
        if (obj == null || (obj instanceof x0)) {
            return (x0) obj;
        }
        if (obj instanceof f0) {
            return new x0((f0) obj);
        }
        throw new IllegalArgumentException("Invalid RSAPublicKeyStructure: " + obj.getClass().getName());
    }

    public static x0 K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public BigInteger L() {
        return this.f97624a;
    }

    public BigInteger Q() {
        return this.f97625b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(new t(L()));
        iVar.a(new t(Q()));
        return new j2(iVar);
    }
}
