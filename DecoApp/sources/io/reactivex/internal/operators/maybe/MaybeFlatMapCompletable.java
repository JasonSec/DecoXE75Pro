package io.reactivex.internal.operators.maybe;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class MaybeFlatMapCompletable<T> extends a {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f88933a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super T, ? extends g> f88934b;

    static final class FlatMapCompletableObserver<T> extends AtomicReference<b> implements t<T>, d, b {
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

    public MaybeFlatMapCompletable(w<T> wVar, o<? super T, ? extends g> oVar) {
        this.f88933a = wVar;
        this.f88934b = oVar;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        FlatMapCompletableObserver flatMapCompletableObserver = new FlatMapCompletableObserver(dVar, this.f88934b);
        dVar.onSubscribe(flatMapCompletableObserver);
        this.f88933a.a(flatMapCompletableObserver);
    }
}
