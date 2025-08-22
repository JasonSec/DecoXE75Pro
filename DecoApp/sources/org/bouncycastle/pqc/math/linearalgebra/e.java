package org.bouncycastle.pqc.math.linearalgebra;

import java.lang.reflect.Array;
import java.security.SecureRandom;
import org.bouncycastle.util.a;

public class e extends w {

    /* renamed from: h  reason: collision with root package name */
    private int[][] f102208h;

    /* renamed from: i  reason: collision with root package name */
    private int f102209i;

    public e(int i10, char c10) {
        this(i10, c10, new SecureRandom());
    }

    public e(int i10, char c10, SecureRandom secureRandom) {
        if (i10 <= 0) {
            throw new ArithmeticException("Size of matrix is non-positive.");
        } else if (c10 == 'I') {
            n(i10);
        } else if (c10 == 'L') {
            k(i10, secureRandom);
        } else if (c10 == 'R') {
            l(i10, secureRandom);
        } else if (c10 == 'U') {
            m(i10, secureRandom);
        } else if (c10 == 'Z') {
            o(i10, i10);
        } else {
            throw new ArithmeticException("Unknown matrix type.");
        }
    }

    private e(int i10, int i11) {
        if (i11 <= 0 || i10 <= 0) {
            throw new ArithmeticException("size of matrix is non-positive");
        }
        o(i10, i11);
    }

    public e(int i10, int[][] iArr) {
        int[] iArr2 = iArr[0];
        if (iArr2.length == ((i10 + 31) >> 5)) {
            this.f102272b = i10;
            this.f102271a = iArr.length;
            this.f102209i = iArr2.length;
            int i11 = i10 & 31;
            int i12 = i11 == 0 ? -1 : (1 << i11) - 1;
            for (int i13 = 0; i13 < this.f102271a; i13++) {
                int[] iArr3 = iArr[i13];
                int i14 = this.f102209i - 1;
                iArr3[i14] = iArr3[i14] & i12;
            }
            this.f102208h = iArr;
            return;
        }
        throw new ArithmeticException("Int array does not match given number of columns.");
    }

    public e(e eVar) {
        this.f102272b = eVar.c();
        this.f102271a = eVar.d();
        this.f102209i = eVar.f102209i;
        this.f102208h = new int[eVar.f102208h.length][];
        int i10 = 0;
        while (true) {
            int[][] iArr = this.f102208h;
            if (i10 < iArr.length) {
                iArr[i10] = t.a(eVar.f102208h[i10]);
                i10++;
            } else {
                return;
            }
        }
    }

