package org.bouncycastle.pqc.crypto.sphincsplus;

import org.bouncycastle.util.a;
import org.bouncycastle.util.o;

class s {

    /* renamed from: a  reason: collision with root package name */
    private final k f101915a;

    /* renamed from: b  reason: collision with root package name */
    private final int f101916b;

    s(k kVar) {
        this.f101915a = kVar;
        this.f101916b = kVar.f101861c;
    }

    /* access modifiers changed from: package-private */
    public int[] a(byte[] bArr, int i10, int i11) {
        int[] iArr = new int[i11];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        byte b10 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            if (i12 == 0) {
                b10 = bArr[i13];
                i13++;
                i12 += 8;
            }
            i12 -= this.f101915a.f101862d;
            iArr[i14] = (b10 >>> i12) & (i10 - 1);
            i14++;
        }
        return iArr;
    }

    /* access modifiers changed from: package-private */
    public byte[] b(byte[] bArr, int i10, int i11, byte[] bArr2, a aVar) {
        if (i11 == 0) {
            return a.p(bArr);
        }
        int i12 = i10 + i11;
        if (i12 > this.f101916b - 1) {
            return null;
        }
        byte[] b10 = b(bArr, i10, i11 - 1, bArr2, aVar);
        aVar.h(i12 - 1);
        return this.f101915a.a(bArr2, aVar, b10);
    }

    public byte[] c(byte[] bArr, byte[] bArr2, byte[] bArr3, a aVar) {
        k kVar;
        a aVar2 = aVar;
        a aVar3 = new a(aVar2);
        int[] a10 = a(bArr2, this.f101916b, this.f101915a.f101864f);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            kVar = this.f101915a;
            if (i10 >= kVar.f101864f) {
                break;
            }
            i11 += (this.f101916b - 1) - a10[i10];
            i10++;
        }
        int i12 = kVar.f101865g;
        int i13 = kVar.f101862d;
        int[] F = a.F(a10, a(a.W(o.k(i11 << (8 - ((i12 * i13) % 8))), 4 - (((i12 * i13) + 7) / 8), 4), this.f101916b, this.f101915a.f101865g));
        k kVar2 = this.f101915a;
        byte[] bArr4 = new byte[kVar2.f101860b];
        byte[][] bArr5 = new byte[kVar2.f101863e][];
        for (int i14 = 0; i14 < this.f101915a.f101863e; i14++) {
            aVar2.g(i14);
            int i15 = this.f101915a.f101860b;
            System.arraycopy(bArr, i14 * i15, bArr4, 0, i15);
            int i16 = F[i14];
            bArr5[i14] = b(bArr4, i16, (this.f101916b - 1) - i16, bArr3, aVar);
        }
        aVar3.n(1);
        aVar3.i(aVar.a());
        return this.f101915a.f(bArr3, aVar3, a.E(bArr5));
    }

    /* access modifiers changed from: package-private */
    public byte[] d(byte[] bArr, byte[] bArr2, a aVar) {
        a aVar2 = new a(aVar);
        byte[][] bArr3 = new byte[this.f101915a.f101863e][];
        for (int i10 = 0; i10 < this.f101915a.f101863e; i10++) {
            a aVar3 = new a(aVar);
            aVar3.g(i10);
            aVar3.h(0);
            bArr3[i10] = b(this.f101915a.d(bArr, aVar3), 0, this.f101916b - 1, bArr2, aVar3);
        }
        aVar2.n(1);
        aVar2.i(aVar.a());
        return this.f101915a.f(bArr2, aVar2, a.E(bArr3));
    }

    public byte[] e(byte[] bArr, byte[] bArr2, byte[] bArr3, a aVar) {
        k kVar;
        a aVar2 = new a(aVar);
        int[] a10 = a(bArr, this.f101916b, this.f101915a.f101864f);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            kVar = this.f101915a;
            if (i10 >= kVar.f101864f) {
                break;
            }
            i11 += (this.f101916b - 1) - a10[i10];
            i10++;
        }
        int i12 = kVar.f101862d;
        if (i12 % 8 != 0) {
            i11 <<= 8 - ((kVar.f101865g * i12) % 8);
        }
        byte[] k10 = o.k(i11);
        int[] F = a.F(a10, a(a.W(k10, ((kVar.f101865g * i12) + 7) / 8, k10.length), this.f101916b, this.f101915a.f101865g));
        byte[][] bArr4 = new byte[this.f101915a.f101863e][];
        for (int i13 = 0; i13 < this.f101915a.f101863e; i13++) {
            aVar2.g(i13);
            aVar2.h(0);
            bArr4[i13] = b(this.f101915a.d(bArr2, aVar2), 0, F[i13], bArr3, aVar2);
        }
        return a.E(bArr4);
    }
}
