package org.bouncycastle.pqc.crypto.rainbow;

import java.security.SecureRandom;
import org.bouncycastle.crypto.y;

public class b extends y {

    /* renamed from: c  reason: collision with root package name */
    private e f101742c;

    public b(SecureRandom secureRandom, e eVar) {
        super(secureRandom, eVar.d()[eVar.d().length - 1] - eVar.d()[0]);
        this.f101742c = eVar;
    }

    public e c() {
        return this.f101742c;
    }
}