    public e(byte[] bArr) {
        if (bArr.length >= 9) {
            this.f102271a = v.g(bArr, 0);
            int g10 = v.g(bArr, 4);
            this.f102272b = g10;
            int i10 = this.f102271a;
            int i11 = ((g10 + 7) >>> 3) * i10;
            if (i10 > 0) {
                int i12 = 8;
                if (i11 == bArr.length - 8) {
                    int i13 = (g10 + 31) >>> 5;
                    this.f102209i = i13;
                    int[] iArr = new int[2];
                    iArr[1] = i13;
                    iArr[0] = i10;
                    this.f102208h = (int[][]) Array.newInstance(Integer.TYPE, iArr);
                    int i14 = this.f102272b;
                    int i15 = i14 >> 5;
                    int i16 = i14 & 31;
                    for (int i17 = 0; i17 < this.f102271a; i17++) {
                        int i18 = 0;
                        while (i18 < i15) {
                            this.f102208h[i17][i18] = v.g(bArr, i12);
                            i18++;
                            i12 += 4;
                        }
                        int i19 = 0;
                        while (i19 < i16) {
                            int[] iArr2 = this.f102208h[i17];
                            iArr2[i15] = ((bArr[i12] & 255) << i19) ^ iArr2[i15];
                            i19 += 8;
                            i12++;
                        }
                    }
                    return;
                }
            }
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }

    private static void C(int[][] iArr, int i10, int i11) {
        int[] iArr2 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = iArr2;
    }

    private static void j(int[] iArr, int[] iArr2, int i10) {
        for (int length = iArr2.length - 1; length >= i10; length--) {
            iArr2[length] = iArr[length] ^ iArr2[length];
        }
    }

    private void k(int i10, SecureRandom secureRandom) {
        this.f102271a = i10;
        this.f102272b = i10;
        int i11 = (i10 + 31) >>> 5;
        this.f102209i = i11;
        int[] iArr = new int[2];
        iArr[1] = i11;
        iArr[0] = i10;
        this.f102208h = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        for (int i12 = 0; i12 < this.f102271a; i12++) {
            int i13 = i12 >>> 5;
            int i14 = i12 & 31;
            int i15 = 31 - i14;
            int i16 = 1 << i14;
            for (int i17 = 0; i17 < i13; i17++) {
                this.f102208h[i12][i17] = secureRandom.nextInt();
            }
            this.f102208h[i12][i13] = i16 | (secureRandom.nextInt() >>> i15);
            while (true) {
                i13++;
                if (i13 >= this.f102209i) {
                    break;
                }
                this.f102208h[i12][i13] = 0;
            }
        }
    }

    private void l(int i10, SecureRandom secureRandom) {
        this.f102271a = i10;
        this.f102272b = i10;
        int i11 = (i10 + 31) >>> 5;
        this.f102209i = i11;
        int[] iArr = new int[2];
        iArr[1] = i11;
        iArr[0] = i10;
        this.f102208h = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        e eVar = (e) new e(i10, w.f102268e, secureRandom).g(new e(i10, w.f102269f, secureRandom));
        int[] c10 = new x(i10, secureRandom).c();
        for (int i12 = 0; i12 < i10; i12++) {
            System.arraycopy(eVar.f102208h[i12], 0, this.f102208h[c10[i12]], 0, this.f102209i);
        }
    }

    private void m(int i10, SecureRandom secureRandom) {
        int i11;
        this.f102271a = i10;
        this.f102272b = i10;
        int i12 = (i10 + 31) >>> 5;
        this.f102209i = i12;
        int[] iArr = new int[2];
        iArr[1] = i12;
        iArr[0] = i10;
        this.f102208h = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        int i13 = i10 & 31;
        int i14 = i13 == 0 ? -1 : (1 << i13) - 1;
        for (int i15 = 0; i15 < this.f102271a; i15++) {
            int i16 = i15 >>> 5;
            int i17 = i15 & 31;
            int i18 = 1 << i17;
            for (int i19 = 0; i19 < i16; i19++) {
                this.f102208h[i15][i19] = 0;
            }
            this.f102208h[i15][i16] = (secureRandom.nextInt() << i17) | i18;
            while (true) {
                i16++;
                i11 = this.f102209i;
                if (i16 >= i11) {
                    break;
                }
                this.f102208h[i15][i16] = secureRandom.nextInt();
            }
            int[] iArr2 = this.f102208h[i15];
            int i20 = i11 - 1;
            iArr2[i20] = iArr2[i20] & i14;
        }
    }

    private void n(int i10) {
        this.f102271a = i10;
        this.f102272b = i10;
        int i11 = (i10 + 31) >>> 5;
        this.f102209i = i11;
        int[] iArr = new int[2];
        iArr[1] = i11;
        iArr[0] = i10;
        this.f102208h = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        for (int i12 = 0; i12 < this.f102271a; i12++) {
            for (int i13 = 0; i13 < this.f102209i; i13++) {
                this.f102208h[i12][i13] = 0;
            }
        }
        for (int i14 = 0; i14 < this.f102271a; i14++) {
            this.f102208h[i14][i14 >>> 5] = 1 << (i14 & 31);
        }
    }

    private void o(int i10, int i11) {
        this.f102271a = i10;
        this.f102272b = i11;
        int i12 = (i11 + 31) >>> 5;
        this.f102209i = i12;
        int[] iArr = new int[2];
        iArr[1] = i12;
        iArr[0] = i10;
        this.f102208h = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        for (int i13 = 0; i13 < this.f102271a; i13++) {
            for (int i14 = 0; i14 < this.f102209i; i14++) {
                this.f102208h[i13][i14] = 0;
            }
        }
    }

    public static e[] q(int i10, SecureRandom secureRandom) {
        int i11 = i10;
        SecureRandom secureRandom2 = secureRandom;
        e[] eVarArr = new e[2];
        int i12 = (i11 + 31) >> 5;
        e eVar = new e(i11, w.f102268e, secureRandom2);
        e eVar2 = new e(i11, w.f102269f, secureRandom2);
        e eVar3 = (e) eVar.g(eVar2);
        x xVar = new x(i11, secureRandom2);
        int[] c10 = xVar.c();
        int[] iArr = new int[2];
        iArr[1] = i12;
        int i13 = 0;
        iArr[0] = i11;
        int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        for (int i14 = 0; i14 < i11; i14++) {
            System.arraycopy(eVar3.f102208h[c10[i14]], 0, iArr2[i14], 0, i12);
        }
        eVarArr[0] = new e(i11, iArr2);
        e eVar4 = new e(i11, 'I');
        int i15 = 0;
        while (i15 < i11) {
            int i16 = i15 >>> 5;
            int i17 = 1 << (i15 & 31);
            int i18 = i15 + 1;
            int i19 = i18;
            while (i19 < i11) {
                if ((eVar.f102208h[i19][i16] & i17) != 0) {
                    for (int i20 = i13; i20 <= i16; i20++) {
                        int[][] iArr3 = eVar4.f102208h;
                        int[] iArr4 = iArr3[i19];
                        iArr4[i20] = iArr4[i20] ^ iArr3[i15][i20];
                    }
                }
                i19++;
                i13 = 0;
            }
            i15 = i18;
        }
        e eVar5 = new e(i11, 'I');
        for (int i21 = i11 - 1; i21 >= 0; i21--) {
            int i22 = i21 >>> 5;
            int i23 = 1 << (i21 & 31);
            for (int i24 = i21 - 1; i24 >= 0; i24--) {
                if ((eVar2.f102208h[i24][i22] & i23) != 0) {
                    for (int i25 = i22; i25 < i12; i25++) {
                        int[][] iArr5 = eVar5.f102208h;
                        int[] iArr6 = iArr5[i24];
                        iArr6[i25] = iArr5[i21][i25] ^ iArr6[i25];
                    }
                }
            }
        }
        eVarArr[1] = (e) eVar5.g(eVar4.h(xVar));
        return eVarArr;
    }

    public c0 A(c0 c0Var) {
        if (!(c0Var instanceof g)) {
            throw new ArithmeticException("vector is not defined over GF(2)");
        } else if (c0Var.f102207a == this.f102271a) {
            int[] l10 = ((g) c0Var).l();
            int i10 = this.f102271a;
            int[] iArr = new int[(((this.f102272b + i10) + 31) >>> 5)];
            int i11 = i10 >>> 5;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = 1;
                do {
                    if ((l10[i13] & i14) != 0) {
                        for (int i15 = 0; i15 < this.f102209i; i15++) {
                            iArr[i15] = iArr[i15] ^ this.f102208h[i12][i15];
                        }
                        int i16 = this.f102272b;
                        int i17 = (i16 + i12) >>> 5;
                        iArr[i17] = (1 << ((i16 + i12) & 31)) | iArr[i17];
                    }
                    i12++;
                    i14 <<= 1;
                } while (i14 != 0);
            }
            int i18 = 1 << (this.f102271a & 31);
            for (int i19 = 1; i19 != i18; i19 <<= 1) {
                if ((l10[i11] & i19) != 0) {
                    for (int i20 = 0; i20 < this.f102209i; i20++) {
                        iArr[i20] = iArr[i20] ^ this.f102208h[i12][i20];
                    }
                    int i21 = this.f102272b;
                    int i22 = (i21 + i12) >>> 5;
                    iArr[i22] = (1 << ((i21 + i12) & 31)) | iArr[i22];
                }
                i12++;
            }
            return new g(iArr, this.f102271a + this.f102272b);
        } else {
            throw new ArithmeticException("length mismatch");
        }
    }

