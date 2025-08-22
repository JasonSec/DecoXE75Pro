package io.reactivex.internal.operators.mixed;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableAndThenObservable<R> extends z<R> {

    /* renamed from: a  reason: collision with root package name */
    final g f89094a;

    /* renamed from: b  reason: collision with root package name */
    final e0<? extends R> f89095b;

    static final class AndThenObservableObserver<R> extends AtomicReference<b> implements g0<R>, d, b {
        private static final long serialVersionUID = -8948264376121066672L;
        final g0<? super R> downstream;
        e0<? extends R> other;

        AndThenObservableObserver(g0<? super R> g0Var, e0<? extends R> e0Var) {
            this.other = e0Var;
            this.downstream = g0Var;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            e0<? extends R> e0Var = this.other;
            if (e0Var == null) {
                this.downstream.onComplete();
                return;
            }
            this.other = null;
            e0Var.subscribe(this);
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(R r10) {
            this.downstream.onNext(r10);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.replace(this, bVar);
        }
    }

    public CompletableAndThenObservable(g gVar, e0<? extends R> e0Var) {
        this.f89094a = gVar;
        this.f89095b = e0Var;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        AndThenObservableObserver andThenObservableObserver = new AndThenObservableObserver(g0Var, this.f89095b);
        g0Var.onSubscribe(andThenObservableObserver);
        this.f89094a.e(andThenObservableObserver);
    }
}
