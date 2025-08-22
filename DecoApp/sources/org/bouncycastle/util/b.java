package org.bouncycastle.util;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.o;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final BigInteger f102378a = BigInteger.valueOf(0);

    /* renamed from: b  reason: collision with root package name */
    public static final BigInteger f102379b = BigInteger.valueOf(1);

    /* renamed from: c  reason: collision with root package name */
    public static final BigInteger f102380c = BigInteger.valueOf(2);

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f102381d = BigInteger.valueOf(3);

    /* renamed from: e  reason: collision with root package name */
    private static final int f102382e = 1000;

    /* renamed from: f  reason: collision with root package name */
    private static final BigInteger f102383f = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);

    /* renamed from: g  reason: collision with root package name */
    private static final int f102384g = BigInteger.valueOf(743).bitLength();

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0012, code lost:
        if (r3.length != 1) goto L_0x0016;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(java.math.BigInteger r3, byte[] r4, int r5, int r6) {
        /*
            byte[] r3 = r3.toByteArray()
            int r0 = r3.length
            r1 = 0
            if (r0 != r6) goto L_0x000c
            java.lang.System.arraycopy(r3, r1, r4, r5, r6)
            return
        L_0x000c:
            byte r0 = r3[r1]
            if (r0 != 0) goto L_0x0015
            int r0 = r3.length
            r2 = 1
            if (r0 == r2) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r2 = r1
        L_0x0016:
            int r0 = r3.length
            int r0 = r0 - r2
            if (r0 > r6) goto L_0x0023
            int r6 = r6 - r0
            int r6 = r6 + r5
            org.bouncycastle.util.a.e0(r4, r5, r6, r1)
            java.lang.System.arraycopy(r3, r2, r4, r6, r0)
            return
        L_0x0023:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "standard length exceeded for value"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.util.b.a(java.math.BigInteger, byte[], int, int):void");
    }

    public static byte[] b(int i10, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i10) {
            return byteArray;
        }
        int i11 = 0;
        if (byteArray[0] == 0 && byteArray.length != 1) {
            i11 = 1;
        }
        int length = byteArray.length - i11;
        if (length <= i10) {
            byte[] bArr = new byte[i10];
            System.arraycopy(byteArray, i11, bArr, i10 - length, length);
            return bArr;
        }
        throw new IllegalArgumentException("standard length exceeded for value");
    }

    public static byte[] c(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] != 0 || byteArray.length == 1) {
            return byteArray;
        }
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 1, bArr, 0, length);
        return bArr;
    }

    public static byte d(BigInteger bigInteger) {
        if (bigInteger.bitLength() <= 7) {
            return bigInteger.byteValue();
        }
        throw new ArithmeticException("BigInteger out of int range");
    }

    private static byte[] e(int i10, SecureRandom secureRandom) throws IllegalArgumentException {
        if (i10 >= 1) {
            int i11 = (i10 + 7) / 8;
            byte[] bArr = new byte[i11];
            secureRandom.nextBytes(bArr);
            bArr[0] = (byte) (bArr[0] & ((byte) (255 >>> ((i11 * 8) - i10))));
            return bArr;
        }
        throw new IllegalArgumentException("bitLength must be at least 1");
    }

    public static BigInteger f(int i10, SecureRandom secureRandom) {
        return new BigInteger(1, e(i10, secureRandom));
    }

    public static BigInteger g(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger f10;
        int compareTo = bigInteger.compareTo(bigInteger2);
        if (compareTo < 0) {
            if (bigInteger.bitLength() > bigInteger2.bitLength() / 2) {
                f10 = g(f102378a, bigInteger2.subtract(bigInteger), secureRandom);
            } else {
                for (int i10 = 0; i10 < 1000; i10++) {
                    BigInteger f11 = f(bigInteger2.bitLength(), secureRandom);
                    if (f11.compareTo(bigInteger) >= 0 && f11.compareTo(bigInteger2) <= 0) {
                        return f11;
                    }
                }
                f10 = f(bigInteger2.subtract(bigInteger).bitLength() - 1, secureRandom);
            }
            return f10.add(bigInteger);
        } else if (compareTo <= 0) {
            return bigInteger;
        } else {
            throw new IllegalArgumentException("'min' may not be greater than 'max'");
        }
    }

    public static BigInteger h(int i10, int i11, SecureRandom secureRandom) {
        BigInteger bigInteger;
        if (i10 < 2) {
            throw new IllegalArgumentException("bitLength < 2");
        } else if (i10 == 2) {
            return secureRandom.nextInt() < 0 ? f102380c : f102381d;
        } else {
            do {
                byte[] e10 = e(i10, secureRandom);
                e10[0] = (byte) (((byte) (1 << (7 - ((e10.length * 8) - i10)))) | e10[0]);
                int length = e10.length - 1;
                e10[length] = (byte) (e10[length] | 1);
                bigInteger = new BigInteger(1, e10);
                if (i10 > f102384g) {
                    while (!bigInteger.gcd(f102383f).equals(f102379b)) {
                        bigInteger = bigInteger.add(f102380c);
                    }
                }
            } while (!bigInteger.isProbablePrime(i11));
            return bigInteger;
        }
    }

    public static BigInteger i(byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    public static BigInteger j(byte[] bArr, int i10, int i11) {
        if (!(i10 == 0 && i11 == bArr.length)) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            bArr = bArr2;
        }
        return new BigInteger(1, bArr);
    }

    public static int k(BigInteger bigInteger) {
        if (bigInteger.equals(f102378a)) {
            return 1;
        }
        return (bigInteger.bitLength() + 7) / 8;
    }

    public static int l(BigInteger bigInteger) {
        if (bigInteger.bitLength() <= 31) {
            return bigInteger.intValue();
        }
        throw new ArithmeticException("BigInteger out of int range");
    }

    public static long m(BigInteger bigInteger) {
        if (bigInteger.bitLength() <= 63) {
            return bigInteger.longValue();
        }
        throw new ArithmeticException("BigInteger out of long range");
    }

    public static BigInteger n(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        } else if (bigInteger.signum() == 1) {
            if (bigInteger2.signum() < 0 || bigInteger2.compareTo(bigInteger) >= 0) {
                bigInteger2 = bigInteger2.mod(bigInteger);
            }
            int bitLength = bigInteger.bitLength();
            int[] T = o.T(bitLength, bigInteger);
            int[] T2 = o.T(bitLength, bigInteger2);
            int length = T.length;
            int[] D = o.D(length);
            if (c.l(T, T2, D) != 0) {
                return o.g1(length, D);
            }
            throw new ArithmeticException("BigInteger not invertible.");
        } else {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
    }

    public static BigInteger o(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        } else if (bigInteger.signum() == 1) {
            BigInteger bigInteger3 = f102379b;
            if (bigInteger.equals(bigInteger3)) {
                return f102378a;
            }
            if (bigInteger2.signum() < 0 || bigInteger2.compareTo(bigInteger) >= 0) {
                bigInteger2 = bigInteger2.mod(bigInteger);
            }
            if (bigInteger2.equals(bigInteger3)) {
                return bigInteger3;
            }
            int bitLength = bigInteger.bitLength();
            int[] T = o.T(bitLength, bigInteger);
            int[] T2 = o.T(bitLength, bigInteger2);
            int length = T.length;
            int[] D = o.D(length);
            if (c.m(T, T2, D)) {
                return o.g1(length, D);
            }
            throw new ArithmeticException("BigInteger not invertible.");
        } else {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
    }

    public static short p(BigInteger bigInteger) {
        if (bigInteger.bitLength() <= 15) {
            return bigInteger.shortValue();
        }
        throw new ArithmeticException("BigInteger out of int range");
    }
}
