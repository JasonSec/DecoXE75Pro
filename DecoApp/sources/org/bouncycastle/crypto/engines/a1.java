package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.b;
import org.bouncycastle.crypto.k;

public class a1 implements b {

    /* renamed from: a  reason: collision with root package name */
    private z0 f49693a;

    public void a(boolean z10, k kVar) {
        if (this.f49693a == null) {
            this.f49693a = new z0();
        }
        this.f49693a.e(z10, kVar);
    }

    public int b() {
        return this.f49693a.d();
    }

    public int c() {
        return this.f49693a.c();
    }

    public byte[] d(byte[] bArr, int i10, int i11) {
        z0 z0Var = this.f49693a;
        if (z0Var != null) {
            return z0Var.b(z0Var.f(z0Var.a(bArr, i10, i11)));
        }
        throw new IllegalStateException("RSA engine not initialised");
    }
}
