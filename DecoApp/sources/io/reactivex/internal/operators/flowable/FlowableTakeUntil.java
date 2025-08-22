package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.g;
import io.reactivex.j;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableTakeUntil<T, U> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final o<? extends U> f88492c;

    static final class TakeUntilMainSubscriber<T> extends AtomicInteger implements io.reactivex.o<T>, q {
        private static final long serialVersionUID = -4945480365982832967L;
        final p<? super T> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        final TakeUntilMainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
        final AtomicLong requested = new AtomicLong();
        final AtomicReference<q> upstream = new AtomicReference<>();

        final class OtherSubscriber extends AtomicReference<q> implements io.reactivex.o<Object> {
            private static final long serialVersionUID = -3592821756711087922L;

            OtherSubscriber() {
            }

            public void onComplete() {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.upstream);
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                g.b(takeUntilMainSubscriber.downstream, takeUntilMainSubscriber, takeUntilMainSubscriber.error);
            }

            public void onError(Throwable th2) {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.upstream);
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                g.d(takeUntilMainSubscriber.downstream, th2, takeUntilMainSubscriber, takeUntilMainSubscriber.error);
            }

            public void onNext(Object obj) {
                SubscriptionHelper.cancel(this);
                onComplete();
            }

            public void onSubscribe(q qVar) {
                SubscriptionHelper.setOnce(this, qVar, Long.MAX_VALUE);
            }
        }

        TakeUntilMainSubscriber(p<? super T> pVar) {
            this.downstream = pVar;
        }

        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            SubscriptionHelper.cancel(this.other);
        }

        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            g.b(this.downstream, this, this.error);
        }

        public void onError(Throwable th2) {
            SubscriptionHelper.cancel(this.other);
            g.d(this.downstream, th2, this, this.error);
        }

        public void onNext(T t10) {
            g.f(this.downstream, t10, this, this.error);
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, qVar);
        }

        public void request(long j10) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j10);
        }
    }

    public FlowableTakeUntil(j<T> jVar, o<? extends U> oVar) {
        super(jVar);
        this.f88492c = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        TakeUntilMainSubscriber takeUntilMainSubscriber = new TakeUntilMainSubscriber(pVar);
        pVar.onSubscribe(takeUntilMainSubscriber);
        this.f88492c.subscribe(takeUntilMainSubscriber.other);
        this.f88548b.k6(takeUntilMainSubscriber);
    }
}
