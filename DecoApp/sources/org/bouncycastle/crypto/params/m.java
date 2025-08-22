package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class m extends y {

    /* renamed from: c  reason: collision with root package name */
    private q f51088c;

    public m(SecureRandom secureRandom, q qVar) {
        super(secureRandom, d(qVar));
        this.f51088c = qVar;
    }

    static int d(q qVar) {
        return qVar.d() != 0 ? qVar.d() : qVar.f().bitLength();
    }

    public q c() {
        return this.f51088c;
    }
}
