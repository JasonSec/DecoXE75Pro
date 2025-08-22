package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.p;
import org.reactivestreams.q;

public abstract class SinglePostCompleteSubscriber<T, R> extends AtomicLong implements o<T>, q {
    static final long COMPLETE_MASK = Long.MIN_VALUE;
    static final long REQUEST_MASK = Long.MAX_VALUE;
    private static final long serialVersionUID = 7917814472626990048L;
    protected final p<? super R> downstream;
    protected long produced;
    protected q upstream;
    protected R value;

    public SinglePostCompleteSubscriber(p<? super R> pVar) {
        this.downstream = pVar;
    }

    public void cancel() {
        this.upstream.cancel();
    }

    /* access modifiers changed from: protected */
    public final void complete(R r10) {
        long j10 = this.produced;
        if (j10 != 0) {
            b.e(this, j10);
        }
        while (true) {
            long j11 = get();
            if ((j11 & Long.MIN_VALUE) != 0) {
                onDrop(r10);
                return;
            } else if ((j11 & Long.MAX_VALUE) != 0) {
                lazySet(-9223372036854775807L);
                this.downstream.onNext(r10);
                this.downstream.onComplete();
                return;
            } else {
                this.value = r10;
                if (!compareAndSet(0, Long.MIN_VALUE)) {
                    this.value = null;
                } else {
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onDrop(R r10) {
    }

    public void onSubscribe(q qVar) {
        if (SubscriptionHelper.validate(this.upstream, qVar)) {
            this.upstream = qVar;
            this.downstream.onSubscribe(this);
        }
    }

    public final void request(long j10) {
        long j11;
        if (SubscriptionHelper.validate(j10)) {
            do {
                j11 = get();
                if ((j11 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, -9223372036854775807L)) {
                        this.downstream.onNext(this.value);
                        this.downstream.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j11, b.c(j11, j10)));
            this.upstream.request(j10);
        }
    }
}
