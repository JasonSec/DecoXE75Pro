package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableRepeat<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88413c;

    static final class RepeatSubscriber<T> extends AtomicInteger implements o<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final p<? super T> downstream;
        long produced;
        long remaining;

        /* renamed from: sa  reason: collision with root package name */
        final SubscriptionArbiter f88414sa;
        final org.reactivestreams.o<? extends T> source;

        RepeatSubscriber(p<? super T> pVar, long j10, SubscriptionArbiter subscriptionArbiter, org.reactivestreams.o<? extends T> oVar) {
            this.downstream = pVar;
            this.f88414sa = subscriptionArbiter;
            this.source = oVar;
            this.remaining = j10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                int i10 = 1;
                while (!this.f88414sa.isCancelled()) {
                    long j10 = this.produced;
                    if (j10 != 0) {
                        this.produced = 0;
                        this.f88414sa.produced(j10);
                    }
                    this.source.subscribe(this);
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                }
            }
        }

        public void onComplete() {
            long j10 = this.remaining;
            if (j10 != Long.MAX_VALUE) {
                this.remaining = j10 - 1;
            }
            if (j10 != 0) {
                a();
            } else {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            this.produced++;
            this.downstream.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            this.f88414sa.setSubscription(qVar);
        }
    }

    public FlowableRepeat(j<T> jVar, long j10) {
        super(jVar);
        this.f88413c = j10;
    }

    public void l6(p<? super T> pVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        pVar.onSubscribe(subscriptionArbiter);
        long j10 = this.f88413c;
        long j11 = Long.MAX_VALUE;
        if (j10 != Long.MAX_VALUE) {
            j11 = j10 - 1;
        }
        new RepeatSubscriber(pVar, j11, subscriptionArbiter, this.f88548b).a();
    }
}
