package org.bouncycastle.crypto.generators;

import java.security.SecureRandom;
import org.bouncycastle.crypto.c;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.params.o0;
import org.bouncycastle.crypto.y;

public class q implements d {

    /* renamed from: g  reason: collision with root package name */
    private SecureRandom f50446g;

    public void a(y yVar) {
        this.f50446g = yVar.a();
    }

    public c b() {
        o0 o0Var = new o0(this.f50446g);
        return new c((org.bouncycastle.crypto.params.c) o0Var.g(), (org.bouncycastle.crypto.params.c) o0Var);
    }
}
