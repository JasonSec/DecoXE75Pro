package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.plugins.a;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.o;
import org.reactivestreams.q;

public final class SingleDelayWithPublisher<T, U> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90001a;

    /* renamed from: b  reason: collision with root package name */
    final o<U> f90002b;

    static final class OtherSubscriber<T, U> extends AtomicReference<b> implements io.reactivex.o<U>, b {
        private static final long serialVersionUID = -8565274649390031272L;
        boolean done;
        final l0<? super T> downstream;
        final o0<T> source;
        q upstream;

        OtherSubscriber(l0<? super T> l0Var, o0<T> o0Var) {
            this.downstream = l0Var;
            this.source = o0Var;
        }

        public void dispose() {
            this.upstream.cancel();
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.source.a(new io.reactivex.internal.observers.o(this, this.downstream));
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
            this.upstream.cancel();
            onComplete();
        }

        public void onSubscribe(q qVar) {
            if (SubscriptionHelper.validate(this.upstream, qVar)) {
                this.upstream = qVar;
                this.downstream.onSubscribe(this);
                qVar.request(Long.MAX_VALUE);
            }
        }
    }

    public SingleDelayWithPublisher(o0<T> o0Var, o<U> oVar) {
        this.f90001a = o0Var;
        this.f90002b = oVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        this.f90002b.subscribe(new OtherSubscriber(l0Var, this.f90001a));
    }
}
