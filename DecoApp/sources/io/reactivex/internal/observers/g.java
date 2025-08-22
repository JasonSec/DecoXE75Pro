package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import ol.a;

public final class g<T> implements g0<T>, b {

    /* renamed from: a  reason: collision with root package name */
    final g0<? super T> f88014a;

    /* renamed from: b  reason: collision with root package name */
    final ol.g<? super b> f88015b;

    /* renamed from: c  reason: collision with root package name */
    final a f88016c;

    /* renamed from: d  reason: collision with root package name */
    b f88017d;

    public g(g0<? super T> g0Var, ol.g<? super b> gVar, a aVar) {
        this.f88014a = g0Var;
        this.f88015b = gVar;
        this.f88016c = aVar;
    }

    public void dispose() {
        b bVar = this.f88017d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f88017d = disposableHelper;
            try {
                this.f88016c.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
            bVar.dispose();
        }
    }

    public boolean isDisposed() {
        return this.f88017d.isDisposed();
    }

    public void onComplete() {
        b bVar = this.f88017d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f88017d = disposableHelper;
            this.f88014a.onComplete();
        }
    }

    public void onError(Throwable th2) {
        b bVar = this.f88017d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f88017d = disposableHelper;
            this.f88014a.onError(th2);
            return;
        }
        io.reactivex.plugins.a.Y(th2);
    }

    public void onNext(T t10) {
        this.f88014a.onNext(t10);
    }

    public void onSubscribe(b bVar) {
        try {
            this.f88015b.accept(bVar);
            if (DisposableHelper.validate(this.f88017d, bVar)) {
                this.f88017d = bVar;
                this.f88014a.onSubscribe(this);
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            bVar.dispose();
            this.f88017d = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th2, (g0<?>) this.f88014a);
        }
    }
}
