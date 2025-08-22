package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import ol.o;

public final class i0<T, R> extends a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends Iterable<? extends R>> f89614b;

    static final class a<T, R> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super R> f89615a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends Iterable<? extends R>> f89616b;

        /* renamed from: c  reason: collision with root package name */
        b f89617c;

        a(g0<? super R> g0Var, o<? super T, ? extends Iterable<? extends R>> oVar) {
            this.f89615a = g0Var;
            this.f89616b = oVar;
        }

        public void dispose() {
            this.f89617c.dispose();
            this.f89617c = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89617c.isDisposed();
        }

        public void onComplete() {
            b bVar = this.f89617c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar != disposableHelper) {
                this.f89617c = disposableHelper;
                this.f89615a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            b bVar = this.f89617c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89617c = disposableHelper;
            this.f89615a.onError(th2);
        }

        public void onNext(T t10) {
            if (this.f89617c != DisposableHelper.DISPOSED) {
                try {
                    g0<? super R> g0Var = this.f89615a;
                    for (Object g10 : (Iterable) this.f89616b.apply(t10)) {
                        g0Var.onNext(io.reactivex.internal.functions.a.g(g10, "The iterator returned a null value"));
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89617c.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89617c, bVar)) {
                this.f89617c = bVar;
                this.f89615a.onSubscribe(this);
            }
        }
    }

    public i0(e0<T> e0Var, o<? super T, ? extends Iterable<? extends R>> oVar) {
        super(e0Var);
        this.f89614b = oVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        this.f89489a.subscribe(new a(g0Var, this.f89614b));
    }
}
