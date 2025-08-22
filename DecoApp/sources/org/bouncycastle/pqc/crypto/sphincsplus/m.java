package org.bouncycastle.pqc.crypto.sphincsplus;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.y;

public class m implements d {

    /* renamed from: g  reason: collision with root package name */
    private SecureRandom f101881g;

    /* renamed from: h  reason: collision with root package name */
    private o f101882h;

    private byte[] c(int i10) {
        byte[] bArr = new byte[i10];
        this.f101881g.nextBytes(bArr);
        return bArr;
    }

    public void a(y yVar) {
        this.f101881g = yVar.a();
        this.f101882h = ((l) yVar).c();
    }

    public c b() {
        k a10 = this.f101882h.a();
        j jVar = new j(c(a10.f101860b), c(a10.f101860b));
        byte[] c10 = c(a10.f101860b);
        f fVar = new f(c10, new c(a10, jVar.f101857a, c10).f101842e);
        return new c((org.bouncycastle.crypto.params.c) new q(this.f101882h, fVar), (org.bouncycastle.crypto.params.c) new p(this.f101882h, jVar, fVar));
    }
}
