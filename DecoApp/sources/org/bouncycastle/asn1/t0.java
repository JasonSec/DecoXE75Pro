package org.bouncycastle.asn1;

import java.io.IOException;

abstract class t0 extends p0 {

    /* renamed from: b  reason: collision with root package name */
    final m0 f96989b;

    t0(Class cls, int i10) {
        super(cls);
        this.f96989b = m0.a(0, i10);
    }

    /* access modifiers changed from: package-private */
    public final c0 b(c0 c0Var) {
        if (this.f96705a.isInstance(c0Var)) {
            return c0Var;
        }
        throw new IllegalStateException("unexpected object: " + c0Var.getClass().getName());
    }

    /* access modifiers changed from: package-private */
    public final c0 c(byte[] bArr) throws IOException {
        return b(c0.V(bArr));
    }

    /* access modifiers changed from: package-private */
    public c0 d(f0 f0Var) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    /* access modifiers changed from: package-private */
    public c0 e(f2 f2Var) {
        throw new IllegalStateException("unexpected implicit primitive encoding");
    }

    /* access modifiers changed from: package-private */
    public final c0 f(n0 n0Var, boolean z10) {
        if (128 == n0Var.u()) {
            return b(n0Var.f0(z10, this));
        }
        throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
    }

    /* access modifiers changed from: package-private */
    public final m0 g() {
        return this.f96989b;
    }
}
