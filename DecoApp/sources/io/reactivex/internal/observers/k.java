package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.util.j;
import pl.n;

public abstract class k<T, U, V> extends m implements g0<T>, j<U, V> {
    protected final g0<? super V> F;
    protected final n<U> G;
    protected volatile boolean H;
    protected volatile boolean I;
    protected Throwable J;

    public k(g0<? super V> g0Var, n<U> nVar) {
        this.F = g0Var;
        this.G = nVar;
    }

    public final boolean a() {
        return this.f88049p.get() == 0 && this.f88049p.compareAndSet(0, 1);
    }

    /* access modifiers changed from: protected */
    public final void b(U u10, boolean z10, b bVar) {
        g0<? super V> g0Var = this.F;
        n<U> nVar = this.G;
        if (this.f88049p.get() != 0 || !this.f88049p.compareAndSet(0, 1)) {
            nVar.offer(u10);
            if (!g()) {
                return;
            }
        } else {
            j(g0Var, u10);
            if (f(-1) == 0) {
                return;
            }
        }
        io.reactivex.internal.util.n.d(nVar, g0Var, z10, bVar, this);
    }

    /* access modifiers changed from: protected */
    public final void c(U u10, boolean z10, b bVar) {
        g0<? super V> g0Var = this.F;
        n<U> nVar = this.G;
        if (this.f88049p.get() != 0 || !this.f88049p.compareAndSet(0, 1)) {
            nVar.offer(u10);
            if (!g()) {
                return;
            }
        } else if (nVar.isEmpty()) {
            j(g0Var, u10);
            if (f(-1) == 0) {
                return;
            }
        } else {
            nVar.offer(u10);
        }
        io.reactivex.internal.util.n.d(nVar, g0Var, z10, bVar, this);
    }

    public final Throwable e() {
        return this.J;
    }

    public final int f(int i10) {
        return this.f88049p.addAndGet(i10);
    }

    public final boolean g() {
        return this.f88049p.getAndIncrement() == 0;
    }

    public final boolean h() {
        return this.I;
    }

    public final boolean i() {
        return this.H;
    }

    public void j(g0<? super V> g0Var, U u10) {
    }
}
