package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSampleTimed<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f89378b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f89379c;

    /* renamed from: d  reason: collision with root package name */
    final h0 f89380d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f89381e;

    static final class SampleTimedEmitLast<T> extends SampleTimedObserver<T> {
        private static final long serialVersionUID = -7139995637533111443L;
        final AtomicInteger wip = new AtomicInteger(1);

        SampleTimedEmitLast(g0<? super T> g0Var, long j10, TimeUnit timeUnit, h0 h0Var) {
            super(g0Var, j10, timeUnit, h0Var);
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

    static final class SampleTimedNoLast<T> extends SampleTimedObserver<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        SampleTimedNoLast(g0<? super T> g0Var, long j10, TimeUnit timeUnit, h0 h0Var) {
            super(g0Var, j10, timeUnit, h0Var);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.downstream.onComplete();
        }

        public void run() {
            c();
        }
    }

    static abstract class SampleTimedObserver<T> extends AtomicReference<T> implements g0<T>, b, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;
        final g0<? super T> downstream;
        final long period;
        final h0 scheduler;
        final AtomicReference<b> timer = new AtomicReference<>();
        final TimeUnit unit;
        b upstream;

        SampleTimedObserver(g0<? super T> g0Var, long j10, TimeUnit timeUnit, h0 h0Var) {
            this.downstream = g0Var;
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
            if (andSet != null) {
                this.downstream.onNext(andSet);
            }
        }

        public void dispose() {
            a();
            this.upstream.dispose();
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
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

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
                h0 h0Var = this.scheduler;
                long j10 = this.period;
                DisposableHelper.replace(this.timer, h0Var.schedulePeriodicallyDirect(this, j10, j10, this.unit));
            }
        }
    }

    public ObservableSampleTimed(e0<T> e0Var, long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        super(e0Var);
        this.f89378b = j10;
        this.f89379c = timeUnit;
        this.f89380d = h0Var;
        this.f89381e = z10;
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [io.reactivex.g0] */
    /* JADX WARNING: type inference failed for: r0v2, types: [io.reactivex.internal.operators.observable.ObservableSampleTimed$SampleTimedNoLast] */
    /* JADX WARNING: type inference failed for: r0v3, types: [io.reactivex.internal.operators.observable.ObservableSampleTimed$SampleTimedEmitLast] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void subscribeActual(io.reactivex.g0<? super T> r8) {
        /*
            r7 = this;
            io.reactivex.observers.l r1 = new io.reactivex.observers.l
            r1.<init>(r8)
            boolean r8 = r7.f89381e
            if (r8 == 0) goto L_0x0018
            io.reactivex.e0<T> r8 = r7.f89489a
            io.reactivex.internal.operators.observable.ObservableSampleTimed$SampleTimedEmitLast r6 = new io.reactivex.internal.operators.observable.ObservableSampleTimed$SampleTimedEmitLast
            long r2 = r7.f89378b
            java.util.concurrent.TimeUnit r4 = r7.f89379c
            io.reactivex.h0 r5 = r7.f89380d
            r0 = r6
            r0.<init>(r1, r2, r4, r5)
            goto L_0x0026
        L_0x0018:
            io.reactivex.e0<T> r8 = r7.f89489a
            io.reactivex.internal.operators.observable.ObservableSampleTimed$SampleTimedNoLast r6 = new io.reactivex.internal.operators.observable.ObservableSampleTimed$SampleTimedNoLast
            long r2 = r7.f89378b
            java.util.concurrent.TimeUnit r4 = r7.f89379c
            io.reactivex.h0 r5 = r7.f89380d
            r0 = r6
            r0.<init>(r1, r2, r4, r5)
        L_0x0026:
            r8.subscribe(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSampleTimed.subscribeActual(io.reactivex.g0):void");
    }
}
