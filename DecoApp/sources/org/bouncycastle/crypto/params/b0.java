package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class b0 extends x {

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f50969d = BigInteger.valueOf(1);

    /* renamed from: e  reason: collision with root package name */
    private static final BigInteger f50970e = BigInteger.valueOf(2);

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f50971c;

    public b0(BigInteger bigInteger, z zVar) {
        super(false, zVar);
        this.f50971c = h(bigInteger, zVar);
    }

    private BigInteger h(BigInteger bigInteger, z zVar) {
        if (zVar == null) {
            return bigInteger;
        }
        BigInteger bigInteger2 = f50970e;
        if (bigInteger2.compareTo(bigInteger) <= 0 && zVar.b().subtract(bigInteger2).compareTo(bigInteger) >= 0 && f50969d.equals(bigInteger.modPow(zVar.c(), zVar.b()))) {
            return bigInteger;
        }
        throw new IllegalArgumentException("y value does not appear to be in correct group");
    }

    public BigInteger g() {
        return this.f50971c;
    }
}
