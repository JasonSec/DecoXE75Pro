package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.a;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicInteger;
import ol.e;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableRepeatUntil<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final e f88415c;

    static final class RepeatSubscriber<T> extends AtomicInteger implements o<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final p<? super T> downstream;
        long produced;

        /* renamed from: sa  reason: collision with root package name */
        final SubscriptionArbiter f88416sa;
        final org.reactivestreams.o<? extends T> source;
        final e stop;

        RepeatSubscriber(p<? super T> pVar, e eVar, SubscriptionArbiter subscriptionArbiter, org.reactivestreams.o<? extends T> oVar) {
            this.downstream = pVar;
            this.f88416sa = subscriptionArbiter;
            this.source = oVar;
            this.stop = eVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                int i10 = 1;
                while (!this.f88416sa.isCancelled()) {
                    long j10 = this.produced;
                    if (j10 != 0) {
                        this.produced = 0;
                        this.f88416sa.produced(j10);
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
            try {
                if (this.stop.a()) {
                    this.downstream.onComplete();
                } else {
                    a();
                }
            } catch (Throwable th2) {
                a.b(th2);
                this.downstream.onError(th2);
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
            this.f88416sa.setSubscription(qVar);
        }
    }

    public FlowableRepeatUntil(j<T> jVar, e eVar) {
        super(jVar);
        this.f88415c = eVar;
    }

    public void l6(p<? super T> pVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        pVar.onSubscribe(subscriptionArbiter);
        new RepeatSubscriber(pVar, this.f88415c, subscriptionArbiter, this.f88548b).a();
    }
}
