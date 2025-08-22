package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.x;

public class u {

    /* renamed from: a  reason: collision with root package name */
    private d f50452a;

    /* renamed from: b  reason: collision with root package name */
    private x f50453b;

    public u(d dVar, x xVar) {
        this.f50452a = dVar;
        this.f50453b = xVar;
    }

    public org.bouncycastle.crypto.u a() {
        return new org.bouncycastle.crypto.u(this.f50452a.b(), this.f50453b);
    }
}
