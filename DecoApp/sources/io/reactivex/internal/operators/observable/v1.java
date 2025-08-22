package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import java.util.Collection;
import java.util.concurrent.Callable;

public final class v1<T, U extends Collection<? super T>> extends a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    final Callable<U> f89817b;

    static final class a<T, U extends Collection<? super T>> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super U> f89818a;

        /* renamed from: b  reason: collision with root package name */
        b f89819b;

        /* renamed from: c  reason: collision with root package name */
        U f89820c;

        a(g0<? super U> g0Var, U u10) {
            this.f89818a = g0Var;
            this.f89820c = u10;
        }

        public void dispose() {
            this.f89819b.dispose();
        }

        public boolean isDisposed() {
            return this.f89819b.isDisposed();
        }

        public void onComplete() {
            U u10 = this.f89820c;
            this.f89820c = null;
            this.f89818a.onNext(u10);
            this.f89818a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89820c = null;
            this.f89818a.onError(th2);
        }

        public void onNext(T t10) {
            this.f89820c.add(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89819b, bVar)) {
                this.f89819b = bVar;
                this.f89818a.onSubscribe(this);
            }
        }
    }

    public v1(e0<T> e0Var, int i10) {
        super(e0Var);
        this.f89817b = Functions.f(i10);
    }

    public v1(e0<T> e0Var, Callable<U> callable) {
        super(e0Var);
        this.f89817b = callable;
    }

    public void subscribeActual(g0<? super U> g0Var) {
        try {
            this.f89489a.subscribe(new a(g0Var, (Collection) io.reactivex.internal.functions.a.g(this.f89817b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (g0<?>) g0Var);
        }
    }
}
