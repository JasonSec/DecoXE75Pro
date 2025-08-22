package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;
import ol.r;

public final class f0<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final r<? super Throwable> f89013b;

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89014a;

        /* renamed from: b  reason: collision with root package name */
        final r<? super Throwable> f89015b;

        /* renamed from: c  reason: collision with root package name */
        b f89016c;

        a(t<? super T> tVar, r<? super Throwable> rVar) {
            this.f89014a = tVar;
            this.f89015b = rVar;
        }

        public void dispose() {
            this.f89016c.dispose();
        }

        public boolean isDisposed() {
            return this.f89016c.isDisposed();
        }

        public void onComplete() {
            this.f89014a.onComplete();
        }

        public void onError(Throwable th2) {
            try {
                if (this.f89015b.test(th2)) {
                    this.f89014a.onComplete();
                } else {
                    this.f89014a.onError(th2);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f89014a.onError(new CompositeException(th2, th3));
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89016c, bVar)) {
                this.f89016c = bVar;
                this.f89014a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89014a.onSuccess(t10);
        }
    }

    public f0(w<T> wVar, r<? super Throwable> rVar) {
        super(wVar);
        this.f89013b = rVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new a(tVar, this.f89013b));
    }
}
