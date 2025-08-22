package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.a;
import io.reactivex.i0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import ol.g;
import ol.o;

public final class SingleUsing<T, U> extends i0<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<U> f90049a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super U, ? extends o0<? extends T>> f90050b;

    /* renamed from: c  reason: collision with root package name */
    final g<? super U> f90051c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f90052d;

    static final class UsingSingleObserver<T, U> extends AtomicReference<Object> implements l0<T>, b {
        private static final long serialVersionUID = -5331524057054083935L;
        final g<? super U> disposer;
        final l0<? super T> downstream;
        final boolean eager;
        b upstream;

        UsingSingleObserver(l0<? super T> l0Var, U u10, boolean z10, g<? super U> gVar) {
            super(u10);
            this.downstream = l0Var;
            this.eager = z10;
            this.disposer = gVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.disposer.accept(andSet);
                } catch (Throwable th2) {
                    a.b(th2);
                    io.reactivex.plugins.a.Y(th2);
                }
            }
        }

        public void dispose() {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
            a();
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onError(Throwable th2) {
            this.upstream = DisposableHelper.DISPOSED;
            if (this.eager) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.disposer.accept(andSet);
                    } catch (Throwable th3) {
                        a.b(th3);
                        th2 = new CompositeException(th2, th3);
                    }
                } else {
                    return;
                }
            }
            this.downstream.onError(th2);
            if (!this.eager) {
                a();
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.upstream = DisposableHelper.DISPOSED;
            if (this.eager) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.disposer.accept(andSet);
                    } catch (Throwable th2) {
                        a.b(th2);
                        this.downstream.onError(th2);
                        return;
                    }
                } else {
                    return;
                }
            }
            this.downstream.onSuccess(t10);
            if (!this.eager) {
                a();
            }
        }
    }

    public SingleUsing(Callable<U> callable, o<? super U, ? extends o0<? extends T>> oVar, g<? super U> gVar, boolean z10) {
        this.f90049a = callable;
        this.f90050b = oVar;
        this.f90051c = gVar;
        this.f90052d = z10;
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        try {
            U call = this.f90049a.call();
            try {
                ((o0) io.reactivex.internal.functions.a.g(this.f90050b.apply(call), "The singleFunction returned a null SingleSource")).a(new UsingSingleObserver(l0Var, call, this.f90052d, this.f90051c));
                return;
            } catch (Throwable th2) {
                a.b(th2);
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            EmptyDisposable.error((Throwable) th, (l0<?>) l0Var);
            if (!this.f90052d) {
                this.f90051c.accept(call);
            }
        } catch (Throwable th3) {
            a.b(th3);
            EmptyDisposable.error(th3, (l0<?>) l0Var);
        }
    }
}
