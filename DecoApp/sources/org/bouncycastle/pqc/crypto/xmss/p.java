package org.bouncycastle.pqc.crypto.xmss;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public final class p extends y {

    /* renamed from: c  reason: collision with root package name */
    private final d0 f102050c;

    public p(d0 d0Var, SecureRandom secureRandom) {
        super(secureRandom, -1);
        this.f102050c = d0Var;
    }

    public d0 c() {
        return this.f102050c;
    }
}
