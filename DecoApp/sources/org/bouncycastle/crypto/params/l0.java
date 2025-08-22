package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class l0 extends j0 {

    /* renamed from: c  reason: collision with root package name */
    private final BigInteger f51081c;

    public l0(BigInteger bigInteger, g0 g0Var) {
        super(true, g0Var);
        this.f51081c = g0Var.g(bigInteger);
    }

    public BigInteger g() {
        return this.f51081c;
    }
}
