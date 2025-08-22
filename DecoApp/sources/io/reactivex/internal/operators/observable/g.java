package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import ol.r;

public final class g<T> extends a<T, Boolean> {

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89587b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super Boolean> f89588a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f89589b;

        /* renamed from: c  reason: collision with root package name */
        b f89590c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89591d;

        a(g0<? super Boolean> g0Var, r<? super T> rVar) {
            this.f89588a = g0Var;
            this.f89589b = rVar;
        }

        public void dispose() {
            this.f89590c.dispose();
        }

        public boolean isDisposed() {
            return this.f89590c.isDisposed();
        }

        public void onComplete() {
            if (!this.f89591d) {
                this.f89591d = true;
                this.f89588a.onNext(Boolean.FALSE);
                this.f89588a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89591d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89591d = true;
            this.f89588a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89591d) {
                try {
                    if (this.f89589b.test(t10)) {
                        this.f89591d = true;
                        this.f89590c.dispose();
                        this.f89588a.onNext(Boolean.TRUE);
                        this.f89588a.onComplete();
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89590c.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89590c, bVar)) {
                this.f89590c = bVar;
                this.f89588a.onSubscribe(this);
            }
        }
    }

    public g(e0<T> e0Var, r<? super T> rVar) {
        super(e0Var);
        this.f89587b = rVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super Boolean> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89587b));
    }
}
