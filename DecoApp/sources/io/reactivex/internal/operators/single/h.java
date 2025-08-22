package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;

public final class h<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90093a;

    /* renamed from: b  reason: collision with root package name */
    final ol.a f90094b;

    static final class a<T> implements l0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f90095a;

        /* renamed from: b  reason: collision with root package name */
        final ol.a f90096b;

        /* renamed from: c  reason: collision with root package name */
        b f90097c;

        a(l0<? super T> l0Var, ol.a aVar) {
            this.f90095a = l0Var;
            this.f90096b = aVar;
        }

        private void a() {
            try {
                this.f90096b.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
        }

        public void dispose() {
            this.f90097c.dispose();
        }

        public boolean isDisposed() {
            return this.f90097c.isDisposed();
        }

        public void onError(Throwable th2) {
            this.f90095a.onError(th2);
            a();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f90097c, bVar)) {
                this.f90097c = bVar;
                this.f90095a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f90095a.onSuccess(t10);
            a();
        }
    }

    public h(o0<T> o0Var, ol.a aVar) {
        this.f90093a = o0Var;
        this.f90094b = aVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90093a.a(new a(l0Var, this.f90094b));
    }
}
