package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;

public final class f<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90085a;

    static final class a<T> implements l0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        l0<? super T> f90086a;

        /* renamed from: b  reason: collision with root package name */
        b f90087b;

        a(l0<? super T> l0Var) {
            this.f90086a = l0Var;
        }

        public void dispose() {
            this.f90086a = null;
            this.f90087b.dispose();
            this.f90087b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f90087b.isDisposed();
        }

        public void onError(Throwable th2) {
            this.f90087b = DisposableHelper.DISPOSED;
            l0<? super T> l0Var = this.f90086a;
            if (l0Var != null) {
                this.f90086a = null;
                l0Var.onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f90087b, bVar)) {
                this.f90087b = bVar;
                this.f90086a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f90087b = DisposableHelper.DISPOSED;
            l0<? super T> l0Var = this.f90086a;
            if (l0Var != null) {
                this.f90086a = null;
                l0Var.onSuccess(t10);
            }
        }
    }

    public f(o0<T> o0Var) {
        this.f90085a = o0Var;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90085a.a(new a(l0Var));
    }
}
