package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.util.p;

public class e2 extends c {

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f50999d = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);

    /* renamed from: e  reason: collision with root package name */
    private static final BigInteger f51000e = BigInteger.valueOf(1);

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f51001b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f51002c;

    public e2(boolean z10, BigInteger bigInteger, BigInteger bigInteger2) {
        super(z10);
        if (z10 || (bigInteger2.intValue() & 1) != 0) {
            this.f51001b = h(bigInteger);
            this.f51002c = bigInteger2;
            return;
        }
        throw new IllegalArgumentException("RSA publicExponent is even");
    }

    private BigInteger h(BigInteger bigInteger) {
        if ((bigInteger.intValue() & 1) == 0) {
            throw new IllegalArgumentException("RSA modulus is even");
        } else if (p.d("org.bouncycastle.rsa.allow_unsafe_mod") || bigInteger.gcd(f50999d).equals(f51000e)) {
            return bigInteger;
        } else {
            throw new IllegalArgumentException("RSA modulus has a small prime factor");
        }
    }

    public BigInteger f() {
        return this.f51002c;
    }

    public BigInteger g() {
        return this.f51001b;
    }
}
