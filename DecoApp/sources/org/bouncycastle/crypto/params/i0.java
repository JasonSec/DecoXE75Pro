package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class i0 extends y {

    /* renamed from: c  reason: collision with root package name */
    private g0 f51047c;

    public i0(g0 g0Var, SecureRandom secureRandom) {
        super(secureRandom, g0Var.e().bitLength());
        this.f51047c = g0Var;
    }

    public g0 c() {
        return this.f51047c;
    }
}
