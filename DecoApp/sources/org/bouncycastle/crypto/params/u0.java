package org.bouncycastle.crypto.params;

public class u0 extends c {

    /* renamed from: b  reason: collision with root package name */
    private v0 f51158b;

    protected u0(boolean z10, v0 v0Var) {
        super(z10);
        this.f51158b = v0Var;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u0)) {
            return false;
        }
        v0 v0Var = this.f51158b;
        v0 f10 = ((u0) obj).f();
        return v0Var == null ? f10 == null : v0Var.equals(f10);
    }

    public v0 f() {
        return this.f51158b;
    }

    public int hashCode() {
        v0 v0Var = this.f51158b;
        if (v0Var != null) {
            return v0Var.hashCode();
        }
        return 0;
    }
}
