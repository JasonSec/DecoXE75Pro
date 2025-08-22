package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.o;
import io.reactivex.plugins.a;
import java.util.concurrent.Callable;
import ol.b;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableCollect<T, U> extends a<T, U> {

    /* renamed from: c  reason: collision with root package name */
    final Callable<? extends U> f88216c;

    /* renamed from: d  reason: collision with root package name */
    final b<? super U, ? super T> f88217d;

    static final class CollectSubscriber<T, U> extends DeferredScalarSubscription<U> implements o<T> {
        private static final long serialVersionUID = -3589550218733891694L;
        final b<? super U, ? super T> collector;
        boolean done;

        /* renamed from: u  reason: collision with root package name */
        final U f88218u;
        q upstream;

        CollectSubscriber(p<? super U> pVar, U u10, b<? super U, ? super T> bVar) {
            super(pVar);
            this.collector = bVar;
            this.f88218u = u10;
        }

        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                complete(this.f88218u);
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
                    this.collector.accept(this.f88218u, t10);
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

    public FlowableCollect(j<T> jVar, Callable<? extends U> callable, b<? super U, ? super T> bVar) {
        super(jVar);
        this.f88216c = callable;
        this.f88217d = bVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super U> pVar) {
        try {
            this.f88548b.k6(new CollectSubscriber(pVar, io.reactivex.internal.functions.a.g(this.f88216c.call(), "The initial value supplied is null"), this.f88217d));
        } catch (Throwable th2) {
            EmptySubscription.error(th2, pVar);
        }
    }
}
