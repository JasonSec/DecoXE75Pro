package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.params.d2;
import org.bouncycastle.crypto.params.e2;
import org.bouncycastle.crypto.params.f2;
import org.bouncycastle.crypto.y;
import org.bouncycastle.math.a;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.util.b;

public class m0 implements d {

    /* renamed from: h  reason: collision with root package name */
    private static final BigInteger f50429h = BigInteger.valueOf(1);

    /* renamed from: g  reason: collision with root package name */
    private d2 f50430g;

    private static int d(int i10, int i11) {
        if (i10 >= 1536) {
            if (i11 <= 100) {
                return 3;
            }
            if (i11 <= 128) {
                return 4;
            }
            return 4 + (((i11 - 128) + 1) / 2);
        } else if (i10 >= 1024) {
            if (i11 <= 100) {
                return 4;
            }
            if (i11 <= 112) {
                return 5;
            }
            return (((i11 - 112) + 1) / 2) + 5;
        } else if (i10 >= 512) {
            if (i11 <= 80) {
                return 5;
            }
            if (i11 <= 100) {
                return 7;
            }
            return 7 + (((i11 - 100) + 1) / 2);
        } else if (i11 <= 80) {
            return 40;
        } else {
            return 40 + (((i11 - 80) + 1) / 2);
        }
    }

    public void a(y yVar) {
        this.f50430g = (d2) yVar;
    }

    public c b() {
        BigInteger c10;
        BigInteger c11;
        BigInteger multiply;
        BigInteger bigInteger;
        m0 m0Var = this;
        int b10 = m0Var.f50430g.b();
        int i10 = (b10 + 1) / 2;
        int i11 = b10 - i10;
        int i12 = b10 / 2;
        int i13 = i12 - 100;
        int i14 = b10 / 3;
        if (i13 < i14) {
            i13 = i14;
        }
        int i15 = b10 >> 2;
        BigInteger pow = BigInteger.valueOf(2).pow(i12);
        BigInteger bigInteger2 = f50429h;
        BigInteger shiftLeft = bigInteger2.shiftLeft(b10 - 1);
        BigInteger shiftLeft2 = bigInteger2.shiftLeft(i13);
        c cVar = null;
        boolean z10 = false;
        while (!z10) {
            BigInteger d10 = m0Var.f50430g.d();
            do {
                c10 = m0Var.c(i10, d10, shiftLeft);
                while (true) {
                    c11 = m0Var.c(i11, d10, shiftLeft);
                    BigInteger abs = c11.subtract(c10).abs();
                    if (abs.bitLength() >= i13 && abs.compareTo(shiftLeft2) > 0) {
                        multiply = c10.multiply(c11);
                        if (multiply.bitLength() == b10) {
                            break;
                        }
                        c10 = c10.max(c11);
                    } else {
                        m0Var = this;
                        b10 = b10;
                    }
                }
            } while (b0.i(multiply) < i15);
            if (c10.compareTo(c11) < 0) {
                bigInteger = c10;
                c10 = c11;
            } else {
                bigInteger = c11;
            }
            BigInteger bigInteger3 = f50429h;
            BigInteger subtract = c10.subtract(bigInteger3);
            BigInteger subtract2 = bigInteger.subtract(bigInteger3);
            int i16 = b10;
            BigInteger modInverse = d10.modInverse(subtract.divide(subtract.gcd(subtract2)).multiply(subtract2));
            if (modInverse.compareTo(pow) <= 0) {
                m0Var = this;
                b10 = i16;
            } else {
                BigInteger remainder = modInverse.remainder(subtract);
                BigInteger remainder2 = modInverse.remainder(subtract2);
                BigInteger n10 = b.n(c10, bigInteger);
                e2 e2Var = new e2(false, multiply, d10);
                f2 f2Var = r13;
                f2 f2Var2 = new f2(multiply, d10, modInverse, c10, bigInteger, remainder, remainder2, n10);
                cVar = new c((org.bouncycastle.crypto.params.c) e2Var, (org.bouncycastle.crypto.params.c) f2Var);
                z10 = true;
                b10 = i16;
                m0Var = this;
            }
        }
        return cVar;
    }

    /* access modifiers changed from: protected */
    public BigInteger c(int i10, BigInteger bigInteger, BigInteger bigInteger2) {
        for (int i11 = 0; i11 != i10 * 5; i11++) {
            BigInteger h10 = b.h(i10, 1, this.f50430g.a());
            BigInteger mod = h10.mod(bigInteger);
            BigInteger bigInteger3 = f50429h;
            if (!mod.equals(bigInteger3) && h10.multiply(h10).compareTo(bigInteger2) >= 0 && e(h10) && bigInteger.gcd(h10.subtract(bigInteger3)).equals(bigInteger3)) {
                return h10;
            }
        }
        throw new IllegalStateException("unable to generate prime number for RSA key");
    }

    /* access modifiers changed from: protected */
    public boolean e(BigInteger bigInteger) {
        return !a.e(bigInteger) && a.l(bigInteger, this.f50430g.a(), d(bigInteger.bitLength(), this.f50430g.c()));
    }
}
