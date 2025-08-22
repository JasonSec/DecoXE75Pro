package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

public final class ObservableTakeLast<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final int f89422b;

    static final class TakeLastObserver<T> extends ArrayDeque<T> implements g0<T>, b {
        private static final long serialVersionUID = 7240042530241604978L;
        volatile boolean cancelled;
        final int count;
        final g0<? super T> downstream;
        b upstream;

        TakeLastObserver(g0<? super T> g0Var, int i10) {
            this.downstream = g0Var;
            this.count = i10;
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            g0<? super T> g0Var = this.downstream;
            while (!this.cancelled) {
                Object poll = poll();
                if (poll != null) {
                    g0Var.onNext(poll);
                } else if (!this.cancelled) {
                    g0Var.onComplete();
                    return;
                } else {
                    return;
                }
            }
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            if (this.count == size()) {
                poll();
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

    public ObservableTakeLast(e0<T> e0Var, int i10) {
        super(e0Var);
        this.f89422b = i10;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        this.f89489a.subscribe(new TakeLastObserver(g0Var, this.f89422b));
    }
}
