package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.i0;
import io.reactivex.l0;
import io.reactivex.o0;

public final class m<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90115a;

    /* renamed from: b  reason: collision with root package name */
    final ol.a f90116b;

    final class a implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f90117a;

        a(l0<? super T> l0Var) {
            this.f90117a = l0Var;
        }

        public void onError(Throwable th2) {
            try {
                m.this.f90116b.run();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f90117a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            this.f90117a.onSubscribe(bVar);
        }

        public void onSuccess(T t10) {
            try {
                m.this.f90116b.run();
                this.f90117a.onSuccess(t10);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f90117a.onError(th2);
            }
        }
    }

    public m(o0<T> o0Var, ol.a aVar) {
        this.f90115a = o0Var;
        this.f90116b = aVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90115a.a(new a(l0Var));
    }
}
