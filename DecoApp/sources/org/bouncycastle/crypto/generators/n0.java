package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.engines.f1;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.util.a;
import org.bouncycastle.util.j;
import org.bouncycastle.util.o;

public class n0 {
    private n0() {
    }

    private static void a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i10) {
        System.arraycopy(iArr, iArr.length - 16, iArr2, 0, 16);
        int length = iArr.length >>> 1;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = i10 * 2; i13 > 0; i13--) {
            h(iArr2, iArr, i11, iArr3);
            f1.q(8, iArr3, iArr2);
            System.arraycopy(iArr2, 0, iArr4, i12, 16);
            i12 = (length + i11) - i12;
            i11 += 16;
        }
    }

    private static void b(byte[] bArr) {
        if (bArr != null) {
            a.d0(bArr, (byte) 0);
        }
    }

    private static void c(int[] iArr) {
        if (iArr != null) {
            a.h0(iArr, 0);
        }
    }

    private static void d(int[][] iArr) {
        for (int[] c10 : iArr) {
            c(c10);
        }
    }

    private static byte[] e(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13) {
        int i14 = i11 * 128;
        byte[] g10 = g(bArr, bArr2, i12 * i14);
        int[] iArr = null;
        try {
            int length = g10.length >>> 2;
            iArr = new int[length];
            o.s(g10, 0, iArr);
            int i15 = i10 * i11;
            int i16 = 0;
            while (i10 - i16 > 2 && i15 > 1024) {
                i16++;
                i15 >>>= 1;
            }
            int i17 = i14 >>> 2;
            for (int i18 = 0; i18 < length; i18 += i17) {
                f(iArr, i18, i10, i16, i11);
            }
            o.o(iArr, g10, 0);
            return g(bArr, g10, i13);
        } finally {
            b(g10);
            c(iArr);
        }
    }

    private static void f(int[] iArr, int i10, int i11, int i12, int i13) {
        int[] iArr2 = iArr;
        int i14 = i10;
        int i15 = i11;
        int i16 = i13;
        int i17 = i15 >>> i12;
        int i18 = 1 << i12;
        int i19 = i17 - 1;
        int b10 = j.b(i11) - i12;
        int i20 = i16 * 32;
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[i20];
        int[] iArr6 = new int[i20];
        int[][] iArr7 = new int[i18][];
        try {
            System.arraycopy(iArr2, i14, iArr6, 0, i20);
            int i21 = 0;
            while (i21 < i18) {
                int[] iArr8 = new int[(i17 * i20)];
                iArr7[i21] = iArr8;
                int i22 = i18;
                int i23 = 0;
                int i24 = 0;
                while (i24 < i17) {
                    System.arraycopy(iArr6, 0, iArr8, i23, i20);
                    int i25 = i23 + i20;
                    a(iArr6, iArr3, iArr4, iArr5, i16);
                    System.arraycopy(iArr5, 0, iArr8, i25, i20);
                    i23 = i25 + i20;
                    a(iArr5, iArr3, iArr4, iArr6, i16);
                    i24 += 2;
                    i17 = i17;
                }
                int i26 = i17;
                i21++;
                int[] iArr9 = iArr;
                i18 = i22;
            }
            int i27 = i15 - 1;
            for (int i28 = 0; i28 < i15; i28++) {
                int i29 = iArr6[i20 - 16] & i27;
                System.arraycopy(iArr7[i29 >>> b10], (i29 & i19) * i20, iArr5, 0, i20);
                h(iArr5, iArr6, 0, iArr5);
                a(iArr5, iArr3, iArr4, iArr6, i16);
            }
            System.arraycopy(iArr6, 0, iArr, i14, i20);
            d(iArr7);
            d(new int[][]{iArr6, iArr3, iArr4, iArr5});
        } catch (Throwable th2) {
            d(iArr7);
            d(new int[][]{iArr6, iArr3, iArr4, iArr5});
            throw th2;
        }
    }

    private static byte[] g(byte[] bArr, byte[] bArr2, int i10) {
        j0 j0Var = new j0(new e0());
        j0Var.j(bArr, bArr2, 1);
        return ((n1) j0Var.d(i10 * 8)).a();
    }

    private static void h(int[] iArr, int[] iArr2, int i10, int[] iArr3) {
        for (int length = iArr3.length - 1; length >= 0; length--) {
            iArr3[length] = iArr[length] ^ iArr2[i10 + length];
        }
    }

    public static byte[] i(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13) {
        if (bArr == null) {
            throw new IllegalArgumentException("Passphrase P must be provided.");
        } else if (bArr2 == null) {
            throw new IllegalArgumentException("Salt S must be provided.");
        } else if (i10 <= 1 || !j(i10)) {
            throw new IllegalArgumentException("Cost parameter N must be > 1 and a power of 2");
        } else if (i11 == 1 && i10 >= 65536) {
            throw new IllegalArgumentException("Cost parameter N must be > 1 and < 65536.");
        } else if (i11 >= 1) {
            int i14 = Integer.MAX_VALUE / ((i11 * 128) * 8);
            if (i12 < 1 || i12 > i14) {
                throw new IllegalArgumentException("Parallelisation parameter p must be >= 1 and <= " + i14 + " (based on block size r of " + i11 + ")");
            } else if (i13 >= 1) {
                return e(bArr, bArr2, i10, i11, i12, i13);
            } else {
                throw new IllegalArgumentException("Generated key length dkLen must be >= 1.");
            }
        } else {
            throw new IllegalArgumentException("Block size r must be >= 1.");
        }
    }

    private static boolean j(int i10) {
        return (i10 & (i10 + -1)) == 0;
    }
}
