package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.util.j;
import vo.o;

public class s extends n {

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f51140d = BigInteger.valueOf(1);

    /* renamed from: e  reason: collision with root package name */
    private static final BigInteger f51141e = BigInteger.valueOf(2);

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f51142c;

    public s(BigInteger bigInteger, q qVar) {
        super(false, qVar);
        this.f51142c = i(bigInteger, qVar);
    }

    private static int h(BigInteger bigInteger, BigInteger bigInteger2) {
        int bitLength = bigInteger2.bitLength();
        int[] T = o.T(bitLength, bigInteger);
        int[] T2 = o.T(bitLength, bigInteger2);
        int length = T2.length;
        int i10 = 0;
        while (true) {
            int i11 = T[0];
            if (i11 == 0) {
                o.y0(length, T, 0);
            } else {
                int b10 = j.b(i11);
                if (b10 > 0) {
                    o.u0(length, T, b10, 0);
                    int i12 = T2[0];
                    i10 ^= (b10 << 1) & (i12 ^ (i12 >>> 1));
                }
                int w10 = o.w(length, T, T2);
                if (w10 == 0) {
                    break;
                }
                if (w10 < 0) {
                    i10 ^= T[0] & T2[0];
                    int[] iArr = T2;
                    T2 = T;
                    T = iArr;
                }
                while (true) {
                    int i13 = length - 1;
                    if (T[i13] != 0) {
                        break;
                    }
                    length = i13;
                }
                o.P0(length, T, T2, T);
            }
        }
        if (o.c0(length, T2)) {
            return 1 - (i10 & 2);
        }
        return 0;
    }

    private BigInteger i(BigInteger bigInteger, q qVar) {
        if (bigInteger != null) {
            BigInteger f10 = qVar.f();
            BigInteger bigInteger2 = f51141e;
            if (bigInteger.compareTo(bigInteger2) < 0 || bigInteger.compareTo(f10.subtract(bigInteger2)) > 0) {
                throw new IllegalArgumentException("invalid DH public key");
            }
            BigInteger g10 = qVar.g();
            if (g10 == null) {
                return bigInteger;
            }
            if (!f10.testBit(0) || f10.bitLength() - 1 != g10.bitLength() || !f10.shiftRight(1).equals(g10)) {
                if (f51140d.equals(bigInteger.modPow(g10, f10))) {
                    return bigInteger;
                }
            } else if (1 == h(bigInteger, f10)) {
                return bigInteger;
            }
            throw new IllegalArgumentException("Y value does not appear to be in correct group");
        }
        throw new NullPointerException("y value cannot be null");
    }

    public boolean equals(Object obj) {
        return (obj instanceof s) && ((s) obj).g().equals(this.f51142c) && super.equals(obj);
    }

    public BigInteger g() {
        return this.f51142c;
    }

    public int hashCode() {
        return this.f51142c.hashCode() ^ super.hashCode();
    }
}
