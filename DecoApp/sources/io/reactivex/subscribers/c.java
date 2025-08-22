package io.reactivex.subscribers;

import io.reactivex.disposables.b;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.f;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.q;

public abstract class c<T> implements o<T>, b {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<q> f90589a = new AtomicReference<>();

    /* renamed from: b  reason: collision with root package name */
    private final io.reactivex.internal.disposables.b f90590b = new io.reactivex.internal.disposables.b();

    /* renamed from: c  reason: collision with root package name */
    private final AtomicLong f90591c = new AtomicLong();

    public final void a(b bVar) {
        a.g(bVar, "resource is null");
        this.f90590b.b(bVar);
    }

    /* access modifiers changed from: protected */
    public void b() {
        c(Long.MAX_VALUE);
    }

    /* access modifiers changed from: protected */
    public final void c(long j10) {
        SubscriptionHelper.deferredRequest(this.f90589a, this.f90591c, j10);
    }

    public final void dispose() {
        if (SubscriptionHelper.cancel(this.f90589a)) {
            this.f90590b.dispose();
        }
    }

    public final boolean isDisposed() {
        return this.f90589a.get() == SubscriptionHelper.CANCELLED;
    }

    public final void onSubscribe(q qVar) {
        if (f.d(this.f90589a, qVar, getClass())) {
            long andSet = this.f90591c.getAndSet(0);
            if (andSet != 0) {
                qVar.request(andSet);
            }
            b();
        }
    }
}
