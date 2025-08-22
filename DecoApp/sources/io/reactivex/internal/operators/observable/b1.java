package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.g0;
import io.reactivex.internal.disposables.SequentialDisposable;
import ol.o;

public final class b1<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super Throwable, ? extends e0<? extends T>> f89508b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f89509c;

    static final class a<T> implements g0<T> {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89510a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super Throwable, ? extends e0<? extends T>> f89511b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f89512c;

        /* renamed from: d  reason: collision with root package name */
        final SequentialDisposable f89513d = new SequentialDisposable();

        /* renamed from: e  reason: collision with root package name */
        boolean f89514e;

        /* renamed from: f  reason: collision with root package name */
        boolean f89515f;

        a(g0<? super T> g0Var, o<? super Throwable, ? extends e0<? extends T>> oVar, boolean z10) {
            this.f89510a = g0Var;
            this.f89511b = oVar;
            this.f89512c = z10;
        }

        public void onComplete() {
            if (!this.f89515f) {
                this.f89515f = true;
                this.f89514e = true;
                this.f89510a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (!this.f89514e) {
                this.f89514e = true;
                if (!this.f89512c || (th2 instanceof Exception)) {
                    try {
                        e0 e0Var = (e0) this.f89511b.apply(th2);
                        if (e0Var == null) {
                            NullPointerException nullPointerException = new NullPointerException("Observable is null");
                            nullPointerException.initCause(th2);
                            this.f89510a.onError(nullPointerException);
                            return;
                        }
                        e0Var.subscribe(this);
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.b(th3);
                        this.f89510a.onError(new CompositeException(th2, th3));
                    }
                } else {
                    this.f89510a.onError(th2);
                }
            } else if (this.f89515f) {
                io.reactivex.plugins.a.Y(th2);
            } else {
                this.f89510a.onError(th2);
            }
        }

        public void onNext(T t10) {
            if (!this.f89515f) {
                this.f89510a.onNext(t10);
            }
        }

        public void onSubscribe(b bVar) {
            this.f89513d.replace(bVar);
        }
    }

    public b1(e0<T> e0Var, o<? super Throwable, ? extends e0<? extends T>> oVar, boolean z10) {
        super(e0Var);
        this.f89508b = oVar;
        this.f89509c = z10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        a aVar = new a(g0Var, this.f89508b, this.f89509c);
        g0Var.onSubscribe(aVar.f89513d);
        this.f89489a.subscribe(aVar);
    }
}
