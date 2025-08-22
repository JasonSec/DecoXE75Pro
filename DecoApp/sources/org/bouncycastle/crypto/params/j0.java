package org.bouncycastle.crypto.params;

public class j0 extends c {

    /* renamed from: b  reason: collision with root package name */
    private final g0 f51054b;

    protected j0(boolean z10, g0 g0Var) {
        super(z10);
        if (g0Var != null) {
            this.f51054b = g0Var;
            return;
        }
        throw new NullPointerException("'parameters' cannot be null");
    }

    public g0 f() {
        return this.f51054b;
    }
}
