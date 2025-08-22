package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class ObservablePublishSelector<T, R> extends a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super z<T>, ? extends e0<R>> f89338b;

    static final class TargetObserver<T, R> extends AtomicReference<b> implements g0<R>, b {
        private static final long serialVersionUID = 854110278590336484L;
        final g0<? super R> downstream;
        b upstream;

        TargetObserver(g0<? super R> g0Var) {
            this.downstream = g0Var;
        }

        public void dispose() {
            this.upstream.dispose();
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onComplete() {
            DisposableHelper.dispose(this);
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            DisposableHelper.dispose(this);
            this.downstream.onError(th2);
        }

        public void onNext(R r10) {
            this.downstream.onNext(r10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    static final class a<T, R> implements g0<T> {

        /* renamed from: a  reason: collision with root package name */
        final PublishSubject<T> f89339a;

        /* renamed from: b  reason: collision with root package name */
        final AtomicReference<b> f89340b;

        a(PublishSubject<T> publishSubject, AtomicReference<b> atomicReference) {
            this.f89339a = publishSubject;
            this.f89340b = atomicReference;
        }

        public void onComplete() {
            this.f89339a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89339a.onError(th2);
        }

        public void onNext(T t10) {
            this.f89339a.onNext(t10);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this.f89340b, bVar);
        }
    }

    public ObservablePublishSelector(e0<T> e0Var, o<? super z<T>, ? extends e0<R>> oVar) {
        super(e0Var);
        this.f89338b = oVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super R> g0Var) {
        PublishSubject l10 = PublishSubject.l();
        try {
            e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.f89338b.apply(l10), "The selector returned a null ObservableSource");
            TargetObserver targetObserver = new TargetObserver(g0Var);
            e0Var.subscribe(targetObserver);
            this.f89489a.subscribe(new a(l10, targetObserver));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (g0<?>) g0Var);
        }
    }
}
