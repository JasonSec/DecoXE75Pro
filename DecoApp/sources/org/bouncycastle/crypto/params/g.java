package org.bouncycastle.crypto.params;

public class g extends c {

    /* renamed from: b  reason: collision with root package name */
    private h f51016b;

    protected g(boolean z10, h hVar) {
        super(z10);
        this.f51016b = hVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        h hVar = this.f51016b;
        h f10 = ((g) obj).f();
        return hVar == null ? f10 == null : hVar.equals(f10);
    }

    public h f() {
        return this.f51016b;
    }

    public int hashCode() {
        boolean z10 = !e();
        h hVar = this.f51016b;
        return hVar != null ? z10 ^ hVar.hashCode() ? 1 : 0 : z10 ? 1 : 0;
    }
}
