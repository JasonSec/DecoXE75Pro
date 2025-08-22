package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;

public class b extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f97708a;

    public b(BigInteger bigInteger) {
        if (bigInteger != null) {
            this.f97708a = new t(bigInteger);
            return;
        }
        throw new IllegalArgumentException("'y' cannot be null");
    }

    private b(t tVar) {
        if (tVar != null) {
            this.f97708a = tVar;
            return;
        }
        throw new IllegalArgumentException("'y' cannot be null");
    }

    public static b J(Object obj) {
        if (obj == null || (obj instanceof b)) {
            return (b) obj;
        }
        if (obj instanceof t) {
            return new b((t) obj);
        }
        throw new IllegalArgumentException("Invalid DHPublicKey: " + obj.getClass().getName());
    }

    public static b K(n0 n0Var, boolean z10) {
        return J(t.a0(n0Var, z10));
    }

    public BigInteger L() {
        return this.f97708a.b0();
    }

    public c0 o() {
        return this.f97708a;
    }
}
