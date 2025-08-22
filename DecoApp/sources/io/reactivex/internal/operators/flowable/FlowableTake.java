package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableTake<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88484c;

    static final class TakeSubscriber<T> extends AtomicBoolean implements o<T>, q {
        private static final long serialVersionUID = -5636543848937116287L;
        boolean done;
        final p<? super T> downstream;
        final long limit;
        long remaining;
        q upstream;

        TakeSubscriber(p<? super T> pVar, long j10) {
            this.downstream = pVar;
            this.limit = j10;
            this.remaining = j10;
        }

        public void cancel() {
            this.upstream.cancel();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (!this.done) {
                this.done = true;
                this.upstream.cancel();
                this.downstream.onError(th2);
                return;
            }
            a.Y(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                long j10 = this.remaining;
                long j11 = j10 - 1;
                this.remaining = j11;
                if (j10 > 0) {
                    boolean z10 = j11 == 0;
                    this.downstream.onNext(t10);
                    if (z10) {
                        this.upstream.cancel();
                        onComplete();
                    }
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                if (this.limit == 0) {
                    qVar.cancel();
                    this.done = true;
                    EmptySubscription.complete(this.downstream);
                    return;
                }
                this.downstream.onSubscribe(this);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                if (get() || !compareAndSet(false, true) || j10 < this.limit) {
                    this.upstream.request(j10);
                } else {
                    this.upstream.request(Long.MAX_VALUE);
                }
            }
        }
    }

    public FlowableTake(j<T> jVar, long j10) {
        super(jVar);
        this.f88484c = j10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new TakeSubscriber(pVar, this.f88484c));
    }
}
