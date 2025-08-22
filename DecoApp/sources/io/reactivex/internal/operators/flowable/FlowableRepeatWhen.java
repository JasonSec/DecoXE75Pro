package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.processors.a;
import io.reactivex.subscribers.e;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableRepeatWhen<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super j<Object>, ? extends org.reactivestreams.o<?>> f88417c;

    static final class RepeatWhenSubscriber<T> extends WhenSourceSubscriber<T, Object> {
        private static final long serialVersionUID = -2680129890138081029L;

        RepeatWhenSubscriber(p<? super T> pVar, a<Object> aVar, q qVar) {
            super(pVar, aVar, qVar);
        }

        public void onComplete() {
            c(0);
        }

        public void onError(Throwable th2) {
            this.receiver.cancel();
            this.downstream.onError(th2);
        }
    }

    static final class WhenReceiver<T, U> extends AtomicInteger implements io.reactivex.o<Object>, q {
        private static final long serialVersionUID = 2827772011130406689L;
        final AtomicLong requested = new AtomicLong();
        final org.reactivestreams.o<T> source;
        WhenSourceSubscriber<T, U> subscriber;
        final AtomicReference<q> upstream = new AtomicReference<>();

        WhenReceiver(org.reactivestreams.o<T> oVar) {
            this.source = oVar;
        }

        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
        }

        public void onComplete() {
            this.subscriber.cancel();
            this.subscriber.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.subscriber.cancel();
            this.subscriber.downstream.onError(th2);
        }

        public void onNext(Object obj) {
            if (getAndIncrement() == 0) {
                while (this.upstream.get() != SubscriptionHelper.CANCELLED) {
                    this.source.subscribe(this.subscriber);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, qVar);
        }

        public void request(long j10) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j10);
        }
    }

    static abstract class WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements io.reactivex.o<T> {
        private static final long serialVersionUID = -5604623027276966720L;
        protected final p<? super T> downstream;
        protected final a<U> processor;
        private long produced;
        protected final q receiver;

        WhenSourceSubscriber(p<? super T> pVar, a<U> aVar, q qVar) {
            super(false);
            this.downstream = pVar;
            this.processor = aVar;
            this.receiver = qVar;
        }

        /* access modifiers changed from: protected */
        public final void c(U u10) {
            setSubscription(EmptySubscription.INSTANCE);
            long j10 = this.produced;
            if (j10 != 0) {
                this.produced = 0;
                produced(j10);
            }
            this.receiver.request(1);
            this.processor.onNext(u10);
        }

        public final void cancel() {
            super.cancel();
            this.receiver.cancel();
        }

        public final void onNext(T t10) {
            this.produced++;
            this.downstream.onNext(t10);
        }

        public final void onSubscribe(q qVar) {
            setSubscription(qVar);
        }
    }

    public FlowableRepeatWhen(j<T> jVar, o<? super j<Object>, ? extends org.reactivestreams.o<?>> oVar) {
        super(jVar);
        this.f88417c = oVar;
    }

    public void l6(p<? super T> pVar) {
        e eVar = new e(pVar);
        a R8 = UnicastProcessor.U8(8).R8();
        try {
            org.reactivestreams.o oVar = (org.reactivestreams.o) io.reactivex.internal.functions.a.g(this.f88417c.apply(R8), "handler returned a null Publisher");
            WhenReceiver whenReceiver = new WhenReceiver(this.f88548b);
            RepeatWhenSubscriber repeatWhenSubscriber = new RepeatWhenSubscriber(eVar, R8, whenReceiver);
            whenReceiver.subscriber = repeatWhenSubscriber;
            pVar.onSubscribe(repeatWhenSubscriber);
            oVar.subscribe(whenReceiver);
            whenReceiver.onNext(0);
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptySubscription.error(th2, pVar);
        }
    }
}
