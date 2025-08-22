package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.util.b;

class l {

    /* renamed from: a  reason: collision with root package name */
    private static final BigInteger f50421a = BigInteger.valueOf(1);

    /* renamed from: b  reason: collision with root package name */
    private static final BigInteger f50422b = BigInteger.valueOf(2);

    l() {
    }

    static BigInteger[] a(int i10, int i11, SecureRandom secureRandom) {
        int i12 = i10 - 1;
        int i13 = i10 >>> 2;
        while (true) {
            BigInteger h10 = b.h(i12, 2, secureRandom);
            BigInteger add = h10.shiftLeft(1).add(f50421a);
            if (add.isProbablePrime(i11) && ((i11 <= 2 || h10.isProbablePrime(i11 - 2)) && b0.i(add) >= i13)) {
                return new BigInteger[]{add, h10};
            }
        }
    }

    static BigInteger b(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger modPow;
        BigInteger subtract = bigInteger.subtract(f50422b);
        do {
            BigInteger bigInteger3 = f50422b;
            modPow = b.g(bigInteger3, subtract, secureRandom).modPow(bigInteger3, bigInteger);
        } while (modPow.equals(f50421a));
        return modPow;
    }
}
