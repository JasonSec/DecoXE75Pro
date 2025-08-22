package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;
import org.bouncycastle.util.a;

public class x {

    /* renamed from: a  reason: collision with root package name */
    private int[] f102273a;

    public x(int i10) {
        if (i10 > 0) {
            this.f102273a = new int[i10];
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                this.f102273a[i11] = i11;
            }
            return;
        }
        throw new IllegalArgumentException("invalid length");
    }

    public x(int i10, SecureRandom secureRandom) {
        if (i10 > 0) {
            this.f102273a = new int[i10];
            int[] iArr = new int[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                iArr[i11] = i11;
            }
            int i12 = i10;
            for (int i13 = 0; i13 < i10; i13++) {
                int a10 = b0.a(secureRandom, i12);
                i12--;
                this.f102273a[i13] = iArr[a10];
                iArr[a10] = iArr[i12];
            }
            return;
        }
        throw new IllegalArgumentException("invalid length");
    }

    public x(byte[] bArr) {
        if (bArr.length > 4) {
            int g10 = v.g(bArr, 0);
            int e10 = u.e(g10 - 1);
            if (bArr.length == (g10 * e10) + 4) {
                this.f102273a = new int[g10];
                for (int i10 = 0; i10 < g10; i10++) {
                    this.f102273a[i10] = v.h(bArr, (i10 * e10) + 4, e10);
                }
                if (!d(this.f102273a)) {
                    throw new IllegalArgumentException("invalid encoding");
                }
                return;
            }
            throw new IllegalArgumentException("invalid encoding");
        }
        throw new IllegalArgumentException("invalid encoding");
    }

    public x(int[] iArr) {
        if (d(iArr)) {
            this.f102273a = t.a(iArr);
            return;
        }
        throw new IllegalArgumentException("array is not a permutation vector");
    }

    private boolean d(int[] iArr) {
        boolean[] zArr = new boolean[r0];
        for (int i10 : iArr) {
            if (i10 < 0 || i10 >= r0 || zArr[i10]) {
                return false;
            }
            zArr[i10] = true;
        }
        return true;
    }

    public x a() {
        x xVar = new x(this.f102273a.length);
        for (int length = this.f102273a.length - 1; length >= 0; length--) {
            xVar.f102273a[this.f102273a[length]] = length;
        }
        return xVar;
    }

    public byte[] b() {
        int length = this.f102273a.length;
        int e10 = u.e(length - 1);
        byte[] bArr = new byte[((length * e10) + 4)];
        v.a(length, bArr, 0);
        for (int i10 = 0; i10 < length; i10++) {
            v.b(this.f102273a[i10], bArr, (i10 * e10) + 4, e10);
        }
        return bArr;
    }

    public int[] c() {
        return t.a(this.f102273a);
    }

    public x e(x xVar) {
        int length = xVar.f102273a.length;
        int[] iArr = this.f102273a;
        if (length == iArr.length) {
            x xVar2 = new x(iArr.length);
            for (int length2 = this.f102273a.length - 1; length2 >= 0; length2--) {
                xVar2.f102273a[length2] = this.f102273a[xVar.f102273a[length2]];
            }
            return xVar2;
        }
        throw new IllegalArgumentException("length mismatch");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        return t.b(this.f102273a, ((x) obj).f102273a);
    }

    public int hashCode() {
        return a.v0(this.f102273a);
    }

    public String toString() {
        String str = "[" + this.f102273a[0];
        for (int i10 = 1; i10 < this.f102273a.length; i10++) {
            str = str + ", " + this.f102273a[i10];
        }
        return str + "]";
    }
}
