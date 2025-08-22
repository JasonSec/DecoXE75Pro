package org.bouncycastle.pqc.crypto.sphincsplus;

import java.util.LinkedList;
import org.bouncycastle.util.a;

class c {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f101838a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f101839b;

    /* renamed from: c  reason: collision with root package name */
    k f101840c;

    /* renamed from: d  reason: collision with root package name */
    s f101841d;

    /* renamed from: e  reason: collision with root package name */
    final byte[] f101842e;

    public c(k kVar, byte[] bArr, byte[] bArr2) {
        this.f101838a = bArr;
        this.f101839b = bArr2;
        this.f101840c = kVar;
        this.f101841d = new s(kVar);
        a aVar = new a();
        aVar.j(kVar.f101866h - 1);
        aVar.k(0);
        if (bArr != null) {
            this.f101842e = d(bArr, bArr2, aVar);
        } else {
            this.f101842e = null;
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] a(byte[] bArr, long j10, int i10) {
        long j11 = j10;
        a aVar = new a();
        aVar.j(0);
        aVar.k(j11);
        a aVar2 = aVar;
        i f10 = f(bArr, this.f101838a, i10, this.f101839b, aVar2);
        int i11 = this.f101840c.f101866h;
        i[] iVarArr = new i[i11];
        iVarArr[0] = f10;
        aVar.j(0);
        aVar.k(j11);
        byte[] e10 = e(i10, f10, bArr, this.f101839b, aVar2);
        int i12 = 1;
        while (true) {
            k kVar = this.f101840c;
            if (i12 >= kVar.f101866h) {
                break;
            }
            int i13 = kVar.f101870l;
            int i14 = (int) (((long) ((1 << i13) - 1)) & j11);
            j11 >>>= i13;
            aVar.j(i12);
            aVar.k(j11);
            int i15 = i14;
            i f11 = f(e10, this.f101838a, i14, this.f101839b, aVar);
            iVarArr[i12] = f11;
            if (i12 < this.f101840c.f101866h - 1) {
                e10 = e(i15, f11, e10, this.f101839b, aVar);
            }
            i12++;
        }
        byte[][] bArr2 = new byte[i11][];
        for (int i16 = 0; i16 != i11; i16++) {
            i iVar = iVarArr[i16];
            bArr2[i16] = a.B(iVar.f101855a, a.E(iVar.f101856b));
        }
        return a.E(bArr2);
    }

    /* access modifiers changed from: package-private */
    public byte[] b(byte[] bArr, int i10, int i11, byte[] bArr2, a aVar) {
        a aVar2 = new a(aVar);
        LinkedList linkedList = new LinkedList();
        int i12 = 1 << i11;
        if (i10 % i12 != 0) {
            return null;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            aVar2.n(0);
            int i14 = i10 + i13;
            aVar2.i(i14);
            byte[] d10 = this.f101841d.d(bArr, bArr2, aVar2);
            aVar2.n(2);
            aVar2.l(1);
            aVar2.m(i14);
            while (!linkedList.isEmpty() && ((e) linkedList.get(0)).f101847b == aVar2.d()) {
                aVar2.m((aVar2.e() - 1) / 2);
                d10 = this.f101840c.b(bArr2, aVar2, ((e) linkedList.remove(0)).f101846a, d10);
                aVar2.l(aVar2.d() + 1);
            }
            linkedList.add(0, new e(d10, aVar2.d()));
        }
        return ((e) linkedList.get(0)).f101846a;
    }

    public boolean c(byte[] bArr, i[] iVarArr, byte[] bArr2, long j10, int i10, byte[] bArr3) {
        a aVar = new a();
        i iVar = iVarArr[0];
        aVar.j(0);
        aVar.k(j10);
        byte[] e10 = e(i10, iVar, bArr, bArr2, aVar);
        int i11 = 1;
        while (true) {
            k kVar = this.f101840c;
            if (i11 >= kVar.f101866h) {
                return a.g(bArr3, e10);
            }
            int i12 = kVar.f101870l;
            j10 >>>= i12;
            i iVar2 = iVarArr[i11];
            aVar.j(i11);
            aVar.k(j10);
            e10 = e((int) (((long) ((1 << i12) - 1)) & j10), iVar2, e10, bArr2, aVar);
            i11++;
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] d(byte[] bArr, byte[] bArr2, a aVar) {
        return b(bArr, 0, this.f101840c.f101870l, bArr2, aVar);
    }

    /* access modifiers changed from: package-private */
    public byte[] e(int i10, i iVar, byte[] bArr, byte[] bArr2, a aVar) {
        a aVar2 = new a(aVar);
        int i11 = 0;
        aVar2.n(0);
        aVar2.i(i10);
        byte[] a10 = iVar.a();
        byte[][] b10 = iVar.b();
        byte[] c10 = this.f101841d.c(a10, bArr, bArr2, aVar2);
        aVar2.n(2);
        aVar2.m(i10);
        while (i11 < this.f101840c.f101870l) {
            int i12 = i11 + 1;
            aVar2.l(i12);
            if ((i10 / (1 << i11)) % 2 == 0) {
                aVar2.m(aVar2.e() / 2);
                c10 = this.f101840c.b(bArr2, aVar2, c10, b10[i11]);
            } else {
                aVar2.m((aVar2.e() - 1) / 2);
                c10 = this.f101840c.b(bArr2, aVar2, b10[i11], c10);
            }
            i11 = i12;
        }
        return c10;
    }

    /* access modifiers changed from: package-private */
    public i f(byte[] bArr, byte[] bArr2, int i10, byte[] bArr3, a aVar) {
        byte[][] bArr4 = new byte[this.f101840c.f101870l][];
        for (int i11 = 0; i11 < this.f101840c.f101870l; i11++) {
            int i12 = 1 << i11;
            bArr4[i11] = b(bArr2, (1 ^ (i10 / i12)) * i12, i11, bArr3, aVar);
        }
        a aVar2 = new a(aVar);
        aVar2.n(0);
        aVar2.i(i10);
        return new i(this.f101841d.e(bArr, bArr2, bArr3, aVar2), bArr4);
    }
}
