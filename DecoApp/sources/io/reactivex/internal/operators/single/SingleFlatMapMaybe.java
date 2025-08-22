package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class SingleFlatMapMaybe<T, R> extends q<R> {

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T> f90021a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends w<? extends R>> f90022b;

    static final class FlatMapSingleObserver<T, R> extends AtomicReference<b> implements l0<T>, b {
        private static final long serialVersionUID = -5843758257109742742L;
        final t<? super R> downstream;
        final o<? super T, ? extends w<? extends R>> mapper;

        FlatMapSingleObserver(t<? super R> tVar, o<? super T, ? extends w<? extends R>> oVar) {
            this.downstream = tVar;
            this.mapper = oVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            try {
                w wVar = (w) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null MaybeSource");
                if (!isDisposed()) {
                    wVar.a(new a(this, this.downstream));
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                onError(th2);
            }
        }
    }

    static final class a<R> implements t<R> {

        /* renamed from: a  reason: collision with root package name */
        final AtomicReference<b> f90023a;

        /* renamed from: b  reason: collision with root package name */
        final t<? super R> f90024b;

        a(AtomicReference<b> atomicReference, t<? super R> tVar) {
            this.f90023a = atomicReference;
            this.f90024b = tVar;
        }

        public void onComplete() {
            this.f90024b.onComplete();
        }

        public void onError(Throwable th2) {
            this.f90024b.onError(th2);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.replace(this.f90023a, bVar);
        }

        public void onSuccess(R r10) {
            this.f90024b.onSuccess(r10);
        }
    }

    public SingleFlatMapMaybe(o0<? extends T> o0Var, o<? super T, ? extends w<? extends R>> oVar) {
        this.f90022b = oVar;
        this.f90021a = o0Var;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super R> tVar) {
        this.f90021a.a(new FlatMapSingleObserver(tVar, this.f90022b));
    }
}
