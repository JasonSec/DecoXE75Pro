package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableLimit<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88343c;

    static final class LimitSubscriber<T> extends AtomicLong implements o<T>, q {
        private static final long serialVersionUID = 2288246011222124525L;
        final p<? super T> downstream;
        long remaining;
        q upstream;

        LimitSubscriber(p<? super T> pVar, long j10) {
            this.downstream = pVar;
            this.remaining = j10;
            lazySet(j10);
        }

        public void cancel() {
            this.upstream.cancel();
        }

        public void onComplete() {
            if (this.remaining > 0) {
                this.remaining = 0;
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.remaining > 0) {
                this.remaining = 0;
                this.downstream.onError(th2);
                return;
            }
            a.Y(th2);
        }

        public void onNext(T t10) {
            long j10 = this.remaining;
            if (j10 > 0) {
                long j11 = j10 - 1;
                this.remaining = j11;
                this.downstream.onNext(t10);
                if (j11 == 0) {
                    this.upstream.cancel();
                    this.downstream.onComplete();
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (!SubscriptionHelper.validate(this.upstream, qVar)) {
                return;
            }
            if (this.remaining == 0) {
                qVar.cancel();
                EmptySubscription.complete(this.downstream);
                return;
            }
            this.upstream = qVar;
            this.downstream.onSubscribe(this);
        }

        public void request(long j10) {
            long j11;
            long j12;
            if (SubscriptionHelper.validate(j10)) {
                do {
                    j11 = get();
                    if (j11 != 0) {
                        j12 = j11 <= j10 ? j11 : j10;
                    } else {
                        return;
                    }
                } while (!compareAndSet(j11, j11 - j12));
                this.upstream.request(j12);
            }
        }
    }

    public FlowableLimit(j<T> jVar, long j10) {
        super(jVar);
        this.f88343c = j10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new LimitSubscriber(pVar, this.f88343c));
    }
}
