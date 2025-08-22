package org.bouncycastle.pqc.crypto.lms;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.y;

public class r implements d {

    /* renamed from: g  reason: collision with root package name */
    q f101492g;

    public void a(y yVar) {
        this.f101492g = (q) yVar;
    }

    public c b() {
        SecureRandom a10 = this.f101492g.a();
        byte[] bArr = new byte[16];
        a10.nextBytes(bArr);
        byte[] bArr2 = new byte[32];
        a10.nextBytes(bArr2);
        u a11 = m.a(this.f101492g.c().b(), this.f101492g.c().a(), 0, bArr, bArr2);
        return new c((org.bouncycastle.crypto.params.c) a11.s(), (org.bouncycastle.crypto.params.c) a11);
    }
}
