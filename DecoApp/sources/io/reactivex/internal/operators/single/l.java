package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.l0;
import io.reactivex.o0;
import ol.g;

public final class l<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90111a;

    /* renamed from: b  reason: collision with root package name */
    final g<? super T> f90112b;

    final class a implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f90113a;

        a(l0<? super T> l0Var) {
            this.f90113a = l0Var;
        }

        public void onError(Throwable th2) {
            this.f90113a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            this.f90113a.onSubscribe(bVar);
        }

        public void onSuccess(T t10) {
            try {
                l.this.f90112b.accept(t10);
                this.f90113a.onSuccess(t10);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f90113a.onError(th2);
            }
        }
    }

    public l(o0<T> o0Var, g<? super T> gVar) {
        this.f90111a = o0Var;
        this.f90112b = gVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90111a.a(new a(l0Var));
    }
}
