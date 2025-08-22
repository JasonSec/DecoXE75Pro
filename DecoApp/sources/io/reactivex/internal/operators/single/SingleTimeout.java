package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.plugins.a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleTimeout<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90037a;

    /* renamed from: b  reason: collision with root package name */
    final long f90038b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f90039c;

    /* renamed from: d  reason: collision with root package name */
    final h0 f90040d;

    /* renamed from: e  reason: collision with root package name */
    final o0<? extends T> f90041e;

    static final class TimeoutMainObserver<T> extends AtomicReference<b> implements l0<T>, Runnable, b {
        private static final long serialVersionUID = 37497744973048446L;
        final l0<? super T> downstream;
        final TimeoutFallbackObserver<T> fallback;
        o0<? extends T> other;
        final AtomicReference<b> task = new AtomicReference<>();
        final long timeout;
        final TimeUnit unit;

        static final class TimeoutFallbackObserver<T> extends AtomicReference<b> implements l0<T> {
            private static final long serialVersionUID = 2071387740092105509L;
            final l0<? super T> downstream;

            TimeoutFallbackObserver(l0<? super T> l0Var) {
                this.downstream = l0Var;
            }

            public void onError(Throwable th2) {
                this.downstream.onError(th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            public void onSuccess(T t10) {
                this.downstream.onSuccess(t10);
            }
        }

        TimeoutMainObserver(l0<? super T> l0Var, o0<? extends T> o0Var, long j10, TimeUnit timeUnit) {
            this.downstream = l0Var;
            this.other = o0Var;
            this.timeout = j10;
            this.unit = timeUnit;
            if (o0Var != null) {
                this.fallback = new TimeoutFallbackObserver<>(l0Var);
            } else {
                this.fallback = null;
            }
        }

        public void dispose() {
            DisposableHelper.dispose(this);
            DisposableHelper.dispose(this.task);
            TimeoutFallbackObserver<T> timeoutFallbackObserver = this.fallback;
            if (timeoutFallbackObserver != null) {
                DisposableHelper.dispose(timeoutFallbackObserver);
            }
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onError(Throwable th2) {
            b bVar = (b) get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper || !compareAndSet(bVar, disposableHelper)) {
                a.Y(th2);
                return;
            }
            DisposableHelper.dispose(this.task);
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        public void onSuccess(T t10) {
            b bVar = (b) get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar != disposableHelper && compareAndSet(bVar, disposableHelper)) {
                DisposableHelper.dispose(this.task);
                this.downstream.onSuccess(t10);
            }
        }

        public void run() {
            b bVar = (b) get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar != disposableHelper && compareAndSet(bVar, disposableHelper)) {
                if (bVar != null) {
                    bVar.dispose();
                }
                o0<? extends T> o0Var = this.other;
                if (o0Var == null) {
                    this.downstream.onError(new TimeoutException(ExceptionHelper.e(this.timeout, this.unit)));
                    return;
                }
                this.other = null;
                o0Var.a(this.fallback);
            }
        }
    }

    public SingleTimeout(o0<T> o0Var, long j10, TimeUnit timeUnit, h0 h0Var, o0<? extends T> o0Var2) {
        this.f90037a = o0Var;
        this.f90038b = j10;
        this.f90039c = timeUnit;
        this.f90040d = h0Var;
        this.f90041e = o0Var2;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        TimeoutMainObserver timeoutMainObserver = new TimeoutMainObserver(l0Var, this.f90041e, this.f90038b, this.f90039c);
        l0Var.onSubscribe(timeoutMainObserver);
        DisposableHelper.replace(timeoutMainObserver.task, this.f90040d.scheduleDirect(timeoutMainObserver, this.f90038b, this.f90039c));
        this.f90037a.a(timeoutMainObserver);
    }
}
