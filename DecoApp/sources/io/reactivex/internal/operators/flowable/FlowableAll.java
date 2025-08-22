package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import ol.r;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableAll<T> extends a<T, Boolean> {

    /* renamed from: c  reason: collision with root package name */
    final r<? super T> f88183c;

    static final class AllSubscriber<T> extends DeferredScalarSubscription<Boolean> implements o<T> {
        private static final long serialVersionUID = -3521127104134758517L;
        boolean done;
        final r<? super T> predicate;
        q upstream;

        AllSubscriber(p<? super Boolean> pVar, r<? super T> rVar) {
            super(pVar);
            this.predicate = rVar;
        }

        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                complete(Boolean.TRUE);
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                a.Y(th2);
                return;
            }
            this.done = true;
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                try {
                    if (!this.predicate.test(t10)) {
                        this.done = true;
                        this.upstream.cancel();
                        complete(Boolean.FALSE);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.upstream.cancel();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public FlowableAll(j<T> jVar, r<? super T> rVar) {
        super(jVar);
        this.f88183c = rVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super Boolean> pVar) {
        this.f88548b.k6(new AllSubscriber(pVar, this.f88183c));
    }
}
