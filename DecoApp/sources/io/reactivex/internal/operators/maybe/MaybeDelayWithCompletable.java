package io.reactivex.internal.operators.maybe;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeDelayWithCompletable<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final w<T> f88921a;

    /* renamed from: b  reason: collision with root package name */
    final g f88922b;

    static final class OtherObserver<T> extends AtomicReference<b> implements d, b {
        private static final long serialVersionUID = 703409937383992161L;
        final t<? super T> downstream;
        final w<T> source;

        OtherObserver(t<? super T> tVar, w<T> wVar) {
            this.downstream = tVar;
            this.source = wVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            this.source.a(new a(this, this.downstream));
        }

        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    static final class a<T> implements t<T> {

        /* renamed from: a  reason: collision with root package name */
        final AtomicReference<b> f88923a;

        /* renamed from: b  reason: collision with root package name */
        final t<? super T> f88924b;

        a(AtomicReference<b> atomicReference, t<? super T> tVar) {
            this.f88923a = atomicReference;
            this.f88924b = tVar;
        }

        public void onComplete() {
            this.f88924b.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88924b.onError(th2);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.replace(this.f88923a, bVar);
        }

        public void onSuccess(T t10) {
            this.f88924b.onSuccess(t10);
        }
    }

    public MaybeDelayWithCompletable(w<T> wVar, g gVar) {
        this.f88921a = wVar;
        this.f88922b = gVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88922b.e(new OtherObserver(tVar, this.f88921a));
    }
}
