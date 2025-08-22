package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.util.b;

class i {

    /* renamed from: a  reason: collision with root package name */
    static final i f50408a = new i();

    /* renamed from: b  reason: collision with root package name */
    private static final BigInteger f50409b = BigInteger.valueOf(1);

    /* renamed from: c  reason: collision with root package name */
    private static final BigInteger f50410c = BigInteger.valueOf(2);

    private i() {
    }

    /* access modifiers changed from: package-private */
    public BigInteger a(q qVar, SecureRandom secureRandom) {
        BigInteger g10;
        BigInteger bit;
        int d10 = qVar.d();
        if (d10 != 0) {
            int i10 = d10 >>> 2;
            do {
                bit = b.f(d10, secureRandom).setBit(d10 - 1);
            } while (b0.i(bit) < i10);
            return bit;
        }
        BigInteger bigInteger = f50410c;
        int e10 = qVar.e();
        BigInteger shiftLeft = e10 != 0 ? f50409b.shiftLeft(e10 - 1) : bigInteger;
        BigInteger g11 = qVar.g();
        if (g11 == null) {
            g11 = qVar.f();
        }
        BigInteger subtract = g11.subtract(bigInteger);
        int bitLength = subtract.bitLength() >>> 2;
        do {
            g10 = b.g(shiftLeft, subtract, secureRandom);
        } while (b0.i(g10) < bitLength);
        return g10;
    }

    /* access modifiers changed from: package-private */
    public BigInteger b(q qVar, BigInteger bigInteger) {
        return qVar.b().modPow(bigInteger, qVar.f());
    }
}
