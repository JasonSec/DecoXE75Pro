package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableTakeLastTimed<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f89423b;

    /* renamed from: c  reason: collision with root package name */
    final long f89424c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f89425d;

    /* renamed from: e  reason: collision with root package name */
    final h0 f89426e;

    /* renamed from: f  reason: collision with root package name */
    final int f89427f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f89428g;

    static final class TakeLastTimedObserver<T> extends AtomicBoolean implements g0<T>, b {
        private static final long serialVersionUID = -5677354903406201275L;
        volatile boolean cancelled;
        final long count;
        final boolean delayError;
        final g0<? super T> downstream;
        Throwable error;
        final a<Object> queue;
        final h0 scheduler;
        final long time;
        final TimeUnit unit;
        b upstream;

        TakeLastTimedObserver(g0<? super T> g0Var, long j10, long j11, TimeUnit timeUnit, h0 h0Var, int i10, boolean z10) {
            this.downstream = g0Var;
            this.count = j10;
            this.time = j11;
            this.unit = timeUnit;
            this.scheduler = h0Var;
            this.queue = new a<>(i10);
            this.delayError = z10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            Throwable th2;
            if (compareAndSet(false, true)) {
                g0<? super T> g0Var = this.downstream;
                a<Object> aVar = this.queue;
                boolean z10 = this.delayError;
                long now = this.scheduler.now(this.unit) - this.time;
                while (!this.cancelled) {
                    if (z10 || (th2 = this.error) == null) {
                        Object poll = aVar.poll();
                        if (poll == null) {
                            Throwable th3 = this.error;
                            if (th3 != null) {
                                g0Var.onError(th3);
                                return;
                            } else {
                                g0Var.onComplete();
                                return;
                            }
                        } else {
                            Object poll2 = aVar.poll();
                            if (((Long) poll).longValue() >= now) {
                                g0Var.onNext(poll2);
                            }
                        }
                    } else {
                        aVar.clear();
                        g0Var.onError(th2);
                        return;
                    }
                }
                aVar.clear();
            }
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
                if (compareAndSet(false, true)) {
                    this.queue.clear();
                }
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            a();
        }

        public void onError(Throwable th2) {
            this.error = th2;
            a();
        }

        public void onNext(T t10) {
            a<Object> aVar = this.queue;
            long now = this.scheduler.now(this.unit);
            long j10 = this.time;
            long j11 = this.count;
            boolean z10 = j11 == Long.MAX_VALUE;
            aVar.offer(Long.valueOf(now), t10);
            while (!aVar.isEmpty()) {
                if (((Long) aVar.peek()).longValue() <= now - j10 || (!z10 && ((long) (aVar.p() >> 1)) > j11)) {
                    aVar.poll();
                    aVar.poll();
                } else {
                    return;
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableTakeLastTimed(e0<T> e0Var, long j10, long j11, TimeUnit timeUnit, h0 h0Var, int i10, boolean z10) {
        super(e0Var);
        this.f89423b = j10;
        this.f89424c = j11;
        this.f89425d = timeUnit;
        this.f89426e = h0Var;
        this.f89427f = i10;
        this.f89428g = z10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new TakeLastTimedObserver(g0Var, this.f89423b, this.f89424c, this.f89425d, this.f89426e, this.f89427f, this.f89428g));
    }
}
