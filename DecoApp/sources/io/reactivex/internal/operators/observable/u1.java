package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.schedulers.d;
import java.util.concurrent.TimeUnit;

public final class u1<T> extends a<T, d<T>> {

    /* renamed from: b  reason: collision with root package name */
    final h0 f89799b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f89800c;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super d<T>> f89801a;

        /* renamed from: b  reason: collision with root package name */
        final TimeUnit f89802b;

        /* renamed from: c  reason: collision with root package name */
        final h0 f89803c;

        /* renamed from: d  reason: collision with root package name */
        long f89804d;

        /* renamed from: e  reason: collision with root package name */
        b f89805e;

        a(g0<? super d<T>> g0Var, TimeUnit timeUnit, h0 h0Var) {
            this.f89801a = g0Var;
            this.f89803c = h0Var;
            this.f89802b = timeUnit;
        }

        public void dispose() {
            this.f89805e.dispose();
        }

        public boolean isDisposed() {
            return this.f89805e.isDisposed();
        }

        public void onComplete() {
            this.f89801a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89801a.onError(th2);
        }

        public void onNext(T t10) {
            long now = this.f89803c.now(this.f89802b);
            long j10 = this.f89804d;
            this.f89804d = now;
            this.f89801a.onNext(new d(t10, now - j10, this.f89802b));
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89805e, bVar)) {
                this.f89805e = bVar;
                this.f89804d = this.f89803c.now(this.f89802b);
                this.f89801a.onSubscribe(this);
            }
        }
    }

    public u1(e0<T> e0Var, TimeUnit timeUnit, h0 h0Var) {
        super(e0Var);
        this.f89799b = h0Var;
        this.f89800c = timeUnit;
    }

    public void subscribeActual(g0<? super d<T>> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89800c, this.f89799b));
    }
}
