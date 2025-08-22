package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class MaybeFlatMapSingleElement<T, R> extends q<R> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f88946a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends o0<? extends R>> f88947b;

    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<b> implements t<T>, b {
        private static final long serialVersionUID = 4827726964688405508L;
        final t<? super R> downstream;
        final o<? super T, ? extends o0<? extends R>> mapper;

        FlatMapMaybeObserver(t<? super R> tVar, o<? super T, ? extends o0<? extends R>> oVar) {
            this.downstream = tVar;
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

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            try {
                ((o0) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null SingleSource")).a(new a(this, this.downstream));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                onError(th2);
            }
        }
    }

    static final class a<R> implements l0<R> {

        /* renamed from: a  reason: collision with root package name */
        final AtomicReference<b> f88948a;

        /* renamed from: b  reason: collision with root package name */
        final t<? super R> f88949b;

        a(AtomicReference<b> atomicReference, t<? super R> tVar) {
            this.f88948a = atomicReference;
            this.f88949b = tVar;
        }

        public void onError(Throwable th2) {
            this.f88949b.onError(th2);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.replace(this.f88948a, bVar);
        }

        public void onSuccess(R r10) {
            this.f88949b.onSuccess(r10);
        }
    }

    public MaybeFlatMapSingleElement(w<T> wVar, o<? super T, ? extends o0<? extends R>> oVar) {
        this.f88946a = wVar;
        this.f88947b = oVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super R> tVar) {
        this.f88946a.a(new FlatMapMaybeObserver(tVar, this.f88947b));
    }
}
