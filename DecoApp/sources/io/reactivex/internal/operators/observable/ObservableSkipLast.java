package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

public final class ObservableSkipLast<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final int f89409b;

    static final class SkipLastObserver<T> extends ArrayDeque<T> implements g0<T>, b {
        private static final long serialVersionUID = -3807491841935125653L;
        final g0<? super T> downstream;
        final int skip;
        b upstream;

        SkipLastObserver(g0<? super T> g0Var, int i10) {
            super(i10);
            this.downstream = g0Var;
            this.skip = i10;
        }

        public void dispose() {
            this.upstream.dispose();
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (this.skip == size()) {
                this.downstream.onNext(poll());
            }
            offer(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableSkipLast(e0<T> e0Var, int i10) {
        super(e0Var);
        this.f89409b = i10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new SkipLastObserver(g0Var, this.f89409b));
    }
}