    public c0 B(c0 c0Var) {
        int i10;
        if (!(c0Var instanceof g)) {
            throw new ArithmeticException("vector is not defined over GF(2)");
        } else if (c0Var.f102207a == this.f102272b + this.f102271a) {
            int[] l10 = ((g) c0Var).l();
            int i11 = this.f102271a;
            int[] iArr = new int[((i11 + 31) >>> 5)];
            int i12 = i11 >> 5;
            int i13 = i11 & 31;
            int i14 = 0;
            while (true) {
                int i15 = this.f102271a;
                if (i14 >= i15) {
                    return new g(iArr, i15);
                }
                int i16 = i14 >> 5;
                int i17 = i14 & 31;
                int i18 = (l10[i16] >>> i17) & 1;
                int i19 = i12;
                int i20 = 0;
                if (i13 != 0) {
                    while (true) {
                        i10 = this.f102209i;
                        if (i20 >= i10 - 1) {
                            break;
                        }
                        int i21 = i19 + 1;
                        i18 ^= ((l10[i19] >>> i13) | (l10[i21] << (32 - i13))) & this.f102208h[i14][i20];
                        i20++;
                        i19 = i21;
                    }
                    int i22 = i19 + 1;
                    int i23 = l10[i19] >>> i13;
                    if (i22 < l10.length) {
                        i23 |= l10[i22] << (32 - i13);
                    }
                    i18 ^= this.f102208h[i14][i10 - 1] & i23;
                } else {
                    while (i20 < this.f102209i) {
                        i18 ^= l10[i19] & this.f102208h[i14][i20];
                        i20++;
                        i19++;
                    }
                }
                int i24 = 0;
                for (int i25 = 0; i25 < 32; i25++) {
                    i24 ^= i18 & 1;
                    i18 >>>= 1;
                }
                if (i24 == 1) {
                    iArr[i16] = iArr[i16] | (1 << i17);
                }
                i14++;
            }
        } else {
            throw new ArithmeticException("length mismatch");
        }
    }

