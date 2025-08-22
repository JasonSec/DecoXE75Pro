package org.bouncycastle.crypto.agreement.jpake;

import java.math.BigInteger;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final BigInteger f34094a;

    /* renamed from: b  reason: collision with root package name */
    private final BigInteger f34095b;

    /* renamed from: c  reason: collision with root package name */
    private final BigInteger f34096c;

    public b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, false);
    }

    b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, boolean z10) {
        g.w(bigInteger, "p");
        g.w(bigInteger2, "q");
        g.w(bigInteger3, "g");
        if (!z10) {
            BigInteger bigInteger4 = g.f34111b;
            if (!bigInteger.subtract(bigInteger4).mod(bigInteger2).equals(g.f34110a)) {
                throw new IllegalArgumentException("p-1 must be evenly divisible by q");
            } else if (bigInteger3.compareTo(BigInteger.valueOf(2)) == -1 || bigInteger3.compareTo(bigInteger.subtract(bigInteger4)) == 1) {
                throw new IllegalArgumentException("g must be in [2, p-1]");
            } else if (!bigInteger3.modPow(bigInteger2, bigInteger).equals(bigInteger4)) {
                throw new IllegalArgumentException("g^q mod p must equal 1");
            } else if (!bigInteger.isProbablePrime(20)) {
                throw new IllegalArgumentException("p must be prime");
            } else if (!bigInteger2.isProbablePrime(20)) {
                throw new IllegalArgumentException("q must be prime");
            }
        }
        this.f34094a = bigInteger;
        this.f34095b = bigInteger2;
        this.f34096c = bigInteger3;
    }

    public BigInteger a() {
        return this.f34096c;
    }

    public BigInteger b() {
        return this.f34094a;
    }

    public BigInteger c() {
        return this.f34095b;
    }
}
