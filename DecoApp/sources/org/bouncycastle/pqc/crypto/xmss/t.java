package org.bouncycastle.pqc.crypto.xmss;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public final class t extends y {

    /* renamed from: c  reason: collision with root package name */
    private final w f102063c;

    public t(w wVar, SecureRandom secureRandom) {
        super(secureRandom, -1);
        this.f102063c = wVar;
    }

    public w c() {
        return this.f102063c;
    }
}
