package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class t implements k {

    /* renamed from: a  reason: collision with root package name */
    private r f51150a;

    /* renamed from: b  reason: collision with root package name */
    private r f51151b;

    /* renamed from: c  reason: collision with root package name */
    private s f51152c;

    public t(r rVar, r rVar2) {
        this(rVar, rVar2, (s) null);
    }

    public t(r rVar, r rVar2, s sVar) {
        if (rVar == null) {
            throw new NullPointerException("staticPrivateKey cannot be null");
        } else if (rVar2 != null) {
            q f10 = rVar.f();
            if (f10.equals(rVar2.f())) {
                if (sVar == null) {
                    sVar = new s(f10.b().modPow(rVar2.g(), f10.f()), f10);
                } else if (!f10.equals(sVar.f())) {
                    throw new IllegalArgumentException("ephemeral public key has different domain parameters");
                }
                this.f51150a = rVar;
                this.f51151b = rVar2;
                this.f51152c = sVar;
                return;
            }
            throw new IllegalArgumentException("static and ephemeral private keys have different domain parameters");
        } else {
            throw new NullPointerException("ephemeralPrivateKey cannot be null");
        }
    }

    public r a() {
        return this.f51151b;
    }

    public s b() {
        return this.f51152c;
    }

    public r c() {
        return this.f51150a;
    }
}
