package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.params.a0;
import org.bouncycastle.crypto.params.w;
import org.bouncycastle.crypto.params.z;
import org.bouncycastle.crypto.y;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.util.b;

public class m implements d {

    /* renamed from: h  reason: collision with root package name */
    private static final BigInteger f50427h = BigInteger.valueOf(1);

    /* renamed from: g  reason: collision with root package name */
    private w f50428g;

    private static BigInteger c(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        return bigInteger2.modPow(bigInteger3, bigInteger);
    }

    private static BigInteger d(BigInteger bigInteger, SecureRandom secureRandom) {
        BigInteger g10;
        int bitLength = bigInteger.bitLength() >>> 2;
        do {
            BigInteger bigInteger2 = f50427h;
            g10 = b.g(bigInteger2, bigInteger.subtract(bigInteger2), secureRandom);
        } while (b0.i(g10) < bitLength);
        return g10;
    }

    public void a(y yVar) {
        this.f50428g = (w) yVar;
    }

    public c b() {
        z c10 = this.f50428g.c();
        BigInteger d10 = d(c10.c(), this.f50428g.a());
        return new c((org.bouncycastle.crypto.params.c) new org.bouncycastle.crypto.params.b0(c(c10.b(), c10.a(), d10), c10), (org.bouncycastle.crypto.params.c) new a0(d10, c10));
    }
}
