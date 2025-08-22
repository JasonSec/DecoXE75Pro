package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import ol.o;

public final class c1<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super Throwable, ? extends T> f89531b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89532a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super Throwable, ? extends T> f89533b;

        /* renamed from: c  reason: collision with root package name */
        b f89534c;

        a(g0<? super T> g0Var, o<? super Throwable, ? extends T> oVar) {
            this.f89532a = g0Var;
            this.f89533b = oVar;
        }

        public void dispose() {
            this.f89534c.dispose();
        }

        public boolean isDisposed() {
            return this.f89534c.isDisposed();
        }

        public void onComplete() {
            this.f89532a.onComplete();
        }

        public void onError(Throwable th2) {
            try {
                Object apply = this.f89533b.apply(th2);
                if (apply == null) {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th2);
                    this.f89532a.onError(nullPointerException);
                    return;
                }
                this.f89532a.onNext(apply);
                this.f89532a.onComplete();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f89532a.onError(new CompositeException(th2, th3));
            }
        }

        public void onNext(T t10) {
            this.f89532a.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89534c, bVar)) {
                this.f89534c = bVar;
                this.f89532a.onSubscribe(this);
            }
        }
    }

    public c1(e0<T> e0Var, o<? super Throwable, ? extends T> oVar) {
        super(e0Var);
        this.f89531b = oVar;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89531b));
    }
}
