package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.d;
import io.reactivex.observers.l;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class r<T, U> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends e0<U>> f89741b;

    static final class a<T, U> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89742a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends e0<U>> f89743b;

        /* renamed from: c  reason: collision with root package name */
        b f89744c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicReference<b> f89745d = new AtomicReference<>();

        /* renamed from: e  reason: collision with root package name */
        volatile long f89746e;

        /* renamed from: f  reason: collision with root package name */
        boolean f89747f;

        /* renamed from: io.reactivex.internal.operators.observable.r$a$a  reason: collision with other inner class name */
        static final class C0552a<T, U> extends d<U> {

            /* renamed from: b  reason: collision with root package name */
            final a<T, U> f89748b;

            /* renamed from: c  reason: collision with root package name */
            final long f89749c;

            /* renamed from: d  reason: collision with root package name */
            final T f89750d;

            /* renamed from: e  reason: collision with root package name */
            boolean f89751e;

            /* renamed from: f  reason: collision with root package name */
            final AtomicBoolean f89752f = new AtomicBoolean();

            C0552a(a<T, U> aVar, long j10, T t10) {
                this.f89748b = aVar;
                this.f89749c = j10;
                this.f89750d = t10;
            }

            /* access modifiers changed from: package-private */
            public void b() {
                if (this.f89752f.compareAndSet(false, true)) {
                    this.f89748b.a(this.f89749c, this.f89750d);
                }
            }

            public void onComplete() {
                if (!this.f89751e) {
                    this.f89751e = true;
                    b();
                }
            }

            public void onError(Throwable th2) {
                if (this.f89751e) {
                    io.reactivex.plugins.a.Y(th2);
                    return;
                }
                this.f89751e = true;
                this.f89748b.onError(th2);
            }

            public void onNext(U u10) {
                if (!this.f89751e) {
                    this.f89751e = true;
                    dispose();
                    b();
                }
            }
        }

        a(g0<? super T> g0Var, o<? super T, ? extends e0<U>> oVar) {
            this.f89742a = g0Var;
            this.f89743b = oVar;
        }

        /* access modifiers changed from: package-private */
        public void a(long j10, T t10) {
            if (j10 == this.f89746e) {
                this.f89742a.onNext(t10);
            }
        }

        public void dispose() {
            this.f89744c.dispose();
            DisposableHelper.dispose(this.f89745d);
        }

        public boolean isDisposed() {
            return this.f89744c.isDisposed();
        }

        public void onComplete() {
            if (!this.f89747f) {
                this.f89747f = true;
                b bVar = this.f89745d.get();
                if (bVar != DisposableHelper.DISPOSED) {
                    C0552a aVar = (C0552a) bVar;
                    if (aVar != null) {
                        aVar.b();
                    }
                    DisposableHelper.dispose(this.f89745d);
                    this.f89742a.onComplete();
                }
            }
        }

        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.f89745d);
            this.f89742a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89747f) {
                long j10 = this.f89746e + 1;
                this.f89746e = j10;
                b bVar = this.f89745d.get();
                if (bVar != null) {
                    bVar.dispose();
                }
                try {
                    e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.f89743b.apply(t10), "The ObservableSource supplied is null");
                    C0552a aVar = new C0552a(this, j10, t10);
                    if (androidx.camera.view.o.a(this.f89745d, bVar, aVar)) {
                        e0Var.subscribe(aVar);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    dispose();
                    this.f89742a.onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89744c, bVar)) {
                this.f89744c = bVar;
                this.f89742a.onSubscribe(this);
            }
        }
    }

    public r(e0<T> e0Var, o<? super T, ? extends e0<U>> oVar) {
        super(e0Var);
        this.f89741b = oVar;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(new l(g0Var), this.f89741b));
    }
}
