package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import ol.c;

public final class h1<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final c<T, T, T> f89604b;

    static final class a<T> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89605a;

        /* renamed from: b  reason: collision with root package name */
        final c<T, T, T> f89606b;

        /* renamed from: c  reason: collision with root package name */
        b f89607c;

        /* renamed from: d  reason: collision with root package name */
        T f89608d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89609e;

        a(g0<? super T> g0Var, c<T, T, T> cVar) {
            this.f89605a = g0Var;
            this.f89606b = cVar;
        }

        public void dispose() {
            this.f89607c.dispose();
        }

        public boolean isDisposed() {
            return this.f89607c.isDisposed();
        }

        public void onComplete() {
            if (!this.f89609e) {
                this.f89609e = true;
                this.f89605a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89609e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89609e = true;
            this.f89605a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89609e) {
                g0<? super T> g0Var = this.f89605a;
                T t11 = this.f89608d;
                if (t11 != null) {
                    try {
                        t10 = io.reactivex.internal.functions.a.g(this.f89606b.apply(t11, t10), "The value returned by the accumulator is null");
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.f89607c.dispose();
                        onError(th2);
                        return;
                    }
                }
                this.f89608d = t10;
                g0Var.onNext(t10);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89607c, bVar)) {
                this.f89607c = bVar;
                this.f89605a.onSubscribe(this);
            }
        }
    }

    public h1(e0<T> e0Var, c<T, T, T> cVar) {
        super(e0Var);
        this.f89604b = cVar;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89604b));
    }
}
