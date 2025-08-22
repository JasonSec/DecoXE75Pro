package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.i0;
import io.reactivex.l0;
import io.reactivex.o0;
import ol.o;

public final class y<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T> f90147a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super Throwable, ? extends T> f90148b;

    /* renamed from: c  reason: collision with root package name */
    final T f90149c;

    final class a implements l0<T> {

        /* renamed from: a  reason: collision with root package name */
        private final l0<? super T> f90150a;

        a(l0<? super T> l0Var) {
            this.f90150a = l0Var;
        }

        public void onError(Throwable th2) {
            T t10;
            y yVar = y.this;
            o<? super Throwable, ? extends T> oVar = yVar.f90148b;
            if (oVar != null) {
                try {
                    t10 = oVar.apply(th2);
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    this.f90150a.onError(new CompositeException(th2, th3));
                    return;
                }
            } else {
                t10 = yVar.f90149c;
            }
            if (t10 == null) {
                NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
                nullPointerException.initCause(th2);
                this.f90150a.onError(nullPointerException);
                return;
            }
            this.f90150a.onSuccess(t10);
        }

        public void onSubscribe(b bVar) {
            this.f90150a.onSubscribe(bVar);
        }

        public void onSuccess(T t10) {
            this.f90150a.onSuccess(t10);
        }
    }

    public y(o0<? extends T> o0Var, o<? super Throwable, ? extends T> oVar, T t10) {
        this.f90147a = o0Var;
        this.f90148b = oVar;
        this.f90149c = t10;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90147a.a(new a(l0Var));
    }
}
