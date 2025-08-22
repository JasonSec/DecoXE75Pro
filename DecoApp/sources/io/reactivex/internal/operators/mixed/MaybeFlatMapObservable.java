package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.a;
import io.reactivex.t;
import io.reactivex.w;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class MaybeFlatMapObservable<T, R> extends z<R> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f89135a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends e0<? extends R>> f89136b;

    static final class FlatMapObserver<T, R> extends AtomicReference<b> implements g0<R>, t<T>, b {
        private static final long serialVersionUID = -8948264376121066672L;
        final g0<? super R> downstream;
        final o<? super T, ? extends e0<? extends R>> mapper;

        FlatMapObserver(g0<? super R> g0Var, o<? super T, ? extends e0<? extends R>> oVar) {
            this.downstream = g0Var;
            this.mapper = oVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            this.downstream.onComplete();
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

        public void onSuccess(T t10) {
            try {
                ((e0) a.g(this.mapper.apply(t10), "The mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.downstream.onError(th2);
            }
        }
    }

    public MaybeFlatMapObservable(w<T> wVar, o<? super T, ? extends e0<? extends R>> oVar) {
        this.f89135a = wVar;
        this.f89136b = oVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        FlatMapObserver flatMapObserver = new FlatMapObserver(g0Var, this.f89136b);
        g0Var.onSubscribe(flatMapObserver);
        this.f89135a.a(flatMapObserver);
    }
}
