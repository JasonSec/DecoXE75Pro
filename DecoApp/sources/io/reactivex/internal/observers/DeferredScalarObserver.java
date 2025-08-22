package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;

public abstract class DeferredScalarObserver<T, R> extends DeferredScalarDisposable<R> implements g0<T> {
    private static final long serialVersionUID = -266195175408988651L;
    protected b upstream;

    public DeferredScalarObserver(g0<? super R> g0Var) {
        super(g0Var);
    }

    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    public void onComplete() {
        T t10 = this.value;
        if (t10 != null) {
            this.value = null;
            complete(t10);
            return;
        }
        complete();
    }

    public void onError(Throwable th2) {
        this.value = null;
        error(th2);
    }

    public void onSubscribe(b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
