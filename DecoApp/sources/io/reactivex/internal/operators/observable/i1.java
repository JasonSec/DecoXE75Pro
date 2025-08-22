package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import ol.c;

public final class i1<T, R> extends a<T, R> {

    /* renamed from: b  reason: collision with root package name */
    final c<R, ? super T, R> f89618b;

    /* renamed from: c  reason: collision with root package name */
    final Callable<R> f89619c;

    static final class a<T, R> implements g0<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super R> f89620a;

        /* renamed from: b  reason: collision with root package name */
        final c<R, ? super T, R> f89621b;

        /* renamed from: c  reason: collision with root package name */
        R f89622c;

        /* renamed from: d  reason: collision with root package name */
        b f89623d;

        /* renamed from: e  reason: collision with root package name */
        boolean f89624e;

        a(g0<? super R> g0Var, c<R, ? super T, R> cVar, R r10) {
            this.f89620a = g0Var;
            this.f89621b = cVar;
            this.f89622c = r10;
        }

        public void dispose() {
            this.f89623d.dispose();
        }

        public boolean isDisposed() {
            return this.f89623d.isDisposed();
        }

        public void onComplete() {
            if (!this.f89624e) {
                this.f89624e = true;
                this.f89620a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f89624e) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            this.f89624e = true;
            this.f89620a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f89624e) {
                try {
                    R g10 = io.reactivex.internal.functions.a.g(this.f89621b.apply(this.f89622c, t10), "The accumulator returned a null value");
                    this.f89622c = g10;
                    this.f89620a.onNext(g10);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f89623d.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89623d, bVar)) {
                this.f89623d = bVar;
                this.f89620a.onSubscribe(this);
                this.f89620a.onNext(this.f89622c);
            }
        }
    }

    public i1(e0<T> e0Var, Callable<R> callable, c<R, ? super T, R> cVar) {
        super(e0Var);
        this.f89618b = cVar;
        this.f89619c = callable;
    }

    public void subscribeActual(g0<? super R> g0Var) {
        try {
            this.f89489a.subscribe(new a(g0Var, this.f89618b, io.reactivex.internal.functions.a.g(this.f89619c.call(), "The seed supplied is null")));
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (g0<?>) g0Var);
        }
    }
}
