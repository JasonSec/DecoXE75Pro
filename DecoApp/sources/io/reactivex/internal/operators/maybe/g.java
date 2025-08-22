package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.w;

public final class g<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final ol.g<? super T> f89017b;

    static final class a<T> implements t<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f89018a;

        /* renamed from: b  reason: collision with root package name */
        final ol.g<? super T> f89019b;

        /* renamed from: c  reason: collision with root package name */
        b f89020c;

        a(t<? super T> tVar, ol.g<? super T> gVar) {
            this.f89018a = tVar;
            this.f89019b = gVar;
        }

        public void dispose() {
            this.f89020c.dispose();
        }

        public boolean isDisposed() {
            return this.f89020c.isDisposed();
        }

        public void onComplete() {
            this.f89018a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f89018a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f89020c, bVar)) {
                this.f89020c = bVar;
                this.f89018a.onSubscribe(this);
            }
        }

        public void onSuccess(T t10) {
            this.f89018a.onSuccess(t10);
            try {
                this.f89019b.accept(t10);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
        }
    }

    public g(w<T> wVar, ol.g<? super T> gVar) {
        super(wVar);
        this.f89017b = gVar;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        this.f88987a.a(new a(tVar, this.f89017b));
    }
}
