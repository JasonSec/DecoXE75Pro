package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.h0;
import io.reactivex.internal.disposables.DisposableHelper;

public final class d extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final g f88113a;

    /* renamed from: b  reason: collision with root package name */
    final h0 f88114b;

    static final class a implements io.reactivex.d, b, Runnable {

        /* renamed from: a  reason: collision with root package name */
        final io.reactivex.d f88115a;

        /* renamed from: b  reason: collision with root package name */
        final h0 f88116b;

        /* renamed from: c  reason: collision with root package name */
        b f88117c;

        /* renamed from: d  reason: collision with root package name */
        volatile boolean f88118d;

        a(io.reactivex.d dVar, h0 h0Var) {
            this.f88115a = dVar;
            this.f88116b = h0Var;
        }

        public void dispose() {
            this.f88118d = true;
            this.f88116b.scheduleDirect(this);
        }

        public boolean isDisposed() {
            return this.f88118d;
        }

        public void onComplete() {
            if (!this.f88118d) {
                this.f88115a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88118d) {
                io.reactivex.plugins.a.Y(th2);
            } else {
                this.f88115a.onError(th2);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.f88117c, bVar)) {
                this.f88117c = bVar;
                this.f88115a.onSubscribe(this);
            }
        }

        public void run() {
            this.f88117c.dispose();
            this.f88117c = DisposableHelper.DISPOSED;
        }
    }

    public d(g gVar, h0 h0Var) {
        this.f88113a = gVar;
        this.f88114b = h0Var;
    }

    /* access modifiers changed from: protected */
    public void M0(io.reactivex.d dVar) {
        this.f88113a.e(new a(dVar, this.f88114b));
    }
}
