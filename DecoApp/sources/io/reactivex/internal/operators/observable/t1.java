package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import ol.r;

public final class t1<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89783b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89784a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f89785b;

        /* renamed from: c  reason: collision with root package name */
        b f89786c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89787d;

        a(g0<? super T> g0Var, r<? super T> rVar) {
            this.f89784a = g0Var;
            this.f89785b = rVar;
        }

        public void dispose() {
            this.f89786c.dispose();
        }

        public boolean isDisposed() {
            return this.f89786c.isDisposed();
        }

        public void onComplete() {
            if (!this.f89787d) {
                this.f89787d = true;
                this.f89784a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89787d) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89787d = true;
            this.f89784a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89787d) {
                try {
                    if (!this.f89785b.test(t10)) {
                        this.f89787d = true;
                        this.f89786c.dispose();
                        this.f89784a.onComplete();
                        return;
                    }
                    this.f89784a.onNext(t10);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89786c.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89786c, bVar)) {
                this.f89786c = bVar;
                this.f89784a.onSubscribe(this);
            }
        }
    }

    public t1(e0<T> e0Var, r<? super T> rVar) {
        super(e0Var);
        this.f89783b = rVar;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89783b));
    }
}
