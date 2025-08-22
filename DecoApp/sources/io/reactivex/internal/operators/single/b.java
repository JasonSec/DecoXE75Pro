package io.reactivex.internal.operators.single;

import io.reactivex.i0;
import io.reactivex.l0;
import io.reactivex.o0;
import ol.d;

public final class b<T> extends i0<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90062a;

    /* renamed from: b  reason: collision with root package name */
    final Object f90063b;

    /* renamed from: c  reason: collision with root package name */
    final d<Object, Object> f90064c;

    final class a implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        private final l0<? super Boolean> f90065a;

        a(l0<? super Boolean> l0Var) {
            this.f90065a = l0Var;
        }

        public void onError(Throwable th2) {
            this.f90065a.onError(th2);
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f90065a.onSubscribe(bVar);
        }

        public void onSuccess(T t10) {
            try {
                b bVar = b.this;
                this.f90065a.onSuccess(Boolean.valueOf(bVar.f90064c.a(t10, bVar.f90063b)));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f90065a.onError(th2);
            }
        }
    }

    public b(o0<T> o0Var, Object obj, d<Object, Object> dVar) {
        this.f90062a = o0Var;
        this.f90063b = obj;
        this.f90064c = dVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super Boolean> l0Var) {
        this.f90062a.a(new a(l0Var));
    }
}
