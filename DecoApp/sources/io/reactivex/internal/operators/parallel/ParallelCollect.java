package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.a;
import java.util.concurrent.Callable;
import ol.b;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class ParallelCollect<T, C> extends a<C> {

    /* renamed from: a  reason: collision with root package name */
    final a<? extends T> f89886a;

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends C> f89887b;

    /* renamed from: c  reason: collision with root package name */
    final b<? super C, ? super T> f89888c;

    static final class ParallelCollectSubscriber<T, C> extends DeferredScalarSubscriber<T, C> {
        private static final long serialVersionUID = -4767392946044436228L;
        C collection;
        final b<? super C, ? super T> collector;
        boolean done;

        ParallelCollectSubscriber(p<? super C> pVar, C c10, b<? super C, ? super T> bVar) {
            super(pVar);
            this.collection = c10;
            this.collector = bVar;
        }

        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                C c10 = this.collection;
                this.collection = null;
                complete(c10);
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.done = true;
            this.collection = null;
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                try {
                    this.collector.accept(this.collection, t10);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    cancel();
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

    public ParallelCollect(a<? extends T> aVar, Callable<? extends C> callable, b<? super C, ? super T> bVar) {
        this.f89886a = aVar;
        this.f89887b = callable;
        this.f89888c = bVar;
    }

    public int F() {
        return this.f89886a.F();
    }

    public void Q(p<? super C>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    pVarArr2[i10] = new ParallelCollectSubscriber(pVarArr[i10], io.reactivex.internal.functions.a.g(this.f89887b.call(), "The initialSupplier returned a null value"), this.f89888c);
                    i10++;
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    V(pVarArr, th2);
                    return;
                }
            }
            this.f89886a.Q(pVarArr2);
        }
    }

    /* access modifiers changed from: package-private */
    public void V(p<?>[] pVarArr, Throwable th2) {
        for (p<?> error : pVarArr) {
            EmptySubscription.error(th2, error);
        }
    }
}
