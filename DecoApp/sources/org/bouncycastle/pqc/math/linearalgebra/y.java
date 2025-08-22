package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;
import org.slf4j.Marker;

public class y {

    /* renamed from: d  reason: collision with root package name */
    public static final char f102274d = 'I';

    /* renamed from: a  reason: collision with root package name */
    private h f102275a;

    /* renamed from: b  reason: collision with root package name */
    private int f102276b;

    /* renamed from: c  reason: collision with root package name */
    private int[] f102277c;

    public y(h hVar) {
        this.f102275a = hVar;
        this.f102276b = -1;
        this.f102277c = new int[1];
    }

    public y(h hVar, int i10) {
        this.f102275a = hVar;
        this.f102276b = i10;
        int[] iArr = new int[(i10 + 1)];
        this.f102277c = iArr;
        iArr[i10] = 1;
    }

    public y(h hVar, int i10, char c10, SecureRandom secureRandom) {
        this.f102275a = hVar;
        if (c10 == 'I') {
            this.f102277c = g(i10, secureRandom);
            f();
            return;
        }
        throw new IllegalArgumentException(" Error: type " + c10 + " is not defined for GF2smallmPolynomial");
    }

    public y(h hVar, byte[] bArr) {
        this.f102275a = hVar;
        int i10 = 8;
        int i11 = 1;
        while (hVar.d() > i10) {
            i11++;
            i10 += 8;
        }
        if (bArr.length % i11 == 0) {
            this.f102277c = new int[(bArr.length / i11)];
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int[] iArr = this.f102277c;
                if (i12 < iArr.length) {
                    int i14 = 0;
                    while (i14 < i10) {
                        int[] iArr2 = this.f102277c;
                        iArr2[i12] = ((bArr[i13] & 255) << i14) ^ iArr2[i12];
                        i14 += 8;
                        i13++;
                    }
                    if (this.f102275a.k(this.f102277c[i12])) {
                        i12++;
                    } else {
                        throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                    }
                } else if (iArr.length == 1 || iArr[iArr.length - 1] != 0) {
                    f();
                    return;
                } else {
                    throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                }
            }
        } else {
            throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
        }
    }

    public y(h hVar, int[] iArr) {
        this.f102275a = hVar;
        this.f102277c = L(iArr);
        f();
    }

    public y(j jVar) {
        this(jVar.f(), jVar.g());
    }

    public y(y yVar) {
        this.f102275a = yVar.f102275a;
        this.f102276b = yVar.f102276b;
        this.f102277c = t.a(yVar.f102277c);
    }

    private int[] G(int[] iArr, int i10) {
        int e10 = e(iArr);
        if (e10 == -1 || i10 == 0) {
            return new int[1];
        }
        if (i10 == 1) {
            return t.a(iArr);
        }
        int[] iArr2 = new int[(e10 + 1)];
        while (e10 >= 0) {
            iArr2[e10] = this.f102275a.l(iArr[e10], i10);
            e10--;
        }
        return iArr2;
    }

    private static int[] I(int[] iArr, int i10) {
        int e10 = e(iArr);
        if (e10 == -1) {
            return new int[1];
        }
        int[] iArr2 = new int[(e10 + i10 + 1)];
        System.arraycopy(iArr, 0, iArr2, i10, e10 + 1);
        return iArr2;
    }

    private int[] K(int[] iArr, int[] iArr2) {
        if (e(iArr) < e(iArr2)) {
            int[] iArr3 = iArr2;
            iArr2 = iArr;
            iArr = iArr3;
        }
        int[] L = L(iArr);
        int[] L2 = L(iArr2);
        if (L2.length == 1) {
            return G(L, L2[0]);
        }
        int length = L.length;
        int length2 = L2.length;
        int[] iArr4 = new int[((length + length2) - 1)];
        if (length2 != length) {
            int[] iArr5 = new int[length2];
            int i10 = length - length2;
            int[] iArr6 = new int[i10];
            System.arraycopy(L, 0, iArr5, 0, length2);
            System.arraycopy(L, length2, iArr6, 0, i10);
            return b(K(iArr5, L2), I(K(iArr6, L2), length2));
        }
        int i11 = (length + 1) >>> 1;
        int i12 = length - i11;
        int[] iArr7 = new int[i11];
        int[] iArr8 = new int[i11];
        int[] iArr9 = new int[i12];
        int[] iArr10 = new int[i12];
        System.arraycopy(L, 0, iArr7, 0, i11);
        System.arraycopy(L, i11, iArr9, 0, i12);
        System.arraycopy(L2, 0, iArr8, 0, i11);
        System.arraycopy(L2, i11, iArr10, 0, i12);
        int[] b10 = b(iArr7, iArr9);
        int[] b11 = b(iArr8, iArr10);
        int[] K = K(iArr7, iArr8);
        int[] K2 = K(b10, b11);
        int[] K3 = K(iArr9, iArr10);
        return b(I(b(b(b(K2, K), K3), I(K3, i11)), i11), K);
    }

    private static int[] L(int[] iArr) {
        int e10 = e(iArr);
        if (e10 == -1) {
            return new int[1];
        }
        int i10 = e10 + 1;
        if (iArr.length == i10) {
            return t.a(iArr);
        }
        int[] iArr2 = new int[i10];
        System.arraycopy(iArr, 0, iArr2, 0, i10);
        return iArr2;
    }

    private int[] b(int[] iArr, int[] iArr2) {
        int[] iArr3;
        if (iArr.length < iArr2.length) {
            iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        } else {
            iArr3 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr2;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            iArr3[length] = this.f102275a.a(iArr3[length], iArr[length]);
        }
        return iArr3;
    }

    private static int e(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    private void f() {
        int length = this.f102277c.length;
        do {
            this.f102276b = length - 1;
            length = this.f102276b;
            if (length < 0 || this.f102277c[length] != 0) {
            }
            this.f102276b = length - 1;
            length = this.f102276b;
            return;
        } while (this.f102277c[length] != 0);
    }

    private int[] g(int i10, SecureRandom secureRandom) {
        int[] iArr = new int[(i10 + 1)];
        iArr[i10] = 1;
        iArr[0] = this.f102275a.i(secureRandom);
        for (int i11 = 1; i11 < i10; i11++) {
            iArr[i11] = this.f102275a.g(secureRandom);
        }
        while (!s(iArr)) {
            int a10 = b0.a(secureRandom, i10);
            if (a10 == 0) {
                iArr[0] = this.f102275a.i(secureRandom);
            } else {
                iArr[a10] = this.f102275a.g(secureRandom);
            }
        }
        return iArr;
    }

    private int[][] i(int[] iArr, int[] iArr2) {
        int e10 = e(iArr2);
        int e11 = e(iArr) + 1;
        if (e10 != -1) {
            int[][] iArr3 = {new int[1], new int[e11]};
            int j10 = this.f102275a.j(q(iArr2));
            iArr3[0][0] = 0;
            int[] iArr4 = iArr3[1];
            System.arraycopy(iArr, 0, iArr4, 0, iArr4.length);
            while (e10 <= e(iArr3[1])) {
                int l10 = this.f102275a.l(q(iArr3[1]), j10);
                int[] iArr5 = {l10};
                int[] G = G(iArr2, l10);
                int e12 = e(iArr3[1]) - e10;
                int[] I = I(G, e12);
                iArr3[0] = b(I(iArr5, e12), iArr3[0]);
                iArr3[1] = b(I, iArr3[1]);
            }
            return iArr3;
        }
        throw new ArithmeticException("Division by zero.");
    }

    private int[] l(int[] iArr, int[] iArr2) {
        if (e(iArr) == -1) {
            return iArr2;
        }
        while (e(iArr2) != -1) {
            int[] u10 = u(iArr, iArr2);
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            int length2 = u10.length;
            int[] iArr4 = new int[length2];
            System.arraycopy(u10, 0, iArr4, 0, length2);
            iArr2 = iArr4;
            iArr = iArr3;
        }
        return G(iArr, this.f102275a.j(q(iArr)));
    }

    private static int q(int[] iArr) {
        int e10 = e(iArr);
        if (e10 == -1) {
            return 0;
        }
        return iArr[e10];
    }

    private static boolean r(int[] iArr, int[] iArr2) {
        int e10 = e(iArr);
        if (e10 != e(iArr2)) {
            return false;
        }
        for (int i10 = 0; i10 <= e10; i10++) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    private boolean s(int[] iArr) {
        if (iArr[0] == 0) {
            return false;
        }
        int e10 = e(iArr) >> 1;
        int[] iArr2 = {0, 1};
        int[] iArr3 = {0, 1};
        int d10 = this.f102275a.d();
        for (int i10 = 0; i10 < e10; i10++) {
            for (int i11 = d10 - 1; i11 >= 0; i11--) {
                iArr2 = z(iArr2, iArr2, iArr);
            }
            iArr2 = L(iArr2);
            if (e(l(b(iArr2, iArr3), iArr)) != 0) {
                return false;
            }
        }
        return true;
    }

    private int[] u(int[] iArr, int[] iArr2) {
        int e10 = e(iArr2);
        if (e10 != -1) {
            int length = iArr.length;
            int[] iArr3 = new int[length];
            int j10 = this.f102275a.j(q(iArr2));
            System.arraycopy(iArr, 0, iArr3, 0, length);
            while (e10 <= e(iArr3)) {
                iArr3 = b(G(I(iArr2, e(iArr3) - e10), this.f102275a.l(q(iArr3), j10)), iArr3);
            }
            return iArr3;
        }
        throw new ArithmeticException("Division by zero");
    }

    private int[] w(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] L = L(iArr3);
        int[] u10 = u(iArr2, iArr3);
        int[] iArr4 = {0};
        int[] u11 = u(iArr, iArr3);
        while (e(u10) != -1) {
            int[][] i10 = i(L, u10);
            int[] L2 = L(u10);
            int[] L3 = L(i10[1]);
            int[] b10 = b(iArr4, z(i10[0], u11, iArr3));
            iArr4 = L(u11);
            u11 = L(b10);
            L = L2;
            u10 = L3;
        }
        return G(iArr4, this.f102275a.j(q(L)));
    }

    private int[] z(int[] iArr, int[] iArr2, int[] iArr3) {
        return u(K(iArr, iArr2), iArr3);
    }

    public y[] A(y yVar) {
        int i10 = yVar.f102276b >> 1;
        int[] L = L(yVar.f102277c);
        int[] u10 = u(this.f102277c, yVar.f102277c);
        int[] iArr = L;
        int[] iArr2 = u10;
        int[] iArr3 = {1};
        int[] iArr4 = {0};
        int[] iArr5 = iArr3;
        while (e(iArr2) > i10) {
            int[][] i11 = i(iArr, iArr2);
            int[] iArr6 = i11[1];
            int[] b10 = b(iArr4, z(i11[0], iArr5, yVar.f102277c));
            iArr4 = iArr5;
            iArr5 = b10;
            iArr = iArr2;
            iArr2 = iArr6;
        }
        return new y[]{new y(this.f102275a, iArr2), new y(this.f102275a, iArr5)};
    }

    public y B(y[] yVarArr) {
        int length = yVarArr.length;
        int[] iArr = new int[length];
        int[] iArr2 = new int[length];
        int i10 = 0;
        while (true) {
            int[] iArr3 = this.f102277c;
            if (i10 >= iArr3.length) {
                break;
            }
            h hVar = this.f102275a;
            int i11 = iArr3[i10];
            iArr2[i10] = hVar.l(i11, i11);
            i10++;
        }
        for (int i12 = 0; i12 < length; i12++) {
            for (int i13 = 0; i13 < length; i13++) {
                int[] iArr4 = yVarArr[i13].f102277c;
                if (i12 < iArr4.length) {
                    iArr[i12] = this.f102275a.a(iArr[i12], this.f102275a.l(iArr4[i12], iArr2[i13]));
                }
            }
        }
        return new y(this.f102275a, iArr);
    }

    public y C(y yVar) {
        int[] a10 = t.a(this.f102277c);
        int[] z10 = z(a10, a10, yVar.f102277c);
        while (!r(z10, this.f102277c)) {
            a10 = L(z10);
            z10 = z(a10, a10, yVar.f102277c);
        }
        return new y(this.f102275a, a10);
    }

    public y D(y[] yVarArr) {
        int length = yVarArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr2 = yVarArr[i11].f102277c;
                if (i10 < iArr2.length) {
                    int[] iArr3 = this.f102277c;
                    if (i11 < iArr3.length) {
                        iArr[i10] = this.f102275a.a(iArr[i10], this.f102275a.l(iArr2[i10], iArr3[i11]));
                    }
                }
            }
        }
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.f102275a.n(iArr[i12]);
        }
        return new y(this.f102275a, iArr);
    }

    public void E(int i10) {
        if (this.f102275a.k(i10)) {
            this.f102277c = G(this.f102277c, i10);
            f();
            return;
        }
        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
    }

    public y F(int i10) {
        if (this.f102275a.k(i10)) {
            return new y(this.f102275a, G(this.f102277c, i10));
        }
        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
    }

    public y H(int i10) {
        return new y(this.f102275a, I(this.f102277c, i10));
    }

    public y J(y yVar) {
        return new y(this.f102275a, K(this.f102277c, yVar.f102277c));
    }

    public y a(y yVar) {
        return new y(this.f102275a, b(this.f102277c, yVar.f102277c));
    }

    public y c(int i10) {
        int[] iArr = new int[(i10 + 1)];
        iArr[i10] = 1;
        return new y(this.f102275a, b(this.f102277c, iArr));
    }

    public void d(y yVar) {
        this.f102277c = b(this.f102277c, yVar.f102277c);
        f();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof y)) {
            y yVar = (y) obj;
            return this.f102275a.equals(yVar.f102275a) && this.f102276b == yVar.f102276b && r(this.f102277c, yVar.f102277c);
        }
    }

    public y[] h(y yVar) {
        int[][] i10 = i(this.f102277c, yVar.f102277c);
        return new y[]{new y(this.f102275a, i10[0]), new y(this.f102275a, i10[1])};
    }

    public int hashCode() {
        int hashCode = this.f102275a.hashCode();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f102277c;
            if (i10 >= iArr.length) {
                return hashCode;
            }
            hashCode = (hashCode * 31) + iArr[i10];
            i10++;
        }
    }

    public int j(int i10) {
        int[] iArr = this.f102277c;
        int i11 = this.f102276b;
        int i12 = iArr[i11];
        for (int i13 = i11 - 1; i13 >= 0; i13--) {
            i12 = this.f102275a.l(i12, i10) ^ this.f102277c[i13];
        }
        return i12;
    }

    public y k(y yVar) {
        return new y(this.f102275a, l(this.f102277c, yVar.f102277c));
    }

    public int m(int i10) {
        if (i10 < 0 || i10 > this.f102276b) {
            return 0;
        }
        return this.f102277c[i10];
    }

    public int n() {
        int[] iArr = this.f102277c;
        int length = iArr.length - 1;
        if (iArr[length] == 0) {
            return -1;
        }
        return length;
    }

    public byte[] o() {
        int i10 = 8;
        int i11 = 1;
        while (this.f102275a.d() > i10) {
            i11++;
            i10 += 8;
        }
        byte[] bArr = new byte[(this.f102277c.length * i11)];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f102277c.length; i13++) {
            int i14 = 0;
            while (i14 < i10) {
                bArr[i12] = (byte) (this.f102277c[i13] >>> i14);
                i14 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public int p() {
        int i10 = this.f102276b;
        if (i10 == -1) {
            return 0;
        }
        return this.f102277c[i10];
    }

    public y t(y yVar) {
        return new y(this.f102275a, u(this.f102277c, yVar.f102277c));
    }

    public String toString() {
        String str = " Polynomial over " + this.f102275a.toString() + ": \n";
        for (int i10 = 0; i10 < this.f102277c.length; i10++) {
            str = str + this.f102275a.b(this.f102277c[i10]) + "Y^" + i10 + Marker.ANY_NON_NULL_MARKER;
        }
        return str + ";";
    }

    public y v(y yVar, y yVar2) {
        return new y(this.f102275a, w(this.f102277c, yVar.f102277c, yVar2.f102277c));
    }

    public y x(y yVar) {
        return new y(this.f102275a, w(new int[]{1}, this.f102277c, yVar.f102277c));
    }

    public y y(y yVar, y yVar2) {
        return new y(this.f102275a, z(this.f102277c, yVar.f102277c, yVar2.f102277c));
    }
}
