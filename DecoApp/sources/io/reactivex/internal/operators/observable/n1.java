package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.l;

public final class n1<T, U> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final e0<U> f89687b;

    final class a implements g0<U> {

        /* renamed from: a  reason: collision with root package name */
        final ArrayCompositeDisposable f89688a;

        /* renamed from: b  reason: collision with root package name */
        final b<T> f89689b;

        /* renamed from: c  reason: collision with root package name */
        final l<T> f89690c;

        /* renamed from: d  reason: collision with root package name */
        io.reactivex.disposables.b f89691d;

        a(ArrayCompositeDisposable arrayCompositeDisposable, b<T> bVar, l<T> lVar) {
            this.f89688a = arrayCompositeDisposable;
            this.f89689b = bVar;
            this.f89690c = lVar;
        }

        public void onComplete() {
            this.f89689b.f89696d = true;
        }

        public void onError(Throwable th2) {
            this.f89688a.dispose();
            this.f89690c.onError(th2);
        }

        public void onNext(U u10) {
            this.f89691d.dispose();
            this.f89689b.f89696d = true;
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f89691d, bVar)) {
                this.f89691d = bVar;
                this.f89688a.setResource(1, bVar);
            }
        }
    }

    static final class b<T> implements g0<T> {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f89693a;

        /* renamed from: b  reason: collision with root package name */
        final ArrayCompositeDisposable f89694b;

        /* renamed from: c  reason: collision with root package name */
        io.reactivex.disposables.b f89695c;

        /* renamed from: d  reason: collision with root package name */
        volatile boolean f89696d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89697e;

        b(g0<? super T> g0Var, ArrayCompositeDisposable arrayCompositeDisposable) {
            this.f89693a = g0Var;
            this.f89694b = arrayCompositeDisposable;
        }

        public void onComplete() {
            this.f89694b.dispose();
            this.f89693a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89694b.dispose();
            this.f89693a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89697e) {
                if (this.f89696d) {
                    this.f89697e = true;
                } else {
                    return;
                }
            }
            this.f89693a.onNext(t10);
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f89695c, bVar)) {
                this.f89695c = bVar;
                this.f89694b.setResource(0, bVar);
            }
        }
    }

    public n1(e0<T> e0Var, e0<U> e0Var2) {
        super(e0Var);
        this.f89687b = e0Var2;
    }

    public void subscribeActual(g0<? super T> g0Var) {
        l lVar = new l(g0Var);
        ArrayCompositeDisposable arrayCompositeDisposable = new ArrayCompositeDisposable(2);
        lVar.onSubscribe(arrayCompositeDisposable);
        b bVar = new b(lVar, arrayCompositeDisposable);
        this.f89687b.subscribe(new a(arrayCompositeDisposable, bVar, lVar));
        this.f89489a.subscribe(bVar);
    }
}
