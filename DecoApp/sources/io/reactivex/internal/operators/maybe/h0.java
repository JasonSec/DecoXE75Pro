package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.t;
import io.reactivex.w;
import ol.g;

public final class h0<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final g<? super b> f89029b;

    /* renamed from: c  reason: collision with root package name */
    final g<? super T> f89030c;

    /* renamed from: d  reason: collision with root package name */
    final g<? super Throwable> f89031d;

    /* renamed from: e  reason: collision with root package name */
    final ol.a f89032e;

    /* renamed from: f  reason: collision with root package name */
    final ol.a f89033f;

    /* renamed from: g  reason: collision with root package name */
    final ol.a f89034g;

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89035a;

        /* renamed from: b  reason: collision with root package name */
        final h0<T> f89036b;

        /* renamed from: c  reason: collision with root package name */
        b f89037c;

        a(t<? super T> tVar, h0<T> h0Var) {
            this.f89035a = tVar;
            this.f89036b = h0Var;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            try {
                this.f89036b.f89033f.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
        }

        /* access modifiers changed from: package-private */
        public void b(Throwable th2) {
            try {
                this.f89036b.f89031d.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f89037c = DisposableHelper.DISPOSED;
            this.f89035a.onError(th2);
            a();
        }

        public void dispose() {
            try {
                this.f89036b.f89034g.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
            this.f89037c.dispose();
            this.f89037c = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89037c.isDisposed();
        }

        public void onComplete() {
            b bVar = this.f89037c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar != disposableHelper) {
                try {
                    this.f89036b.f89032e.run();
                    this.f89037c = disposableHelper;
                    this.f89035a.onComplete();
                    a();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    b(th2);
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f89037c == DisposableHelper.DISPOSED) {
                io.reactivex.plugins.a.Y(th2);
            } else {
                b(th2);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89037c, bVar)) {
                try {
                    this.f89036b.f89029b.accept(bVar);
                    this.f89037c = bVar;
                    this.f89035a.onSubscribe(this);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    bVar.dispose();
                    this.f89037c = DisposableHelper.DISPOSED;
                    EmptyDisposable.error(th2, (t<?>) this.f89035a);
                }
            }
        }

        public void onSuccess(T t10) {
            b bVar = this.f89037c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar != disposableHelper) {
                try {
                    this.f89036b.f89030c.accept(t10);
                    this.f89037c = disposableHelper;
                    this.f89035a.onSuccess(t10);
                    a();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    b(th2);
                }
            }
        }
    }

    public h0(w<T> wVar, g<? super b> gVar, g<? super T> gVar2, g<? super Throwable> gVar3, ol.a aVar, ol.a aVar2, ol.a aVar3) {
        super(wVar);
        this.f89029b = gVar;
        this.f89030c = gVar2;
        this.f89031d = gVar3;
        this.f89032e = aVar;
        this.f89033f = aVar2;
        this.f89034g = aVar3;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new a(tVar, this));
    }
}
