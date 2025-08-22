package org.bouncycastle.pqc.crypto.sphincs;

import java.security.SecureRandom;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.y;

public class e extends y {

    /* renamed from: c  reason: collision with root package name */
    private final s f101803c;

    public e(SecureRandom secureRandom, s sVar) {
        super(secureRandom, 8448);
        this.f101803c = sVar;
    }

    public s c() {
        return this.f101803c;
    }
}
