package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.g;

public final class e extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final g f88119a;

    /* renamed from: b  reason: collision with root package name */
    final ol.g<? super Throwable> f88120b;

    final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        private final d f88121a;

        a(d dVar) {
            this.f88121a = dVar;
        }

        public void onComplete() {
            try {
                e.this.f88120b.accept(null);
                this.f88121a.onComplete();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f88121a.onError(th2);
            }
        }

        public void onError(Throwable th2) {
            try {
                e.this.f88120b.accept(th2);
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f88121a.onError(th2);
        }

        public void onSubscribe(b bVar) {
            this.f88121a.onSubscribe(bVar);
        }
    }

    public e(g gVar, ol.g<? super Throwable> gVar2) {
        this.f88119a = gVar;
        this.f88120b = gVar2;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88119a.e(new a(dVar));
    }
}
