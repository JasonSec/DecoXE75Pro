package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;

public final class s<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T> f90135a;

    static final class a<T> implements l0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super T> f90136a;

        /* renamed from: b  reason: collision with root package name */
        b f90137b;

        a(l0<? super T> l0Var) {
            this.f90136a = l0Var;
        }

        public void dispose() {
            this.f90137b.dispose();
        }

        public boolean isDisposed() {
            return this.f90137b.isDisposed();
        }

        public void onError(Throwable th2) {
            this.f90136a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f90137b, bVar)) {
                this.f90137b = bVar;
                this.f90136a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f90136a.onSuccess(t10);
        }
    }

    public s(o0<? extends T> o0Var) {
        this.f90135a = o0Var;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90135a.a(new a(l0Var));
    }
}
