package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.t0;
import org.bouncycastle.crypto.params.v0;
import org.bouncycastle.crypto.params.w0;
import org.bouncycastle.crypto.params.x0;
import org.bouncycastle.crypto.y;

public class s implements d {

    /* renamed from: g  reason: collision with root package name */
    private t0 f50448g;

    public void a(y yVar) {
        this.f50448g = (t0) yVar;
    }

    public c b() {
        i iVar = i.f50408a;
        v0 c10 = this.f50448g.c();
        q qVar = new q(c10.c(), c10.a(), (BigInteger) null, c10.b());
        BigInteger a10 = iVar.a(qVar, this.f50448g.a());
        return new c((org.bouncycastle.crypto.params.c) new x0(iVar.b(qVar, a10), c10), (org.bouncycastle.crypto.params.c) new w0(a10, c10));
    }
}
