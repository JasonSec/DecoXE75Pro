package org.bouncycastle.crypto.generators;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.params.r0;
import org.bouncycastle.crypto.y;

public class r implements d {

    /* renamed from: g  reason: collision with root package name */
    private SecureRandom f50447g;

    public void a(y yVar) {
        this.f50447g = yVar.a();
    }

    public c b() {
        r0 r0Var = new r0(this.f50447g);
        return new c((org.bouncycastle.crypto.params.c) r0Var.g(), (org.bouncycastle.crypto.params.c) r0Var);
    }
}
