package org.bouncycastle.pqc.crypto.rainbow.util;

import java.lang.reflect.Array;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private short[][] f101776a;

    /* renamed from: b  reason: collision with root package name */
    short[] f101777b;

    private void c() throws RuntimeException {
        for (int length = this.f101776a.length - 1; length > 0; length--) {
            int i10 = length - 1;
            while (i10 >= 0) {
                short[][] sArr = this.f101776a;
                short s10 = sArr[i10][length];
                short d10 = b.d(sArr[length][length]);
                if (d10 != 0) {
                    int i11 = length;
                    while (true) {
                        short[][] sArr2 = this.f101776a;
                        if (i11 >= sArr2.length * 2) {
                            break;
                        }
                        short e10 = b.e(s10, b.e(sArr2[length][i11], d10));
                        short[] sArr3 = this.f101776a[i10];
                        sArr3[i11] = b.a(sArr3[i11], e10);
                        i11++;
                    }
                    i10--;
                } else {
                    throw new RuntimeException("The matrix is not invertible");
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0056, code lost:
        r0 = r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void d(boolean r10) throws java.lang.RuntimeException {
        /*
            r9 = this;
            if (r10 == 0) goto L_0x0008
            short[][] r10 = r9.f101776a
            int r10 = r10.length
            int r10 = r10 * 2
            goto L_0x000d
        L_0x0008:
            short[][] r10 = r9.f101776a
            int r10 = r10.length
            int r10 = r10 + 1
        L_0x000d:
            r0 = 0
        L_0x000e:
            short[][] r1 = r9.f101776a
            int r1 = r1.length
            int r1 = r1 + -1
            if (r0 >= r1) goto L_0x0058
            int r1 = r0 + 1
            r2 = r1
        L_0x0018:
            short[][] r3 = r9.f101776a
            int r4 = r3.length
            if (r2 >= r4) goto L_0x0056
            r4 = r3[r2]
            short r4 = r4[r0]
            r3 = r3[r0]
            short r3 = r3[r0]
            short r3 = org.bouncycastle.pqc.crypto.rainbow.util.b.d(r3)
            if (r3 == 0) goto L_0x004e
            r5 = r0
        L_0x002c:
            if (r5 >= r10) goto L_0x004b
            short[][] r6 = r9.f101776a
            r6 = r6[r0]
            short r6 = r6[r5]
            short r6 = org.bouncycastle.pqc.crypto.rainbow.util.b.e(r6, r3)
            short r6 = org.bouncycastle.pqc.crypto.rainbow.util.b.e(r4, r6)
            short[][] r7 = r9.f101776a
            r7 = r7[r2]
            short r8 = r7[r5]
            short r6 = org.bouncycastle.pqc.crypto.rainbow.util.b.a(r8, r6)
            r7[r5] = r6
            int r5 = r5 + 1
            goto L_0x002c
        L_0x004b:
            int r2 = r2 + 1
            goto L_0x0018
        L_0x004e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "Matrix not invertible! We have to choose another one!"
            r10.<init>(r0)
            throw r10
        L_0x0056:
            r0 = r1
            goto L_0x000e
        L_0x0058:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.rainbow.util.a.d(boolean):void");
    }

    private void l() throws IllegalStateException {
        short[][] sArr = this.f101776a;
        short d10 = b.d(sArr[sArr.length - 1][sArr.length - 1]);
        if (d10 != 0) {
            short[] sArr2 = this.f101777b;
            short[][] sArr3 = this.f101776a;
            sArr2[sArr3.length - 1] = b.e(sArr3[sArr3.length - 1][sArr3.length], d10);
            int length = this.f101776a.length - 2;
            while (length >= 0) {
                short[][] sArr4 = this.f101776a;
                short s10 = sArr4[length][sArr4.length];
                for (int length2 = sArr4.length - 1; length2 > length; length2--) {
                    s10 = b.a(s10, b.e(this.f101776a[length][length2], this.f101777b[length2]));
                }
                short d11 = b.d(this.f101776a[length][length]);
                if (d11 != 0) {
                    this.f101777b[length] = b.e(s10, d11);
                    length--;
                } else {
                    throw new IllegalStateException("Not solvable equation system");
                }
            }
            return;
        }
        throw new IllegalStateException("The equation system is not solvable");
    }

    public short[][] a(short[][] sArr, short[][] sArr2) {
        if (sArr.length == sArr2.length && sArr[0].length == sArr2[0].length) {
            int length = sArr.length;
            int[] iArr = new int[2];
            iArr[1] = sArr.length;
            iArr[0] = length;
            short[][] sArr3 = (short[][]) Array.newInstance(Short.TYPE, iArr);
            for (int i10 = 0; i10 < sArr.length; i10++) {
                for (int i11 = 0; i11 < sArr2.length; i11++) {
                    sArr3[i10][i11] = b.a(sArr[i10][i11], sArr2[i10][i11]);
                }
            }
            return sArr3;
        }
        throw new RuntimeException("Addition is not possible!");
    }

    public short[] b(short[] sArr, short[] sArr2) {
        if (sArr.length == sArr2.length) {
            int length = sArr.length;
            short[] sArr3 = new short[length];
            for (int i10 = 0; i10 < length; i10++) {
                sArr3[i10] = b.a(sArr[i10], sArr2[i10]);
            }
            return sArr3;
        }
        throw new RuntimeException("Multiplication is not possible!");
    }

    public short[][] e(short[][] sArr) {
        try {
            int length = sArr.length;
            int[] iArr = new int[2];
            iArr[1] = sArr.length * 2;
            int i10 = 0;
            iArr[0] = length;
            this.f101776a = (short[][]) Array.newInstance(Short.TYPE, iArr);
            if (sArr.length == sArr[0].length) {
                for (int i11 = 0; i11 < sArr.length; i11++) {
                    for (int i12 = 0; i12 < sArr.length; i12++) {
                        this.f101776a[i11][i12] = sArr[i11][i12];
                    }
                    for (int length2 = sArr.length; length2 < sArr.length * 2; length2++) {
                        this.f101776a[i11][length2] = 0;
                    }
                    short[][] sArr2 = this.f101776a;
                    sArr2[i11][sArr2.length + i11] = 1;
                }
                d(true);
                int i13 = 0;
                while (true) {
                    short[][] sArr3 = this.f101776a;
                    if (i13 >= sArr3.length) {
                        break;
                    }
                    short d10 = b.d(sArr3[i13][i13]);
                    int i14 = i13;
                    while (true) {
                        short[][] sArr4 = this.f101776a;
                        if (i14 >= sArr4.length * 2) {
                            break;
                        }
                        short[] sArr5 = sArr4[i13];
                        sArr5[i14] = b.e(sArr5[i14], d10);
                        i14++;
                    }
                    i13++;
                }
                c();
                short[][] sArr6 = this.f101776a;
                int length3 = sArr6.length;
                int[] iArr2 = new int[2];
                iArr2[1] = sArr6.length;
                iArr2[0] = length3;
                short[][] sArr7 = (short[][]) Array.newInstance(Short.TYPE, iArr2);
                while (true) {
                    short[][] sArr8 = this.f101776a;
                    if (i10 >= sArr8.length) {
                        return sArr7;
                    }
                    int length4 = sArr8.length;
                    while (true) {
                        short[][] sArr9 = this.f101776a;
                        if (length4 >= sArr9.length * 2) {
                            break;
                        }
                        sArr7[i10][length4 - sArr9.length] = sArr9[i10][length4];
                        length4++;
                    }
                    i10++;
                }
            } else {
                throw new RuntimeException("The matrix is not invertible. Please choose another one!");
            }
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public short[][] f(short s10, short[][] sArr) {
        int length = sArr.length;
        int[] iArr = new int[2];
        iArr[1] = sArr[0].length;
        iArr[0] = length;
        short[][] sArr2 = (short[][]) Array.newInstance(Short.TYPE, iArr);
        for (int i10 = 0; i10 < sArr.length; i10++) {
            for (int i11 = 0; i11 < sArr[0].length; i11++) {
                sArr2[i10][i11] = b.e(s10, sArr[i10][i11]);
            }
        }
        return sArr2;
    }

    public short[] g(short s10, short[] sArr) {
        int length = sArr.length;
        short[] sArr2 = new short[length];
        for (int i10 = 0; i10 < length; i10++) {
            sArr2[i10] = b.e(s10, sArr[i10]);
        }
        return sArr2;
    }

    public short[][] h(short[] sArr, short[] sArr2) {
        if (sArr.length == sArr2.length) {
            int length = sArr.length;
            int[] iArr = new int[2];
            iArr[1] = sArr2.length;
            iArr[0] = length;
            short[][] sArr3 = (short[][]) Array.newInstance(Short.TYPE, iArr);
            for (int i10 = 0; i10 < sArr.length; i10++) {
                for (int i11 = 0; i11 < sArr2.length; i11++) {
                    sArr3[i10][i11] = b.e(sArr[i10], sArr2[i11]);
                }
            }
            return sArr3;
        }
        throw new RuntimeException("Multiplication is not possible!");
    }

    public short[] i(short[][] sArr, short[] sArr2) throws RuntimeException {
        if (sArr[0].length == sArr2.length) {
            short[] sArr3 = new short[sArr.length];
            for (int i10 = 0; i10 < sArr.length; i10++) {
                for (int i11 = 0; i11 < sArr2.length; i11++) {
                    sArr3[i10] = b.a(sArr3[i10], b.e(sArr[i10][i11], sArr2[i11]));
                }
            }
            return sArr3;
        }
        throw new RuntimeException("Multiplication is not possible!");
    }

    public short[][] j(short[][] sArr, short[][] sArr2) throws RuntimeException {
        if (sArr[0].length == sArr2.length) {
            int length = sArr.length;
            int[] iArr = new int[2];
            iArr[1] = sArr2[0].length;
            iArr[0] = length;
            this.f101776a = (short[][]) Array.newInstance(Short.TYPE, iArr);
            for (int i10 = 0; i10 < sArr.length; i10++) {
                for (int i11 = 0; i11 < sArr2.length; i11++) {
                    for (int i12 = 0; i12 < sArr2[0].length; i12++) {
                        short e10 = b.e(sArr[i10][i11], sArr2[i11][i12]);
                        short[] sArr3 = this.f101776a[i10];
                        sArr3[i12] = b.a(sArr3[i12], e10);
                    }
                }
            }
            return this.f101776a;
        }
        throw new RuntimeException("Multiplication is not possible!");
    }

    public short[] k(short[][] sArr, short[] sArr2) {
        if (sArr.length != sArr2.length) {
            return null;
        }
        try {
            int length = sArr.length;
            int[] iArr = new int[2];
            iArr[1] = sArr.length + 1;
            iArr[0] = length;
            this.f101776a = (short[][]) Array.newInstance(Short.TYPE, iArr);
            this.f101777b = new short[sArr.length];
            for (int i10 = 0; i10 < sArr.length; i10++) {
                for (int i11 = 0; i11 < sArr[0].length; i11++) {
                    this.f101776a[i10][i11] = sArr[i10][i11];
                }
            }
            for (int i12 = 0; i12 < sArr2.length; i12++) {
                short[] sArr3 = this.f101776a[i12];
                sArr3[sArr2.length] = b.a(sArr2[i12], sArr3[sArr2.length]);
            }
            d(false);
            l();
            return this.f101777b;
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
