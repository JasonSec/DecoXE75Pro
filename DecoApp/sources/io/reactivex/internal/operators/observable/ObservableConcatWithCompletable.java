package io.reactivex.internal.operators.observable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatWithCompletable<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final g f89224b;

    static final class ConcatWithObserver<T> extends AtomicReference<b> implements g0<T>, d, b {
        private static final long serialVersionUID = -1953724749712440952L;
        final g0<? super T> downstream;
        boolean inCompletable;
        g other;

        ConcatWithObserver(g0<? super T> g0Var, g gVar) {
            this.downstream = g0Var;
            this.other = gVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            if (this.inCompletable) {
                this.downstream.onComplete();
                return;
            }
            this.inCompletable = true;
            DisposableHelper.replace(this, (b) null);
            g gVar = this.other;
            this.other = null;
            gVar.e(this);
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            this.downstream.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar) && !this.inCompletable) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableConcatWithCompletable(z<T> zVar, g gVar) {
        super(zVar);
        this.f89224b = gVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new ConcatWithObserver(g0Var, this.f89224b));
    }
}
