package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class f extends y {

    /* renamed from: c  reason: collision with root package name */
    private h f51003c;

    public f(SecureRandom secureRandom, h hVar) {
        super(secureRandom, d(hVar));
        this.f51003c = hVar;
    }

    static int d(h hVar) {
        return hVar.d().bitLength();
    }

    public h c() {
        return this.f51003c;
    }
}
