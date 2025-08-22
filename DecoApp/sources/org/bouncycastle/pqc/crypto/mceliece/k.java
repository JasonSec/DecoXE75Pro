package org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class k extends y {

    /* renamed from: c  reason: collision with root package name */
    private o f101569c;

    public k(SecureRandom secureRandom, o oVar) {
        super(secureRandom, 256);
        this.f101569c = oVar;
    }

    public o c() {
        return this.f101569c;
    }
}
