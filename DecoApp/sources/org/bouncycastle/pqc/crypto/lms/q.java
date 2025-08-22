package org.bouncycastle.pqc.crypto.lms;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class q extends y {

    /* renamed from: c  reason: collision with root package name */
    private final t f101491c;

    public q(t tVar, SecureRandom secureRandom) {
        super(secureRandom, a0.c(tVar));
        this.f101491c = tVar;
    }

    public t c() {
        return this.f101491c;
    }
}
