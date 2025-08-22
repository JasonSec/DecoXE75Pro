package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.g;
import ol.r;

public final class v extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final g f88150a;

    /* renamed from: b  reason: collision with root package name */
    final r<? super Throwable> f88151b;

    final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        private final d f88152a;

        a(d dVar) {
            this.f88152a = dVar;
        }

        public void onComplete() {
            this.f88152a.onComplete();
        }

        public void onError(Throwable th2) {
            try {
                if (v.this.f88151b.test(th2)) {
                    this.f88152a.onComplete();
                } else {
                    this.f88152a.onError(th2);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f88152a.onError(new CompositeException(th2, th3));
            }
        }

        public void onSubscribe(b bVar) {
            this.f88152a.onSubscribe(bVar);
        }
    }

    public v(g gVar, r<? super Throwable> rVar) {
        this.f88150a = gVar;
        this.f88151b = rVar;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88150a.e(new a(dVar));
    }
}
