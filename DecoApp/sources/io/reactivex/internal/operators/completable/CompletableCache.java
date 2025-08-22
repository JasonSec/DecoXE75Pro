package io.reactivex.internal.operators.completable;

import androidx.camera.view.o;
import io.reactivex.a;
import io.reactivex.d;
import io.reactivex.disposables.b;
import io.reactivex.g;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableCache extends a implements d {

    /* renamed from: e  reason: collision with root package name */
    static final InnerCompletableCache[] f88058e = new InnerCompletableCache[0];

    /* renamed from: f  reason: collision with root package name */
    static final InnerCompletableCache[] f88059f = new InnerCompletableCache[0];

    /* renamed from: a  reason: collision with root package name */
    final g f88060a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<InnerCompletableCache[]> f88061b = new AtomicReference<>(f88058e);

    /* renamed from: c  reason: collision with root package name */
    final AtomicBoolean f88062c = new AtomicBoolean();

    /* renamed from: d  reason: collision with root package name */
    Throwable f88063d;

    final class InnerCompletableCache extends AtomicBoolean implements b {
        private static final long serialVersionUID = 8943152917179642732L;
        final d downstream;

        InnerCompletableCache(d dVar) {
            this.downstream = dVar;
        }

        public void dispose() {
            if (compareAndSet(false, true)) {
                CompletableCache.this.m1(this);
            }
        }

        public boolean isDisposed() {
            return get();
        }
    }

    public CompletableCache(g gVar) {
        this.f88060a = gVar;
    }

    /* access modifiers changed from: protected */
    public void M0(d dVar) {
        InnerCompletableCache innerCompletableCache = new InnerCompletableCache(dVar);
        dVar.onSubscribe(innerCompletableCache);
        if (l1(innerCompletableCache)) {
            if (innerCompletableCache.isDisposed()) {
                m1(innerCompletableCache);
            }
            if (this.f88062c.compareAndSet(false, true)) {
                this.f88060a.e(this);
                return;
            }
            return;
        }
        Throwable th2 = this.f88063d;
        if (th2 != null) {
            dVar.onError(th2);
        } else {
            dVar.onComplete();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean l1(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        do {
            innerCompletableCacheArr = this.f88061b.get();
            if (innerCompletableCacheArr == f88059f) {
                return false;
            }
            int length = innerCompletableCacheArr.length;
            innerCompletableCacheArr2 = new InnerCompletableCache[(length + 1)];
            System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr2, 0, length);
            innerCompletableCacheArr2[length] = innerCompletableCache;
        } while (!o.a(this.f88061b, innerCompletableCacheArr, innerCompletableCacheArr2));
        return true;
    }

    /* access modifiers changed from: package-private */
    public void m1(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        do {
            innerCompletableCacheArr = this.f88061b.get();
            int length = innerCompletableCacheArr.length;
            if (length != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (innerCompletableCacheArr[i10] == innerCompletableCache) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        innerCompletableCacheArr2 = f88058e;
                    } else {
                        InnerCompletableCache[] innerCompletableCacheArr3 = new InnerCompletableCache[(length - 1)];
                        System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr3, 0, i10);
                        System.arraycopy(innerCompletableCacheArr, i10 + 1, innerCompletableCacheArr3, i10, (length - i10) - 1);
                        innerCompletableCacheArr2 = innerCompletableCacheArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f88061b, innerCompletableCacheArr, innerCompletableCacheArr2));
    }

    public void onComplete() {
        for (InnerCompletableCache innerCompletableCache : this.f88061b.getAndSet(f88059f)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.downstream.onComplete();
            }
        }
    }

    public void onError(Throwable th2) {
        this.f88063d = th2;
        for (InnerCompletableCache innerCompletableCache : this.f88061b.getAndSet(f88059f)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.downstream.onError(th2);
            }
        }
    }

    public void onSubscribe(b bVar) {
    }
}
