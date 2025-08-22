package org.bouncycastle.pqc.crypto.sphincs;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.y;
import org.bouncycastle.pqc.crypto.sphincs.l;

public class f implements d {

    /* renamed from: g  reason: collision with root package name */
    private SecureRandom f101804g;

    /* renamed from: h  reason: collision with root package name */
    private s f101805h;

    public void a(y yVar) {
        this.f101804g = yVar.a();
        this.f101805h = ((e) yVar).c();
    }

    public c b() {
        l.a aVar = new l.a();
        byte[] bArr = new byte[1088];
        this.f101804g.nextBytes(bArr);
        byte[] bArr2 = new byte[1056];
        System.arraycopy(bArr, 32, bArr2, 0, 1024);
        aVar.f101813a = 11;
        aVar.f101814b = 0;
        aVar.f101815c = 0;
        l.c(new a(this.f101805h), bArr2, 1024, 5, bArr, aVar, bArr2, 0);
        return new c((org.bouncycastle.crypto.params.c) new j(bArr2, this.f101805h.b()), (org.bouncycastle.crypto.params.c) new i(bArr, this.f101805h.b()));
    }
}
