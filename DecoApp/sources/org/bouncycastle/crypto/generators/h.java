package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.params.m;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.r;
import org.bouncycastle.crypto.params.s;
import org.bouncycastle.crypto.y;

public class h implements d {

    /* renamed from: g  reason: collision with root package name */
    private m f50401g;

    public void a(y yVar) {
        this.f50401g = (m) yVar;
    }

    public c b() {
        i iVar = i.f50408a;
        q c10 = this.f50401g.c();
        BigInteger a10 = iVar.a(c10, this.f50401g.a());
        return new c((org.bouncycastle.crypto.params.c) new s(iVar.b(c10, a10), c10), (org.bouncycastle.crypto.params.c) new r(a10, c10));
    }
}
