package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;

public final class p extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final g f88137a;

    static final class a implements d, b {

        /* renamed from: a  reason: collision with root package name */
        final d f88138a;

        /* renamed from: b  reason: collision with root package name */
        b f88139b;

        a(d dVar) {
            this.f88138a = dVar;
        }

        public void dispose() {
            this.f88139b.dispose();
            this.f88139b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f88139b.isDisposed();
        }

        public void onComplete() {
            this.f88138a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f88138a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f88139b, bVar)) {
                this.f88139b = bVar;
                this.f88138a.onSubscribe(this);
            }
        }
    }

    public p(g gVar) {
        this.f88137a = gVar;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88137a.e(new a(dVar));
    }
}
