package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatWithSingle<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final o0<? extends T> f89226b;

    static final class ConcatWithObserver<T> extends AtomicReference<b> implements g0<T>, l0<T>, b {
        private static final long serialVersionUID = -1953724749712440952L;
        final g0<? super T> downstream;
        boolean inSingle;
        o0<? extends T> other;

        ConcatWithObserver(g0<? super T> g0Var, o0<? extends T> o0Var) {
            this.downstream = g0Var;
            this.other = o0Var;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            this.inSingle = true;
            DisposableHelper.replace(this, (b) null);
            o0<? extends T> o0Var = this.other;
            this.other = null;
            o0Var.a(this);
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar) && !this.inSingle) {
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.downstream.onNext(t10);
            this.downstream.onComplete();
        }
    }

    public ObservableConcatWithSingle(z<T> zVar, o0<? extends T> o0Var) {
        super(zVar);
        this.f89226b = o0Var;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new ConcatWithObserver(g0Var, this.f89226b));
    }
}
