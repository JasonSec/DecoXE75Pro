package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.i;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.c;
import ol.g;

public final class p0<T, S> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<S> f89715a;

    /* renamed from: b  reason: collision with root package name */
    final c<S, i<T>, S> f89716b;

    /* renamed from: c  reason: collision with root package name */
    final g<? super S> f89717c;

    static final class a<T, S> implements i<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89718a;

        /* renamed from: b  reason: collision with root package name */
        final c<S, ? super i<T>, S> f89719b;

        /* renamed from: c  reason: collision with root package name */
        final g<? super S> f89720c;

        /* renamed from: d  reason: collision with root package name */
        S f89721d;

        /* renamed from: e  reason: collision with root package name */
        volatile boolean f89722e;

        /* renamed from: f  reason: collision with root package name */
        boolean f89723f;

        /* renamed from: g  reason: collision with root package name */
        boolean f89724g;

        a(g0<? super T> g0Var, c<S, ? super i<T>, S> cVar, g<? super S> gVar, S s10) {
            this.f89718a = g0Var;
            this.f89719b = cVar;
            this.f89720c = gVar;
            this.f89721d = s10;
        }

        private void e(S s10) {
            try {
                this.f89720c.accept(s10);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
        }

        public void dispose() {
            this.f89722e = true;
        }

        public void f() {
            S s10 = this.f89721d;
            if (!this.f89722e) {
                c<S, ? super i<T>, S> cVar = this.f89719b;
                while (true) {
                    if (this.f89722e) {
                        break;
                    }
                    this.f89724g = false;
                    try {
                        s10 = cVar.apply(s10, this);
                        if (this.f89723f) {
                            this.f89722e = true;
                            break;
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.f89721d = null;
                        this.f89722e = true;
                        onError(th2);
                    }
                }
            }
            this.f89721d = null;
            e(s10);
        }

        public boolean isDisposed() {
            return this.f89722e;
        }

        public void onComplete() {
            if (!this.f89723f) {
                this.f89723f = true;
                this.f89718a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89723f) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f89723f = true;
            this.f89718a.onError(th2);
        }

        public void onNext(T t10) {
            Throwable nullPointerException;
            if (!this.f89723f) {
                if (this.f89724g) {
                    nullPointerException = new IllegalStateException("onNext already called in this generate turn");
                } else if (t10 == null) {
                    nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                } else {
                    this.f89724g = true;
                    this.f89718a.onNext(t10);
                    return;
                }
                onError(nullPointerException);
            }
        }
    }

    public p0(Callable<S> callable, c<S, i<T>, S> cVar, g<? super S> gVar) {
        this.f89715a = callable;
        this.f89716b = cVar;
        this.f89717c = gVar;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        try {
            a aVar = new a(g0Var, this.f89716b, this.f89717c, this.f89715a.call());
            g0Var.onSubscribe(aVar);
            aVar.f();
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (g0<?>) g0Var);
        }
    }
}
