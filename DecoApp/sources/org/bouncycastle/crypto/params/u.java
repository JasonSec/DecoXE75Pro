package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class u implements k {

    /* renamed from: a  reason: collision with root package name */
    private s f51156a;

    /* renamed from: b  reason: collision with root package name */
    private s f51157b;

    public u(s sVar, s sVar2) {
        if (sVar == null) {
            throw new NullPointerException("staticPublicKey cannot be null");
        } else if (sVar2 == null) {
            throw new NullPointerException("ephemeralPublicKey cannot be null");
        } else if (sVar.f().equals(sVar2.f())) {
            this.f51156a = sVar;
            this.f51157b = sVar2;
        } else {
            throw new IllegalArgumentException("Static and ephemeral public keys have different domain parameters");
        }
    }

    public s a() {
        return this.f51157b;
    }

    public s b() {
        return this.f51156a;
    }
}
