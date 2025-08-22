package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.t;
import io.reactivex.w;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class MaybeFlatMapSingle<T, R> extends i0<R> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f88942a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends o0<? extends R>> f88943b;

    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<b> implements t<T>, b {
        private static final long serialVersionUID = 4827726964688405508L;
        final l0<? super R> downstream;
        final o<? super T, ? extends o0<? extends R>> mapper;

        FlatMapMaybeObserver(l0<? super R> l0Var, o<? super T, ? extends o0<? extends R>> oVar) {
            this.downstream = l0Var;
            this.mapper = oVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            this.downstream.onError(new NoSuchElementException());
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
                o0 o0Var = (o0) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null SingleSource");
                if (!isDisposed()) {
                    o0Var.a(new a(this, this.downstream));
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                onError(th2);
            }
        }
    }

    static final class a<R> implements l0<R> {

        /* renamed from: a  reason: collision with root package name */
        final AtomicReference<b> f88944a;

        /* renamed from: b  reason: collision with root package name */
        final l0<? super R> f88945b;

        a(AtomicReference<b> atomicReference, l0<? super R> l0Var) {
            this.f88944a = atomicReference;
            this.f88945b = l0Var;
        }

        public void onError(Throwable th2) {
            this.f88945b.onError(th2);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.replace(this.f88944a, bVar);
        }

        public void onSuccess(R r10) {
            this.f88945b.onSuccess(r10);
        }
    }

    public MaybeFlatMapSingle(w<T> wVar, o<? super T, ? extends o0<? extends R>> oVar) {
        this.f88942a = wVar;
        this.f88943b = oVar;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super R> l0Var) {
        this.f88942a.a(new FlatMapMaybeObserver(l0Var, this.f88943b));
    }
}
