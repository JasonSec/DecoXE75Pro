package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.o;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleDelayWithObservable<T, U> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f89999a;

    /* renamed from: b  reason: collision with root package name */
    final e0<U> f90000b;

    static final class OtherSubscriber<T, U> extends AtomicReference<b> implements g0<U>, b {
        private static final long serialVersionUID = -8565274649390031272L;
        boolean done;
        final l0<? super T> downstream;
        final o0<T> source;

        OtherSubscriber(l0<? super T> l0Var, o0<T> o0Var) {
            this.downstream = l0Var;
            this.source = o0Var;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.source.a(new o(this, this.downstream));
            }
        }

        public void onError(Throwable th2) {
            if (this.done) {
                a.Y(th2);
                return;
            }
            this.done = true;
            this.downstream.onError(th2);
        }

        public void onNext(U u10) {
            ((b) get()).dispose();
            onComplete();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.set(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    public SingleDelayWithObservable(o0<T> o0Var, e0<U> e0Var) {
        this.f89999a = o0Var;
        this.f90000b = e0Var;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90000b.subscribe(new OtherSubscriber(l0Var, this.f89999a));
    }
}
