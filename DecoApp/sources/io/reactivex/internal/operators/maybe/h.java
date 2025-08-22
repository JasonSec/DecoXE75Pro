package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;
import ol.b;

public final class h<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final b<? super T, ? super Throwable> f89025b;

    static final class a<T> implements t<T>, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89026a;

        /* renamed from: b  reason: collision with root package name */
        final b<? super T, ? super Throwable> f89027b;

        /* renamed from: c  reason: collision with root package name */
        io.reactivex.disposables.b f89028c;

        a(t<? super T> tVar, b<? super T, ? super Throwable> bVar) {
            this.f89026a = tVar;
            this.f89027b = bVar;
        }

        public void dispose() {
            this.f89028c.dispose();
            this.f89028c = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f89028c.isDisposed();
        }

        public void onComplete() {
            this.f89028c = DisposableHelper.DISPOSED;
            try {
                this.f89027b.accept(null, null);
                this.f89026a.onComplete();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89026a.onError(th2);
            }
        }

        public void onError(Throwable th2) {
            this.f89028c = DisposableHelper.DISPOSED;
            try {
                this.f89027b.accept(null, th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f89026a.onError(th2);
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f89028c, bVar)) {
                this.f89028c = bVar;
                this.f89026a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89028c = DisposableHelper.DISPOSED;
            try {
                this.f89027b.accept(t10, null);
                this.f89026a.onSuccess(t10);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f89026a.onError(th2);
            }
        }
    }

    public h(w<T> wVar, b<? super T, ? super Throwable> bVar) {
        super(wVar);
        this.f89025b = bVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new a(tVar, this.f89025b));
    }
}
