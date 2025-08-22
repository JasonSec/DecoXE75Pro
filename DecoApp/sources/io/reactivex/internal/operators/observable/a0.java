package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import ol.g;

public final class a0<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final g<? super T> f89490b;

    /* renamed from: c  reason: collision with root package name */
    final g<? super Throwable> f89491c;

    /* renamed from: d  reason: collision with root package name */
    final ol.a f89492d;

    /* renamed from: e  reason: collision with root package name */
    final ol.a f89493e;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89494a;

        /* renamed from: b  reason: collision with root package name */
        final g<? super T> f89495b;

        /* renamed from: c  reason: collision with root package name */
        final g<? super Throwable> f89496c;

        /* renamed from: d  reason: collision with root package name */
        final ol.a f89497d;

        /* renamed from: e  reason: collision with root package name */
        final ol.a f89498e;

        /* renamed from: f  reason: collision with root package name */
        b f89499f;

        /* renamed from: g  reason: collision with root package name */
        boolean f89500g;

        a(g0<? super T> g0Var, g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar, ol.a aVar2) {
            this.f89494a = g0Var;
            this.f89495b = gVar;
            this.f89496c = gVar2;
            this.f89497d = aVar;
            this.f89498e = aVar2;
        }

        public void dispose() {
            this.f89499f.dispose();
        }

        public boolean isDisposed() {
            return this.f89499f.isDisposed();
        }

        public void onComplete() {
            if (!this.f89500g) {
                try {
                    this.f89497d.run();
                    this.f89500g = true;
                    this.f89494a.onComplete();
                    try {
                        this.f89498e.run();
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        io.reactivex.plugins.a.Y(th2);
                    }
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    onError(th3);
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f89500g) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89500g = true;
            try {
                this.f89496c.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f89494a.onError(th2);
            try {
                this.f89498e.run();
            } catch (Throwable th4) {
                io.reactivex.exceptions.a.b(th4);
                io.reactivex.plugins.a.Y(th4);
            }
        }

        public void onNext(T t10) {
            if (!this.f89500g) {
                try {
                    this.f89495b.accept(t10);
                    this.f89494a.onNext(t10);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89499f.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89499f, bVar)) {
                this.f89499f = bVar;
                this.f89494a.onSubscribe(this);
            }
        }
    }

    public a0(e0<T> e0Var, g<? super T> gVar, g<? super Throwable> gVar2, ol.a aVar, ol.a aVar2) {
        super(e0Var);
        this.f89490b = gVar;
        this.f89491c = gVar2;
        this.f89492d = aVar;
        this.f89493e = aVar2;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89490b, this.f89491c, this.f89492d, this.f89493e));
    }
}
