package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class p implements k {

    /* renamed from: a  reason: collision with root package name */
    private s f51107a;

    /* renamed from: b  reason: collision with root package name */
    private s f51108b;

    public p(s sVar, s sVar2) {
        if (sVar == null) {
            throw new NullPointerException("staticPublicKey cannot be null");
        } else if (sVar2 == null) {
            throw new NullPointerException("ephemeralPublicKey cannot be null");
        } else if (sVar.f().equals(sVar2.f())) {
            this.f51107a = sVar;
            this.f51108b = sVar2;
        } else {
            throw new IllegalArgumentException("Static and ephemeral public keys have different domain parameters");
        }
    }

    public s a() {
        return this.f51108b;
    }

    public s b() {
        return this.f51107a;
    }
}
