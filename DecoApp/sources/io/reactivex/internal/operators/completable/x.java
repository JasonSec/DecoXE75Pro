package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.g;
import io.reactivex.h0;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

public final class x extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final g f88164a;

    /* renamed from: b  reason: collision with root package name */
    final long f88165b;

    /* renamed from: c  reason: collision with root package name */
    final TimeUnit f88166c;

    /* renamed from: d  reason: collision with root package name */
    final h0 f88167d;

    /* renamed from: e  reason: collision with root package name */
    final g f88168e;

    final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicBoolean f88169a;

        /* renamed from: b  reason: collision with root package name */
        final io.reactivex.disposables.a f88170b;

        /* renamed from: c  reason: collision with root package name */
        final d f88171c;

        /* renamed from: io.reactivex.internal.operators.completable.x$a$a  reason: collision with other inner class name */
        final class C0547a implements d {
            C0547a() {
            }

            public void onComplete() {
                a.this.f88170b.dispose();
                a.this.f88171c.onComplete();
            }

            public void onError(Throwable th2) {
                a.this.f88170b.dispose();
                a.this.f88171c.onError(th2);
            }

            public void onSubscribe(io.reactivex.disposables.b bVar) {
                a.this.f88170b.b(bVar);
            }
        }

        a(AtomicBoolean atomicBoolean, io.reactivex.disposables.a aVar, d dVar) {
            this.f88169a = atomicBoolean;
            this.f88170b = aVar;
            this.f88171c = dVar;
        }

        public void run() {
            if (this.f88169a.compareAndSet(false, true)) {
                this.f88170b.e();
                g gVar = x.this.f88168e;
                if (gVar == null) {
                    d dVar = this.f88171c;
                    x xVar = x.this;
                    dVar.onError(new TimeoutException(ExceptionHelper.e(xVar.f88165b, xVar.f88166c)));
                    return;
                }
                gVar.e(new C0547a());
            }
        }
    }

    static final class b implements d {

        /* renamed from: a  reason: collision with root package name */
        private final io.reactivex.disposables.a f88174a;

        /* renamed from: b  reason: collision with root package name */
        private final AtomicBoolean f88175b;

        /* renamed from: c  reason: collision with root package name */
        private final d f88176c;

        b(io.reactivex.disposables.a aVar, AtomicBoolean atomicBoolean, d dVar) {
            this.f88174a = aVar;
            this.f88175b = atomicBoolean;
            this.f88176c = dVar;
        }

        public void onComplete() {
            if (this.f88175b.compareAndSet(false, true)) {
                this.f88174a.dispose();
                this.f88176c.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88175b.compareAndSet(false, true)) {
                this.f88174a.dispose();
                this.f88176c.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f88174a.b(bVar);
        }
    }

    public x(g gVar, long j10, TimeUnit timeUnit, h0 h0Var, g gVar2) {
        this.f88164a = gVar;
        this.f88165b = j10;
        this.f88166c = timeUnit;
        this.f88167d = h0Var;
        this.f88168e = gVar2;
    }

    public void M0(d dVar) {
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        dVar.onSubscribe(aVar);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        aVar.b(this.f88167d.scheduleDirect(new a(atomicBoolean, aVar, dVar), this.f88165b, this.f88166c));
        this.f88164a.e(new b(aVar, atomicBoolean, dVar));
    }
}
