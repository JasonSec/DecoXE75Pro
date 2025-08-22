package org.bouncycastle.crypto.fpe;

import org.bouncycastle.crypto.engines.a;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.y0;
import org.bouncycastle.util.p;

public class b extends a {
    public b() {
        this(new a());
    }

    public b(f fVar) {
        super(fVar);
        if (fVar.getBlockSize() != 16) {
            throw new IllegalArgumentException("base cipher needs to be 128 bits");
        } else if (p.d("org.bouncycastle.fpe.disable") || p.d("org.bouncycastle.fpe.disable_ff1")) {
            throw new UnsupportedOperationException("FF1 encryption disabled");
        }
    }

    /* access modifiers changed from: protected */
    public int a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        byte[] bArr3;
        if (this.f50297c.b() > 256) {
            bArr3 = a.f(d.o(this.f50295a, this.f50297c.b(), this.f50297c.c(), a.g(bArr), i10, i11 / 2));
        } else {
            bArr3 = d.n(this.f50295a, this.f50297c.b(), this.f50297c.c(), bArr, i10, i11);
        }
        System.arraycopy(bArr3, 0, bArr2, i12, i11);
        return i11;
    }

    /* access modifiers changed from: protected */
    public int b(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        byte[] bArr3;
        if (this.f50297c.b() > 256) {
            bArr3 = a.f(d.v(this.f50295a, this.f50297c.b(), this.f50297c.c(), a.g(bArr), i10, i11 / 2));
        } else {
            bArr3 = d.u(this.f50295a, this.f50297c.b(), this.f50297c.c(), bArr, i10, i11);
        }
        System.arraycopy(bArr3, 0, bArr2, i12, i11);
        return i11;
    }

    public String c() {
        return "FF1";
    }

    public void d(boolean z10, k kVar) {
        this.f50296b = z10;
        y0 y0Var = (y0) kVar;
        this.f50297c = y0Var;
        this.f50295a.a(!y0Var.d(), this.f50297c.a());
    }
}
