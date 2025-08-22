package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.params.h;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.util.b;

public class e {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final BigInteger f50387d = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private int f50388a;

    /* renamed from: b  reason: collision with root package name */
    private int f50389b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f50390c;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final BigInteger f50391a = BigInteger.valueOf(2);

        private a() {
        }

        static BigInteger[] a(int i10, int i11, SecureRandom secureRandom) {
            BigInteger h10;
            BigInteger add;
            int i12 = i10 - 1;
            while (true) {
                h10 = b.h(i12, 2, secureRandom);
                add = h10.shiftLeft(1).add(e.f50387d);
                if (!add.isProbablePrime(i11) || (i11 > 2 && !h10.isProbablePrime(i11))) {
                }
            }
            return new BigInteger[]{add, h10};
        }

        static BigInteger b(BigInteger bigInteger, SecureRandom secureRandom) {
            BigInteger modPow;
            BigInteger subtract = bigInteger.subtract(f50391a);
            do {
                BigInteger bigInteger2 = f50391a;
                modPow = b.g(bigInteger2, subtract, secureRandom).modPow(bigInteger2, bigInteger);
            } while (modPow.equals(e.f50387d));
            return modPow;
        }
    }

    public h b() {
        BigInteger b10;
        BigInteger bigInteger = a.a(this.f50388a, this.f50389b, this.f50390c)[1];
        BigInteger b11 = a.b(bigInteger, this.f50390c);
        do {
            b10 = a.b(bigInteger, this.f50390c);
        } while (b11.equals(b10));
        return new h(bigInteger, b11, b10, new e0());
    }

    public h c(q qVar) {
        BigInteger b10;
        BigInteger f10 = qVar.f();
        BigInteger b11 = qVar.b();
        do {
            b10 = a.b(f10, this.f50390c);
        } while (b11.equals(b10));
        return new h(f10, b11, b10, new e0());
    }

    public void d(int i10, int i11, SecureRandom secureRandom) {
        this.f50388a = i10;
        this.f50389b = i11;
        this.f50390c = secureRandom;
    }
}