    public w a() {
        int i10 = this.f102271a;
        if (i10 == this.f102272b) {
            int[] iArr = new int[2];
            iArr[1] = this.f102209i;
            iArr[0] = i10;
            int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr);
            for (int i11 = this.f102271a - 1; i11 >= 0; i11--) {
                iArr2[i11] = t.a(this.f102208h[i11]);
            }
            int i12 = this.f102271a;
            int[] iArr3 = new int[2];
            iArr3[1] = this.f102209i;
            iArr3[0] = i12;
            int[][] iArr4 = (int[][]) Array.newInstance(Integer.TYPE, iArr3);
            for (int i13 = this.f102271a - 1; i13 >= 0; i13--) {
                iArr4[i13][i13 >> 5] = 1 << (i13 & 31);
            }
            for (int i14 = 0; i14 < this.f102271a; i14++) {
                int i15 = i14 >> 5;
                int i16 = 1 << (i14 & 31);
                if ((iArr2[i14][i15] & i16) == 0) {
                    int i17 = i14 + 1;
                    boolean z10 = false;
                    while (i17 < this.f102271a) {
                        if ((iArr2[i17][i15] & i16) != 0) {
                            C(iArr2, i14, i17);
                            C(iArr4, i14, i17);
                            i17 = this.f102271a;
                            z10 = true;
                        }
                        i17++;
                    }
                    if (!z10) {
                        throw new ArithmeticException("Matrix is not invertible.");
                    }
                }
                for (int i18 = this.f102271a - 1; i18 >= 0; i18--) {
                    if (i18 != i14) {
                        int[] iArr5 = iArr2[i18];
                        if ((iArr5[i15] & i16) != 0) {
                            j(iArr2[i14], iArr5, i15);
                            j(iArr4[i14], iArr4[i18], 0);
                        }
                    }
                }
            }
            return new e(this.f102272b, iArr4);
        }
        throw new ArithmeticException("Matrix is not invertible.");
    }

    public byte[] b() {
        int i10 = this.f102271a;
        int i11 = 8;
        byte[] bArr = new byte[((((this.f102272b + 7) >>> 3) * i10) + 8)];
        v.a(i10, bArr, 0);
        v.a(this.f102272b, bArr, 4);
        int i12 = this.f102272b;
        int i13 = i12 >>> 5;
        int i14 = i12 & 31;
        for (int i15 = 0; i15 < this.f102271a; i15++) {
            int i16 = 0;
            while (i16 < i13) {
                v.a(this.f102208h[i15][i16], bArr, i11);
                i16++;
                i11 += 4;
            }
            int i17 = 0;
            while (i17 < i14) {
                bArr[i11] = (byte) ((this.f102208h[i15][i13] >>> i17) & 255);
                i17 += 8;
                i11++;
            }
        }
        return bArr;
    }

    public boolean e() {
        for (int i10 = 0; i10 < this.f102271a; i10++) {
            for (int i11 = 0; i11 < this.f102209i; i11++) {
                if (this.f102208h[i10][i11] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f102271a != eVar.f102271a || this.f102272b != eVar.f102272b || this.f102209i != eVar.f102209i) {
            return false;
        }
        for (int i10 = 0; i10 < this.f102271a; i10++) {
            if (!t.b(this.f102208h[i10], eVar.f102208h[i10])) {
                return false;
            }
        }
        return true;
    }

    public c0 f(c0 c0Var) {
        if (!(c0Var instanceof g)) {
            throw new ArithmeticException("vector is not defined over GF(2)");
        } else if (c0Var.f102207a == this.f102271a) {
            int[] l10 = ((g) c0Var).l();
            int[] iArr = new int[this.f102209i];
            int i10 = this.f102271a;
            int i11 = i10 >> 5;
            int i12 = 1 << (i10 & 31);
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = 1;
                do {
                    if ((l10[i14] & i15) != 0) {
                        for (int i16 = 0; i16 < this.f102209i; i16++) {
                            iArr[i16] = iArr[i16] ^ this.f102208h[i13][i16];
                        }
                    }
                    i13++;
                    i15 <<= 1;
                } while (i15 != 0);
            }
            for (int i17 = 1; i17 != i12; i17 <<= 1) {
                if ((l10[i11] & i17) != 0) {
                    for (int i18 = 0; i18 < this.f102209i; i18++) {
                        iArr[i18] = iArr[i18] ^ this.f102208h[i13][i18];
                    }
                }
                i13++;
            }
            return new g(iArr, this.f102272b);
        } else {
            throw new ArithmeticException("length mismatch");
        }
    }

    public w g(w wVar) {
        if (!(wVar instanceof e)) {
            throw new ArithmeticException("matrix is not defined over GF(2)");
        } else if (wVar.f102271a == this.f102272b) {
            e eVar = (e) wVar;
            e eVar2 = new e(this.f102271a, wVar.f102272b);
            int i10 = this.f102272b & 31;
            int i11 = this.f102209i;
            if (i10 != 0) {
                i11--;
            }
            for (int i12 = 0; i12 < this.f102271a; i12++) {
                int i13 = 0;
                for (int i14 = 0; i14 < i11; i14++) {
                    int i15 = this.f102208h[i12][i14];
                    for (int i16 = 0; i16 < 32; i16++) {
                        if (((1 << i16) & i15) != 0) {
                            for (int i17 = 0; i17 < eVar.f102209i; i17++) {
                                int[] iArr = eVar2.f102208h[i12];
                                iArr[i17] = iArr[i17] ^ eVar.f102208h[i13][i17];
                            }
                        }
                        i13++;
                    }
                }
                int i18 = this.f102208h[i12][this.f102209i - 1];
                for (int i19 = 0; i19 < i10; i19++) {
                    if (((1 << i19) & i18) != 0) {
                        for (int i20 = 0; i20 < eVar.f102209i; i20++) {
                            int[] iArr2 = eVar2.f102208h[i12];
                            iArr2[i20] = iArr2[i20] ^ eVar.f102208h[i13][i20];
                        }
                    }
                    i13++;
                }
            }
            return eVar2;
        } else {
            throw new ArithmeticException("length mismatch");
        }
    }

    public w h(x xVar) {
        int[] c10 = xVar.c();
        int length = c10.length;
        int i10 = this.f102272b;
        if (length == i10) {
            e eVar = new e(this.f102271a, i10);
            for (int i11 = this.f102272b - 1; i11 >= 0; i11--) {
                int i12 = i11 >>> 5;
                int i13 = i11 & 31;
                int i14 = c10[i11];
                int i15 = i14 >>> 5;
                int i16 = i14 & 31;
                for (int i17 = this.f102271a - 1; i17 >= 0; i17--) {
                    int[] iArr = eVar.f102208h[i17];
                    iArr[i12] = iArr[i12] | (((this.f102208h[i17][i15] >>> i16) & 1) << i13);
                }
            }
            return eVar;
        }
        throw new ArithmeticException("length mismatch");
    }

    public int hashCode() {
        int i10 = (((this.f102271a * 31) + this.f102272b) * 31) + this.f102209i;
        for (int i11 = 0; i11 < this.f102271a; i11++) {
            i10 = (i10 * 31) + a.v0(this.f102208h[i11]);
        }
        return i10;
    }

    public c0 i(c0 c0Var) {
        if (!(c0Var instanceof g)) {
            throw new ArithmeticException("vector is not defined over GF(2)");
        } else if (c0Var.f102207a == this.f102272b) {
            int[] l10 = ((g) c0Var).l();
            int[] iArr = new int[((this.f102271a + 31) >>> 5)];
            int i10 = 0;
            while (true) {
                int i11 = this.f102271a;
                if (i10 >= i11) {
                    return new g(iArr, i11);
                }
                int i12 = 0;
                for (int i13 = 0; i13 < this.f102209i; i13++) {
                    i12 ^= this.f102208h[i10][i13] & l10[i13];
                }
                int i14 = 0;
                for (int i15 = 0; i15 < 32; i15++) {
                    i14 ^= (i12 >>> i15) & 1;
                }
                if (i14 == 1) {
                    int i16 = i10 >>> 5;
                    iArr[i16] = iArr[i16] | (1 << (i10 & 31));
                }
                i10++;
            }
        } else {
            throw new ArithmeticException("length mismatch");
        }
    }

    public w p() {
        int i10 = this.f102272b;
        int[] iArr = new int[2];
        iArr[1] = (this.f102271a + 31) >>> 5;
        iArr[0] = i10;
        int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        int i11 = 0;
        while (true) {
            int i12 = this.f102271a;
            if (i11 >= i12) {
                return new e(i12, iArr2);
            }
            for (int i13 = 0; i13 < this.f102272b; i13++) {
                int i14 = i11 >>> 5;
                int i15 = i11 & 31;
                if (((this.f102208h[i11][i13 >>> 5] >>> (i13 & 31)) & 1) == 1) {
                    int[] iArr3 = iArr2[i13];
                    iArr3[i14] = (1 << i15) | iArr3[i14];
                }
            }
            i11++;
        }
    }

    public e r() {
        int i10 = this.f102272b;
        int i11 = this.f102271a;
        e eVar = new e(i11, i10 + i11);
        int i12 = this.f102271a;
        int i13 = (i12 - 1) + this.f102272b;
        int i14 = i12 - 1;
        while (i14 >= 0) {
            System.arraycopy(this.f102208h[i14], 0, eVar.f102208h[i14], 0, this.f102209i);
            int[] iArr = eVar.f102208h[i14];
            int i15 = i13 >> 5;
            iArr[i15] = iArr[i15] | (1 << (i13 & 31));
            i14--;
            i13--;
        }
        return eVar;
    }

    public e s() {
        int i10;
        int i11 = this.f102271a;
        e eVar = new e(i11, this.f102272b + i11);
        int i12 = this.f102271a;
        int i13 = i12 >> 5;
        int i14 = i12 & 31;
        for (int i15 = i12 - 1; i15 >= 0; i15--) {
            int[] iArr = eVar.f102208h[i15];
            int i16 = i15 >> 5;
            iArr[i16] = iArr[i16] | (1 << (i15 & 31));
            int i17 = 0;
            if (i14 != 0) {
                int i18 = i13;
                while (true) {
                    i10 = this.f102209i;
                    if (i17 >= i10 - 1) {
                        break;
                    }
                    int i19 = this.f102208h[i15][i17];
                    int[] iArr2 = eVar.f102208h[i15];
                    int i20 = i18 + 1;
                    iArr2[i18] = iArr2[i18] | (i19 << i14);
                    iArr2[i20] = iArr2[i20] | (i19 >>> (32 - i14));
                    i17++;
                    i18 = i20;
                }
                int i21 = this.f102208h[i15][i10 - 1];
                int[] iArr3 = eVar.f102208h[i15];
                int i22 = i18 + 1;
                iArr3[i18] = iArr3[i18] | (i21 << i14);
                if (i22 < eVar.f102209i) {
                    iArr3[i22] = iArr3[i22] | (i21 >>> (32 - i14));
                }
            } else {
                System.arraycopy(this.f102208h[i15], 0, iArr, i13, this.f102209i);
            }
        }
        return eVar;
    }

    public double t() {
        int i10 = this.f102272b & 31;
        int i11 = this.f102209i;
        if (i10 != 0) {
            i11--;
        }
        double d10 = 0.0d;
        double d11 = 0.0d;
        for (int i12 = 0; i12 < this.f102271a; i12++) {
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = this.f102208h[i12][i13];
                for (int i15 = 0; i15 < 32; i15++) {
                    d10 += (double) ((i14 >>> i15) & 1);
                    d11 += 1.0d;
                }
            }
            int i16 = this.f102208h[i12][this.f102209i - 1];
            for (int i17 = 0; i17 < i10; i17++) {
                d10 += (double) ((i16 >>> i17) & 1);
                d11 += 1.0d;
            }
        }
        return d10 / d11;
    }

    public String toString() {
        int i10 = this.f102272b & 31;
        int i11 = this.f102209i;
        if (i10 != 0) {
            i11--;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < this.f102271a; i12++) {
            stringBuffer.append(i12 + kl.a.f87086c);
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = this.f102208h[i12][i13];
                for (int i15 = 0; i15 < 32; i15++) {
                    if (((i14 >>> i15) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
            }
            int i16 = this.f102208h[i12][this.f102209i - 1];
            for (int i17 = 0; i17 < i10; i17++) {
                if (((i16 >>> i17) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append(10);
        }
        return stringBuffer.toString();
    }

    public int[][] u() {
        return this.f102208h;
    }

    public e v() {
        int i10 = this.f102272b;
        int i11 = this.f102271a;
        if (i10 > i11) {
            int i12 = (i11 + 31) >> 5;
            int[] iArr = new int[2];
            iArr[1] = i12;
            iArr[0] = i11;
            int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr);
            int i13 = this.f102271a;
            int i14 = (1 << (i13 & 31)) - 1;
            if (i14 == 0) {
                i14 = -1;
            }
            for (int i15 = i13 - 1; i15 >= 0; i15--) {
                System.arraycopy(this.f102208h[i15], 0, iArr2[i15], 0, i12);
                int[] iArr3 = iArr2[i15];
                int i16 = i12 - 1;
                iArr3[i16] = iArr3[i16] & i14;
            }
            return new e(this.f102271a, iArr2);
        }
        throw new ArithmeticException("empty submatrix");
    }

    public int w() {
        return this.f102209i;
    }

    public e x() {
        int i10;
        int i11 = this.f102272b;
        int i12 = this.f102271a;
        if (i11 > i12) {
            int i13 = i12 >> 5;
            int i14 = i12 & 31;
            e eVar = new e(i12, i11 - i12);
            for (int i15 = this.f102271a - 1; i15 >= 0; i15--) {
                int i16 = 0;
                if (i14 != 0) {
                    int i17 = i13;
                    while (true) {
                        i10 = eVar.f102209i;
                        if (i16 >= i10 - 1) {
                            break;
                        }
                        int[] iArr = eVar.f102208h[i15];
                        int[] iArr2 = this.f102208h[i15];
                        int i18 = i17 + 1;
                        iArr[i16] = (iArr2[i17] >>> i14) | (iArr2[i18] << (32 - i14));
                        i16++;
                        i17 = i18;
                    }
                    int[] iArr3 = eVar.f102208h[i15];
                    int[] iArr4 = this.f102208h[i15];
                    int i19 = i17 + 1;
                    iArr3[i10 - 1] = iArr4[i17] >>> i14;
                    if (i19 < this.f102209i) {
                        int i20 = i10 - 1;
                        iArr3[i20] = iArr3[i20] | (iArr4[i19] << (32 - i14));
                    }
                } else {
                    System.arraycopy(this.f102208h[i15], i13, eVar.f102208h[i15], 0, eVar.f102209i);
                }
            }
            return eVar;
        }
        throw new ArithmeticException("empty submatrix");
    }

    public int[] y(int i10) {
        return this.f102208h[i10];
    }

    public w z(x xVar) {
        int[] c10 = xVar.c();
        int length = c10.length;
        int i10 = this.f102271a;
        if (length == i10) {
            int[][] iArr = new int[i10][];
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                iArr[i11] = t.a(this.f102208h[c10[i11]]);
            }
            return new e(this.f102271a, iArr);
        }
        throw new ArithmeticException("length mismatch");
    }
}
