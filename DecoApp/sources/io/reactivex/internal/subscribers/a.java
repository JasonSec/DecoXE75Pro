package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.q;
import pl.l;

public abstract class a<T, R> implements pl.a<T>, l<R> {

    /* renamed from: a  reason: collision with root package name */
    protected final pl.a<? super R> f90287a;

    /* renamed from: b  reason: collision with root package name */
    protected q f90288b;

    /* renamed from: c  reason: collision with root package name */
    protected l<T> f90289c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f90290d;

    /* renamed from: e  reason: collision with root package name */
    protected int f90291e;

    public a(pl.a<? super R> aVar) {
        this.f90287a = aVar;
    }

    /* access modifiers changed from: protected */
    public void a() {
    }

    /* access modifiers changed from: protected */
    public boolean b() {
        return true;
    }

    public void cancel() {
        this.f90288b.cancel();
    }

    public void clear() {
        this.f90289c.clear();
    }

    /* access modifiers changed from: protected */
    public final void d(Throwable th2) {
        io.reactivex.exceptions.a.b(th2);
        this.f90288b.cancel();
        onError(th2);
    }

    /* access modifiers changed from: protected */
    public final int e(int i10) {
        l<T> lVar = this.f90289c;
        if (lVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int requestFusion = lVar.requestFusion(i10);
        if (requestFusion != 0) {
            this.f90291e = requestFusion;
        }
        return requestFusion;
    }

    public boolean isEmpty() {
        return this.f90289c.isEmpty();
    }

    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public final boolean offer(R r10, R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public void onComplete() {
        if (!this.f90290d) {
            this.f90290d = true;
            this.f90287a.onComplete();
        }
    }

    public void onError(Throwable th2) {
        if (this.f90290d) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        this.f90290d = true;
        this.f90287a.onError(th2);
    }

    public final void onSubscribe(q qVar) {
        if (SubscriptionHelper.validate(this.f90288b, qVar)) {
            this.f90288b = qVar;
            if (qVar instanceof l) {
                this.f90289c = (l) qVar;
            }
            if (b()) {
                this.f90287a.onSubscribe(this);
                a();
            }
        }
    }

    public void request(long j10) {
        this.f90288b.request(j10);
    }
}
