package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.macs.j;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.params.z1;
import org.bouncycastle.util.a;

public class a0 implements l0 {

    /* renamed from: a  reason: collision with root package name */
    private z f49691a = new z();

    /* renamed from: b  reason: collision with root package name */
    private j f49692b = new j();

    public void a(boolean z10, k kVar) {
        if (kVar instanceof w1) {
            kVar = ((w1) kVar).a();
        }
        z1 z1Var = (z1) kVar;
        this.f49691a.a(z10, z1Var.a());
        this.f49692b.a(new v1(z1Var.a(), z1Var.b()));
    }

    public String b() {
        return "GOST28147Wrap";
    }

    public byte[] c(byte[] bArr, int i10, int i11) {
        this.f49692b.update(bArr, i10, i11);
        byte[] bArr2 = new byte[(this.f49692b.c() + i11)];
        this.f49691a.d(bArr, i10, bArr2, 0);
        this.f49691a.d(bArr, i10 + 8, bArr2, 8);
        this.f49691a.d(bArr, i10 + 16, bArr2, 16);
        this.f49691a.d(bArr, i10 + 24, bArr2, 24);
        this.f49692b.doFinal(bArr2, i11);
        return bArr2;
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        int c10 = i11 - this.f49692b.c();
        byte[] bArr2 = new byte[c10];
        this.f49691a.d(bArr, i10, bArr2, 0);
        this.f49691a.d(bArr, i10 + 8, bArr2, 8);
        this.f49691a.d(bArr, i10 + 16, bArr2, 16);
        this.f49691a.d(bArr, i10 + 24, bArr2, 24);
        byte[] bArr3 = new byte[this.f49692b.c()];
        this.f49692b.update(bArr2, 0, c10);
        this.f49692b.doFinal(bArr3, 0);
        byte[] bArr4 = new byte[this.f49692b.c()];
        System.arraycopy(bArr, (i10 + i11) - 4, bArr4, 0, this.f49692b.c());
        if (a.I(bArr3, bArr4)) {
            return bArr2;
        }
        throw new IllegalStateException("mac mismatch");
    }
}
