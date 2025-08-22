package org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class b extends y {

    /* renamed from: c  reason: collision with root package name */
    private e f101530c;

    public b(SecureRandom secureRandom, e eVar) {
        super(secureRandom, 128);
        this.f101530c = eVar;
    }

    public e c() {
        return this.f101530c;
    }
}
