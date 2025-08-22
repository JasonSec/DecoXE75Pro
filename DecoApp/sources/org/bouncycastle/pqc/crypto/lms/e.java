package org.bouncycastle.pqc.crypto.lms;

import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.y;

public class e implements d {

    /* renamed from: g  reason: collision with root package name */
    d f101455g;

    public void a(y yVar) {
        this.f101455g = (d) yVar;
    }

    public c b() {
        f a10 = c.a(this.f101455g);
        return new c((org.bouncycastle.crypto.params.c) a10.n(), (org.bouncycastle.crypto.params.c) a10);
    }
}
