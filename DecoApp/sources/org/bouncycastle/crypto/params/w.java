package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class w extends y {

    /* renamed from: c  reason: collision with root package name */
    private z f51168c;

    public w(SecureRandom secureRandom, z zVar) {
        super(secureRandom, zVar.b().bitLength() - 1);
        this.f51168c = zVar;
    }

    public z c() {
        return this.f51168c;
    }
}
