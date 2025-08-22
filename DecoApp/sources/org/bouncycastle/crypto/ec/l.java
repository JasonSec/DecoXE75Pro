package org.bouncycastle.crypto.ec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.util.b;

class l {
    l() {
    }

    static BigInteger a(BigInteger bigInteger, SecureRandom secureRandom) {
        int bitLength = bigInteger.bitLength();
        while (true) {
            BigInteger f10 = b.f(bitLength, secureRandom);
            if (!f10.equals(d.f100194a) && f10.compareTo(bigInteger) < 0) {
                return f10;
            }
        }
    }
}
