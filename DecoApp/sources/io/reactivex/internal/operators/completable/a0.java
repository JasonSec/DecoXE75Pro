package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.i0;
import io.reactivex.l0;
import java.util.concurrent.Callable;

public final class a0<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final g f88104a;

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends T> f88105b;

    /* renamed from: c  reason: collision with root package name */
    final T f88106c;

    final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        private final l0<? super T> f88107a;

        a(l0<? super T> l0Var) {
            this.f88107a = l0Var;
        }

        public void onComplete() {
            T t10;
            a0 a0Var = a0.this;
            Callable<? extends T> callable = a0Var.f88105b;
            if (callable != null) {
                try {
                    t10 = callable.call();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88107a.onError(th2);
                    return;
                }
            } else {
                t10 = a0Var.f88106c;
            }
            if (t10 == null) {
                this.f88107a.onError(new NullPointerException("The value supplied is null"));
            } else {
                this.f88107a.onSuccess(t10);
            }
        }

        public void onError(Throwable th2) {
            this.f88107a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            this.f88107a.onSubscribe(bVar);
        }
    }

    public a0(g gVar, Callable<? extends T> callable, T t10) {
        this.f88104a = gVar;
        this.f88106c = t10;
        this.f88105b = callable;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f88104a.e(new a(l0Var));
    }
}
