package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.l;
import java.util.concurrent.atomic.AtomicReference;
import ol.c;

public final class ObservableWithLatestFrom<T, U, R> extends a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    final c<? super T, ? super U, ? extends R> f89471b;

    /* renamed from: c  reason: collision with root package name */
    final e0<? extends U> f89472c;

    static final class WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements g0<T>, b {
        private static final long serialVersionUID = -312246233408980075L;
        final c<? super T, ? super U, ? extends R> combiner;
        final g0<? super R> downstream;
        final AtomicReference<b> other = new AtomicReference<>();
        final AtomicReference<b> upstream = new AtomicReference<>();

        WithLatestFromObserver(g0<? super R> g0Var, c<? super T, ? super U, ? extends R> cVar) {
            this.downstream = g0Var;
            this.combiner = cVar;
        }

        public void a(Throwable th2) {
            DisposableHelper.dispose(this.upstream);
            this.downstream.onError(th2);
        }

        public boolean b(b bVar) {
            return DisposableHelper.setOnce(this.other, bVar);
        }

        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.other);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        public void onComplete() {
            DisposableHelper.dispose(this.other);
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.other);
            this.downstream.onError(th2);
        }

        public void onNext(T t10) {
            Object obj = get();
            if (obj != null) {
                try {
                    this.downstream.onNext(io.reactivex.internal.functions.a.g(this.combiner.apply(t10, obj), "The combiner returned a null value"));
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    dispose();
                    this.downstream.onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this.upstream, bVar);
        }
    }

    final class a implements g0<U> {

        /* renamed from: a  reason: collision with root package name */
        private final WithLatestFromObserver<T, U, R> f89473a;

        a(WithLatestFromObserver<T, U, R> withLatestFromObserver) {
            this.f89473a = withLatestFromObserver;
        }

        public void onComplete() {
        }

        public void onError(Throwable th2) {
            this.f89473a.a(th2);
        }

        public void onNext(U u10) {
            this.f89473a.lazySet(u10);
        }

        public void onSubscribe(b bVar) {
            this.f89473a.b(bVar);
        }
    }

    public ObservableWithLatestFrom(e0<T> e0Var, c<? super T, ? super U, ? extends R> cVar, e0<? extends U> e0Var2) {
        super(e0Var);
        this.f89471b = cVar;
        this.f89472c = e0Var2;
    }

    public void subscribeActual(g0<? super R> g0Var) {
        l lVar = new l(g0Var);
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(lVar, this.f89471b);
        lVar.onSubscribe(withLatestFromObserver);
        this.f89472c.subscribe(new a(withLatestFromObserver));
        this.f89489a.subscribe(withLatestFromObserver);
    }
}
