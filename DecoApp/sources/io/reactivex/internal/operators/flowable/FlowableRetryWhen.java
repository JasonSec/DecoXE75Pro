package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.FlowableRepeatWhen;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.j;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.processors.a;
import io.reactivex.subscribers.e;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableRetryWhen<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super j<Throwable>, ? extends org.reactivestreams.o<?>> f88444c;

    static final class RetryWhenSubscriber<T> extends FlowableRepeatWhen.WhenSourceSubscriber<T, Throwable> {
        private static final long serialVersionUID = -2680129890138081029L;

        RetryWhenSubscriber(p<? super T> pVar, a<Throwable> aVar, q qVar) {
            super(pVar, aVar, qVar);
        }

        public void onComplete() {
            this.receiver.cancel();
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            c(th2);
        }
    }

    public FlowableRetryWhen(j<T> jVar, o<? super j<Throwable>, ? extends org.reactivestreams.o<?>> oVar) {
        super(jVar);
        this.f88444c = oVar;
    }

    public void l6(p<? super T> pVar) {
        e eVar = new e(pVar);
        a R8 = UnicastProcessor.U8(8).R8();
        try {
            org.reactivestreams.o oVar = (org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.f88444c.apply(R8), "handler returned a null Publisher");
            FlowableRepeatWhen.WhenReceiver whenReceiver = new FlowableRepeatWhen.WhenReceiver(this.f88548b);
            RetryWhenSubscriber retryWhenSubscriber = new RetryWhenSubscriber(eVar, R8, whenReceiver);
            whenReceiver.subscriber = retryWhenSubscriber;
            pVar.onSubscribe(retryWhenSubscriber);
            oVar.subscribe(whenReceiver);
            whenReceiver.onNext(0);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, pVar);
        }
    }
}
