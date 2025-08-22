package io.reactivex.internal.subscribers;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.m;
import io.reactivex.o;
import org.reactivestreams.p;
import pl.n;

public abstract class h<T, U, V> extends l implements o<T>, m<U, V> {
    protected Throwable V1;

    /* renamed from: i1  reason: collision with root package name */
    protected final p<? super V> f90304i1;
    /* access modifiers changed from: protected */

    /* renamed from: v1  reason: collision with root package name */
    public final n<U> f90305v1;
    /* access modifiers changed from: protected */

    /* renamed from: x1  reason: collision with root package name */
    public volatile boolean f90306x1;

    /* renamed from: y1  reason: collision with root package name */
    protected volatile boolean f90307y1;

    public h(p<? super V> pVar, n<U> nVar) {
        this.f90304i1 = pVar;
        this.f90305v1 = nVar;
    }

    public boolean a(p<? super V> pVar, U u10) {
        return false;
    }

    public final long b(long j10) {
        return this.F.addAndGet(-j10);
    }

    public final boolean c() {
        return this.f90334p.get() == 0 && this.f90334p.compareAndSet(0, 1);
    }

    public final long d() {
        return this.F.get();
    }

    public final Throwable e() {
        return this.V1;
    }

    public final int f(int i10) {
        return this.f90334p.addAndGet(i10);
    }

    public final boolean g() {
        return this.f90334p.getAndIncrement() == 0;
    }

    public final boolean h() {
        return this.f90307y1;
    }

    public final boolean i() {
        return this.f90306x1;
    }

    /* access modifiers changed from: protected */
    public final void j(U u10, boolean z10, b bVar) {
        p<? super V> pVar = this.f90304i1;
        n<U> nVar = this.f90305v1;
        if (c()) {
            long j10 = this.F.get();
            if (j10 != 0) {
                if (a(pVar, u10) && j10 != Long.MAX_VALUE) {
                    b(1);
                }
                if (f(-1) == 0) {
                    return;
                }
            } else {
                bVar.dispose();
                pVar.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            }
        } else {
            nVar.offer(u10);
            if (!g()) {
                return;
            }
        }
        io.reactivex.internal.util.n.e(nVar, pVar, z10, bVar, this);
    }

    /* access modifiers changed from: protected */
    public final void k(U u10, boolean z10, b bVar) {
        p<? super V> pVar = this.f90304i1;
        n<U> nVar = this.f90305v1;
        if (c()) {
            long j10 = this.F.get();
            if (j10 == 0) {
                this.f90306x1 = true;
                bVar.dispose();
                pVar.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            } else if (nVar.isEmpty()) {
                if (a(pVar, u10) && j10 != Long.MAX_VALUE) {
                    b(1);
                }
                if (f(-1) == 0) {
                    return;
                }
            } else {
                nVar.offer(u10);
            }
        } else {
            nVar.offer(u10);
            if (!g()) {
                return;
            }
        }
        io.reactivex.internal.util.n.e(nVar, pVar, z10, bVar, this);
    }

    public final void l(long j10) {
        if (SubscriptionHelper.validate(j10)) {
            io.reactivex.internal.util.b.a(this.F, j10);
        }
    }
}
