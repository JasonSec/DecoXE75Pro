package io.reactivex.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.f;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.q;

public abstract class b<T> implements o<T>, io.reactivex.disposables.b {

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<q> f90588a = new AtomicReference<>();

    /* access modifiers changed from: protected */
    public final void a() {
        dispose();
    }

    /* access modifiers changed from: protected */
    public void b() {
        this.f90588a.get().request(Long.MAX_VALUE);
    }

    /* access modifiers changed from: protected */
    public final void c(long j10) {
        this.f90588a.get().request(j10);
    }

    public final void dispose() {
        SubscriptionHelper.cancel(this.f90588a);
    }

    public final boolean isDisposed() {
        return this.f90588a.get() == SubscriptionHelper.CANCELLED;
    }

    public final void onSubscribe(q qVar) {
        if (f.d(this.f90588a, qVar, getClass())) {
            b();
        }
    }
}
