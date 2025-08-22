package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.a;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicInteger;
import ol.r;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableRetryPredicate<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final r<? super Throwable> f88441c;

    /* renamed from: d  reason: collision with root package name */
    final long f88442d;

    static final class RetrySubscriber<T> extends AtomicInteger implements o<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final p<? super T> downstream;
        final r<? super Throwable> predicate;
        long produced;
        long remaining;

        /* renamed from: sa  reason: collision with root package name */
        final SubscriptionArbiter f88443sa;
        final org.reactivestreams.o<? extends T> source;

        RetrySubscriber(p<? super T> pVar, long j10, r<? super Throwable> rVar, SubscriptionArbiter subscriptionArbiter, org.reactivestreams.o<? extends T> oVar) {
            this.downstream = pVar;
            this.f88443sa = subscriptionArbiter;
            this.source = oVar;
            this.predicate = rVar;
            this.remaining = j10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                int i10 = 1;
                while (!this.f88443sa.isCancelled()) {
                    long j10 = this.produced;
                    if (j10 != 0) {
                        this.produced = 0;
                        this.f88443sa.produced(j10);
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
            long j10 = this.remaining;
            if (j10 != Long.MAX_VALUE) {
                this.remaining = j10 - 1;
            }
            if (j10 == 0) {
                this.downstream.onError(th2);
                return;
            }
            try {
                if (!this.predicate.test(th2)) {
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
            this.f88443sa.setSubscription(qVar);
        }
    }

    public FlowableRetryPredicate(j<T> jVar, long j10, r<? super Throwable> rVar) {
        super(jVar);
        this.f88441c = rVar;
        this.f88442d = j10;
    }

    public void l6(p<? super T> pVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        pVar.onSubscribe(subscriptionArbiter);
        new RetrySubscriber(pVar, this.f88442d, this.f88441c, subscriptionArbiter, this.f88548b).a();
    }
}
