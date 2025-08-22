package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class p1 implements k {

    /* renamed from: a  reason: collision with root package name */
    private l0 f51111a;

    /* renamed from: b  reason: collision with root package name */
    private l0 f51112b;

    /* renamed from: c  reason: collision with root package name */
    private m0 f51113c;

    public p1(l0 l0Var, l0 l0Var2) {
        this(l0Var, l0Var2, (m0) null);
    }

    public p1(l0 l0Var, l0 l0Var2, m0 m0Var) {
        if (l0Var == null) {
            throw new NullPointerException("staticPrivateKey cannot be null");
        } else if (l0Var2 != null) {
            g0 f10 = l0Var.f();
            if (f10.equals(l0Var2.f())) {
                if (m0Var == null) {
                    m0Var = new m0(new org.bouncycastle.math.ec.k().a(f10.b(), l0Var2.g()), f10);
                } else if (!f10.equals(m0Var.f())) {
                    throw new IllegalArgumentException("Ephemeral public key has different domain parameters");
                }
                this.f51111a = l0Var;
                this.f51112b = l0Var2;
                this.f51113c = m0Var;
                return;
            }
            throw new IllegalArgumentException("Static and ephemeral private keys have different domain parameters");
        } else {
            throw new NullPointerException("ephemeralPrivateKey cannot be null");
        }
    }

    public l0 a() {
        return this.f51112b;
    }

    public m0 b() {
        return this.f51113c;
    }

    public l0 c() {
        return this.f51111a;
    }
}
