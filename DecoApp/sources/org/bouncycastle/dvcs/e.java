package org.bouncycastle.dvcs;

import org.bouncycastle.asn1.cms.n;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.y;

public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private final n f67745a;

    protected e(n nVar) {
        this.f67745a = nVar;
    }

    public abstract h a();

    public y b() {
        return this.f67745a.K();
    }
}
