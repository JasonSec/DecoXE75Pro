package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.j;
import ol.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableOnErrorNext<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final o<? super Throwable, ? extends org.reactivestreams.o<? extends T>> f88366c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f88367d;

    static final class OnErrorNextSubscriber<T> extends SubscriptionArbiter implements io.reactivex.o<T> {
        private static final long serialVersionUID = 4063763155303814625L;
        final boolean allowFatal;
        boolean done;
        final p<? super T> downstream;
        final o<? super Throwable, ? extends org.reactivestreams.o<? extends T>> nextSupplier;
        boolean once;
        long produced;

        OnErrorNextSubscriber(p<? super T> pVar, o<? super Throwable, ? extends org.reactivestreams.o<? extends T>> oVar, boolean z10) {
            super(false);
            this.downstream = pVar;
            this.nextSupplier = oVar;
            this.allowFatal = z10;
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.once = true;
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (!this.once) {
                this.once = true;
                if (!this.allowFatal || (th2 instanceof Exception)) {
                    try {
                        org.reactivestreams.o oVar = (org.reactivestreams.o) a.g(this.nextSupplier.apply(th2), "The nextSupplier returned a null Publisher");
                        long j10 = this.produced;
                        if (j10 != 0) {
                            produced(j10);
                        }
                        oVar.subscribe(this);
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.b(th3);
                        this.downstream.onError(new CompositeException(th2, th3));
                    }
                } else {
                    this.downstream.onError(th2);
                }
            } else if (this.done) {
                io.reactivex.plugins.a.Y(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        public void onNext(T t10) {
            if (!this.done) {
                if (!this.once) {
                    this.produced++;
                }
                this.downstream.onNext(t10);
            }
        }

        public void onSubscribe(q qVar) {
            setSubscription(qVar);
        }
    }

    public FlowableOnErrorNext(j<T> jVar, o<? super Throwable, ? extends org.reactivestreams.o<? extends T>> oVar, boolean z10) {
        super(jVar);
        this.f88366c = oVar;
        this.f88367d = z10;
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        OnErrorNextSubscriber onErrorNextSubscriber = new OnErrorNextSubscriber(pVar, this.f88366c, this.f88367d);
        pVar.onSubscribe(onErrorNextSubscriber);
        this.f88548b.k6(onErrorNextSubscriber);
    }
}
