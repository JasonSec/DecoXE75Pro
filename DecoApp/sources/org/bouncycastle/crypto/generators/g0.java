package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.util.f;

public class g0 extends c0 {

    /* renamed from: d  reason: collision with root package name */
    private final s f50400d;

    public g0() {
        this(f.b());
    }

    public g0(s sVar) {
        this.f50400d = sVar;
    }

    private byte[] k(int i10) {
        int e10 = this.f50400d.e();
        byte[] bArr = new byte[e10];
        byte[] bArr2 = new byte[i10];
        int i11 = 0;
        while (true) {
            s sVar = this.f50400d;
            byte[] bArr3 = this.f34181a;
            sVar.update(bArr3, 0, bArr3.length);
            s sVar2 = this.f50400d;
            byte[] bArr4 = this.f34182b;
            sVar2.update(bArr4, 0, bArr4.length);
            this.f50400d.doFinal(bArr, 0);
            int i12 = i10 > e10 ? e10 : i10;
            System.arraycopy(bArr, 0, bArr2, i11, i12);
            i11 += i12;
            i10 -= i12;
            if (i10 == 0) {
                return bArr2;
            }
            this.f50400d.reset();
            this.f50400d.update(bArr, 0, e10);
        }
    }

    public k d(int i10) {
        return e(i10);
    }

    public k e(int i10) {
        int i11 = i10 / 8;
        return new n1(k(i11), 0, i11);
    }

    public k f(int i10, int i11) {
        int i12 = i10 / 8;
        int i13 = i11 / 8;
        byte[] k10 = k(i12 + i13);
        return new v1(new n1(k10, 0, i12), k10, i12, i13);
    }

    public void l(byte[] bArr, byte[] bArr2) {
        super.j(bArr, bArr2, 1);
    }
}
