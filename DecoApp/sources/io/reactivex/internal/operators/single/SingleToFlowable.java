package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.j;
import io.reactivex.l0;
import io.reactivex.o0;
import org.reactivestreams.p;

public final class SingleToFlowable<T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final o0<? extends T> f90045b;

    static final class SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements l0<T> {
        private static final long serialVersionUID = 187782011903685568L;
        b upstream;

        SingleToFlowableObserver(p<? super T> pVar) {
            super(pVar);
        }

        public void cancel() {
            super.cancel();
            this.upstream.dispose();
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            complete(t10);
        }
    }

    public SingleToFlowable(o0<? extends T> o0Var) {
        this.f90045b = o0Var;
    }

    public void l6(p<? super T> pVar) {
        this.f90045b.a(new SingleToFlowableObserver(pVar));
    }
}
