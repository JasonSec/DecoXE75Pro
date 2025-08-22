package io.reactivex.internal.operators.single;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class SingleFlatMapCompletable<T> extends a {

    /* renamed from: a  reason: collision with root package name */
    final o0<T> f90013a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends g> f90014b;

    static final class FlatMapCompletableObserver<T> extends AtomicReference<b> implements l0<T>, d, b {
        private static final long serialVersionUID = -2177128922851101253L;
        final d downstream;
        final o<? super T, ? extends g> mapper;

        FlatMapCompletableObserver(d dVar, o<? super T, ? extends g> oVar) {
            this.downstream = dVar;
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
            DisposableHelper.replace(this, bVar);
        }

        public void onSuccess(T t10) {
            try {
                g gVar = (g) io.reactivex.internal.functions.a.g(this.mapper.apply(t10), "The mapper returned a null CompletableSource");
                if (!isDisposed()) {
                    gVar.e(this);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                onError(th2);
            }
        }
    }

    public SingleFlatMapCompletable(o0<T> o0Var, o<? super T, ? extends g> oVar) {
        this.f90013a = o0Var;
        this.f90014b = oVar;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        FlatMapCompletableObserver flatMapCompletableObserver = new FlatMapCompletableObserver(dVar, this.f90014b);
        dVar.onSubscribe(flatMapCompletableObserver);
        this.f90013a.a(flatMapCompletableObserver);
    }
}
