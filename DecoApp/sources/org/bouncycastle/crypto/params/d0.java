package org.bouncycastle.crypto.params;

import org.bouncycastle.util.a;

public class d0 extends g0 {

    /* renamed from: m  reason: collision with root package name */
    private final byte[] f50988m;

    public d0(g0 g0Var, byte[] bArr) {
        super(g0Var.a(), g0Var.b(), g0Var.e(), g0Var.c(), g0Var.f());
        this.f50988m = a.p(bArr);
    }

    public byte[] j() {
        return a.p(this.f50988m);
    }
}
