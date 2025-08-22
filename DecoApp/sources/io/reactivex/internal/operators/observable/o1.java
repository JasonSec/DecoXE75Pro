package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import ol.r;

public final class o1<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final r<? super T> f89707b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89708a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super T> f89709b;

        /* renamed from: c  reason: collision with root package name */
        b f89710c;

        /* renamed from: d  reason: collision with root package name */
        boolean f89711d;

        a(g0<? super T> g0Var, r<? super T> rVar) {
            this.f89708a = g0Var;
            this.f89709b = rVar;
        }

        public void dispose() {
            this.f89710c.dispose();
        }

        public boolean isDisposed() {
            return this.f89710c.isDisposed();
        }

        public void onComplete() {
            this.f89708a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89708a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89711d) {
                try {
                    if (!this.f89709b.test(t10)) {
                        this.f89711d = true;
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89710c.dispose();
                    this.f89708a.onError(th2);
                    return;
                }
            }
            this.f89708a.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89710c, bVar)) {
                this.f89710c = bVar;
                this.f89708a.onSubscribe(this);
            }
        }
    }

    public o1(e0<T> e0Var, r<? super T> rVar) {
        super(e0Var);
        this.f89707b = rVar;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89707b));
    }
}
