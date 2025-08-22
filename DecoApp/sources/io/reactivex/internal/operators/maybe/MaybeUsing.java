package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import ol.g;
import ol.o;

public final class MaybeUsing<T, D> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    final Callable<? extends D> f88980a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super D, ? extends w<? extends T>> f88981b;

    /* renamed from: c  reason: collision with root package name */
    final g<? super D> f88982c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f88983d;

    static final class UsingObserver<T, D> extends AtomicReference<Object> implements t<T>, b {
        private static final long serialVersionUID = -674404550052917487L;
        final g<? super D> disposer;
        final t<? super T> downstream;
        final boolean eager;
        b upstream;

        UsingObserver(t<? super T> tVar, D d10, g<? super D> gVar, boolean z10) {
            super(d10);
            this.downstream = tVar;
            this.disposer = gVar;
            this.eager = z10;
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

        public void onComplete() {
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
            this.downstream.onComplete();
            if (!this.eager) {
                a();
            }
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

    public MaybeUsing(Callable<? extends D> callable, o<? super D, ? extends w<? extends T>> oVar, g<? super D> gVar, boolean z10) {
        this.f88980a = callable;
        this.f88981b = oVar;
        this.f88982c = gVar;
        this.f88983d = z10;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        try {
            Object call = this.f88980a.call();
            try {
                ((w) io.reactivex.internal.functions.a.g(this.f88981b.apply(call), "The sourceSupplier returned a null MaybeSource")).a(new UsingObserver(tVar, call, this.f88982c, this.f88983d));
            } catch (Throwable th2) {
                a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
        } catch (Throwable th3) {
            a.b(th3);
            EmptyDisposable.error(th3, (t<?>) tVar);
        }
    }
}
