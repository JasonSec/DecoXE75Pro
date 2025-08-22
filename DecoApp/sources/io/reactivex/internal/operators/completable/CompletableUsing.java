package io.reactivex.internal.operators.completable;

import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class CompletableUsing<R> extends a {

    /* renamed from: a  reason: collision with root package name */
    final Callable<R> f88094a;

    /* renamed from: b  reason: collision with root package name */
    final o<? super R, ? extends g> f88095b;

    /* renamed from: c  reason: collision with root package name */
    final ol.g<? super R> f88096c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f88097d;

    static final class UsingObserver<R> extends AtomicReference<Object> implements d, b {
        private static final long serialVersionUID = -674404550052917487L;
        final ol.g<? super R> disposer;
        final d downstream;
        final boolean eager;
        b upstream;

        UsingObserver(d dVar, R r10, ol.g<? super R> gVar, boolean z10) {
            super(r10);
            this.downstream = dVar;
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
                    io.reactivex.exceptions.a.b(th2);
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
                        io.reactivex.exceptions.a.b(th2);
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
                        io.reactivex.exceptions.a.b(th3);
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
    }

    public CompletableUsing(Callable<R> callable, o<? super R, ? extends g> oVar, ol.g<? super R> gVar, boolean z10) {
        this.f88094a = callable;
        this.f88095b = oVar;
        this.f88096c = gVar;
        this.f88097d = z10;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        try {
            R call = this.f88094a.call();
            try {
                ((g) io.reactivex.internal.functions.a.g(this.f88095b.apply(call), "The completableFunction returned a null CompletableSource")).e(new UsingObserver(dVar, call, this.f88096c, this.f88097d));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            EmptyDisposable.error(th3, dVar);
        }
    }
}
