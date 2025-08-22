package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import ol.b;

public final class n<T, U> extends a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends U> f89677b;

    /* renamed from: c  reason: collision with root package name */
    final b<? super U, ? super T> f89678c;

    static final class a<T, U> implements g0<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super U> f89679a;

        /* renamed from: b  reason: collision with root package name */
        final b<? super U, ? super T> f89680b;

        /* renamed from: c  reason: collision with root package name */
        final U f89681c;

        /* renamed from: d  reason: collision with root package name */
        io.reactivex.disposables.b f89682d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89683e;

        a(g0<? super U> g0Var, U u10, b<? super U, ? super T> bVar) {
            this.f89679a = g0Var;
            this.f89680b = bVar;
            this.f89681c = u10;
        }

        public void dispose() {
            this.f89682d.dispose();
        }

        public boolean isDisposed() {
            return this.f89682d.isDisposed();
        }

        public void onComplete() {
            if (!this.f89683e) {
                this.f89683e = true;
                this.f89679a.onNext(this.f89681c);
                this.f89679a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89683e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89683e = true;
            this.f89679a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89683e) {
                try {
                    this.f89680b.accept(this.f89681c, t10);
                } catch (Throwable th2) {
                    this.f89682d.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f89682d, bVar)) {
                this.f89682d = bVar;
                this.f89679a.onSubscribe(this);
            }
        }
    }

    public n(e0<T> e0Var, Callable<? extends U> callable, b<? super U, ? super T> bVar) {
        super(e0Var);
        this.f89677b = callable;
        this.f89678c = bVar;
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super U> g0Var) {
        try {
            this.f89489a.subscribe(new a(g0Var, io.reactivex.internal.functions.a.g(this.f89677b.call(), "The initialSupplier returned a null value"), this.f89678c));
        } catch (Throwable th2) {
            EmptyDisposable.error(th2, (g0<?>) g0Var);
        }
    }
}
