package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.s;

public class i0 extends c0 {

    /* renamed from: d  reason: collision with root package name */
    private s f50411d;

    public i0(s sVar) {
        this.f50411d = sVar;
    }

    private byte[] k() {
        int e10 = this.f50411d.e();
        byte[] bArr = new byte[e10];
        s sVar = this.f50411d;
        byte[] bArr2 = this.f34181a;
        sVar.update(bArr2, 0, bArr2.length);
        s sVar2 = this.f50411d;
        byte[] bArr3 = this.f34182b;
        sVar2.update(bArr3, 0, bArr3.length);
        this.f50411d.doFinal(bArr, 0);
        for (int i10 = 1; i10 < this.f34183c; i10++) {
            this.f50411d.update(bArr, 0, e10);
            this.f50411d.doFinal(bArr, 0);
        }
        return bArr;
    }

    public k d(int i10) {
        return e(i10);
    }

    public k e(int i10) {
        int i11 = i10 / 8;
        if (i11 <= this.f50411d.e()) {
            return new n1(k(), 0, i11);
        }
        throw new IllegalArgumentException("Can't generate a derived key " + i11 + " bytes long.");
    }

    public k f(int i10, int i11) {
        int i12 = i10 / 8;
        int i13 = i11 / 8;
        int i14 = i12 + i13;
        if (i14 <= this.f50411d.e()) {
            byte[] k10 = k();
            return new v1(new n1(k10, 0, i12), k10, i12, i13);
        }
        throw new IllegalArgumentException("Can't generate a derived key " + i14 + " bytes long.");
    }
}
