package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class f0 implements k {

    /* renamed from: a  reason: collision with root package name */
    private m0 f51004a;

    /* renamed from: b  reason: collision with root package name */
    private m0 f51005b;

    public f0(m0 m0Var, m0 m0Var2) {
        if (m0Var == null) {
            throw new NullPointerException("staticPublicKey cannot be null");
        } else if (m0Var2 == null) {
            throw new NullPointerException("ephemeralPublicKey cannot be null");
        } else if (m0Var.f().equals(m0Var2.f())) {
            this.f51004a = m0Var;
            this.f51005b = m0Var2;
        } else {
            throw new IllegalArgumentException("static and ephemeral public keys have different domain parameters");
        }
    }

    public m0 a() {
        return this.f51005b;
    }

    public m0 b() {
        return this.f51004a;
    }
}
