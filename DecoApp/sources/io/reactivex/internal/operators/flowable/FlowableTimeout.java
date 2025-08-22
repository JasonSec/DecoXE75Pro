package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.operators.flowable.FlowableTimeoutTimed;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.j;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableTimeout<T, U, V> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final o<U> f88500c;

    /* renamed from: d  reason: collision with root package name */
    final ol.o<? super T, ? extends o<V>> f88501d;

    /* renamed from: e  reason: collision with root package name */
    final o<? extends T> f88502e;

    static final class TimeoutConsumer extends AtomicReference<q> implements io.reactivex.o<Object>, b {
        private static final long serialVersionUID = 8708641127342403073L;
        final long idx;
        final a parent;

        TimeoutConsumer(long j10, a aVar) {
            this.idx = j10;
            this.parent = aVar;
        }

        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        public boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            Object obj = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (obj != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.parent.b(this.idx);
            }
        }

        public void onError(Throwable th2) {
            Object obj = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (obj != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.parent.a(this.idx, th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(Object obj) {
            q qVar = (q) get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (qVar != subscriptionHelper) {
                qVar.cancel();
                lazySet(subscriptionHelper);
                this.parent.b(this.idx);
            }
        }

        public void onSubscribe(q qVar) {
            SubscriptionHelper.setOnce(this, qVar, Long.MAX_VALUE);
        }
    }

    static final class TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements io.reactivex.o<T>, a {
        private static final long serialVersionUID = 3764492702657003550L;
        long consumed;
        final p<? super T> downstream;
        o<? extends T> fallback;
        final AtomicLong index;
        final ol.o<? super T, ? extends o<?>> itemTimeoutIndicator;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicReference<q> upstream = new AtomicReference<>();

        TimeoutFallbackSubscriber(p<? super T> pVar, ol.o<? super T, ? extends o<?>> oVar, o<? extends T> oVar2) {
            super(true);
            this.downstream = pVar;
            this.itemTimeoutIndicator = oVar;
            this.fallback = oVar2;
            this.index = new AtomicLong();
        }

        public void a(long j10, Throwable th2) {
            if (this.index.compareAndSet(j10, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                this.downstream.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void b(long j10) {
            if (this.index.compareAndSet(j10, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                o<? extends T> oVar = this.fallback;
                this.fallback = null;
                long j11 = this.consumed;
                if (j11 != 0) {
                    produced(j11);
                }
                oVar.subscribe(new FlowableTimeoutTimed.a(this.downstream, this));
            }
        }

        /* access modifiers changed from: package-private */
        public void c(o<?> oVar) {
            if (oVar != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0, this);
                if (this.task.replace(timeoutConsumer)) {
                    oVar.subscribe(timeoutConsumer);
                }
            }
        }

        public void cancel() {
            super.cancel();
            this.task.dispose();
        }

        public void onComplete() {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.task.dispose();
            }
        }

        public void onError(Throwable th2) {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(th2);
                this.task.dispose();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            long j10 = this.index.get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = j10 + 1;
                if (this.index.compareAndSet(j10, j11)) {
                    b bVar = (b) this.task.get();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    this.consumed++;
                    this.downstream.onNext(t10);
                    try {
                        o oVar = (o) io.reactivex.internal.functions.a.g(this.itemTimeoutIndicator.apply(t10), "The itemTimeoutIndicator returned a null Publisher.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j11, this);
                        if (this.task.replace(timeoutConsumer)) {
                            oVar.subscribe(timeoutConsumer);
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.upstream.get().cancel();
                        this.index.getAndSet(Long.MAX_VALUE);
                        this.downstream.onError(th2);
                    }
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.setOnce(this.upstream, qVar)) {
                setSubscription(qVar);
            }
        }
    }

    static final class TimeoutSubscriber<T> extends AtomicLong implements io.reactivex.o<T>, q, a {
        private static final long serialVersionUID = 3764492702657003550L;
        final p<? super T> downstream;
        final ol.o<? super T, ? extends o<?>> itemTimeoutIndicator;
        final AtomicLong requested = new AtomicLong();
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicReference<q> upstream = new AtomicReference<>();

        TimeoutSubscriber(p<? super T> pVar, ol.o<? super T, ? extends o<?>> oVar) {
            this.downstream = pVar;
            this.itemTimeoutIndicator = oVar;
        }

        public void a(long j10, Throwable th2) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                this.downstream.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void b(long j10) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                this.downstream.onError(new TimeoutException());
            }
        }

        /* access modifiers changed from: package-private */
        public void c(o<?> oVar) {
            if (oVar != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0, this);
                if (this.task.replace(timeoutConsumer)) {
                    oVar.subscribe(timeoutConsumer);
                }
            }
        }

        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.task.dispose();
        }

        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            long j10 = get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (compareAndSet(j10, j11)) {
                    b bVar = (b) this.task.get();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    this.downstream.onNext(t10);
                    try {
                        o oVar = (o) io.reactivex.internal.functions.a.g(this.itemTimeoutIndicator.apply(t10), "The itemTimeoutIndicator returned a null Publisher.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j11, this);
                        if (this.task.replace(timeoutConsumer)) {
                            oVar.subscribe(timeoutConsumer);
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.upstream.get().cancel();
                        getAndSet(Long.MAX_VALUE);
                        this.downstream.onError(th2);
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

    interface a extends FlowableTimeoutTimed.b {
        void a(long j10, Throwable th2);
    }

    public FlowableTimeout(j<T> jVar, o<U> oVar, ol.o<? super T, ? extends o<V>> oVar2, o<? extends T> oVar3) {
        super(jVar);
        this.f88500c = oVar;
        this.f88501d = oVar2;
        this.f88502e = oVar3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: io.reactivex.internal.operators.flowable.FlowableTimeout$TimeoutFallbackSubscriber} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: io.reactivex.internal.operators.flowable.FlowableTimeout$TimeoutSubscriber} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: io.reactivex.internal.operators.flowable.FlowableTimeout$TimeoutFallbackSubscriber} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: io.reactivex.internal.operators.flowable.FlowableTimeout$TimeoutFallbackSubscriber} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l6(org.reactivestreams.p<? super T> r4) {
        /*
            r3 = this;
            org.reactivestreams.o<? extends T> r0 = r3.f88502e
            if (r0 != 0) goto L_0x0014
            io.reactivex.internal.operators.flowable.FlowableTimeout$TimeoutSubscriber r0 = new io.reactivex.internal.operators.flowable.FlowableTimeout$TimeoutSubscriber
            ol.o<? super T, ? extends org.reactivestreams.o<V>> r1 = r3.f88501d
            r0.<init>(r4, r1)
            r4.onSubscribe(r0)
            org.reactivestreams.o<U> r4 = r3.f88500c
            r0.c(r4)
            goto L_0x0025
        L_0x0014:
            io.reactivex.internal.operators.flowable.FlowableTimeout$TimeoutFallbackSubscriber r0 = new io.reactivex.internal.operators.flowable.FlowableTimeout$TimeoutFallbackSubscriber
            ol.o<? super T, ? extends org.reactivestreams.o<V>> r1 = r3.f88501d
            org.reactivestreams.o<? extends T> r2 = r3.f88502e
            r0.<init>(r4, r1, r2)
            r4.onSubscribe(r0)
            org.reactivestreams.o<U> r4 = r3.f88500c
            r0.c(r4)
        L_0x0025:
            io.reactivex.j<T> r4 = r3.f88548b
            r4.k6(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableTimeout.l6(org.reactivestreams.p):void");
    }
}
