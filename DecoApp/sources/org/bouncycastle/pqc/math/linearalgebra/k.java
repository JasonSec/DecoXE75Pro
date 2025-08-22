package org.bouncycastle.pqc.math.linearalgebra;

public abstract class k implements r {

    /* renamed from: a  reason: collision with root package name */
    protected l f102225a;

    /* renamed from: b  reason: collision with root package name */
    protected int f102226b;

    public final r c(r rVar) {
        return h(rVar);
    }

    public abstract Object clone();

    public final void g(r rVar) {
        e(rVar);
    }

    /* access modifiers changed from: package-private */
    public abstract void l();

    /* access modifiers changed from: package-private */
    public abstract void m();

    public final k n(l lVar) {
        return this.f102225a.c(this, lVar);
    }

    public final l o() {
        return this.f102225a;
    }

    public abstract k p();

    public abstract void q();

    public abstract k s() throws RuntimeException;

    public abstract k t();

    public abstract k u();

    public abstract void v();

    public abstract void w();

    /* access modifiers changed from: package-private */
    public abstract boolean x(int i10);

    public abstract boolean y();

    public abstract int z();
}
