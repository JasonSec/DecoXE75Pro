package org.bouncycastle.pqc.crypto.sphincsplus;

import java.util.LinkedList;
import org.bouncycastle.util.a;

class b {

    /* renamed from: a  reason: collision with root package name */
    private final s f101836a;

    /* renamed from: b  reason: collision with root package name */
    k f101837b;

    public b(k kVar) {
        this.f101837b = kVar;
        this.f101836a = new s(kVar);
    }

    static int[] a(byte[] bArr, int i10, int i11) {
        int[] iArr = new int[i10];
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            iArr[i13] = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                iArr[i13] = iArr[i13] ^ (((bArr[i12 >> 3] >> (i12 & 7)) & 1) << i14);
                i12++;
            }
        }
        return iArr;
    }

    public byte[] b(h[] hVarArr, byte[] bArr, byte[] bArr2, a aVar) {
        byte[] bArr3 = bArr2;
        a aVar2 = aVar;
        int i10 = 2;
        byte[][] bArr4 = new byte[2][];
        k kVar = this.f101837b;
        int i11 = kVar.f101868j;
        byte[][] bArr5 = new byte[i11][];
        int i12 = kVar.f101871m;
        int[] a10 = a(bArr, i11, kVar.f101867i);
        int i13 = 0;
        while (i13 < this.f101837b.f101868j) {
            int i14 = a10[i13];
            byte[] b10 = hVarArr[i13].b();
            aVar2.l(0);
            int i15 = (i13 * i12) + i14;
            aVar2.m(i15);
            bArr4[0] = this.f101837b.a(bArr3, aVar2, b10);
            byte[][] a11 = hVarArr[i13].a();
            aVar2.m(i15);
            int i16 = 0;
            while (i16 < this.f101837b.f101867i) {
                int i17 = i16 + 1;
                aVar2.l(i17);
                if ((i14 / (1 << i16)) % i10 == 0) {
                    aVar2.m(aVar.e() / i10);
                    bArr4[1] = this.f101837b.b(bArr3, aVar2, bArr4[0], a11[i16]);
                } else {
                    aVar2.m((aVar.e() - 1) / 2);
                    bArr4[1] = this.f101837b.b(bArr3, aVar2, a11[i16], bArr4[0]);
                }
                bArr4[0] = bArr4[1];
                i16 = i17;
                i10 = 2;
            }
            bArr5[i13] = bArr4[0];
            i13++;
            i10 = 2;
        }
        a aVar3 = new a(aVar2);
        aVar3.n(4);
        aVar3.i(aVar.a());
        return this.f101837b.f(bArr3, aVar3, a.E(bArr5));
    }

    /* access modifiers changed from: package-private */
    public byte[] c(byte[] bArr, byte[] bArr2, a aVar) {
        a aVar2 = new a(aVar);
        byte[][] bArr3 = new byte[this.f101837b.f101868j][];
        int i10 = 0;
        while (true) {
            k kVar = this.f101837b;
            if (i10 < kVar.f101868j) {
                bArr3[i10] = e(bArr, i10 * kVar.f101871m, kVar.f101867i, bArr2, aVar);
                i10++;
            } else {
                aVar2.n(4);
                aVar2.i(aVar.a());
                return this.f101837b.f(bArr2, aVar2, a.E(bArr3));
            }
        }
    }

    public h[] d(byte[] bArr, byte[] bArr2, byte[] bArr3, a aVar) {
        b bVar = this;
        a aVar2 = aVar;
        k kVar = bVar.f101837b;
        int[] a10 = a(bArr, kVar.f101868j, kVar.f101867i);
        k kVar2 = bVar.f101837b;
        h[] hVarArr = new h[kVar2.f101868j];
        int i10 = kVar2.f101871m;
        int i11 = 0;
        int i12 = 0;
        while (i12 < bVar.f101837b.f101868j) {
            int i13 = a10[i12];
            aVar2.l(i11);
            int i14 = i12 * i10;
            aVar2.m(i14 + i13);
            byte[] d10 = bVar.f101837b.d(bArr2, aVar2);
            byte[][] bArr4 = new byte[bVar.f101837b.f101867i][];
            int i15 = i11;
            while (i15 < bVar.f101837b.f101867i) {
                int i16 = 1 << i15;
                int i17 = i15;
                byte[][] bArr5 = bArr4;
                bArr5[i17] = e(bArr2, i14 + ((1 ^ (i13 / i16)) * i16), i15, bArr3, aVar);
                i15 = i17 + 1;
                d10 = d10;
                bArr4 = bArr5;
                bVar = this;
            }
            hVarArr[i12] = new h(d10, bArr4);
            i12++;
            i11 = 0;
            bVar = this;
        }
        return hVarArr;
    }

    /* access modifiers changed from: package-private */
    public byte[] e(byte[] bArr, int i10, int i11, byte[] bArr2, a aVar) {
        a aVar2 = new a(aVar);
        LinkedList linkedList = new LinkedList();
        int i12 = 1 << i11;
        if (i10 % i12 != 0) {
            return null;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            aVar2.l(0);
            int i14 = i10 + i13;
            aVar2.m(i14);
            byte[] a10 = this.f101837b.a(bArr2, aVar2, this.f101837b.d(bArr, aVar2));
            aVar2.l(1);
            aVar2.m(i14);
            while (!linkedList.isEmpty() && ((e) linkedList.get(0)).f101847b == aVar2.d()) {
                aVar2.m((aVar2.e() - 1) / 2);
                a10 = this.f101837b.b(bArr2, aVar2, ((e) linkedList.remove(0)).f101846a, a10);
                aVar2.l(aVar2.d() + 1);
            }
            linkedList.add(0, new e(a10, aVar2.d()));
        }
        return ((e) linkedList.get(0)).f101846a;
    }
}
