package org.bouncycastle.asn1.cmc;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x509.b0;

public class u extends w {

    /* renamed from: a  reason: collision with root package name */
    private final b0 f95635a;

    /* renamed from: b  reason: collision with root package name */
    private final BigInteger f95636b;

    private u(f0 f0Var) {
        if (f0Var.size() == 2) {
            this.f95635a = b0.K(f0Var.c0(0));
            this.f95636b = t.Z(f0Var.c0(1)).c0();
            return;
        }
        throw new IllegalArgumentException("incorrect sequence size");
    }

    public u(b0 b0Var, BigInteger bigInteger) {
        this.f95635a = b0Var;
        this.f95636b = bigInteger;
    }

    public static u J(Object obj) {
        if (obj instanceof u) {
            return (u) obj;
        }
        if (obj != null) {
            return new u(f0.a0(obj));
        }
        return null;
    }

    public b0 K() {
        return this.f95635a;
    }

    public BigInteger L() {
        return this.f95636b;
    }

    public c0 o() {
        i iVar = new i(2);
        iVar.a(this.f95635a);
        iVar.a(new t(this.f95636b));
        return new j2(iVar);
    }
}
