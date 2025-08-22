package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;
import org.bouncycastle.math.ec.i;

public class g2 implements k {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f51026a;

    /* renamed from: b  reason: collision with root package name */
    private final l0 f51027b;

    /* renamed from: c  reason: collision with root package name */
    private final i f51028c;

    /* renamed from: d  reason: collision with root package name */
    private final l0 f51029d;

    /* renamed from: e  reason: collision with root package name */
    private final i f51030e;

    public g2(boolean z10, l0 l0Var, l0 l0Var2) {
        if (l0Var == null) {
            throw new NullPointerException("staticPrivateKey cannot be null");
        } else if (l0Var2 != null) {
            g0 f10 = l0Var.f();
            if (f10.equals(l0Var2.f())) {
                org.bouncycastle.math.ec.k kVar = new org.bouncycastle.math.ec.k();
                this.f51026a = z10;
                this.f51027b = l0Var;
                this.f51028c = kVar.a(f10.b(), l0Var.g()).B();
                this.f51029d = l0Var2;
                this.f51030e = kVar.a(f10.b(), l0Var2.g()).B();
                return;
            }
            throw new IllegalArgumentException("Static and ephemeral private keys have different domain parameters");
        } else {
            throw new NullPointerException("ephemeralPrivateKey cannot be null");
        }
    }

    public l0 a() {
        return this.f51029d;
    }

    public i b() {
        return this.f51030e;
    }

    public l0 c() {
        return this.f51027b;
    }

    public i d() {
        return this.f51028c;
    }

    public boolean e() {
        return this.f51026a;
    }
}
