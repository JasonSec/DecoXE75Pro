package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class SingleFlatMapPublisher<T, R> extends j<R> {

    /* renamed from: b  reason: collision with root package name */
    final o0<T> f90025b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super T, ? extends org.reactivestreams.o<? extends R>> f90026c;

    static final class SingleFlatMapPublisherObserver<S, T> extends AtomicLong implements l0<S>, io.reactivex.o<T>, q {
        private static final long serialVersionUID = 7759721921468635667L;
        b disposable;
        final p<? super T> downstream;
        final o<? super S, ? extends org.reactivestreams.o<? extends T>> mapper;
        final AtomicReference<q> parent = new AtomicReference<>();

        SingleFlatMapPublisherObserver(p<? super T> pVar, o<? super S, ? extends org.reactivestreams.o<? extends T>> oVar) {
            this.downstream = pVar;
            this.mapper = oVar;
        }

        public void cancel() {
            this.disposable.dispose();
            SubscriptionHelper.cancel(this.parent);
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            this.disposable = bVar;
            this.downstream.onSubscribe(this);
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.deferredSetOnce(this.parent, this, qVar);
        }

        public void onSuccess(S s10) {
            try {
                ((org.reactivestreams.o) a.g(this.mapper.apply(s10), "the mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.downstream.onError(th2);
            }
        }

        public void request(long j10) {
            SubscriptionHelper.deferredRequest(this.parent, this, j10);
        }
    }

    public SingleFlatMapPublisher(o0<T> o0Var, o<? super T, ? extends org.reactivestreams.o<? extends R>> oVar) {
        this.f90025b = o0Var;
        this.f90026c = oVar;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super R> pVar) {
        this.f90025b.a(new SingleFlatMapPublisherObserver(pVar, this.f90026c));
    }
}
