package org.bouncycastle.crypto.params;

import org.bouncycastle.asn1.y;

public class h0 extends k0 {

    /* renamed from: n  reason: collision with root package name */
    private final y f51035n;

    /* renamed from: o  reason: collision with root package name */
    private final y f51036o;

    /* renamed from: p  reason: collision with root package name */
    private final y f51037p;

    public h0(g0 g0Var, y yVar, y yVar2) {
        this(g0Var, yVar, yVar2, (y) null);
    }

    public h0(g0 g0Var, y yVar, y yVar2, y yVar3) {
        super(yVar, g0Var);
        if (!(g0Var instanceof k0) || yVar.T(((k0) g0Var).j())) {
            this.f51035n = yVar;
            this.f51036o = yVar2;
            this.f51037p = yVar3;
            return;
        }
        throw new IllegalArgumentException("named parameters do not match publicKeyParamSet value");
    }

    public y k() {
        return this.f51036o;
    }

    public y l() {
        return this.f51037p;
    }

    public y m() {
        return this.f51035n;
    }
}
