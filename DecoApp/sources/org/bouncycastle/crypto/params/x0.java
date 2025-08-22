package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class x0 extends u0 {

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f51173c;

    public x0(BigInteger bigInteger, v0 v0Var) {
        super(false, v0Var);
        this.f51173c = bigInteger;
    }

    public boolean equals(Object obj) {
        return (obj instanceof x0) && ((x0) obj).g().equals(this.f51173c) && super.equals(obj);
    }

    public BigInteger g() {
        return this.f51173c;
    }

    public int hashCode() {
        return this.f51173c.hashCode() ^ super.hashCode();
    }
}
