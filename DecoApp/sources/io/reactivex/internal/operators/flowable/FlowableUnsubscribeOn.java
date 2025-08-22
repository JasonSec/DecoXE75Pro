package io.reactivex.internal.operators.flowable;

import io.reactivex.h0;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableUnsubscribeOn<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final h0 f88515c;

    static final class UnsubscribeSubscriber<T> extends AtomicBoolean implements o<T>, q {
        private static final long serialVersionUID = 1015244841293359600L;
        final p<? super T> downstream;
        final h0 scheduler;
        q upstream;

        final class a implements Runnable {
            a() {
            }

            public void run() {
                UnsubscribeSubscriber.this.upstream.cancel();
            }
        }

        UnsubscribeSubscriber(p<? super T> pVar, h0 h0Var) {
            this.downstream = pVar;
            this.scheduler = h0Var;
        }

        public void cancel() {
            if (compareAndSet(false, true)) {
                this.scheduler.scheduleDirect(new a());
            }
        }

        public void onComplete() {
            if (!get()) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (get()) {
                io.reactivex.plugins.a.Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        public void onNext(T t10) {
            if (!get()) {
                this.downstream.onNext(t10);
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void request(long j10) {
            this.upstream.request(j10);
        }
    }

    public FlowableUnsubscribeOn(j<T> jVar, h0 h0Var) {
        super(jVar);
        this.f88515c = h0Var;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new UnsubscribeSubscriber(pVar, this.f88515c));
    }
}
