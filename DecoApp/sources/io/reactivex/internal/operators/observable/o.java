package io.reactivex.internal.operators.observable;

import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.l0;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.b;
import pl.d;

public final class o<T, U> extends i0<U> implements d<U> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89698a;

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends U> f89699b;

    /* renamed from: c  reason: collision with root package name */
    final b<? super U, ? super T> f89700c;

    static final class a<T, U> implements g0<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super U> f89701a;

        /* renamed from: b  reason: collision with root package name */
        final b<? super U, ? super T> f89702b;

        /* renamed from: c  reason: collision with root package name */
        final U f89703c;

        /* renamed from: d  reason: collision with root package name */
        io.reactivex.disposables.b f89704d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89705e;

        a(l0<? super U> l0Var, U u10, b<? super U, ? super T> bVar) {
            this.f89701a = l0Var;
            this.f89702b = bVar;
            this.f89703c = u10;
        }

        public void dispose() {
            this.f89704d.dispose();
        }

        public boolean isDisposed() {
            return this.f89704d.isDisposed();
        }

        public void onComplete() {
            if (!this.f89705e) {
                this.f89705e = true;
                this.f89701a.onSuccess(this.f89703c);
            }
        }

        public void onError(Throwable th2) {
            if (this.f89705e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89705e = true;
            this.f89701a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89705e) {
                try {
                    this.f89702b.accept(this.f89703c, t10);
                } catch (Throwable th2) {
                    this.f89704d.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f89704d, bVar)) {
                this.f89704d = bVar;
                this.f89701a.onSubscribe(this);
            }
        }
    }

    public o(e0<T> e0Var, Callable<? extends U> callable, b<? super U, ? super T> bVar) {
        this.f89698a = e0Var;
        this.f89699b = callable;
        this.f89700c = bVar;
    }

    public z<U> b() {
        return io.reactivex.plugins.a.R(new n(this.f89698a, this.f89699b, this.f89700c));
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super U> l0Var) {
        try {
            this.f89698a.subscribe(new a(l0Var, io.reactivex.internal.functions.a.g(this.f89699b.call(), "The initialSupplier returned a null value"), this.f89700c));
        } catch (Throwable th2) {
            EmptyDisposable.error(th2, (l0<?>) l0Var);
        }
    }
}
