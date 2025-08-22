package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class z0 extends y {

    /* renamed from: c  reason: collision with root package name */
    private b1 f51193c;

    public z0(SecureRandom secureRandom, b1 b1Var) {
        super(secureRandom, b1Var.b().bitLength() - 1);
        this.f51193c = b1Var;
    }

    public b1 c() {
        return this.f51193c;
    }
}
