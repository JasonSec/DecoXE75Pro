package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class t0 extends y {

    /* renamed from: c  reason: collision with root package name */
    private v0 f51153c;

    public t0(SecureRandom secureRandom, v0 v0Var) {
        super(secureRandom, d(v0Var));
        this.f51153c = v0Var;
    }

    static int d(v0 v0Var) {
        return v0Var.b() != 0 ? v0Var.b() : v0Var.c().bitLength();
    }

    public v0 c() {
        return this.f51153c;
    }
}
