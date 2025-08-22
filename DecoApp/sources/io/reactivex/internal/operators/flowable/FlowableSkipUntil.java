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
import pl.a;

public final class FlowableSkipUntil<T, U> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final o<U> f88475c;

    static final class SkipUntilMainSubscriber<T> extends AtomicInteger implements a<T>, q {
        private static final long serialVersionUID = -6270983465606289181L;
        final p<? super T> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        volatile boolean gate;
        final SkipUntilMainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
        final AtomicLong requested = new AtomicLong();
        final AtomicReference<q> upstream = new AtomicReference<>();

        final class OtherSubscriber extends AtomicReference<q> implements io.reactivex.o<Object> {
            private static final long serialVersionUID = -5592042965931999169L;

            OtherSubscriber() {
            }

            public void onComplete() {
                SkipUntilMainSubscriber.this.gate = true;
            }

            public void onError(Throwable th2) {
                SubscriptionHelper.cancel(SkipUntilMainSubscriber.this.upstream);
                SkipUntilMainSubscriber skipUntilMainSubscriber = SkipUntilMainSubscriber.this;
                g.d(skipUntilMainSubscriber.downstream, th2, skipUntilMainSubscriber, skipUntilMainSubscriber.error);
            }

            public void onNext(Object obj) {
                SkipUntilMainSubscriber.this.gate = true;
                ((q) get()).cancel();
            }

            public void onSubscribe(q qVar) {
                SubscriptionHelper.setOnce(this, qVar, Long.MAX_VALUE);
            }
        }

        SkipUntilMainSubscriber(p<? super T> pVar) {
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
            if (!p(t10)) {
                this.upstream.get().request(1);
            }
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, qVar);
        }

        public boolean p(T t10) {
            if (!this.gate) {
                return false;
            }
            g.f(this.downstream, t10, this, this.error);
            return true;
        }

        public void request(long j10) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j10);
        }
    }

    public FlowableSkipUntil(j<T> jVar, o<U> oVar) {
        super(jVar);
        this.f88475c = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        SkipUntilMainSubscriber skipUntilMainSubscriber = new SkipUntilMainSubscriber(pVar);
        pVar.onSubscribe(skipUntilMainSubscriber);
        this.f88475c.subscribe(skipUntilMainSubscriber.other);
        this.f88548b.k6(skipUntilMainSubscriber);
    }
}
