package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class o implements k {

    /* renamed from: a  reason: collision with root package name */
    private r f51099a;

    /* renamed from: b  reason: collision with root package name */
    private r f51100b;

    /* renamed from: c  reason: collision with root package name */
    private s f51101c;

    public o(r rVar, r rVar2) {
        this(rVar, rVar2, (s) null);
    }

    public o(r rVar, r rVar2, s sVar) {
        if (rVar == null) {
            throw new NullPointerException("staticPrivateKey cannot be null");
        } else if (rVar2 != null) {
            q f10 = rVar.f();
            if (f10.equals(rVar2.f())) {
                if (sVar == null) {
                    sVar = new s(f10.b().multiply(rVar2.g()), f10);
                } else if (!f10.equals(sVar.f())) {
                    throw new IllegalArgumentException("Ephemeral public key has different domain parameters");
                }
                this.f51099a = rVar;
                this.f51100b = rVar2;
                this.f51101c = sVar;
                return;
            }
            throw new IllegalArgumentException("Static and ephemeral private keys have different domain parameters");
        } else {
            throw new NullPointerException("ephemeralPrivateKey cannot be null");
        }
    }

    public r a() {
        return this.f51100b;
    }

    public s b() {
        return this.f51101c;
    }

    public r c() {
        return this.f51099a;
    }
}
