package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class c1 extends a1 {

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f50982c;

    public c1(BigInteger bigInteger, b1 b1Var) {
        super(true, b1Var);
        this.f50982c = bigInteger;
    }

    public BigInteger g() {
        return this.f50982c;
    }
}
