package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class r0 extends w {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f97502a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f97503b;

    public r0(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f97502a = bigInteger;
        this.f97503b = bigInteger2;
    }

    private r0(f0 f0Var) {
        for (int i10 = 0; i10 != f0Var.size(); i10++) {
            n0 k02 = n0.k0(f0Var.c0(i10));
            if (k02.n() == 0) {
                this.f97502a = t.a0(k02, false).c0();
            } else if (k02.n() == 1) {
                this.f97503b = t.a0(k02, false).c0();
            } else {
                throw new IllegalArgumentException("Unknown tag encountered.");
            }
        }
    }

    public static r0 J(z zVar) {
        return L(z.W(zVar, y.f97645w));
    }

    public static r0 L(Object obj) {
        if (obj instanceof r0) {
            return (r0) obj;
        }
        if (obj != null) {
            return new r0(f0.a0(obj));
        }
        return null;
    }

    public BigInteger K() {
        return this.f97503b;
    }

    public BigInteger Q() {
        return this.f97502a;
    }

    public c0 o() {
        i iVar = new i(2);
        if (this.f97502a != null) {
            iVar.a(new n2(false, 0, (h) new t(this.f97502a)));
        }
        if (this.f97503b != null) {
            iVar.a(new n2(false, 1, (h) new t(this.f97503b)));
        }
        return new j2(iVar);
    }
}
