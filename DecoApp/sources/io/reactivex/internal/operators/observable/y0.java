package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;
import ol.o;

public final class y0<T, R> extends a<T, e0<? extends R>> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends e0<? extends R>> f89850b;

    /* renamed from: c  reason: collision with root package name */
    final o<? super Throwable, ? extends e0<? extends R>> f89851c;

    /* renamed from: d  reason: collision with root package name */
    final Callable<? extends e0<? extends R>> f89852d;

    static final class a<T, R> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super e0<? extends R>> f89853a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends e0<? extends R>> f89854b;

        /* renamed from: c  reason: collision with root package name */
        final o<? super Throwable, ? extends e0<? extends R>> f89855c;

        /* renamed from: d  reason: collision with root package name */
        final Callable<? extends e0<? extends R>> f89856d;

        /* renamed from: e  reason: collision with root package name */
        b f89857e;

        a(g0<? super e0<? extends R>> g0Var, o<? super T, ? extends e0<? extends R>> oVar, o<? super Throwable, ? extends e0<? extends R>> oVar2, Callable<? extends e0<? extends R>> callable) {
            this.f89853a = g0Var;
            this.f89854b = oVar;
            this.f89855c = oVar2;
            this.f89856d = callable;
        }

        public void dispose() {
            this.f89857e.dispose();
        }

        public boolean isDisposed() {
            return this.f89857e.isDisposed();
        }

        public void onComplete() {
            try {
                this.f89853a.onNext((e0) io.reactivex.internal.functions.a.g(this.f89856d.call(), "The onComplete ObservableSource returned is null"));
                this.f89853a.onComplete();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89853a.onError(th2);
            }
        }

        public void onError(Throwable th2) {
            try {
                this.f89853a.onNext((e0) io.reactivex.internal.functions.a.g(this.f89855c.apply(th2), "The onError ObservableSource returned is null"));
                this.f89853a.onComplete();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f89853a.onError(new CompositeException(th2, th3));
            }
        }

        public void onNext(T t10) {
            try {
                this.f89853a.onNext((e0) io.reactivex.internal.functions.a.g(this.f89854b.apply(t10), "The onNext ObservableSource returned is null"));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89853a.onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89857e, bVar)) {
                this.f89857e = bVar;
                this.f89853a.onSubscribe(this);
            }
        }
    }

    public y0(e0<T> e0Var, o<? super T, ? extends e0<? extends R>> oVar, o<? super Throwable, ? extends e0<? extends R>> oVar2, Callable<? extends e0<? extends R>> callable) {
        super(e0Var);
        this.f89850b = oVar;
        this.f89851c = oVar2;
        this.f89852d = callable;
    }

    public void subscribeActual(g0<? super e0<? extends R>> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89850b, this.f89851c, this.f89852d));
    }
}
