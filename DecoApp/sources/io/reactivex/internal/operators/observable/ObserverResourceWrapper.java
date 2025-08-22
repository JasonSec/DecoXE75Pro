package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class ObserverResourceWrapper<T> extends AtomicReference<b> implements g0<T>, b {
    private static final long serialVersionUID = -8612022020200669122L;
    final g0<? super T> downstream;
    final AtomicReference<b> upstream = new AtomicReference<>();

    public ObserverResourceWrapper(g0<? super T> g0Var) {
        this.downstream = g0Var;
    }

    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return this.upstream.get() == DisposableHelper.DISPOSED;
    }

    public void onComplete() {
        dispose();
        this.downstream.onComplete();
    }

    public void onError(Throwable th2) {
        dispose();
        this.downstream.onError(th2);
    }

    public void onNext(T t10) {
        this.downstream.onNext(t10);
    }

    public void onSubscribe(b bVar) {
        if (DisposableHelper.setOnce(this.upstream, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void setResource(b bVar) {
        DisposableHelper.set(this, bVar);
    }
}
