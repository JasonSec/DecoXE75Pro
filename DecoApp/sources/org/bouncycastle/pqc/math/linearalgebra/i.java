package org.bouncycastle.pqc.math.linearalgebra;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.lang.reflect.Array;

public class i extends w {

    /* renamed from: h  reason: collision with root package name */
    protected h f102221h;

    /* renamed from: i  reason: collision with root package name */
    protected int[][] f102222i;

    public i(h hVar, byte[] bArr) {
        this.f102221h = hVar;
        int i10 = 8;
        int i11 = 1;
        while (hVar.d() > i10) {
            i11++;
            i10 += 8;
        }
        if (bArr.length >= 5) {
            int i12 = ((((bArr[3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) ^ ((bArr[2] & 255) << 16)) ^ ((bArr[1] & 255) << 8)) ^ (bArr[0] & 255);
            this.f102271a = i12;
            int i13 = i11 * i12;
            if (i12 > 0) {
                int i14 = 4;
                if ((bArr.length - 4) % i13 == 0) {
                    int length = (bArr.length - 4) / i13;
                    this.f102272b = length;
                    int[] iArr = new int[2];
                    iArr[1] = length;
                    iArr[0] = i12;
                    this.f102222i = (int[][]) Array.newInstance(Integer.TYPE, iArr);
                    for (int i15 = 0; i15 < this.f102271a; i15++) {
                        int i16 = 0;
                        while (i16 < this.f102272b) {
                            int i17 = 0;
                            while (i17 < i10) {
                                int[] iArr2 = this.f102222i[i15];
                                iArr2[i16] = iArr2[i16] ^ ((bArr[i14] & 255) << i17);
                                i17 += 8;
                                i14++;
                            }
                            if (this.f102221h.k(this.f102222i[i15][i16])) {
                                i16++;
                            } else {
                                throw new IllegalArgumentException(" Error: given array is not encoded matrix over GF(2^m)");
                            }
                        }
                    }
                    return;
                }
            }
            throw new IllegalArgumentException(" Error: given array is not encoded matrix over GF(2^m)");
        }
        throw new IllegalArgumentException(" Error: given array is not encoded matrix over GF(2^m)");
    }

    protected i(h hVar, int[][] iArr) {
        this.f102221h = hVar;
        this.f102222i = iArr;
        this.f102271a = iArr.length;
        this.f102272b = iArr[0].length;
    }

    public i(i iVar) {
        int i10 = iVar.f102271a;
        this.f102271a = i10;
        this.f102272b = iVar.f102272b;
        this.f102221h = iVar.f102221h;
        this.f102222i = new int[i10][];
        for (int i11 = 0; i11 < this.f102271a; i11++) {
            this.f102222i[i11] = t.a(iVar.f102222i[i11]);
        }
    }

    private void j(int[] iArr, int[] iArr2) {
        for (int length = iArr2.length - 1; length >= 0; length--) {
            iArr2[length] = this.f102221h.a(iArr[length], iArr2[length]);
        }
    }

    private int[] k(int[] iArr, int i10) {
        int[] iArr2 = new int[iArr.length];
        for (int length = iArr.length - 1; length >= 0; length--) {
            iArr2[length] = this.f102221h.l(iArr[length], i10);
        }
        return iArr2;
    }

    private void l(int[] iArr, int i10) {
        for (int length = iArr.length - 1; length >= 0; length--) {
            iArr[length] = this.f102221h.l(iArr[length], i10);
        }
    }

    private static void m(int[][] iArr, int i10, int i11) {
        int[] iArr2 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = iArr2;
    }

    public w a() {
        int i10;
        int i11 = this.f102271a;
        if (i11 == this.f102272b) {
            int[] iArr = new int[2];
            iArr[1] = i11;
            iArr[0] = i11;
            int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr);
            for (int i12 = this.f102271a - 1; i12 >= 0; i12--) {
                iArr2[i12] = t.a(this.f102222i[i12]);
            }
            int i13 = this.f102271a;
            int[] iArr3 = new int[2];
            iArr3[1] = i13;
            iArr3[0] = i13;
            int[][] iArr4 = (int[][]) Array.newInstance(Integer.TYPE, iArr3);
            for (int i14 = this.f102271a - 1; i14 >= 0; i14--) {
                iArr4[i14][i14] = 1;
            }
            for (int i15 = 0; i15 < this.f102271a; i15++) {
                if (iArr2[i15][i15] == 0) {
                    int i16 = i15 + 1;
                    boolean z10 = false;
                    while (i16 < this.f102271a) {
                        if (iArr2[i16][i15] != 0) {
                            m(iArr2, i15, i16);
                            m(iArr4, i15, i16);
                            i16 = this.f102271a;
                            z10 = true;
                        }
                        i16++;
                    }
                    if (!z10) {
                        throw new ArithmeticException("Matrix is not invertible.");
                    }
                }
                int j10 = this.f102221h.j(iArr2[i15][i15]);
                l(iArr2[i15], j10);
                l(iArr4[i15], j10);
                for (int i17 = 0; i17 < this.f102271a; i17++) {
                    if (!(i17 == i15 || (i10 = iArr2[i17][i15]) == 0)) {
                        int[] k10 = k(iArr2[i15], i10);
                        int[] k11 = k(iArr4[i15], i10);
                        j(k10, iArr2[i17]);
                        j(k11, iArr4[i17]);
                    }
                }
            }
            return new i(this.f102221h, iArr4);
        }
        throw new ArithmeticException("Matrix is not invertible.");
    }

    public byte[] b() {
        int i10 = 8;
        int i11 = 1;
        while (this.f102221h.d() > i10) {
            i11++;
            i10 += 8;
        }
        int i12 = this.f102271a;
        int i13 = this.f102272b * i12 * i11;
        int i14 = 4;
        byte[] bArr = new byte[(i13 + 4)];
        bArr[0] = (byte) (i12 & 255);
        bArr[1] = (byte) ((i12 >>> 8) & 255);
        bArr[2] = (byte) ((i12 >>> 16) & 255);
        bArr[3] = (byte) ((i12 >>> 24) & 255);
        for (int i15 = 0; i15 < this.f102271a; i15++) {
            for (int i16 = 0; i16 < this.f102272b; i16++) {
                int i17 = 0;
                while (i17 < i10) {
                    bArr[i14] = (byte) (this.f102222i[i15][i16] >>> i17);
                    i17 += 8;
                    i14++;
                }
            }
        }
        return bArr;
    }

    public boolean e() {
        for (int i10 = 0; i10 < this.f102271a; i10++) {
            for (int i11 = 0; i11 < this.f102272b; i11++) {
                if (this.f102222i[i10][i11] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        int i10;
        if (obj != null && (obj instanceof i)) {
            i iVar = (i) obj;
            if (this.f102221h.equals(iVar.f102221h) && iVar.f102271a == (i10 = this.f102272b) && iVar.f102272b == i10) {
                for (int i11 = 0; i11 < this.f102271a; i11++) {
                    for (int i12 = 0; i12 < this.f102272b; i12++) {
                        if (this.f102222i[i11][i12] != iVar.f102222i[i11][i12]) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public c0 f(c0 c0Var) {
        throw new RuntimeException("Not implemented.");
    }

    public w g(w wVar) {
        throw new RuntimeException("Not implemented.");
    }

    public w h(x xVar) {
        throw new RuntimeException("Not implemented.");
    }

    public int hashCode() {
        int hashCode = (((this.f102221h.hashCode() * 31) + this.f102271a) * 31) + this.f102272b;
        for (int i10 = 0; i10 < this.f102271a; i10++) {
            for (int i11 = 0; i11 < this.f102272b; i11++) {
                hashCode = (hashCode * 31) + this.f102222i[i10][i11];
            }
        }
        return hashCode;
    }

    public c0 i(c0 c0Var) {
        throw new RuntimeException("Not implemented.");
    }

    public String toString() {
        String str = this.f102271a + " x " + this.f102272b + " Matrix over " + this.f102221h.toString() + ": \n";
        for (int i10 = 0; i10 < this.f102271a; i10++) {
            for (int i11 = 0; i11 < this.f102272b; i11++) {
                str = str + this.f102221h.b(this.f102222i[i10][i11]) + " : ";
            }
            str = str + "\n";
        }
        return str;
    }
}
