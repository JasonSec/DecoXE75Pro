package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.o;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleDelayWithSingle<T, U> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90003a;

    /* renamed from: b  reason: collision with root package name */
    final o0<U> f90004b;

    static final class OtherObserver<T, U> extends AtomicReference<b> implements l0<U>, b {
        private static final long serialVersionUID = -8565274649390031272L;
        final l0<? super T> downstream;
        final o0<T> source;

        OtherObserver(l0<? super T> l0Var, o0<T> o0Var) {
            this.downstream = l0Var;
            this.source = o0Var;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(U u10) {
            this.source.a(new o(this, this.downstream));
        }
    }

    public SingleDelayWithSingle(o0<T> o0Var, o0<U> o0Var2) {
        this.f90003a = o0Var;
        this.f90004b = o0Var2;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90004b.a(new OtherObserver(l0Var, this.f90003a));
    }
}
