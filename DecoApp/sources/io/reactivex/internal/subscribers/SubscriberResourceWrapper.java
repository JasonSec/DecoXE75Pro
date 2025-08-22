package io.reactivex.internal.subscribers;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class SubscriberResourceWrapper<T> extends AtomicReference<b> implements o<T>, b, q {
    private static final long serialVersionUID = -8612022020200669122L;
    final p<? super T> downstream;
    final AtomicReference<q> upstream = new AtomicReference<>();

    public SubscriberResourceWrapper(p<? super T> pVar) {
        this.downstream = pVar;
    }

    public void cancel() {
        dispose();
    }

    public void dispose() {
        SubscriptionHelper.cancel(this.upstream);
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return this.upstream.get() == SubscriptionHelper.CANCELLED;
    }

    public void onComplete() {
        DisposableHelper.dispose(this);
        this.downstream.onComplete();
    }

    public void onError(Throwable th2) {
        DisposableHelper.dispose(this);
        this.downstream.onError(th2);
    }

    public void onNext(T t10) {
        this.downstream.onNext(t10);
    }

    public void onSubscribe(q qVar) {
        if (SubscriptionHelper.setOnce(this.upstream, qVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j10) {
        if (SubscriptionHelper.validate(j10)) {
            this.upstream.get().request(j10);
        }
    }

    public void setResource(b bVar) {
        DisposableHelper.set(this, bVar);
    }
}
