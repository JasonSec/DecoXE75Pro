package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class d2 extends y {

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f50990c;

    /* renamed from: d  reason: collision with root package name */
    private int f50991d;

    public d2(BigInteger bigInteger, SecureRandom secureRandom, int i10, int i11) {
        super(secureRandom, i10);
        if (i10 < 12) {
            throw new IllegalArgumentException("key strength too small");
        } else if (bigInteger.testBit(0)) {
            this.f50990c = bigInteger;
            this.f50991d = i11;
        } else {
            throw new IllegalArgumentException("public exponent cannot be even");
        }
    }

    public int c() {
        return this.f50991d;
    }

    public BigInteger d() {
        return this.f50990c;
    }
}
