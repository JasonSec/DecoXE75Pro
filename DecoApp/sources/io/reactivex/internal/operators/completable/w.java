package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.g;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

public final class w extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final g f88154a;

    /* renamed from: b  reason: collision with root package name */
    final ol.g<? super b> f88155b;

    /* renamed from: c  reason: collision with root package name */
    final ol.g<? super Throwable> f88156c;

    /* renamed from: d  reason: collision with root package name */
    final ol.a f88157d;

    /* renamed from: e  reason: collision with root package name */
    final ol.a f88158e;

    /* renamed from: f  reason: collision with root package name */
    final ol.a f88159f;

    /* renamed from: g  reason: collision with root package name */
    final ol.a f88160g;

    final class a implements d, b {

        /* renamed from: a  reason: collision with root package name */
        final d f88161a;

        /* renamed from: b  reason: collision with root package name */
        b f88162b;

        a(d dVar) {
            this.f88161a = dVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            try {
                w.this.f88159f.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
        }

        public void dispose() {
            try {
                w.this.f88160g.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.plugins.a.Y(th2);
            }
            this.f88162b.dispose();
        }

        public boolean isDisposed() {
            return this.f88162b.isDisposed();
        }

        public void onComplete() {
            if (this.f88162b != DisposableHelper.DISPOSED) {
                try {
                    w.this.f88157d.run();
                    w.this.f88158e.run();
                    this.f88161a.onComplete();
                    a();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f88161a.onError(th2);
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f88162b == DisposableHelper.DISPOSED) {
                io.reactivex.plugins.a.Y(th2);
                return;
            }
            try {
                w.this.f88156c.accept(th2);
                w.this.f88158e.run();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f88161a.onError(th2);
            a();
        }

        public void onSubscribe(b bVar) {
            try {
                w.this.f88155b.accept(bVar);
                if (DisposableHelper.validate(this.f88162b, bVar)) {
                    this.f88162b = bVar;
                    this.f88161a.onSubscribe(this);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                bVar.dispose();
                this.f88162b = DisposableHelper.DISPOSED;
                EmptyDisposable.error(th2, this.f88161a);
            }
        }
    }

    public w(g gVar, ol.g<? super b> gVar2, ol.g<? super Throwable> gVar3, ol.a aVar, ol.a aVar2, ol.a aVar3, ol.a aVar4) {
        this.f88154a = gVar;
        this.f88155b = gVar2;
        this.f88156c = gVar3;
        this.f88157d = aVar;
        this.f88158e = aVar2;
        this.f88159f = aVar3;
        this.f88160g = aVar4;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        this.f88154a.e(new a(dVar));
    }
}
