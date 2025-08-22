package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class a extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    private final g[] f88098a;

    /* renamed from: b  reason: collision with root package name */
    private final Iterable<? extends g> f88099b;

    /* renamed from: io.reactivex.internal.operators.completable.a$a  reason: collision with other inner class name */
    static final class C0546a implements d {

        /* renamed from: a  reason: collision with root package name */
        final AtomicBoolean f88100a;

        /* renamed from: b  reason: collision with root package name */
        final io.reactivex.disposables.a f88101b;

        /* renamed from: c  reason: collision with root package name */
        final d f88102c;

        /* renamed from: d  reason: collision with root package name */
        b f88103d;

        C0546a(AtomicBoolean atomicBoolean, io.reactivex.disposables.a aVar, d dVar) {
            this.f88100a = atomicBoolean;
            this.f88101b = aVar;
            this.f88102c = dVar;
        }

        public void onComplete() {
            if (this.f88100a.compareAndSet(false, true)) {
                this.f88101b.c(this.f88103d);
                this.f88101b.dispose();
                this.f88102c.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88100a.compareAndSet(false, true)) {
                this.f88101b.c(this.f88103d);
                this.f88101b.dispose();
                this.f88102c.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onSubscribe(b bVar) {
            this.f88103d = bVar;
            this.f88101b.b(bVar);
        }
    }

    public a(g[] gVarArr, Iterable<? extends g> iterable) {
        this.f88098a = gVarArr;
        this.f88099b = iterable;
    }

    public void M0(d dVar) {
        int i10;
        g[] gVarArr = this.f88098a;
        if (gVarArr == null) {
            gVarArr = new g[8];
            try {
                i10 = 0;
                for (g gVar : this.f88099b) {
                    if (gVar == null) {
                        EmptyDisposable.error((Throwable) new NullPointerException("One of the sources is null"), dVar);
                        return;
                    }
                    if (i10 == gVarArr.length) {
                        g[] gVarArr2 = new g[((i10 >> 2) + i10)];
                        System.arraycopy(gVarArr, 0, gVarArr2, 0, i10);
                        gVarArr = gVarArr2;
                    }
                    int i11 = i10 + 1;
                    gVarArr[i10] = gVar;
                    i10 = i11;
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                EmptyDisposable.error(th2, dVar);
                return;
            }
        } else {
            i10 = gVarArr.length;
        }
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        dVar.onSubscribe(aVar);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        int i12 = 0;
        while (i12 < i10) {
            g gVar2 = gVarArr[i12];
            if (!aVar.isDisposed()) {
                if (gVar2 == null) {
                    NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                    if (atomicBoolean.compareAndSet(false, true)) {
                        aVar.dispose();
                        dVar.onError(nullPointerException);
                        return;
                    }
                    io.reactivex.plugins.a.Y(nullPointerException);
                    return;
                }
                gVar2.e(new C0546a(atomicBoolean, aVar, dVar));
                i12++;
            } else {
                return;
            }
        }
        if (i10 == 0) {
            dVar.onComplete();
        }
    }
}
