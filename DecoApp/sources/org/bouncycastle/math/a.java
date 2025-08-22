package org.bouncycastle.math;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.s;
import org.xbill.DNS.WKSRecord;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int f99822a = 211;

    /* renamed from: b  reason: collision with root package name */
    private static final BigInteger f99823b = BigInteger.valueOf(1);

    /* renamed from: c  reason: collision with root package name */
    private static final BigInteger f99824c = BigInteger.valueOf(2);

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f99825d = BigInteger.valueOf(3);

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f99826a;

        /* renamed from: b  reason: collision with root package name */
        private BigInteger f99827b;

        private b(boolean z10, BigInteger bigInteger) {
            this.f99826a = z10;
            this.f99827b = bigInteger;
        }

        /* access modifiers changed from: private */
        public static b g() {
            return new b(false, (BigInteger) null);
        }

        /* access modifiers changed from: private */
        public static b h() {
            return new b(true, (BigInteger) null);
        }

        /* access modifiers changed from: private */
        public static b i(BigInteger bigInteger) {
            return new b(true, bigInteger);
        }

        public BigInteger d() {
            return this.f99827b;
        }

        public boolean e() {
            return this.f99826a && this.f99827b == null;
        }

        public boolean f() {
            return this.f99826a;
        }
    }

    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private BigInteger f99828a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f99829b;

        /* renamed from: c  reason: collision with root package name */
        private int f99830c;

        private c(BigInteger bigInteger, byte[] bArr, int i10) {
            this.f99828a = bigInteger;
            this.f99829b = bArr;
            this.f99830c = i10;
        }

        public BigInteger a() {
            return this.f99828a;
        }

        public int b() {
            return this.f99830c;
        }

        public byte[] c() {
            return this.f99829b;
        }
    }

    private static void a(BigInteger bigInteger, String str) {
        if (bigInteger == null || bigInteger.signum() < 1 || bigInteger.bitLength() < 2) {
            throw new IllegalArgumentException("'" + str + "' must be non-null and >= 2");
        }
    }

    public static b b(BigInteger bigInteger, SecureRandom secureRandom, int i10) {
        boolean z10;
        BigInteger bigInteger2;
        a(bigInteger, "candidate");
        if (secureRandom == null) {
            throw new IllegalArgumentException("'random' cannot be null");
        } else if (i10 < 1) {
            throw new IllegalArgumentException("'iterations' must be > 0");
        } else if (bigInteger.bitLength() == 2) {
            return b.g();
        } else {
            if (!bigInteger.testBit(0)) {
                return b.i(f99824c);
            }
            BigInteger subtract = bigInteger.subtract(f99823b);
            BigInteger subtract2 = bigInteger.subtract(f99824c);
            int lowestSetBit = subtract.getLowestSetBit();
            BigInteger shiftRight = subtract.shiftRight(lowestSetBit);
            for (int i11 = 0; i11 < i10; i11++) {
                BigInteger g10 = org.bouncycastle.util.b.g(f99824c, subtract2, secureRandom);
                BigInteger gcd = g10.gcd(bigInteger);
                BigInteger bigInteger3 = f99823b;
                if (gcd.compareTo(bigInteger3) > 0) {
                    return b.i(gcd);
                }
                BigInteger modPow = g10.modPow(shiftRight, bigInteger);
                if (!modPow.equals(bigInteger3) && !modPow.equals(subtract)) {
                    int i12 = 1;
                    while (true) {
                        if (i12 >= lowestSetBit) {
                            z10 = false;
                            bigInteger2 = modPow;
                            break;
                        }
                        bigInteger2 = modPow.modPow(f99824c, bigInteger);
                        if (bigInteger2.equals(subtract)) {
                            z10 = true;
                            break;
                        } else if (bigInteger2.equals(f99823b)) {
                            z10 = false;
                            break;
                        } else {
                            i12++;
                            modPow = bigInteger2;
                        }
                    }
                    if (!z10) {
                        BigInteger bigInteger4 = f99823b;
                        if (!bigInteger2.equals(bigInteger4)) {
                            modPow = bigInteger2.modPow(f99824c, bigInteger);
                            if (modPow.equals(bigInteger4)) {
                                modPow = bigInteger2;
                            }
                        }
                        BigInteger gcd2 = modPow.subtract(bigInteger4).gcd(bigInteger);
                        return gcd2.compareTo(bigInteger4) > 0 ? b.i(gcd2) : b.h();
                    }
                }
            }
            return b.g();
        }
    }

    private static int c(byte[] bArr) {
        int min = Math.min(4, bArr.length);
        int i10 = 0;
        int i11 = 0;
        while (i10 < min) {
            int i12 = i10 + 1;
            i11 |= (bArr[bArr.length - i12] & 255) << (i10 * 8);
            i10 = i12;
        }
        return i11;
    }

    public static c d(s sVar, int i10, byte[] bArr) {
        if (sVar == null) {
            throw new IllegalArgumentException("'hash' cannot be null");
        } else if (i10 < 2) {
            throw new IllegalArgumentException("'length' must be >= 2");
        } else if (bArr != null && bArr.length != 0) {
            return j(sVar, i10, org.bouncycastle.util.a.p(bArr));
        } else {
            throw new IllegalArgumentException("'inputSeed' cannot be null or empty");
        }
    }

    public static boolean e(BigInteger bigInteger) {
        a(bigInteger, "candidate");
        return h(bigInteger);
    }

    private static void f(s sVar, byte[] bArr, byte[] bArr2, int i10) {
        sVar.update(bArr, 0, bArr.length);
        sVar.doFinal(bArr2, i10);
    }

    private static BigInteger g(s sVar, byte[] bArr, int i10) {
        int e10 = sVar.e();
        int i11 = i10 * e10;
        byte[] bArr2 = new byte[i11];
        for (int i12 = 0; i12 < i10; i12++) {
            i11 -= e10;
            f(sVar, bArr, bArr2, i11);
            k(bArr, 1);
        }
        return new BigInteger(1, bArr2);
    }

    private static boolean h(BigInteger bigInteger) {
        int intValue = bigInteger.mod(BigInteger.valueOf((long) 223092870)).intValue();
        if (!(intValue % 2 == 0 || intValue % 3 == 0 || intValue % 5 == 0 || intValue % 7 == 0 || intValue % 11 == 0 || intValue % 13 == 0 || intValue % 17 == 0 || intValue % 19 == 0 || intValue % 23 == 0)) {
            int intValue2 = bigInteger.mod(BigInteger.valueOf((long) 58642669)).intValue();
            if (!(intValue2 % 29 == 0 || intValue2 % 31 == 0 || intValue2 % 37 == 0 || intValue2 % 41 == 0 || intValue2 % 43 == 0)) {
                int intValue3 = bigInteger.mod(BigInteger.valueOf((long) 600662303)).intValue();
                if (!(intValue3 % 47 == 0 || intValue3 % 53 == 0 || intValue3 % 59 == 0 || intValue3 % 61 == 0 || intValue3 % 67 == 0)) {
                    int intValue4 = bigInteger.mod(BigInteger.valueOf((long) 33984931)).intValue();
                    if (!(intValue4 % 71 == 0 || intValue4 % 73 == 0 || intValue4 % 79 == 0 || intValue4 % 83 == 0)) {
                        int intValue5 = bigInteger.mod(BigInteger.valueOf((long) 89809099)).intValue();
                        if (!(intValue5 % 89 == 0 || intValue5 % 97 == 0 || intValue5 % 101 == 0 || intValue5 % 103 == 0)) {
                            int intValue6 = bigInteger.mod(BigInteger.valueOf((long) 167375713)).intValue();
                            if (!(intValue6 % 107 == 0 || intValue6 % 109 == 0 || intValue6 % 113 == 0 || intValue6 % 127 == 0)) {
                                int intValue7 = bigInteger.mod(BigInteger.valueOf((long) 371700317)).intValue();
                                if (!(intValue7 % 131 == 0 || intValue7 % WKSRecord.Service.NETBIOS_NS == 0 || intValue7 % WKSRecord.Service.NETBIOS_SSN == 0 || intValue7 % 149 == 0)) {
                                    int intValue8 = bigInteger.mod(BigInteger.valueOf((long) 645328247)).intValue();
                                    if (!(intValue8 % 151 == 0 || intValue8 % 157 == 0 || intValue8 % 163 == 0 || intValue8 % 167 == 0)) {
                                        int intValue9 = bigInteger.mod(BigInteger.valueOf((long) 1070560157)).intValue();
                                        if (!(intValue9 % 173 == 0 || intValue9 % 179 == 0 || intValue9 % 181 == 0 || intValue9 % 191 == 0)) {
                                            int intValue10 = bigInteger.mod(BigInteger.valueOf((long) 1596463769)).intValue();
                                            return intValue10 % 193 == 0 || intValue10 % 197 == 0 || intValue10 % 199 == 0 || intValue10 % 211 == 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static boolean i(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, BigInteger bigInteger4) {
        BigInteger modPow = bigInteger4.modPow(bigInteger3, bigInteger);
        if (modPow.equals(f99823b) || modPow.equals(bigInteger2)) {
            return true;
        }
        for (int i11 = 1; i11 < i10; i11++) {
            modPow = modPow.modPow(f99824c, bigInteger);
            if (modPow.equals(bigInteger2)) {
                return true;
            }
            if (modPow.equals(f99823b)) {
                return false;
            }
        }
        return false;
    }

    private static c j(s sVar, int i10, byte[] bArr) {
        Object obj;
        s sVar2 = sVar;
        int i11 = i10;
        byte[] bArr2 = bArr;
        int e10 = sVar.e();
        Object obj2 = null;
        int i12 = 1;
        if (i11 < 33) {
            byte[] bArr3 = new byte[e10];
            byte[] bArr4 = new byte[e10];
            int i13 = 0;
            do {
                f(sVar2, bArr2, bArr3, 0);
                k(bArr2, 1);
                f(sVar2, bArr2, bArr4, 0);
                k(bArr2, 1);
                i13++;
                long c10 = ((long) (((c(bArr3) ^ c(bArr4)) & (-1 >>> (32 - i11))) | (1 << (i11 - 1)) | 1)) & 4294967295L;
                if (n(c10)) {
                    return new c(BigInteger.valueOf(c10), bArr2, i13);
                }
            } while (i13 <= i11 * 4);
            throw new IllegalStateException("Too many iterations in Shawe-Taylor Random_Prime Routine");
        }
        c j10 = j(sVar2, (i11 + 3) / 2, bArr2);
        BigInteger a10 = j10.a();
        byte[] c11 = j10.c();
        int b10 = j10.b();
        int i14 = i11 - 1;
        int i15 = (i14 / (e10 * 8)) + 1;
        BigInteger g10 = g(sVar2, c11, i15);
        BigInteger bigInteger = f99823b;
        BigInteger bit = g10.mod(bigInteger.shiftLeft(i14)).setBit(i14);
        BigInteger shiftLeft = a10.shiftLeft(1);
        BigInteger shiftLeft2 = bit.subtract(bigInteger).divide(shiftLeft).add(bigInteger).shiftLeft(1);
        BigInteger add = shiftLeft2.multiply(a10).add(bigInteger);
        int i16 = b10;
        int i17 = 0;
        while (true) {
            if (add.bitLength() > i11) {
                BigInteger bigInteger2 = f99823b;
                shiftLeft2 = bigInteger2.shiftLeft(i14).subtract(bigInteger2).divide(shiftLeft).add(bigInteger2).shiftLeft(i12);
                add = shiftLeft2.multiply(a10).add(bigInteger2);
            }
            i16 += i12;
            if (!h(add)) {
                BigInteger add2 = shiftLeft2.add(BigInteger.valueOf((long) i17));
                BigInteger modPow = g(sVar2, c11, i15).mod(add.subtract(f99825d)).add(f99824c).modPow(add2, add);
                BigInteger bigInteger3 = f99823b;
                if (add.gcd(modPow.subtract(bigInteger3)).equals(bigInteger3) && modPow.modPow(a10, add).equals(bigInteger3)) {
                    return new c(add, c11, i16);
                }
                obj = null;
                shiftLeft2 = add2;
                i17 = 0;
            } else {
                obj = obj2;
                k(c11, i15);
            }
            if (i16 < (i11 * 4) + b10) {
                i17 += 2;
                add = add.add(shiftLeft);
                obj2 = obj;
                i12 = 1;
            } else {
                throw new IllegalStateException("Too many iterations in Shawe-Taylor Random_Prime Routine");
            }
        }
    }

    private static void k(byte[] bArr, int i10) {
        int length = bArr.length;
        while (i10 > 0) {
            length--;
            if (length >= 0) {
                int i11 = i10 + (bArr[length] & 255);
                bArr[length] = (byte) i11;
                i10 = i11 >>> 8;
            } else {
                return;
            }
        }
    }

    public static boolean l(BigInteger bigInteger, SecureRandom secureRandom, int i10) {
        a(bigInteger, "candidate");
        if (secureRandom == null) {
            throw new IllegalArgumentException("'random' cannot be null");
        } else if (i10 < 1) {
            throw new IllegalArgumentException("'iterations' must be > 0");
        } else if (bigInteger.bitLength() == 2) {
            return true;
        } else {
            if (!bigInteger.testBit(0)) {
                return false;
            }
            BigInteger subtract = bigInteger.subtract(f99823b);
            BigInteger subtract2 = bigInteger.subtract(f99824c);
            int lowestSetBit = subtract.getLowestSetBit();
            BigInteger shiftRight = subtract.shiftRight(lowestSetBit);
            for (int i11 = 0; i11 < i10; i11++) {
                if (!i(bigInteger, subtract, shiftRight, lowestSetBit, org.bouncycastle.util.b.g(f99824c, subtract2, secureRandom))) {
                    return false;
                }
            }
            return true;
        }
    }

    public static boolean m(BigInteger bigInteger, BigInteger bigInteger2) {
        a(bigInteger, "candidate");
        a(bigInteger2, "base");
        BigInteger bigInteger3 = f99823b;
        if (bigInteger2.compareTo(bigInteger.subtract(bigInteger3)) >= 0) {
            throw new IllegalArgumentException("'base' must be < ('candidate' - 1)");
        } else if (bigInteger.bitLength() == 2) {
            return true;
        } else {
            BigInteger subtract = bigInteger.subtract(bigInteger3);
            int lowestSetBit = subtract.getLowestSetBit();
            return i(bigInteger, subtract, subtract.shiftRight(lowestSetBit), lowestSetBit, bigInteger2);
        }
    }

    private static boolean n(long j10) {
        if ((j10 >>> 32) == 0) {
            int i10 = (j10 > 5 ? 1 : (j10 == 5 ? 0 : -1));
            if (i10 <= 0) {
                return j10 == 2 || j10 == 3 || i10 == 0;
            }
            if ((1 & j10) == 0 || j10 % 3 == 0 || j10 % 5 == 0) {
                return false;
            }
            long[] jArr = {1, 7, 11, 13, 17, 19, 23, 29};
            long j11 = 0;
            int i11 = 1;
            while (true) {
                if (i11 >= 8) {
                    j11 += 30;
                    if (j11 * j11 >= j10) {
                        return true;
                    }
                    i11 = 0;
                } else if (j10 % (jArr[i11] + j11) == 0) {
                    return j10 < 30;
                } else {
                    i11++;
                }
            }
        } else {
            throw new IllegalArgumentException("Size limit exceeded");
        }
    }
}
