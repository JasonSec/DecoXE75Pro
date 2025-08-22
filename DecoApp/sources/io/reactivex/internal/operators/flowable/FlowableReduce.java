package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import ol.c;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableReduce<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final c<T, T, T> f88406c;

    static final class ReduceSubscriber<T> extends DeferredScalarSubscription<T> implements o<T> {
        private static final long serialVersionUID = -4663883003264602070L;
        final c<T, T, T> reducer;
        q upstream;

        ReduceSubscriber(p<? super T> pVar, c<T, T, T> cVar) {
            super(pVar);
            this.reducer = cVar;
        }

        public void cancel() {
            super.cancel();
            this.upstream.cancel();
            this.upstream = SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            q qVar = this.upstream;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (qVar != subscriptionHelper) {
                this.upstream = subscriptionHelper;
                T t10 = this.value;
                if (t10 != null) {
                    complete(t10);
                } else {
                    this.downstream.onComplete();
                }
            }
        }

        public void onError(Throwable th2) {
            q qVar = this.upstream;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (qVar == subscriptionHelper) {
                a.Y(th2);
                return;
            }
            this.upstream = subscriptionHelper;
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (this.upstream != SubscriptionHelper.CANCELLED) {
                T t11 = this.value;
                if (t11 == null) {
                    this.value = t10;
                    return;
                }
                try {
                    this.value = io.reactivex.internal.functions.a.g(this.reducer.apply(t11, t10), "The reducer returned a null value");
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

    public FlowableReduce(j<T> jVar, c<T, T, T> cVar) {
        super(jVar);
        this.f88406c = cVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f88548b.k6(new ReduceSubscriber(pVar, this.f88406c));
    }
}
