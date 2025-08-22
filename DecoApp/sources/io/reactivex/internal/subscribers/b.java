package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.o;
import org.reactivestreams.p;
import org.reactivestreams.q;
import pl.l;

public abstract class b<T, R> implements o<T>, l<R> {

    /* renamed from: a  reason: collision with root package name */
    protected final p<? super R> f90292a;

    /* renamed from: b  reason: collision with root package name */
    protected q f90293b;

    /* renamed from: c  reason: collision with root package name */
    protected l<T> f90294c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f90295d;

    /* renamed from: e  reason: collision with root package name */
    protected int f90296e;

    public b(p<? super R> pVar) {
        this.f90292a = pVar;
    }

    /* access modifiers changed from: protected */
    public void a() {
    }

    /* access modifiers changed from: protected */
    public boolean b() {
        return true;
    }

    public void cancel() {
        this.f90293b.cancel();
    }

    public void clear() {
        this.f90294c.clear();
    }

    /* access modifiers changed from: protected */
    public final void d(Throwable th2) {
        a.b(th2);
        this.f90293b.cancel();
        onError(th2);
    }

    /* access modifiers changed from: protected */
    public final int e(int i10) {
        l<T> lVar = this.f90294c;
        if (lVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int requestFusion = lVar.requestFusion(i10);
        if (requestFusion != 0) {
            this.f90296e = requestFusion;
        }
        return requestFusion;
    }

    public boolean isEmpty() {
        return this.f90294c.isEmpty();
    }

    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public final boolean offer(R r10, R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public void onComplete() {
        if (!this.f90295d) {
            this.f90295d = true;
            this.f90292a.onComplete();
        }
    }

    public void onError(Throwable th2) {
        if (this.f90295d) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        this.f90295d = true;
        this.f90292a.onError(th2);
    }

    public final void onSubscribe(q qVar) {
        if (SubscriptionHelper.validate(this.f90293b, qVar)) {
            this.f90293b = qVar;
            if (qVar instanceof l) {
                this.f90294c = (l) qVar;
            }
            if (b()) {
                this.f90292a.onSubscribe(this);
                a();
            }
        }
    }

    public void request(long j10) {
        this.f90293b.request(j10);
    }
}
