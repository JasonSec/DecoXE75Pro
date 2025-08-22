package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;

public final class g<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90088a;

    /* renamed from: b  reason: collision with root package name */
    final ol.g<? super T> f90089b;

    static final class a<T> implements l0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f90090a;

        /* renamed from: b  reason: collision with root package name */
        final ol.g<? super T> f90091b;

        /* renamed from: c  reason: collision with root package name */
        b f90092c;

        a(l0<? super T> l0Var, ol.g<? super T> gVar) {
            this.f90090a = l0Var;
            this.f90091b = gVar;
        }

        public void dispose() {
            this.f90092c.dispose();
        }

        public boolean isDisposed() {
            return this.f90092c.isDisposed();
        }

        public void onError(Throwable th2) {
            this.f90090a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f90092c, bVar)) {
                this.f90092c = bVar;
                this.f90090a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f90090a.onSuccess(t10);
            try {
                this.f90091b.accept(t10);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
        }
    }

    public g(o0<T> o0Var, ol.g<? super T> gVar) {
        this.f90088a = o0Var;
        this.f90089b = gVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90088a.a(new a(l0Var, this.f90089b));
    }
}
