package org.bouncycastle.crypto.generators;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.params.p2;
import org.bouncycastle.crypto.y;

public class p0 implements d {

    /* renamed from: g  reason: collision with root package name */
    private SecureRandom f50445g;

    public void a(y yVar) {
        this.f50445g = yVar.a();
    }

    public c b() {
        p2 p2Var = new p2(this.f50445g);
        return new c((org.bouncycastle.crypto.params.c) p2Var.g(), (org.bouncycastle.crypto.params.c) p2Var);
    }
}
