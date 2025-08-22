package org.bouncycastle.pqc.math.linearalgebra;

import org.bouncycastle.util.a;

public class j extends c0 {

    /* renamed from: b  reason: collision with root package name */
    private h f102223b;

    /* renamed from: c  reason: collision with root package name */
    private int[] f102224c;

    public j(h hVar, byte[] bArr) {
        this.f102223b = new h(hVar);
        int i10 = 8;
        int i11 = 1;
        while (hVar.d() > i10) {
            i11++;
            i10 += 8;
        }
        if (bArr.length % i11 == 0) {
            int length = bArr.length / i11;
            this.f102207a = length;
            this.f102224c = new int[length];
            int i12 = 0;
            int i13 = 0;
            while (i12 < this.f102224c.length) {
                int i14 = 0;
                while (i14 < i10) {
                    int[] iArr = this.f102224c;
                    iArr[i12] = ((bArr[i13] & 255) << i14) | iArr[i12];
                    i14 += 8;
                    i13++;
                }
                if (hVar.k(this.f102224c[i12])) {
                    i12++;
                } else {
                    throw new IllegalArgumentException("Byte array is not an encoded vector over the given finite field.");
                }
            }
            return;
        }
        throw new IllegalArgumentException("Byte array is not an encoded vector over the given finite field.");
    }

    public j(h hVar, int[] iArr) {
        this.f102223b = hVar;
        this.f102207a = iArr.length;
        int length = iArr.length - 1;
        while (length >= 0) {
            if (hVar.k(iArr[length])) {
                length--;
            } else {
                throw new ArithmeticException("Element array is not specified over the given finite field.");
            }
        }
        this.f102224c = t.a(iArr);
    }

    public j(j jVar) {
        this.f102223b = new h(jVar.f102223b);
        this.f102207a = jVar.f102207a;
        this.f102224c = t.a(jVar.f102224c);
    }

    public c0 a(c0 c0Var) {
        throw new RuntimeException("not implemented");
    }

    public byte[] b() {
        int i10 = 8;
        int i11 = 1;
        while (this.f102223b.d() > i10) {
            i11++;
            i10 += 8;
        }
        byte[] bArr = new byte[(this.f102224c.length * i11)];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f102224c.length; i13++) {
            int i14 = 0;
            while (i14 < i10) {
                bArr[i12] = (byte) (this.f102224c[i13] >>> i14);
                i14 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public boolean d() {
        for (int length = this.f102224c.length - 1; length >= 0; length--) {
            if (this.f102224c[length] != 0) {
                return false;
            }
        }
        return true;
    }

    public c0 e(x xVar) {
        int[] c10 = xVar.c();
        int i10 = this.f102207a;
        if (i10 == c10.length) {
            int[] iArr = new int[i10];
            for (int i11 = 0; i11 < c10.length; i11++) {
                iArr[i11] = this.f102224c[c10[i11]];
            }
            return new j(this.f102223b, iArr);
        }
        throw new ArithmeticException("permutation size and vector size mismatch");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (!this.f102223b.equals(jVar.f102223b)) {
            return false;
        }
        return t.b(this.f102224c, jVar.f102224c);
    }

    public h f() {
        return this.f102223b;
    }

    public int[] g() {
        return t.a(this.f102224c);
    }

    public int hashCode() {
        return (this.f102223b.hashCode() * 31) + a.v0(this.f102224c);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < this.f102224c.length; i10++) {
            for (int i11 = 0; i11 < this.f102223b.d(); i11++) {
                stringBuffer.append(((1 << (i11 & 31)) & this.f102224c[i10]) != 0 ? '1' : '0');
            }
            stringBuffer.append(' ');
        }
        return stringBuffer.toString();
    }
}
