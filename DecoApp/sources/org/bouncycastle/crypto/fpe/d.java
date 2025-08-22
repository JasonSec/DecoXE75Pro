package org.bouncycastle.crypto.fpe;

import java.math.BigInteger;
import kotlin.z0;
import org.bouncycastle.crypto.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.b;
import org.bouncycastle.util.o;

class d {

    /* renamed from: a  reason: collision with root package name */
    static final String f50298a = "org.bouncycastle.fpe.disable";

    /* renamed from: b  reason: collision with root package name */
    static final String f50299b = "org.bouncycastle.fpe.disable_ff1";

    /* renamed from: c  reason: collision with root package name */
    protected static final int f50300c = 16;

    /* renamed from: d  reason: collision with root package name */
    protected static final double f50301d = Math.log(2.0d);

    /* renamed from: e  reason: collision with root package name */
    protected static final double f50302e = Math.pow(2.0d, 96.0d);

    d() {
    }

    protected static byte[] A(f fVar, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        return K(m(fVar, i10, bArr, i12, i13, i14, L(bArr2, i11, i14), L(bArr2, i11 + i14, i13)));
    }

    protected static short[] B(f fVar, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        short[] sArr2 = new short[i14];
        short[] sArr3 = new short[i13];
        System.arraycopy(sArr, i11, sArr2, 0, i14);
        System.arraycopy(sArr, i11 + i14, sArr3, 0, i13);
        return m(fVar, i10, bArr, i12, i13, i14, sArr2, sArr3);
    }

    protected static byte[] C(f fVar, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        return K(t(fVar, i10, bArr, i12, i13, i14, L(bArr2, i11, i14), L(bArr2, i11 + i14, i13)));
    }

    protected static short[] D(f fVar, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        int i13 = i12 / 2;
        int i14 = i12 - i13;
        short[] sArr2 = new short[i14];
        short[] sArr3 = new short[i13];
        System.arraycopy(sArr, i11, sArr2, 0, i14);
        System.arraycopy(sArr, i11 + i14, sArr3, 0, i13);
        return t(fVar, i10, bArr, i12, i13, i14, sArr2, sArr3);
    }

    protected static BigInteger E(BigInteger bigInteger, short[] sArr) {
        BigInteger bigInteger2 = b.f102378a;
        for (short s10 : sArr) {
            bigInteger2 = bigInteger2.multiply(bigInteger).add(BigInteger.valueOf((long) (s10 & z0.f92958d)));
        }
        return bigInteger2;
    }

    protected static BigInteger F(byte[] bArr, int i10, int i11) {
        return new BigInteger(1, a.W(bArr, i10, i11 + i10));
    }

    protected static byte[] G(f fVar, byte[] bArr) {
        if (bArr.length % 16 == 0) {
            int length = bArr.length / 16;
            byte[] bArr2 = new byte[16];
            for (int i10 = 0; i10 < length; i10++) {
                M(bArr, i10 * 16, bArr2, 0, 16);
                fVar.d(bArr2, 0, bArr2, 0);
            }
            return bArr2;
        }
        throw new IllegalArgumentException();
    }

    protected static void H(byte[] bArr) {
        int length = bArr.length / 2;
        int length2 = bArr.length - 1;
        for (int i10 = 0; i10 < length; i10++) {
            byte b10 = bArr[i10];
            int i11 = length2 - i10;
            bArr[i10] = bArr[i11];
            bArr[i11] = b10;
        }
    }

    protected static void I(short[] sArr) {
        int length = sArr.length / 2;
        int length2 = sArr.length - 1;
        for (int i10 = 0; i10 < length; i10++) {
            short s10 = sArr[i10];
            int i11 = length2 - i10;
            sArr[i10] = sArr[i11];
            sArr[i11] = s10;
        }
    }

