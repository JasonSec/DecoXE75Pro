package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class z extends w {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f96905a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f96906b;

    public z(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f96905a = bigInteger;
        this.f96906b = bigInteger2;
    }

    private z(f0 f0Var) {
        if (f0Var.size() == 2) {
            Enumeration d02 = f0Var.d0();
            this.f96905a = t.Z(d02.nextElement()).b0();
            this.f96906b = t.Z(d02.nextElement()).b0();
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public static z J(Object obj) {
        if (obj instanceof z) {
            return (z) obj;
        }
        if (obj != null) {
            return new z(f0.a0(obj));
        }
        return null;
    }

    public static z K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public BigInteger L() {
        return this.f96905a;
    }

    public BigInteger Q() {
        return this.f96906b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(new t(L()));
        iVar.a(new t(Q()));
        return new j2(iVar);
    }
}
