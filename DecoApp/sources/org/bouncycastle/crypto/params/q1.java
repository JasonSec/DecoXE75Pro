package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class q1 implements k {

    /* renamed from: a  reason: collision with root package name */
    private m0 f51125a;

    /* renamed from: b  reason: collision with root package name */
    private m0 f51126b;

    public q1(m0 m0Var, m0 m0Var2) {
        if (m0Var == null) {
            throw new NullPointerException("staticPublicKey cannot be null");
        } else if (m0Var2 == null) {
            throw new NullPointerException("ephemeralPublicKey cannot be null");
        } else if (m0Var.f().equals(m0Var2.f())) {
            this.f51125a = m0Var;
            this.f51126b = m0Var2;
        } else {
            throw new IllegalArgumentException("Static and ephemeral public keys have different domain parameters");
        }
    }

    public m0 a() {
        return this.f51126b;
    }

    public m0 b() {
        return this.f51125a;
    }
}
