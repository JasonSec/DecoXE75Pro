package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class d1 extends a1 {

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f50989c;

    public d1(BigInteger bigInteger, b1 b1Var) {
        super(false, b1Var);
        this.f50989c = bigInteger;
    }

    public BigInteger g() {
        return this.f50989c;
    }
}
