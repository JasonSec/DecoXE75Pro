package io.reactivex.internal.operators.flowable;

import io.reactivex.h0;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.j;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableTimeoutTimed<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88503c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f88504d;

    /* renamed from: e  reason: collision with root package name */
    final h0 f88505e;

    /* renamed from: f  reason: collision with root package name */
    final o<? extends T> f88506f;

    static final class TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements io.reactivex.o<T>, b {
        private static final long serialVersionUID = 3764492702657003550L;
        long consumed;
        final p<? super T> downstream;
        o<? extends T> fallback;
        final AtomicLong index = new AtomicLong();
        final SequentialDisposable task = new SequentialDisposable();
        final long timeout;
        final TimeUnit unit;
        final AtomicReference<q> upstream = new AtomicReference<>();
        final h0.c worker;

        TimeoutFallbackSubscriber(p<? super T> pVar, long j10, TimeUnit timeUnit, h0.c cVar, o<? extends T> oVar) {
            super(true);
            this.downstream = pVar;
            this.timeout = j10;
            this.unit = timeUnit;
            this.worker = cVar;
            this.fallback = oVar;
        }

        public void b(long j10) {
            if (this.index.compareAndSet(j10, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                long j11 = this.consumed;
                if (j11 != 0) {
                    produced(j11);
                }
                o<? extends T> oVar = this.fallback;
                this.fallback = null;
                oVar.subscribe(new a(this.downstream, this));
                this.worker.dispose();
            }
        }

        /* access modifiers changed from: package-private */
        public void c(long j10) {
            this.task.replace(this.worker.schedule(new c(j10, this), this.timeout, this.unit));
        }

        public void cancel() {
            super.cancel();
            this.worker.dispose();
        }

        public void onComplete() {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.worker.dispose();
            }
        }

        public void onError(Throwable th2) {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(th2);
                this.worker.dispose();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            long j10 = this.index.get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = j10 + 1;
                if (this.index.compareAndSet(j10, j11)) {
                    ((io.reactivex.disposables.b) this.task.get()).dispose();
                    this.consumed++;
                    this.downstream.onNext(t10);
                    c(j11);
                }
            }
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.setOnce(this.upstream, qVar)) {
                setSubscription(qVar);
            }
        }
    }

    static final class TimeoutSubscriber<T> extends AtomicLong implements io.reactivex.o<T>, q, b {
        private static final long serialVersionUID = 3764492702657003550L;
        final p<? super T> downstream;
        final AtomicLong requested = new AtomicLong();
        final SequentialDisposable task = new SequentialDisposable();
        final long timeout;
        final TimeUnit unit;
        final AtomicReference<q> upstream = new AtomicReference<>();
        final h0.c worker;

        TimeoutSubscriber(p<? super T> pVar, long j10, TimeUnit timeUnit, h0.c cVar) {
            this.downstream = pVar;
            this.timeout = j10;
            this.unit = timeUnit;
            this.worker = cVar;
        }

        public void b(long j10) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                this.downstream.onError(new TimeoutException(ExceptionHelper.e(this.timeout, this.unit)));
                this.worker.dispose();
            }
        }

        /* access modifiers changed from: package-private */
        public void c(long j10) {
            this.task.replace(this.worker.schedule(new c(j10, this), this.timeout, this.unit));
        }

        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }

        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.worker.dispose();
            }
        }

        public void onError(Throwable th2) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(th2);
                this.worker.dispose();
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            long j10 = get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (compareAndSet(j10, j11)) {
                    ((io.reactivex.disposables.b) this.task.get()).dispose();
                    this.downstream.onNext(t10);
                    c(j11);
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

    static final class a<T> implements io.reactivex.o<T> {

        /* renamed from: a  reason: collision with root package name */
        final p<? super T> f88507a;

        /* renamed from: b  reason: collision with root package name */
        final SubscriptionArbiter f88508b;

        a(p<? super T> pVar, SubscriptionArbiter subscriptionArbiter) {
            this.f88507a = pVar;
            this.f88508b = subscriptionArbiter;
        }

        public void onComplete() {
            this.f88507a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88507a.onError(th2);
        }

        public void onNext(T t10) {
            this.f88507a.onNext(t10);
        }

        public void onSubscribe(q qVar) {
            this.f88508b.setSubscription(qVar);
        }
    }

    interface b {
        void b(long j10);
    }

    static final class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final b f88509a;

        /* renamed from: b  reason: collision with root package name */
        final long f88510b;

        c(long j10, b bVar) {
            this.f88510b = j10;
            this.f88509a = bVar;
        }

        public void run() {
            this.f88509a.b(this.f88510b);
        }
    }

    public FlowableTimeoutTimed(j<T> jVar, long j10, TimeUnit timeUnit, h0 h0Var, o<? extends T> oVar) {
        super(jVar);
        this.f88503c = j10;
        this.f88504d = timeUnit;
        this.f88505e = h0Var;
        this.f88506f = oVar;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [io.reactivex.o] */
    /* JADX WARNING: type inference failed for: r3v4, types: [io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$TimeoutFallbackSubscriber] */
    /* JADX WARNING: type inference failed for: r3v5, types: [io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$TimeoutSubscriber] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l6(org.reactivestreams.p<? super T> r11) {
        /*
            r10 = this;
            org.reactivestreams.o<? extends T> r0 = r10.f88506f
            r1 = 0
            if (r0 != 0) goto L_0x001e
            io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$TimeoutSubscriber r0 = new io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$TimeoutSubscriber
            long r5 = r10.f88503c
            java.util.concurrent.TimeUnit r7 = r10.f88504d
            io.reactivex.h0 r3 = r10.f88505e
            io.reactivex.h0$c r8 = r3.createWorker()
            r3 = r0
            r4 = r11
            r3.<init>(r4, r5, r7, r8)
            r11.onSubscribe(r0)
            r0.c(r1)
            goto L_0x0037
        L_0x001e:
            io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$TimeoutFallbackSubscriber r0 = new io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$TimeoutFallbackSubscriber
            long r5 = r10.f88503c
            java.util.concurrent.TimeUnit r7 = r10.f88504d
            io.reactivex.h0 r3 = r10.f88505e
            io.reactivex.h0$c r8 = r3.createWorker()
            org.reactivestreams.o<? extends T> r9 = r10.f88506f
            r3 = r0
            r4 = r11
            r3.<init>(r4, r5, r7, r8, r9)
            r11.onSubscribe(r0)
            r0.c(r1)
        L_0x0037:
            io.reactivex.j<T> r11 = r10.f88548b
            r11.k6(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.l6(org.reactivestreams.p):void");
    }
}
