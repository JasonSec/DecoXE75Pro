package io.reactivex.internal.operators.single;

import androidx.camera.view.o;
import io.reactivex.disposables.b;
import io.reactivex.i0;
import io.reactivex.l0;
import io.reactivex.o0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleCache<T> extends i0<T> implements l0<T> {

    /* renamed from: f  reason: collision with root package name */
    static final CacheDisposable[] f89989f = new CacheDisposable[0];

    /* renamed from: g  reason: collision with root package name */
    static final CacheDisposable[] f89990g = new CacheDisposable[0];

    /* renamed from: a  reason: collision with root package name */
    final o0<? extends T> f89991a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicInteger f89992b = new AtomicInteger();

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<CacheDisposable<T>[]> f89993c = new AtomicReference<>(f89989f);

    /* renamed from: d  reason: collision with root package name */
    T f89994d;

    /* renamed from: e  reason: collision with root package name */
    Throwable f89995e;

    static final class CacheDisposable<T> extends AtomicBoolean implements b {
        private static final long serialVersionUID = 7514387411091976596L;
        final l0<? super T> downstream;
        final SingleCache<T> parent;

        CacheDisposable(l0<? super T> l0Var, SingleCache<T> singleCache) {
            this.downstream = l0Var;
            this.parent = singleCache;
        }

        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.O1(this);
            }
        }

        public boolean isDisposed() {
            return get();
        }
    }

    public SingleCache(o0<? extends T> o0Var) {
        this.f89991a = o0Var;
    }

    /* access modifiers changed from: package-private */
    public boolean N1(CacheDisposable<T> cacheDisposable) {
        CacheDisposable[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f89993c.get();
            if (cacheDisposableArr == f89990g) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[(length + 1)];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!o.a(this.f89993c, cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    /* access modifiers changed from: package-private */
    public void O1(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f89993c.get();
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
                        cacheDisposableArr2 = f89989f;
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
        } while (!o.a(this.f89993c, cacheDisposableArr, cacheDisposableArr2));
    }

    /* access modifiers changed from: protected */
    public void b1(l0<? super T> l0Var) {
        CacheDisposable cacheDisposable = new CacheDisposable(l0Var, this);
        l0Var.onSubscribe(cacheDisposable);
        if (N1(cacheDisposable)) {
            if (cacheDisposable.isDisposed()) {
                O1(cacheDisposable);
            }
            if (this.f89992b.getAndIncrement() == 0) {
                this.f89991a.a(this);
                return;
            }
            return;
        }
        Throwable th2 = this.f89995e;
        if (th2 != null) {
            l0Var.onError(th2);
        } else {
            l0Var.onSuccess(this.f89994d);
        }
    }

    public void onError(Throwable th2) {
        this.f89995e = th2;
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f89993c.getAndSet(f89990g)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onError(th2);
            }
        }
    }

    public void onSubscribe(b bVar) {
    }

    public void onSuccess(T t10) {
        this.f89994d = t10;
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f89993c.getAndSet(f89990g)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onSuccess(t10);
            }
        }
    }
}
