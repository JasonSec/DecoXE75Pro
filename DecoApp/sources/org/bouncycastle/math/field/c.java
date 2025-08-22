package org.bouncycastle.math.field;

import java.math.BigInteger;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    static final b f100417a = new h(BigInteger.valueOf(2));

    /* renamed from: b  reason: collision with root package name */
    static final b f100418b = new h(BigInteger.valueOf(3));

    public static g a(int[] iArr) {
        if (iArr[0] == 0) {
            int i10 = 1;
            while (i10 < iArr.length) {
                if (iArr[i10] > iArr[i10 - 1]) {
                    i10++;
                } else {
                    throw new IllegalArgumentException("Polynomial exponents must be monotonically increasing");
                }
            }
            return new e(f100417a, new d(iArr));
        }
        throw new IllegalArgumentException("Irreducible polynomials in GF(2) must have constant term");
    }

    public static b b(BigInteger bigInteger) {
        int bitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || bitLength < 2) {
            throw new IllegalArgumentException("'characteristic' must be >= 2");
        }
        if (bitLength < 3) {
            int intValue = bigInteger.intValue();
            if (intValue == 2) {
                return f100417a;
            }
            if (intValue == 3) {
                return f100418b;
            }
        }
        return new h(bigInteger);
    }
}
