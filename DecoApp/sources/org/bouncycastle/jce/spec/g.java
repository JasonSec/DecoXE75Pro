package org.bouncycastle.jce.spec;

import org.bouncycastle.math.ec.i;

public class g extends a {

    /* renamed from: b  reason: collision with root package name */
    private i f99794b;

    public g(i iVar, e eVar) {
        super(eVar);
        this.f99794b = iVar.i() != null ? iVar.B() : iVar;
    }

    public i b() {
        return this.f99794b;
    }
}
