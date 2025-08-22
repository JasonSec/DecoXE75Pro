package org.bouncycastle.crypto.generators;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.params.m2;
import org.bouncycastle.crypto.y;

public class o0 implements d {

    /* renamed from: g  reason: collision with root package name */
    private SecureRandom f50442g;

    public void a(y yVar) {
        this.f50442g = yVar.a();
    }

    public c b() {
        m2 m2Var = new m2(this.f50442g);
        return new c((org.bouncycastle.crypto.params.c) m2Var.g(), (org.bouncycastle.crypto.params.c) m2Var);
    }
}
