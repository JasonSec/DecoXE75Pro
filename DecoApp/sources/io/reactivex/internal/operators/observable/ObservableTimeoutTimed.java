package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableTimeoutTimed<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f89440b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f89441c;

    /* renamed from: d  reason: collision with root package name */
    final h0 f89442d;

    /* renamed from: e  reason: collision with root package name */
    final e0<? extends T> f89443e;

    static final class TimeoutFallbackObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements g0<T>, io.reactivex.disposables.b, b {
        private static final long serialVersionUID = 3764492702657003550L;
        final g0<? super T> downstream;
        e0<? extends T> fallback;
        final AtomicLong index = new AtomicLong();
        final SequentialDisposable task = new SequentialDisposable();
        final long timeout;
        final TimeUnit unit;
        final AtomicReference<io.reactivex.disposables.b> upstream = new AtomicReference<>();
        final h0.c worker;

        TimeoutFallbackObserver(g0<? super T> g0Var, long j10, TimeUnit timeUnit, h0.c cVar, e0<? extends T> e0Var) {
            this.downstream = g0Var;
            this.timeout = j10;
            this.unit = timeUnit;
            this.worker = cVar;
            this.fallback = e0Var;
        }

        public void b(long j10) {
            if (this.index.compareAndSet(j10, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                e0<? extends T> e0Var = this.fallback;
                this.fallback = null;
                e0Var.subscribe(new a(this.downstream, this));
                this.worker.dispose();
            }
        }

        /* access modifiers changed from: package-private */
        public void c(long j10) {
            this.task.replace(this.worker.schedule(new c(j10, this), this.timeout, this.unit));
        }

        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
            this.worker.dispose();
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((io.reactivex.disposables.b) get());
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
                long j11 = 1 + j10;
                if (this.index.compareAndSet(j10, j11)) {
                    ((io.reactivex.disposables.b) this.task.get()).dispose();
                    this.downstream.onNext(t10);
                    c(j11);
                }
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }
    }

    static final class TimeoutObserver<T> extends AtomicLong implements g0<T>, io.reactivex.disposables.b, b {
        private static final long serialVersionUID = 3764492702657003550L;
        final g0<? super T> downstream;
        final SequentialDisposable task = new SequentialDisposable();
        final long timeout;
        final TimeUnit unit;
        final AtomicReference<io.reactivex.disposables.b> upstream = new AtomicReference<>();
        final h0.c worker;

        TimeoutObserver(g0<? super T> g0Var, long j10, TimeUnit timeUnit, h0.c cVar) {
            this.downstream = g0Var;
            this.timeout = j10;
            this.unit = timeUnit;
            this.worker = cVar;
        }

        public void b(long j10) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                this.downstream.onError(new TimeoutException(ExceptionHelper.e(this.timeout, this.unit)));
                this.worker.dispose();
            }
        }

        /* access modifiers changed from: package-private */
        public void c(long j10) {
            this.task.replace(this.worker.schedule(new c(j10, this), this.timeout, this.unit));
        }

        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            this.worker.dispose();
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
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

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }
    }

    static final class a<T> implements g0<T> {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89444a;

        /* renamed from: b  reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.b> f89445b;

        a(g0<? super T> g0Var, AtomicReference<io.reactivex.disposables.b> atomicReference) {
            this.f89444a = g0Var;
            this.f89445b = atomicReference;
        }

        public void onComplete() {
            this.f89444a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89444a.onError(th2);
        }

        public void onNext(T t10) {
            this.f89444a.onNext(t10);
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.replace(this.f89445b, bVar);
        }
    }

    interface b {
        void b(long j10);
    }

    static final class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final b f89446a;

        /* renamed from: b  reason: collision with root package name */
        final long f89447b;

        c(long j10, b bVar) {
            this.f89447b = j10;
            this.f89446a = bVar;
        }

        public void run() {
            this.f89446a.b(this.f89447b);
        }
    }

    public ObservableTimeoutTimed(z<T> zVar, long j10, TimeUnit timeUnit, h0 h0Var, e0<? extends T> e0Var) {
        super(zVar);
        this.f89440b = j10;
        this.f89441c = timeUnit;
        this.f89442d = h0Var;
        this.f89443e = e0Var;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [io.reactivex.g0] */
    /* JADX WARNING: type inference failed for: r3v4, types: [io.reactivex.internal.operators.observable.ObservableTimeoutTimed$TimeoutFallbackObserver] */
    /* JADX WARNING: type inference failed for: r3v5, types: [io.reactivex.internal.operators.observable.ObservableTimeoutTimed$TimeoutObserver] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void subscribeActual(io.reactivex.g0<? super T> r11) {
        /*
            r10 = this;
            io.reactivex.e0<? extends T> r0 = r10.f89443e
            r1 = 0
            if (r0 != 0) goto L_0x001e
            io.reactivex.internal.operators.observable.ObservableTimeoutTimed$TimeoutObserver r0 = new io.reactivex.internal.operators.observable.ObservableTimeoutTimed$TimeoutObserver
            long r5 = r10.f89440b
            java.util.concurrent.TimeUnit r7 = r10.f89441c
            io.reactivex.h0 r3 = r10.f89442d
            io.reactivex.h0$c r8 = r3.createWorker()
            r3 = r0
            r4 = r11
            r3.<init>(r4, r5, r7, r8)
            r11.onSubscribe(r0)
            r0.c(r1)
            goto L_0x0037
        L_0x001e:
            io.reactivex.internal.operators.observable.ObservableTimeoutTimed$TimeoutFallbackObserver r0 = new io.reactivex.internal.operators.observable.ObservableTimeoutTimed$TimeoutFallbackObserver
            long r5 = r10.f89440b
            java.util.concurrent.TimeUnit r7 = r10.f89441c
            io.reactivex.h0 r3 = r10.f89442d
            io.reactivex.h0$c r8 = r3.createWorker()
            io.reactivex.e0<? extends T> r9 = r10.f89443e
            r3 = r0
            r4 = r11
            r3.<init>(r4, r5, r7, r8, r9)
            r11.onSubscribe(r0)
            r0.c(r1)
        L_0x0037:
            io.reactivex.e0<T> r11 = r10.f89489a
            r11.subscribe(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableTimeoutTimed.subscribeActual(io.reactivex.g0):void");
    }
}
