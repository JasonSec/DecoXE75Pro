package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableSkipLastTimed<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f89410b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f89411c;

    /* renamed from: d  reason: collision with root package name */
    final h0 f89412d;

    /* renamed from: e  reason: collision with root package name */
    final int f89413e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f89414f;

    static final class SkipLastTimedObserver<T> extends AtomicInteger implements g0<T>, b {
        private static final long serialVersionUID = -5677354903406201275L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        final g0<? super T> downstream;
        Throwable error;
        final a<Object> queue;
        final h0 scheduler;
        final long time;
        final TimeUnit unit;
        b upstream;

        SkipLastTimedObserver(g0<? super T> g0Var, long j10, TimeUnit timeUnit, h0 h0Var, int i10, boolean z10) {
            this.downstream = g0Var;
            this.time = j10;
            this.unit = timeUnit;
            this.scheduler = h0Var;
            this.queue = new a<>(i10);
            this.delayError = z10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (getAndIncrement() == 0) {
                g0<? super T> g0Var = this.downstream;
                a<Object> aVar = this.queue;
                boolean z10 = this.delayError;
                TimeUnit timeUnit = this.unit;
                h0 h0Var = this.scheduler;
                long j10 = this.time;
                int i10 = 1;
                while (!this.cancelled) {
                    boolean z11 = this.done;
                    Long l10 = (Long) aVar.peek();
                    boolean z12 = l10 == null;
                    long now = h0Var.now(timeUnit);
                    if (!z12 && l10.longValue() > now - j10) {
                        z12 = true;
                    }
                    if (z11) {
                        if (!z10) {
                            Throwable th2 = this.error;
                            if (th2 != null) {
                                this.queue.clear();
                                g0Var.onError(th2);
                                return;
                            } else if (z12) {
                                g0Var.onComplete();
                                return;
                            }
                        } else if (z12) {
                            Throwable th3 = this.error;
                            if (th3 != null) {
                                g0Var.onError(th3);
                                return;
                            } else {
                                g0Var.onComplete();
                                return;
                            }
                        }
                    }
                    if (z12) {
                        i10 = addAndGet(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else {
                        aVar.poll();
                        g0Var.onNext(aVar.poll());
                    }
                }
                this.queue.clear();
            }
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            this.done = true;
            a();
        }

        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            a();
        }

        public void onNext(T t10) {
            this.queue.offer(Long.valueOf(this.scheduler.now(this.unit)), t10);
            a();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableSkipLastTimed(e0<T> e0Var, long j10, TimeUnit timeUnit, h0 h0Var, int i10, boolean z10) {
        super(e0Var);
        this.f89410b = j10;
        this.f89411c = timeUnit;
        this.f89412d = h0Var;
        this.f89413e = i10;
        this.f89414f = z10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new SkipLastTimedObserver(g0Var, this.f89410b, this.f89411c, this.f89412d, this.f89413e, this.f89414f));
    }
}
