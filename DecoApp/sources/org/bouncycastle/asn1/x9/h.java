package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.u1;
import org.bouncycastle.asn1.w;

public class h extends w {

    /* renamed from: a  reason: collision with root package name */
    private d f97721a;

    /* renamed from: b  reason: collision with root package name */
    private t f97722b;

    private h(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f97721a = d.b0(f0Var.c0(0));
            this.f97722b = t.Z(f0Var.c0(1));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + f0Var.size());
    }

    public h(u1 u1Var, t tVar) {
        if (u1Var == null) {
            throw new IllegalArgumentException("'seed' cannot be null");
        } else if (tVar != null) {
            this.f97721a = u1Var;
            this.f97722b = tVar;
        } else {
            throw new IllegalArgumentException("'pgenCounter' cannot be null");
        }
    }

    public h(byte[] bArr, int i10) {
        if (bArr != null) {
            this.f97721a = new u1(bArr);
            this.f97722b = new t((long) i10);
            return;
        }
        throw new IllegalArgumentException("'seed' cannot be null");
    }

    public static h J(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(f0.a0(obj));
        }
        return null;
    }

    public static h K(n0 n0Var, boolean z10) {
        return J(f0.b0(n0Var, z10));
    }

    public BigInteger L() {
        return this.f97722b.b0();
    }

    public byte[] Q() {
        return this.f97721a.Z();
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f97721a);
        iVar.a(this.f97722b);
        return new j2(iVar);
    }
}
