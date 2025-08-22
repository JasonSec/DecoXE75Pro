package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.a;
import java.util.concurrent.Callable;
import ol.c;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class ParallelReduce<T, R> extends a<R> {

    /* renamed from: a  reason: collision with root package name */
    final a<? extends T> f89898a;

    /* renamed from: b  reason: collision with root package name */
    final Callable<R> f89899b;

    /* renamed from: c  reason: collision with root package name */
    final c<R, ? super T, R> f89900c;

    static final class ParallelReduceSubscriber<T, R> extends DeferredScalarSubscriber<T, R> {
        private static final long serialVersionUID = 8200530050639449080L;
        R accumulator;
        boolean done;
        final c<R, ? super T, R> reducer;

        ParallelReduceSubscriber(p<? super R> pVar, R r10, c<R, ? super T, R> cVar) {
            super(pVar);
            this.accumulator = r10;
            this.reducer = cVar;
        }

        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                R r10 = this.accumulator;
                this.accumulator = null;
                complete(r10);
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.done = true;
            this.accumulator = null;
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.done) {
                try {
                    this.accumulator = io.reactivex.internal.functions.a.g(this.reducer.apply(this.accumulator, t10), "The reducer returned a null value");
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

    public ParallelReduce(a<? extends T> aVar, Callable<R> callable, c<R, ? super T, R> cVar) {
        this.f89898a = aVar;
        this.f89899b = callable;
        this.f89900c = cVar;
    }

    public int F() {
        return this.f89898a.F();
    }

    public void Q(p<? super R>[] pVarArr) {
        if (U(pVarArr)) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    pVarArr2[i10] = new ParallelReduceSubscriber(pVarArr[i10], io.reactivex.internal.functions.a.g(this.f89899b.call(), "The initialSupplier returned a null value"), this.f89900c);
                    i10++;
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    V(pVarArr, th2);
                    return;
                }
            }
            this.f89898a.Q(pVarArr2);
        }
    }

    /* access modifiers changed from: package-private */
    public void V(p<?>[] pVarArr, Throwable th2) {
        for (p<?> error : pVarArr) {
            EmptySubscription.error(th2, error);
        }
    }
}
