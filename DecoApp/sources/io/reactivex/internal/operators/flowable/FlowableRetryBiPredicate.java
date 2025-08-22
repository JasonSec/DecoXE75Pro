package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.a;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicInteger;
import ol.d;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableRetryBiPredicate<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final d<? super Integer, ? super Throwable> f88439c;

    static final class RetryBiSubscriber<T> extends AtomicInteger implements o<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final p<? super T> downstream;
        final d<? super Integer, ? super Throwable> predicate;
        long produced;
        int retries;

        /* renamed from: sa  reason: collision with root package name */
        final SubscriptionArbiter f88440sa;
        final org.reactivestreams.o<? extends T> source;

        RetryBiSubscriber(p<? super T> pVar, d<? super Integer, ? super Throwable> dVar, SubscriptionArbiter subscriptionArbiter, org.reactivestreams.o<? extends T> oVar) {
            this.downstream = pVar;
            this.f88440sa = subscriptionArbiter;
            this.source = oVar;
            this.predicate = dVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                int i10 = 1;
                while (!this.f88440sa.isCancelled()) {
                    long j10 = this.produced;
                    if (j10 != 0) {
                        this.produced = 0;
                        this.f88440sa.produced(j10);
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
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            try {
                d<? super Integer, ? super Throwable> dVar = this.predicate;
                int i10 = this.retries + 1;
                this.retries = i10;
                if (!dVar.a(Integer.valueOf(i10), th2)) {
                    this.downstream.onError(th2);
                } else {
                    a();
                }
            } catch (Throwable th3) {
                a.b(th3);
                this.downstream.onError(new CompositeException(th2, th3));
            }
        }

        public void onNext(T t10) {
            this.produced++;
            this.downstream.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            this.f88440sa.setSubscription(qVar);
        }
    }

    public FlowableRetryBiPredicate(j<T> jVar, d<? super Integer, ? super Throwable> dVar) {
        super(jVar);
        this.f88439c = dVar;
    }

    public void l6(p<? super T> pVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        pVar.onSubscribe(subscriptionArbiter);
        new RetryBiSubscriber(pVar, this.f88439c, subscriptionArbiter, this.f88548b).a();
    }
}
