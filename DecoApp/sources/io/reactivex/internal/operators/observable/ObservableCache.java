package io.reactivex.internal.operators.observable;

import androidx.camera.view.o;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableCache<T> extends a<T, T> implements g0<T> {

    /* renamed from: k  reason: collision with root package name */
    static final CacheDisposable[] f89199k = new CacheDisposable[0];

    /* renamed from: l  reason: collision with root package name */
    static final CacheDisposable[] f89200l = new CacheDisposable[0];

    /* renamed from: b  reason: collision with root package name */
    final AtomicBoolean f89201b = new AtomicBoolean();

    /* renamed from: c  reason: collision with root package name */
    final int f89202c;

    /* renamed from: d  reason: collision with root package name */
    final AtomicReference<CacheDisposable<T>[]> f89203d;

    /* renamed from: e  reason: collision with root package name */
    volatile long f89204e;

    /* renamed from: f  reason: collision with root package name */
    final a<T> f89205f;

    /* renamed from: g  reason: collision with root package name */
    a<T> f89206g;

    /* renamed from: h  reason: collision with root package name */
    int f89207h;

    /* renamed from: i  reason: collision with root package name */
    Throwable f89208i;

    /* renamed from: j  reason: collision with root package name */
    volatile boolean f89209j;

    static final class CacheDisposable<T> extends AtomicInteger implements b {
        private static final long serialVersionUID = 6770240836423125754L;
        volatile boolean disposed;
        final g0<? super T> downstream;
        long index;
        a<T> node;
        int offset;
        final ObservableCache<T> parent;

        CacheDisposable(g0<? super T> g0Var, ObservableCache<T> observableCache) {
            this.downstream = g0Var;
            this.parent = observableCache;
            this.node = observableCache.f89205f;
        }

        public void dispose() {
            if (!this.disposed) {
                this.disposed = true;
                this.parent.j(this);
            }
        }

        public boolean isDisposed() {
            return this.disposed;
        }
    }

    static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        final T[] f89210a;

        /* renamed from: b  reason: collision with root package name */
        volatile a<T> f89211b;

        a(int i10) {
            this.f89210a = new Object[i10];
        }
    }

    public ObservableCache(z<T> zVar, int i10) {
        super(zVar);
        this.f89202c = i10;
        a<T> aVar = new a<>(i10);
        this.f89205f = aVar;
        this.f89206g = aVar;
        this.f89203d = new AtomicReference<>(f89199k);
    }

    /* access modifiers changed from: package-private */
    public void f(CacheDisposable<T> cacheDisposable) {
        CacheDisposable[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f89203d.get();
            if (cacheDisposableArr != f89200l) {
                int length = cacheDisposableArr.length;
                cacheDisposableArr2 = new CacheDisposable[(length + 1)];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
                cacheDisposableArr2[length] = cacheDisposable;
            } else {
                return;
            }
        } while (!o.a(this.f89203d, cacheDisposableArr, cacheDisposableArr2));
    }

    /* access modifiers changed from: package-private */
    public long g() {
        return this.f89204e;
    }

    /* access modifiers changed from: package-private */
    public boolean h() {
        return ((CacheDisposable[]) this.f89203d.get()).length != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean i() {
        return this.f89201b.get();
    }

    /* access modifiers changed from: package-private */
    public void j(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f89203d.get();
            int length = cacheDisposableArr.length;
            if (length != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (cacheDisposableArr[i10] == cacheDisposable) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        cacheDisposableArr2 = f89199k;
                    } else {
                        CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[(length - 1)];
                        System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i10);
                        System.arraycopy(cacheDisposableArr, i10 + 1, cacheDisposableArr3, i10, (length - i10) - 1);
                        cacheDisposableArr2 = cacheDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!o.a(this.f89203d, cacheDisposableArr, cacheDisposableArr2));
    }

    /* access modifiers changed from: package-private */
    public void k(CacheDisposable<T> cacheDisposable) {
        if (cacheDisposable.getAndIncrement() == 0) {
            long j10 = cacheDisposable.index;
            int i10 = cacheDisposable.offset;
            a<T> aVar = cacheDisposable.node;
            g0<? super T> g0Var = cacheDisposable.downstream;
            int i11 = this.f89202c;
            int i12 = 1;
            while (!cacheDisposable.disposed) {
                boolean z10 = this.f89209j;
                boolean z11 = this.f89204e == j10;
                if (z10 && z11) {
                    cacheDisposable.node = null;
                    Throwable th2 = this.f89208i;
                    if (th2 != null) {
                        g0Var.onError(th2);
                        return;
                    } else {
                        g0Var.onComplete();
                        return;
                    }
                } else if (!z11) {
                    if (i10 == i11) {
                        aVar = aVar.f89211b;
                        i10 = 0;
                    }
                    g0Var.onNext(aVar.f89210a[i10]);
                    i10++;
                    j10++;
                } else {
                    cacheDisposable.index = j10;
                    cacheDisposable.offset = i10;
                    cacheDisposable.node = aVar;
                    i12 = cacheDisposable.addAndGet(-i12);
                    if (i12 == 0) {
                        return;
                    }
                }
            }
            cacheDisposable.node = null;
        }
    }

    public void onComplete() {
        this.f89209j = true;
        for (CacheDisposable k10 : (CacheDisposable[]) this.f89203d.getAndSet(f89200l)) {
            k(k10);
        }
    }

    public void onError(Throwable th2) {
        this.f89208i = th2;
        this.f89209j = true;
        for (CacheDisposable k10 : (CacheDisposable[]) this.f89203d.getAndSet(f89200l)) {
            k(k10);
        }
    }

    public void onNext(T t10) {
        int i10 = this.f89207h;
        if (i10 == this.f89202c) {
            a<T> aVar = new a<>(i10);
            aVar.f89210a[0] = t10;
            this.f89207h = 1;
            this.f89206g.f89211b = aVar;
            this.f89206g = aVar;
        } else {
            this.f89206g.f89210a[i10] = t10;
            this.f89207h = i10 + 1;
        }
        this.f89204e++;
        for (CacheDisposable k10 : (CacheDisposable[]) this.f89203d.get()) {
            k(k10);
        }
    }

    public void onSubscribe(b bVar) {
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        CacheDisposable cacheDisposable = new CacheDisposable(g0Var, this);
        g0Var.onSubscribe(cacheDisposable);
        f(cacheDisposable);
        if (this.f89201b.get() || !this.f89201b.compareAndSet(false, true)) {
            k(cacheDisposable);
        } else {
            this.f89489a.subscribe(this);
        }
    }
}
