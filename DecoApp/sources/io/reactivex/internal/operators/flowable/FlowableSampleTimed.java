package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableSampleTimed<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final long f88449c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f88450d;

    /* renamed from: e  reason: collision with root package name */
    final h0 f88451e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f88452f;

    static final class SampleTimedEmitLast<T> extends SampleTimedSubscriber<T> {
        private static final long serialVersionUID = -7139995637533111443L;
        final AtomicInteger wip = new AtomicInteger(1);

        SampleTimedEmitLast(p<? super T> pVar, long j10, TimeUnit timeUnit, h0 h0Var) {
            super(pVar, j10, timeUnit, h0Var);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            c();
            if (this.wip.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }

        public void run() {
            if (this.wip.incrementAndGet() == 2) {
                c();
                if (this.wip.decrementAndGet() == 0) {
                    this.downstream.onComplete();
                }
            }
        }
    }

    static final class SampleTimedNoLast<T> extends SampleTimedSubscriber<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        SampleTimedNoLast(p<? super T> pVar, long j10, TimeUnit timeUnit, h0 h0Var) {
            super(pVar, j10, timeUnit, h0Var);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.downstream.onComplete();
        }

        public void run() {
            c();
        }
    }

    static abstract class SampleTimedSubscriber<T> extends AtomicReference<T> implements o<T>, q, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;
        final p<? super T> downstream;
        final long period;
        final AtomicLong requested = new AtomicLong();
        final h0 scheduler;
        final SequentialDisposable timer = new SequentialDisposable();
        final TimeUnit unit;
        q upstream;

        SampleTimedSubscriber(p<? super T> pVar, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.downstream = pVar;
            this.period = j10;
            this.unit = timeUnit;
            this.scheduler = h0Var;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            DisposableHelper.dispose(this.timer);
        }

        /* access modifiers changed from: package-private */
        public abstract void b();

        /* access modifiers changed from: package-private */
        public void c() {
            Object andSet = getAndSet((Object) null);
            if (andSet == null) {
                return;
            }
            if (this.requested.get() != 0) {
                this.downstream.onNext(andSet);
                b.e(this.requested, 1);
                return;
            }
            cancel();
            this.downstream.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
        }

        public void cancel() {
            a();
            this.upstream.cancel();
        }

        public void onComplete() {
            a();
            b();
        }

        public void onError(Throwable th2) {
            a();
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            lazySet(t10);
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                SequentialDisposable sequentialDisposable = this.timer;
                h0 h0Var = this.scheduler;
                long j10 = this.period;
                sequentialDisposable.replace(h0Var.schedulePeriodicallyDirect(this, j10, j10, this.unit));
                qVar.request(Long.MAX_VALUE);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.a(this.requested, j10);
            }
        }
    }

    public FlowableSampleTimed(j<T> jVar, long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        super(jVar);
        this.f88449c = j10;
        this.f88450d = timeUnit;
        this.f88451e = h0Var;
        this.f88452f = z10;
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [io.reactivex.o] */
    /* JADX WARNING: type inference failed for: r0v2, types: [io.reactivex.internal.operators.flowable.FlowableSampleTimed$SampleTimedNoLast] */
    /* JADX WARNING: type inference failed for: r0v3, types: [io.reactivex.internal.operators.flowable.FlowableSampleTimed$SampleTimedEmitLast] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l6(org.reactivestreams.p<? super T> r8) {
        /*
            r7 = this;
            io.reactivex.subscribers.e r1 = new io.reactivex.subscribers.e
            r1.<init>(r8)
            boolean r8 = r7.f88452f
            if (r8 == 0) goto L_0x0018
            io.reactivex.j<T> r8 = r7.f88548b
            io.reactivex.internal.operators.flowable.FlowableSampleTimed$SampleTimedEmitLast r6 = new io.reactivex.internal.operators.flowable.FlowableSampleTimed$SampleTimedEmitLast
            long r2 = r7.f88449c
            java.util.concurrent.TimeUnit r4 = r7.f88450d
            io.reactivex.h0 r5 = r7.f88451e
            r0 = r6
            r0.<init>(r1, r2, r4, r5)
            goto L_0x0026
        L_0x0018:
            io.reactivex.j<T> r8 = r7.f88548b
            io.reactivex.internal.operators.flowable.FlowableSampleTimed$SampleTimedNoLast r6 = new io.reactivex.internal.operators.flowable.FlowableSampleTimed$SampleTimedNoLast
            long r2 = r7.f88449c
            java.util.concurrent.TimeUnit r4 = r7.f88450d
            io.reactivex.h0 r5 = r7.f88451e
            r0 = r6
            r0.<init>(r1, r2, r4, r5)
        L_0x0026:
            r8.k6(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableSampleTimed.l6(org.reactivestreams.p):void");
    }
}
