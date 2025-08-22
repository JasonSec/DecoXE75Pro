package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.l0;
import io.reactivex.o0;
import ol.g;

public final class k<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90106a;

    /* renamed from: b  reason: collision with root package name */
    final g<? super b> f90107b;

    static final class a<T> implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f90108a;

        /* renamed from: b  reason: collision with root package name */
        final g<? super b> f90109b;

        /* renamed from: c  reason: collision with root package name */
        boolean f90110c;

        a(l0<? super T> l0Var, g<? super b> gVar) {
            this.f90108a = l0Var;
            this.f90109b = gVar;
        }

        public void onError(Throwable th2) {
            if (this.f90110c) {
                io.reactivex.plugins.a.Y(th2);
            } else {
                this.f90108a.onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            try {
                this.f90109b.accept(bVar);
                this.f90108a.onSubscribe(bVar);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f90110c = true;
                bVar.dispose();
                EmptyDisposable.error(th2, (l0<?>) this.f90108a);
            }
        }

        public void onSuccess(T t10) {
            if (!this.f90110c) {
                this.f90108a.onSuccess(t10);
            }
        }
    }

    public k(o0<T> o0Var, g<? super b> gVar) {
        this.f90106a = o0Var;
        this.f90107b = gVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90106a.a(new a(l0Var, this.f90107b));
    }
}
