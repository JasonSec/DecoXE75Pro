package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;
import ol.o;

public final class MaybeOnErrorNext<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super Throwable, ? extends w<? extends T>> f88954b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f88955c;

    static final class OnErrorNextMaybeObserver<T> extends AtomicReference<b> implements t<T>, b {
        private static final long serialVersionUID = 2026620218879969836L;
        final boolean allowFatal;
        final t<? super T> downstream;
        final o<? super Throwable, ? extends w<? extends T>> resumeFunction;

        static final class a<T> implements t<T> {

            /* renamed from: a  reason: collision with root package name */
            final t<? super T> f88956a;

            /* renamed from: b  reason: collision with root package name */
            final AtomicReference<b> f88957b;

            a(t<? super T> tVar, AtomicReference<b> atomicReference) {
                this.f88956a = tVar;
                this.f88957b = atomicReference;
            }

            public void onComplete() {
                this.f88956a.onComplete();
            }

            public void onError(Throwable th2) {
                this.f88956a.onError(th2);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.setOnce(this.f88957b, bVar);
            }

            public void onSuccess(T t10) {
                this.f88956a.onSuccess(t10);
            }
        }

        OnErrorNextMaybeObserver(t<? super T> tVar, o<? super Throwable, ? extends w<? extends T>> oVar, boolean z10) {
            this.downstream = tVar;
            this.resumeFunction = oVar;
            this.allowFatal = z10;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((b) get());
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            if (this.allowFatal || (th2 instanceof Exception)) {
                try {
                    w wVar = (w) io.reactivex.internal.functions.a.g(this.resumeFunction.apply(th2), "The resumeFunction returned a null MaybeSource");
                    DisposableHelper.replace(this, (b) null);
                    wVar.a(new a(this.downstream, this));
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    this.downstream.onError(new CompositeException(th2, th3));
                }
            } else {
                this.downstream.onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.downstream.onSuccess(t10);
        }
    }

    public MaybeOnErrorNext(w<T> wVar, o<? super Throwable, ? extends w<? extends T>> oVar, boolean z10) {
        super(wVar);
        this.f88954b = oVar;
        this.f88955c = z10;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new OnErrorNextMaybeObserver(tVar, this.f88954b, this.f88955c));
    }
}
