package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.l0;
import io.reactivex.z;
import java.util.Collection;
import java.util.concurrent.Callable;
import pl.d;

public final class w1<T, U extends Collection<? super T>> extends i0<U> implements d<U> {

    /* renamed from: a  reason: collision with root package name */
    final e0<T> f89824a;

    /* renamed from: b  reason: collision with root package name */
    final Callable<U> f89825b;

    static final class a<T, U extends Collection<? super T>> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l0<? super U> f89826a;

        /* renamed from: b  reason: collision with root package name */
        U f89827b;

        /* renamed from: c  reason: collision with root package name */
        b f89828c;

        a(l0<? super U> l0Var, U u10) {
            this.f89826a = l0Var;
            this.f89827b = u10;
        }

        public void dispose() {
            this.f89828c.dispose();
        }

        public boolean isDisposed() {
            return this.f89828c.isDisposed();
        }

        public void onComplete() {
            U u10 = this.f89827b;
            this.f89827b = null;
            this.f89826a.onSuccess(u10);
        }

        public void onError(Throwable th2) {
            this.f89827b = null;
            this.f89826a.onError(th2);
        }

        public void onNext(T t10) {
            this.f89827b.add(t10);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89828c, bVar)) {
                this.f89828c = bVar;
                this.f89826a.onSubscribe(this);
            }
        }
    }

    public w1(e0<T> e0Var, int i10) {
        this.f89824a = e0Var;
        this.f89825b = Functions.f(i10);
    }

    public w1(e0<T> e0Var, Callable<U> callable) {
        this.f89824a = e0Var;
        this.f89825b = callable;
    }

    public z<U> b() {
        return io.reactivex.plugins.a.R(new v1(this.f89824a, this.f89825b));
    }

    public void b1(l0<? super U> l0Var) {
        try {
            this.f89824a.subscribe(new a(l0Var, (Collection) io.reactivex.internal.functions.a.g(this.f89825b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (l0<?>) l0Var);
        }
    }
}
