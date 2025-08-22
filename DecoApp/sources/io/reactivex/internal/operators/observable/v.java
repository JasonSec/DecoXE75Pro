package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.y;
import ol.o;

public final class v<T, R> extends a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends y<R>> f89806b;

    static final class a<T, R> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super R> f89807a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends y<R>> f89808b;

        /* renamed from: c  reason: collision with root package name */
        boolean f89809c;

        /* renamed from: d  reason: collision with root package name */
        b f89810d;

        a(g0<? super R> g0Var, o<? super T, ? extends y<R>> oVar) {
            this.f89807a = g0Var;
            this.f89808b = oVar;
        }

        public void dispose() {
            this.f89810d.dispose();
        }

        public boolean isDisposed() {
            return this.f89810d.isDisposed();
        }

        public void onComplete() {
            if (!this.f89809c) {
                this.f89809c = true;
                this.f89807a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89809c) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89809c = true;
            this.f89807a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89809c) {
                try {
                    y yVar = (y) io.reactivex.internal.functions.a.g(this.f89808b.apply(t10), "The selector returned a null Notification");
                    if (yVar.g()) {
                        this.f89810d.dispose();
                        onError(yVar.d());
                    } else if (yVar.f()) {
                        this.f89810d.dispose();
                        onComplete();
                    } else {
                        this.f89807a.onNext(yVar.e());
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89810d.dispose();
                    onError(th2);
                }
            } else if (t10 instanceof y) {
                y yVar2 = (y) t10;
                if (yVar2.g()) {
                    io.reactivex.plugins.a.Y(yVar2.d());
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89810d, bVar)) {
                this.f89810d = bVar;
                this.f89807a.onSubscribe(this);
            }
        }
    }

    public v(e0<T> e0Var, o<? super T, ? extends y<R>> oVar) {
        super(e0Var);
        this.f89806b = oVar;
    }

    public void subscribeActual(g0<? super R> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89806b));
    }
}
