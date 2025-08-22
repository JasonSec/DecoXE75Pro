package org.bouncycastle.crypto.fpe;

import org.bouncycastle.crypto.engines.a;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.y0;
import org.bouncycastle.util.p;

public class c extends a {
    public c() {
        this(new a());
    }

    public c(f fVar) {
        super(fVar);
        if (fVar.getBlockSize() != 16) {
            throw new IllegalArgumentException("base cipher needs to be 128 bits");
        } else if (p.d("org.bouncycastle.fpe.disable")) {
            throw new UnsupportedOperationException("FPE disabled");
        }
    }

    /* access modifiers changed from: protected */
    public int a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        byte[] bArr3;
        if (this.f50297c.b() > 256) {
            bArr3 = a.f(d.r(this.f50295a, this.f50297c.b(), this.f50297c.c(), a.g(bArr), i10, i11 / 2));
        } else {
            bArr3 = d.q(this.f50295a, this.f50297c.b(), this.f50297c.c(), bArr, i10, i11);
        }
        System.arraycopy(bArr3, 0, bArr2, i12, i11);
        return i11;
    }

    /* access modifiers changed from: protected */
    public int b(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        byte[] bArr3;
        if (this.f50297c.b() > 256) {
            bArr3 = a.f(d.y(this.f50295a, this.f50297c.b(), this.f50297c.c(), a.g(bArr), i10, i11 / 2));
        } else {
            bArr3 = d.x(this.f50295a, this.f50297c.b(), this.f50297c.c(), bArr, i10, i11);
        }
        System.arraycopy(bArr3, 0, bArr2, i12, i11);
        return i11;
    }

    public String c() {
        return "FF3-1";
    }

    public void d(boolean z10, k kVar) {
        this.f50296b = z10;
        y0 y0Var = (y0) kVar;
        this.f50297c = y0Var;
        this.f50295a.a(!y0Var.d(), new n1(org.bouncycastle.util.a.L0(this.f50297c.a().a())));
        if (this.f50297c.c().length != 7) {
            throw new IllegalArgumentException("tweak should be 56 bits");
        }
    }
}
