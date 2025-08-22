package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import ol.r;

public final class s1<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89762b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89763a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f89764b;

        /* renamed from: c  reason: collision with root package name */
        b f89765c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89766d;

        a(g0<? super T> g0Var, r<? super T> rVar) {
            this.f89763a = g0Var;
            this.f89764b = rVar;
        }

        public void dispose() {
            this.f89765c.dispose();
        }

        public boolean isDisposed() {
            return this.f89765c.isDisposed();
        }

        public void onComplete() {
            if (!this.f89766d) {
                this.f89766d = true;
                this.f89763a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (!this.f89766d) {
                this.f89766d = true;
                this.f89763a.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onNext(T t10) {
            if (!this.f89766d) {
                this.f89763a.onNext(t10);
                try {
                    if (this.f89764b.test(t10)) {
                        this.f89766d = true;
                        this.f89765c.dispose();
                        this.f89763a.onComplete();
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89765c.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89765c, bVar)) {
                this.f89765c = bVar;
                this.f89763a.onSubscribe(this);
            }
        }
    }

    public s1(e0<T> e0Var, r<? super T> rVar) {
        super(e0Var);
        this.f89762b = rVar;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89762b));
    }
}
