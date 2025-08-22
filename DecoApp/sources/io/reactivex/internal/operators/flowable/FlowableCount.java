package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableCount<T> extends a<T, Long> {

    static final class CountSubscriber extends DeferredScalarSubscription<Long> implements o<Object> {
        private static final long serialVersionUID = 4973004223787171406L;
        long count;
        q upstream;

        CountSubscriber(p<? super Long> pVar) {
            super(pVar);
        }

        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        public void onComplete() {
            complete(Long.valueOf(this.count));
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(Object obj) {
            this.count++;
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public FlowableCount(j<T> jVar) {
        super(jVar);
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super Long> pVar) {
        this.f88548b.k6(new CountSubscriber(pVar));
    }
}
