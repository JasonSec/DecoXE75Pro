package io.reactivex.internal.operators.maybe;

import androidx.camera.view.o;
import io.reactivex.disposables.b;
import io.reactivex.q;
import io.reactivex.t;
import io.reactivex.w;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeCache<T> extends q<T> implements t<T> {

    /* renamed from: e  reason: collision with root package name */
    static final CacheDisposable[] f88900e = new CacheDisposable[0];

    /* renamed from: f  reason: collision with root package name */
    static final CacheDisposable[] f88901f = new CacheDisposable[0];

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<w<T>> f88902a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<CacheDisposable<T>[]> f88903b = new AtomicReference<>(f88900e);

    /* renamed from: c  reason: collision with root package name */
    T f88904c;

    /* renamed from: d  reason: collision with root package name */
    Throwable f88905d;

    static final class CacheDisposable<T> extends AtomicReference<MaybeCache<T>> implements b {
        private static final long serialVersionUID = -5791853038359966195L;
        final t<? super T> downstream;

        CacheDisposable(t<? super T> tVar, MaybeCache<T> maybeCache) {
            super(maybeCache);
            this.downstream = tVar;
        }

        public void dispose() {
            MaybeCache maybeCache = (MaybeCache) getAndSet((Object) null);
            if (maybeCache != null) {
                maybeCache.h2(this);
            }
        }

        public boolean isDisposed() {
            return get() == null;
        }
    }

    public MaybeCache(w<T> wVar) {
        this.f88902a = new AtomicReference<>(wVar);
    }

    /* access modifiers changed from: package-private */
    public boolean g2(CacheDisposable<T> cacheDisposable) {
        CacheDisposable[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f88903b.get();
            if (cacheDisposableArr == f88901f) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[(length + 1)];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!o.a(this.f88903b, cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    /* access modifiers changed from: package-private */
    public void h2(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f88903b.get();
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
                        cacheDisposableArr2 = f88900e;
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
        } while (!o.a(this.f88903b, cacheDisposableArr, cacheDisposableArr2));
    }

    public void onComplete() {
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f88903b.getAndSet(f88901f)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onComplete();
            }
        }
    }

    public void onError(Throwable th2) {
        this.f88905d = th2;
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f88903b.getAndSet(f88901f)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onError(th2);
            }
        }
    }

    public void onSubscribe(b bVar) {
    }

    public void onSuccess(T t10) {
        this.f88904c = t10;
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f88903b.getAndSet(f88901f)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onSuccess(t10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void s1(t<? super T> tVar) {
        CacheDisposable cacheDisposable = new CacheDisposable(tVar, this);
        tVar.onSubscribe(cacheDisposable);
        if (g2(cacheDisposable)) {
            if (cacheDisposable.isDisposed()) {
                h2(cacheDisposable);
                return;
            }
            w andSet = this.f88902a.getAndSet((Object) null);
            if (andSet != null) {
                andSet.a(this);
            }
        } else if (!cacheDisposable.isDisposed()) {
            Throwable th2 = this.f88905d;
            if (th2 != null) {
                tVar.onError(th2);
                return;
            }
            T t10 = this.f88904c;
            if (t10 != null) {
                tVar.onSuccess(t10);
            } else {
                tVar.onComplete();
            }
        }
    }
}
