package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicBoolean;

public final class b<T> extends q<T> {

    /* renamed from: a  reason: collision with root package name */
    private final w<? extends T>[] f88989a;

    /* renamed from: b  reason: collision with root package name */
    private final Iterable<? extends w<? extends T>> f88990b;

    static final class a<T> implements t<T> {

        /* renamed from: a  reason: collision with root package name */
        final t<? super T> f88991a;

        /* renamed from: b  reason: collision with root package name */
        final AtomicBoolean f88992b;

        /* renamed from: c  reason: collision with root package name */
        final io.reactivex.disposables.a f88993c;

        /* renamed from: d  reason: collision with root package name */
        io.reactivex.disposables.b f88994d;

        a(t<? super T> tVar, io.reactivex.disposables.a aVar, AtomicBoolean atomicBoolean) {
            this.f88991a = tVar;
            this.f88993c = aVar;
            this.f88992b = atomicBoolean;
        }

        public void onComplete() {
            if (this.f88992b.compareAndSet(false, true)) {
                this.f88993c.c(this.f88994d);
                this.f88993c.dispose();
                this.f88991a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f88992b.compareAndSet(false, true)) {
                this.f88993c.c(this.f88994d);
                this.f88993c.dispose();
                this.f88991a.onError(th2);
                return;
            }
            io.reactivex.plugins.a.Y(th2);
        }

        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.f88994d = bVar;
            this.f88993c.b(bVar);
        }

        public void onSuccess(T t10) {
            if (this.f88992b.compareAndSet(false, true)) {
                this.f88993c.c(this.f88994d);
                this.f88993c.dispose();
                this.f88991a.onSuccess(t10);
            }
        }
    }

    public b(w<? extends T>[] wVarArr, Iterable<? extends w<? extends T>> iterable) {
        this.f88989a = wVarArr;
        this.f88990b = iterable;
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        int i10;
        w<? extends T>[] wVarArr = this.f88989a;
        if (wVarArr == null) {
            wVarArr = new w[8];
            try {
                i10 = 0;
                for (w<? extends T> wVar : this.f88990b) {
                    if (wVar == null) {
                        EmptyDisposable.error((Throwable) new NullPointerException("One of the sources is null"), (t<?>) tVar);
                        return;
                    }
                    if (i10 == wVarArr.length) {
                        w<? extends T>[] wVarArr2 = new w[((i10 >> 2) + i10)];
                        System.arraycopy(wVarArr, 0, wVarArr2, 0, i10);
                        wVarArr = wVarArr2;
                    }
                    int i11 = i10 + 1;
                    wVarArr[i10] = wVar;
                    i10 = i11;
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                EmptyDisposable.error(th2, (t<?>) tVar);
                return;
            }
        } else {
            i10 = wVarArr.length;
        }
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        tVar.onSubscribe(aVar);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        int i12 = 0;
        while (i12 < i10) {
            w<? extends T> wVar2 = wVarArr[i12];
            if (!aVar.isDisposed()) {
                if (wVar2 == null) {
                    aVar.dispose();
                    NullPointerException nullPointerException = new NullPointerException("One of the MaybeSources is null");
                    if (atomicBoolean.compareAndSet(false, true)) {
                        tVar.onError(nullPointerException);
                        return;
                    } else {
                        io.reactivex.plugins.a.Y(nullPointerException);
                        return;
                    }
                } else {
                    wVar2.a(new a(tVar, aVar, atomicBoolean));
                    i12++;
                }
            } else {
                return;
            }
        }
        if (i10 == 0) {
            tVar.onComplete();
        }
    }
}
