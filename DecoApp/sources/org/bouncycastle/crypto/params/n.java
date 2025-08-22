package org.bouncycastle.crypto.params;

public class n extends c {

    /* renamed from: b  reason: collision with root package name */
    private q f51095b;

    protected n(boolean z10, q qVar) {
        super(z10);
        this.f51095b = qVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        q qVar = this.f51095b;
        q f10 = ((n) obj).f();
        return qVar == null ? f10 == null : qVar.equals(f10);
    }

    public q f() {
        return this.f51095b;
    }

    public int hashCode() {
        boolean z10 = !e();
        q qVar = this.f51095b;
        return qVar != null ? z10 ^ qVar.hashCode() ? 1 : 0 : z10 ? 1 : 0;
    }
}
