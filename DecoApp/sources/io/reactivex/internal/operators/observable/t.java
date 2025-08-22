package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.l;
import java.util.concurrent.TimeUnit;

public final class t<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f89767b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f89768c;

    /* renamed from: d  reason: collision with root package name */
    final h0 f89769d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f89770e;

    static final class a<T> implements g0<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89771a;

        /* renamed from: b  reason: collision with root package name */
        final long f89772b;

        /* renamed from: c  reason: collision with root package name */
        final TimeUnit f89773c;

        /* renamed from: d  reason: collision with root package name */
        final h0.c f89774d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f89775e;

        /* renamed from: f  reason: collision with root package name */
        io.reactivex.disposables.b f89776f;

        /* renamed from: io.reactivex.internal.operators.observable.t$a$a  reason: collision with other inner class name */
        final class C0553a implements Runnable {
            C0553a() {
            }

            public void run() {
                try {
                    a.this.f89771a.onComplete();
                } finally {
                    a.this.f89774d.dispose();
                }
            }
        }

        final class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final Throwable f89778a;

            b(Throwable th2) {
                this.f89778a = th2;
            }

            public void run() {
                try {
                    a.this.f89771a.onError(this.f89778a);
                } finally {
                    a.this.f89774d.dispose();
                }
            }
        }

        final class c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private final T f89780a;

            c(T t10) {
                this.f89780a = t10;
            }

            public void run() {
                a.this.f89771a.onNext(this.f89780a);
            }
        }

        a(g0<? super T> g0Var, long j10, TimeUnit timeUnit, h0.c cVar, boolean z10) {
            this.f89771a = g0Var;
            this.f89772b = j10;
            this.f89773c = timeUnit;
            this.f89774d = cVar;
            this.f89775e = z10;
        }

        public void dispose() {
            this.f89776f.dispose();
            this.f89774d.dispose();
        }

        public boolean isDisposed() {
            return this.f89774d.isDisposed();
        }

        public void onComplete() {
            this.f89774d.schedule(new C0553a(), this.f89772b, this.f89773c);
        }

        public void onError(Throwable th2) {
            this.f89774d.schedule(new b(th2), this.f89775e ? this.f89772b : 0, this.f89773c);
        }

        public void onNext(T t10) {
            this.f89774d.schedule(new c(t10), this.f89772b, this.f89773c);
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f89776f, bVar)) {
                this.f89776f = bVar;
                this.f89771a.onSubscribe(this);
            }
        }
    }

    public t(e0<T> e0Var, long j10, TimeUnit timeUnit, h0 h0Var, boolean z10) {
        super(e0Var);
        this.f89767b = j10;
        this.f89768c = timeUnit;
        this.f89769d = h0Var;
        this.f89770e = z10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(this.f89770e ? g0Var : new l(g0Var), this.f89767b, this.f89768c, this.f89769d.createWorker(), this.f89770e));
    }
}
