package io.reactivex.internal.operators.completable;

import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;

public final class s extends io.reactivex.a {

    /* renamed from: a  reason: collision with root package name */
    final g[] f88143a;

    static final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        final d f88144a;

        /* renamed from: b  reason: collision with root package name */
        final io.reactivex.disposables.a f88145b;

        /* renamed from: c  reason: collision with root package name */
        final AtomicThrowable f88146c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicInteger f88147d;

        a(d dVar, io.reactivex.disposables.a aVar, AtomicThrowable atomicThrowable, AtomicInteger atomicInteger) {
            this.f88144a = dVar;
            this.f88145b = aVar;
            this.f88146c = atomicThrowable;
            this.f88147d = atomicInteger;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (this.f88147d.decrementAndGet() == 0) {
                Throwable terminate = this.f88146c.terminate();
                if (terminate == null) {
                    this.f88144a.onComplete();
                } else {
                    this.f88144a.onError(terminate);
                }
            }
        }

        public void onComplete() {
            a();
        }

        public void onError(Throwable th2) {
            if (this.f88146c.addThrowable(th2)) {
                a();
            } else {
                io.reactivex.plugins.a.Y(th2);
            }
        }

        public void onSubscribe(b bVar) {
            this.f88145b.b(bVar);
        }
    }

    public s(g[] gVarArr) {
        this.f88143a = gVarArr;
    }

    public void M0(d dVar) {
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        AtomicInteger atomicInteger = new AtomicInteger(this.f88143a.length + 1);
        AtomicThrowable atomicThrowable = new AtomicThrowable();
        dVar.onSubscribe(aVar);
        g[] gVarArr = this.f88143a;
        int length = gVarArr.length;
        int i10 = 0;
        while (i10 < length) {
            g gVar = gVarArr[i10];
            if (!aVar.isDisposed()) {
                if (gVar == null) {
                    atomicThrowable.addThrowable(new NullPointerException("A completable source is null"));
                    atomicInteger.decrementAndGet();
                } else {
                    gVar.e(new a(dVar, aVar, atomicThrowable, atomicInteger));
                }
                i10++;
            } else {
                return;
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            Throwable terminate = atomicThrowable.terminate();
            if (terminate == null) {
                dVar.onComplete();
            } else {
                dVar.onError(terminate);
            }
        }
    }
}
