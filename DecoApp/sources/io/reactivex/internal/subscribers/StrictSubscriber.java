package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.g;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public class StrictSubscriber<T> extends AtomicInteger implements o<T>, q {
    private static final long serialVersionUID = -4945028590049415624L;
    volatile boolean done;
    final p<? super T> downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final AtomicBoolean once = new AtomicBoolean();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<q> upstream = new AtomicReference<>();

    public StrictSubscriber(p<? super T> pVar) {
        this.downstream = pVar;
    }

    public void cancel() {
        if (!this.done) {
            SubscriptionHelper.cancel(this.upstream);
        }
    }

    public void onComplete() {
        this.done = true;
        g.b(this.downstream, this, this.error);
    }

    public void onError(Throwable th2) {
        this.done = true;
        g.d(this.downstream, th2, this, this.error);
    }

    public void onNext(T t10) {
        g.f(this.downstream, t10, this, this.error);
    }

    public void onSubscribe(q qVar) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, qVar);
            return;
        }
        qVar.cancel();
        cancel();
        onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
    }

    public void request(long j10) {
        if (j10 <= 0) {
            cancel();
            onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j10));
            return;
        }
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j10);
    }
}
