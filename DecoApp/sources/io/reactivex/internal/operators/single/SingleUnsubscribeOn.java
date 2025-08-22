package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleUnsubscribeOn<T> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90047a;

    /* renamed from: b  reason: collision with root package name */
    final h0 f90048b;

    static final class UnsubscribeOnSingleObserver<T> extends AtomicReference<b> implements l0<T>, b, Runnable {
        private static final long serialVersionUID = 3256698449646456986L;
        final l0<? super T> downstream;
        b ds;
        final h0 scheduler;

        UnsubscribeOnSingleObserver(l0<? super T> l0Var, h0 h0Var) {
            this.downstream = l0Var;
            this.scheduler = h0Var;
        }

        public void dispose() {
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            b bVar = (b) getAndSet(disposableHelper);
            if (bVar != disposableHelper) {
                this.ds = bVar;
                this.scheduler.scheduleDirect(this);
            }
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

        public void onSuccess(T t10) {
            this.downstream.onSuccess(t10);
        }

        public void run() {
            this.ds.dispose();
        }
    }

    public SingleUnsubscribeOn(o0<T> o0Var, h0 h0Var) {
        this.f90047a = o0Var;
        this.f90048b = h0Var;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90047a.a(new UnsubscribeOnSingleObserver(l0Var, this.f90048b));
    }
}
