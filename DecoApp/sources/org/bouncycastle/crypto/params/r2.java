package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class r2 implements k {

    /* renamed from: a  reason: collision with root package name */
    private c f51137a;

    /* renamed from: b  reason: collision with root package name */
    private c f51138b;

    /* renamed from: c  reason: collision with root package name */
    private c f51139c;

    public r2(c cVar, c cVar2) {
        this(cVar, cVar2, (c) null);
    }

    public r2(c cVar, c cVar2, c cVar3) {
        if (cVar != null) {
            boolean z10 = cVar instanceof p2;
            if (!z10 && !(cVar instanceof m2)) {
                throw new IllegalArgumentException("only X25519 and X448 paramaters can be used");
            } else if (cVar2 == null) {
                throw new NullPointerException("ephemeralPrivateKey cannot be null");
            } else if (cVar.getClass().isAssignableFrom(cVar2.getClass())) {
                if (cVar3 == null) {
                    cVar3 = cVar2 instanceof p2 ? ((p2) cVar2).g() : ((m2) cVar2).g();
                } else if ((cVar3 instanceof q2) && !z10) {
                    throw new IllegalArgumentException("ephemeral public key has different domain parameters");
                } else if ((cVar3 instanceof n2) && !(cVar instanceof m2)) {
                    throw new IllegalArgumentException("ephemeral public key has different domain parameters");
                }
                this.f51137a = cVar;
                this.f51138b = cVar2;
                this.f51139c = cVar3;
            } else {
                throw new IllegalArgumentException("static and ephemeral private keys have different domain parameters");
            }
        } else {
            throw new NullPointerException("staticPrivateKey cannot be null");
        }
    }

    public c a() {
        return this.f51138b;
    }

    public c b() {
        return this.f51139c;
    }

    public c c() {
        return this.f51137a;
    }
}