    protected static void J(BigInteger bigInteger, BigInteger bigInteger2, int i10, short[] sArr, int i11) {
        if (bigInteger2.signum() >= 0) {
            for (int i12 = 1; i12 <= i10; i12++) {
                BigInteger[] divideAndRemainder = bigInteger2.divideAndRemainder(bigInteger);
                sArr[(i11 + i10) - i12] = (short) divideAndRemainder[1].intValue();
                bigInteger2 = divideAndRemainder[0];
            }
            if (bigInteger2.signum() != 0) {
                throw new IllegalArgumentException();
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    private static byte[] K(short[] sArr) {
        int length = sArr.length;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr[i10] = (byte) sArr[i10];
        }
        return bArr;
    }

    private static short[] L(byte[] bArr, int i10, int i11) {
        short[] sArr = new short[i11];
        for (int i12 = 0; i12 != i11; i12++) {
            sArr[i12] = (short) (bArr[i10 + i12] & 255);
        }
        return sArr;
    }

    protected static void M(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i11 + i13;
            bArr2[i14] = (byte) (bArr2[i14] ^ bArr[i10 + i13]);
        }
    }

    protected static BigInteger[] a(BigInteger bigInteger, int i10, int i11) {
        BigInteger pow = bigInteger.pow(i10);
        BigInteger[] bigIntegerArr = {pow, pow};
        if (i11 != i10) {
            bigIntegerArr[1] = pow.multiply(bigInteger);
        }
        return bigIntegerArr;
    }

    protected static byte[] b(int i10, byte b10, int i11, int i12) {
        byte[] bArr = new byte[16];
        bArr[0] = 1;
        bArr[1] = 2;
        bArr[2] = 1;
        bArr[3] = 0;
        bArr[4] = (byte) (i10 >> 8);
        bArr[5] = (byte) i10;
        bArr[6] = 10;
        bArr[7] = b10;
        o.h(i11, bArr, 8);
        o.h(i12, bArr, 12);
        return bArr;
    }

    protected static byte[] c(byte[] bArr) {
        return new byte[]{bArr[0], bArr[1], bArr[2], (byte) (bArr[3] & 240), bArr[4], bArr[5], bArr[6], (byte) (bArr[3] << 4)};
    }

    protected static BigInteger d(f fVar, BigInteger bigInteger, byte[] bArr, int i10, int i11, int i12, byte[] bArr2, short[] sArr) {
        int length = bArr.length;
        byte[] c10 = b.c(E(bigInteger, sArr));
        int i13 = ((-(length + i10 + 1)) & 15) + length;
        int i14 = i13 + 1 + i10;
        byte[] bArr3 = new byte[i14];
        System.arraycopy(bArr, 0, bArr3, 0, length);
        bArr3[i13] = (byte) i12;
        System.arraycopy(c10, 0, bArr3, i14 - c10.length, c10.length);
        byte[] G = G(fVar, a.B(bArr2, bArr3));
        if (i11 > 16) {
            int i15 = ((i11 + 16) - 1) / 16;
            byte[] bArr4 = new byte[(i15 * 16)];
            System.arraycopy(G, 0, bArr4, 0, 16);
            byte[] bArr5 = new byte[4];
            for (int i16 = 1; i16 < i15; i16++) {
                int i17 = i16 * 16;
                System.arraycopy(G, 0, bArr4, i17, 16);
                o.h(i16, bArr5, 0);
                M(bArr5, 0, bArr4, (i17 + 16) - 4, 4);
                fVar.d(bArr4, i17, bArr4, i17);
            }
            G = bArr4;
        }
        return F(G, 0, i11);
    }

    protected static BigInteger e(f fVar, BigInteger bigInteger, byte[] bArr, int i10, int i11, short[] sArr) {
        byte[] bArr2 = new byte[16];
        o.h(i11, bArr2, 0);
        M(bArr, i10, bArr2, 0, 4);
        byte[] c10 = b.c(E(bigInteger, sArr));
        if (16 - c10.length >= 4) {
            System.arraycopy(c10, 0, bArr2, 16 - c10.length, c10.length);
            H(bArr2);
            fVar.d(bArr2, 0, bArr2, 0);
            H(bArr2);
            return F(bArr2, 0, 16);
        }
        throw new IllegalStateException("input out of range");
    }

    protected static void f(f fVar, boolean z10, int i10, byte[] bArr, int i11, int i12) {
        h(fVar);
        if (i10 < 2 || i10 > 256) {
            throw new IllegalArgumentException();
        }
        i(z10, i10, bArr, i11, i12);
    }

    protected static void g(f fVar, boolean z10, int i10, short[] sArr, int i11, int i12) {
        h(fVar);
        if (i10 < 2 || i10 > 65536) {
            throw new IllegalArgumentException();
        }
        j(z10, i10, sArr, i11, i12);
    }

    protected static void h(f fVar) {
        if (16 != fVar.getBlockSize()) {
            throw new IllegalArgumentException();
        }
    }

    protected static void i(boolean z10, int i10, byte[] bArr, int i11, int i12) {
        k(z10, i10, i12);
        int i13 = 0;
        while (i13 < i12) {
            if ((bArr[i11 + i13] & 255) < i10) {
                i13++;
            } else {
                throw new IllegalArgumentException("input data outside of radix");
            }
        }
    }

    protected static void j(boolean z10, int i10, short[] sArr, int i11, int i12) {
        k(z10, i10, i12);
        int i13 = 0;
        while (i13 < i12) {
            if ((sArr[i11 + i13] & z0.f92958d) < i10) {
                i13++;
            } else {
                throw new IllegalArgumentException("input data outside of radix");
            }
        }
    }

    private static void k(boolean z10, int i10, int i11) {
        int floor;
        if (i11 >= 2) {
            double d10 = (double) i10;
            if (Math.pow(d10, (double) i11) >= 1000000.0d) {
                if (!z10 && i11 > (floor = ((int) Math.floor(Math.log(f50302e) / Math.log(d10))) * 2)) {
                    throw new IllegalArgumentException("maximum input length is " + floor);
                }
                return;
            }
        }
        throw new IllegalArgumentException("input too short");
    }

    static short[] l(f fVar, int i10, byte[] bArr, int i11, int i12, int i13, short[] sArr, short[] sArr2) {
        int i14 = i10;
        int i15 = i11;
        int i16 = i12;
        int i17 = i13;
        int length = bArr.length;
        int ceil = (((int) Math.ceil((Math.log((double) i14) * ((double) i17)) / f50301d)) + 7) / 8;
        int i18 = (((ceil + 3) / 4) * 4) + 4;
        byte[] b10 = b(i14, (byte) i16, i15, length);
        BigInteger valueOf = BigInteger.valueOf((long) i14);
        BigInteger[] a10 = a(valueOf, i16, i17);
        short[] sArr3 = sArr;
        short[] sArr4 = sArr2;
        int i19 = i16;
        int i20 = 9;
        while (i20 >= 0) {
            short[] sArr5 = sArr4;
            sArr4 = sArr3;
            i19 = i15 - i19;
            J(valueOf, E(valueOf, sArr5).subtract(d(fVar, valueOf, bArr, ceil, i18, i20, b10, sArr4)).mod(a10[i20 & 1]), i19, sArr5, 0);
            i20--;
            sArr3 = sArr5;
            byte[] bArr2 = bArr;
        }
        return a.G(sArr3, sArr4);
    }

    private static short[] m(f fVar, int i10, byte[] bArr, int i11, int i12, int i13, short[] sArr, short[] sArr2) {
        BigInteger valueOf = BigInteger.valueOf((long) i10);
        int i14 = i13;
        BigInteger[] a10 = a(valueOf, i12, i14);
        I(sArr);
        I(sArr2);
        short[] sArr3 = sArr;
        short[] sArr4 = sArr2;
        int i15 = 7;
        while (i15 >= 0) {
            int i16 = i11 - i14;
            int i17 = i15 & 1;
            J(valueOf, E(valueOf, sArr4).subtract(e(fVar, valueOf, bArr, 4 - (i17 * 4), i15, sArr3)).mod(a10[1 - i17]), i16, sArr4, 0);
            i15--;
            i14 = i16;
            short[] sArr5 = sArr4;
            sArr4 = sArr3;
            sArr3 = sArr5;
        }
        I(sArr3);
        I(sArr4);
        return a.G(sArr3, sArr4);
    }

    static byte[] n(f fVar, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13 = i12;
        f(fVar, true, i10, bArr2, i11, i13);
        int i14 = i12 / 2;
        int i15 = i12 - i14;
        return K(l(fVar, i10, bArr, i13, i14, i15, L(bArr2, i11, i14), L(bArr2, i11 + i14, i15)));
    }

    static short[] o(f fVar, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        int i13 = i12;
        g(fVar, true, i10, sArr, i11, i13);
        int i14 = i12 / 2;
        int i15 = i12 - i14;
        short[] sArr2 = new short[i14];
        short[] sArr3 = new short[i15];
        System.arraycopy(sArr, i11, sArr2, 0, i14);
        System.arraycopy(sArr, i11 + i14, sArr3, 0, i15);
        return l(fVar, i10, bArr, i13, i14, i15, sArr2, sArr3);
    }

    static byte[] p(f fVar, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        f(fVar, false, i10, bArr2, i11, i12);
        if (bArr.length == 8) {
            return A(fVar, i10, bArr, bArr2, i11, i12);
        }
        throw new IllegalArgumentException();
    }

    static byte[] q(f fVar, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        f(fVar, false, i10, bArr2, i11, i12);
        if (bArr.length == 7) {
            return A(fVar, i10, c(bArr), bArr2, i11, i12);
        }
        throw new IllegalArgumentException("tweak should be 56 bits");
    }

    static short[] r(f fVar, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        g(fVar, false, i10, sArr, i11, i12);
        if (bArr.length == 7) {
            return B(fVar, i10, c(bArr), sArr, i11, i12);
        }
        throw new IllegalArgumentException("tweak should be 56 bits");
    }

    private static short[] s(f fVar, int i10, byte[] bArr, int i11, int i12, int i13, short[] sArr, short[] sArr2) {
        int i14 = i10;
        int i15 = i11;
        int i16 = i12;
        int i17 = i13;
        int length = bArr.length;
        int ceil = (((int) Math.ceil((Math.log((double) i14) * ((double) i17)) / f50301d)) + 7) / 8;
        int i18 = (((ceil + 3) / 4) * 4) + 4;
        byte[] b10 = b(i14, (byte) i16, i15, length);
        BigInteger valueOf = BigInteger.valueOf((long) i14);
        BigInteger[] a10 = a(valueOf, i16, i17);
        short[] sArr3 = sArr;
        short[] sArr4 = sArr2;
        int i19 = i17;
        int i20 = 0;
        while (i20 < 10) {
            int i21 = i20;
            short[] sArr5 = sArr3;
            sArr3 = sArr4;
            BigInteger d10 = d(fVar, valueOf, bArr, ceil, i18, i20, b10, sArr3);
            int i22 = i15 - i19;
            J(valueOf, E(valueOf, sArr5).add(d10).mod(a10[i21 & 1]), i22, sArr5, 0);
            i20 = i21 + 1;
            i19 = i22;
            sArr4 = sArr5;
        }
        return a.G(sArr3, sArr4);
    }

    private static short[] t(f fVar, int i10, byte[] bArr, int i11, int i12, int i13, short[] sArr, short[] sArr2) {
        BigInteger valueOf = BigInteger.valueOf((long) i10);
        int i14 = i12;
        BigInteger[] a10 = a(valueOf, i14, i13);
        I(sArr);
        I(sArr2);
        short[] sArr3 = sArr;
        short[] sArr4 = sArr2;
        int i15 = 0;
        while (i15 < 8) {
            i14 = i11 - i14;
            int i16 = i15 & 1;
            J(valueOf, E(valueOf, sArr3).add(e(fVar, valueOf, bArr, 4 - (i16 * 4), i15, sArr4)).mod(a10[1 - i16]), i14, sArr3, 0);
            i15++;
            short[] sArr5 = sArr4;
            sArr4 = sArr3;
            sArr3 = sArr5;
        }
        I(sArr3);
        I(sArr4);
        return a.G(sArr3, sArr4);
    }

    static byte[] u(f fVar, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13 = i12;
        f(fVar, true, i10, bArr2, i11, i13);
        int i14 = i12 / 2;
        int i15 = i12 - i14;
        return K(s(fVar, i10, bArr, i13, i14, i15, L(bArr2, i11, i14), L(bArr2, i11 + i14, i15)));
    }

    static short[] v(f fVar, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        int i13 = i12;
        g(fVar, true, i10, sArr, i11, i13);
        int i14 = i12 / 2;
        int i15 = i12 - i14;
        short[] sArr2 = new short[i14];
        short[] sArr3 = new short[i15];
        System.arraycopy(sArr, i11, sArr2, 0, i14);
        System.arraycopy(sArr, i11 + i14, sArr3, 0, i15);
        return s(fVar, i10, bArr, i13, i14, i15, sArr2, sArr3);
    }

    static byte[] w(f fVar, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        f(fVar, false, i10, bArr2, i11, i12);
        if (bArr.length == 8) {
            return C(fVar, i10, bArr, bArr2, i11, i12);
        }
        throw new IllegalArgumentException();
    }

    static byte[] x(f fVar, int i10, byte[] bArr, byte[] bArr2, int i11, int i12) {
        f(fVar, false, i10, bArr2, i11, i12);
        if (bArr.length == 7) {
            return w(fVar, i10, c(bArr), bArr2, i11, i12);
        }
        throw new IllegalArgumentException("tweak should be 56 bits");
    }

    static short[] y(f fVar, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        g(fVar, false, i10, sArr, i11, i12);
        if (bArr.length == 7) {
            return z(fVar, i10, c(bArr), sArr, i11, i12);
        }
        throw new IllegalArgumentException("tweak should be 56 bits");
    }

    static short[] z(f fVar, int i10, byte[] bArr, short[] sArr, int i11, int i12) {
        g(fVar, false, i10, sArr, i11, i12);
        if (bArr.length == 8) {
            return D(fVar, i10, bArr, sArr, i11, i12);
        }
        throw new IllegalArgumentException();
    }
}
