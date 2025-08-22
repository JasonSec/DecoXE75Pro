package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class s2 implements k {

    /* renamed from: a  reason: collision with root package name */
    private c f51148a;

    /* renamed from: b  reason: collision with root package name */
    private c f51149b;

    public s2(c cVar, c cVar2) {
        if (cVar == null) {
            throw new NullPointerException("staticPublicKey cannot be null");
        } else if (!(cVar instanceof q2) && !(cVar instanceof n2)) {
            throw new IllegalArgumentException("only X25519 and X448 paramaters can be used");
        } else if (cVar2 == null) {
            throw new NullPointerException("ephemeralPublicKey cannot be null");
        } else if (cVar.getClass().isAssignableFrom(cVar2.getClass())) {
            this.f51148a = cVar;
            this.f51149b = cVar2;
        } else {
            throw new IllegalArgumentException("static and ephemeral public keys have different domain parameters");
        }
    }

    public c a() {
        return this.f51149b;
    }

    public c b() {
        return this.f51148a;
    }
}
