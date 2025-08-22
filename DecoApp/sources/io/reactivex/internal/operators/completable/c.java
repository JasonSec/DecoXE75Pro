package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;

public final class c extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final g f88110a;

    static final class a implements d, b {

        /* renamed from: a  reason: collision with root package name */
        d f88111a;

        /* renamed from: b  reason: collision with root package name */
        b f88112b;

        a(d dVar) {
            this.f88111a = dVar;
        }

        public void dispose() {
            this.f88111a = null;
            this.f88112b.dispose();
            this.f88112b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f88112b.isDisposed();
        }

        public void onComplete() {
            this.f88112b = DisposableHelper.DISPOSED;
            d dVar = this.f88111a;
            if (dVar != null) {
                this.f88111a = null;
                dVar.onComplete();
            }
        }

        public void onError(Throwable th2) {
            this.f88112b = DisposableHelper.DISPOSED;
            d dVar = this.f88111a;
            if (dVar != null) {
                this.f88111a = null;
                dVar.onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f88112b, bVar)) {
                this.f88112b = bVar;
                this.f88111a.onSubscribe(this);
            }
        }
    }

    public c(g gVar) {
        this.f88110a = gVar;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88110a.e(new a(dVar));
    }
}
