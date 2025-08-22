package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;
import ol.o;

public final class g0<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final o<? super Throwable, ? extends T> f89021b;

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89022a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super Throwable, ? extends T> f89023b;

        /* renamed from: c  reason: collision with root package name */
        b f89024c;

        a(t<? super T> tVar, o<? super Throwable, ? extends T> oVar) {
            this.f89022a = tVar;
            this.f89023b = oVar;
        }

        public void dispose() {
            this.f89024c.dispose();
        }

        public boolean isDisposed() {
            return this.f89024c.isDisposed();
        }

        public void onComplete() {
            this.f89022a.onComplete();
        }

        public void onError(Throwable th2) {
            try {
                this.f89022a.onSuccess(io.reactivex.internal.functions.a.g(this.f89023b.apply(th2), "The valueSupplier returned a null value"));
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f89022a.onError(new CompositeException(th2, th3));
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89024c, bVar)) {
                this.f89024c = bVar;
                this.f89022a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89022a.onSuccess(t10);
        }
    }

    public g0(w<T> wVar, o<? super Throwable, ? extends T> oVar) {
        super(wVar);
        this.f89021b = oVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new a(tVar, this.f89021b));
    }
}
