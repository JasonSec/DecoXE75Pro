package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import io.reactivex.j;
import io.reactivex.o;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class FlowableCache<T> extends a<T, T> implements o<T> {

    /* renamed from: l  reason: collision with root package name */
    static final CacheSubscription[] f88203l = new CacheSubscription[0];

    /* renamed from: m  reason: collision with root package name */
    static final CacheSubscription[] f88204m = new CacheSubscription[0];

    /* renamed from: c  reason: collision with root package name */
    final AtomicBoolean f88205c = new AtomicBoolean();

    /* renamed from: d  reason: collision with root package name */
    final int f88206d;

    /* renamed from: e  reason: collision with root package name */
    final AtomicReference<CacheSubscription<T>[]> f88207e;

    /* renamed from: f  reason: collision with root package name */
    volatile long f88208f;

    /* renamed from: g  reason: collision with root package name */
    final a<T> f88209g;

    /* renamed from: h  reason: collision with root package name */
    a<T> f88210h;

    /* renamed from: i  reason: collision with root package name */
    int f88211i;

    /* renamed from: j  reason: collision with root package name */
    Throwable f88212j;

    /* renamed from: k  reason: collision with root package name */
    volatile boolean f88213k;

    static final class CacheSubscription<T> extends AtomicInteger implements q {
        private static final long serialVersionUID = 6770240836423125754L;
        final p<? super T> downstream;
        long index;
        a<T> node;
        int offset;
        final FlowableCache<T> parent;
        final AtomicLong requested = new AtomicLong();

        CacheSubscription(p<? super T> pVar, FlowableCache<T> flowableCache) {
            this.downstream = pVar;
            this.parent = flowableCache;
            this.node = flowableCache.f88209g;
        }

        public void cancel() {
            if (this.requested.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.R8(this);
            }
        }

        public void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                b.b(this.requested, j10);
                this.parent.S8(this);
            }
        }
    }

    static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        final T[] f88214a;

        /* renamed from: b  reason: collision with root package name */
        volatile a<T> f88215b;

        a(int i10) {
            this.f88214a = new Object[i10];
        }
    }

    public FlowableCache(j<T> jVar, int i10) {
        super(jVar);
        this.f88206d = i10;
        a<T> aVar = new a<>(i10);
        this.f88209g = aVar;
        this.f88210h = aVar;
        this.f88207e = new AtomicReference<>(f88203l);
    }

    /* access modifiers changed from: package-private */
    public void N8(CacheSubscription<T> cacheSubscription) {
        CacheSubscription[] cacheSubscriptionArr;
        CacheSubscription[] cacheSubscriptionArr2;
        do {
            cacheSubscriptionArr = (CacheSubscription[]) this.f88207e.get();
            if (cacheSubscriptionArr != f88204m) {
                int length = cacheSubscriptionArr.length;
                cacheSubscriptionArr2 = new CacheSubscription[(length + 1)];
                System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr2, 0, length);
                cacheSubscriptionArr2[length] = cacheSubscription;
            } else {
                return;
            }
        } while (!androidx.camera.view.o.a(this.f88207e, cacheSubscriptionArr, cacheSubscriptionArr2));
    }

    /* access modifiers changed from: package-private */
    public long O8() {
        return this.f88208f;
    }

    /* access modifiers changed from: package-private */
    public boolean P8() {
        return ((CacheSubscription[]) this.f88207e.get()).length != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean Q8() {
        return this.f88205c.get();
    }

    /* access modifiers changed from: package-private */
    public void R8(CacheSubscription<T> cacheSubscription) {
        CacheSubscription<T>[] cacheSubscriptionArr;
        CacheSubscription[] cacheSubscriptionArr2;
        do {
            cacheSubscriptionArr = (CacheSubscription[]) this.f88207e.get();
            int length = cacheSubscriptionArr.length;
            if (length != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (cacheSubscriptionArr[i10] == cacheSubscription) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        cacheSubscriptionArr2 = f88203l;
                    } else {
                        CacheSubscription[] cacheSubscriptionArr3 = new CacheSubscription[(length - 1)];
                        System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr3, 0, i10);
                        System.arraycopy(cacheSubscriptionArr, i10 + 1, cacheSubscriptionArr3, i10, (length - i10) - 1);
                        cacheSubscriptionArr2 = cacheSubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!androidx.camera.view.o.a(this.f88207e, cacheSubscriptionArr, cacheSubscriptionArr2));
    }

    /* access modifiers changed from: package-private */
    public void S8(CacheSubscription<T> cacheSubscription) {
        CacheSubscription<T> cacheSubscription2 = cacheSubscription;
        if (cacheSubscription.getAndIncrement() == 0) {
            long j10 = cacheSubscription2.index;
            int i10 = cacheSubscription2.offset;
            a<T> aVar = cacheSubscription2.node;
            AtomicLong atomicLong = cacheSubscription2.requested;
            p<? super T> pVar = cacheSubscription2.downstream;
            int i11 = this.f88206d;
            int i12 = 1;
            while (true) {
                boolean z10 = this.f88213k;
                boolean z11 = this.f88208f == j10;
                if (!z10 || !z11) {
                    if (!z11) {
                        long j11 = atomicLong.get();
                        if (j11 == Long.MIN_VALUE) {
                            cacheSubscription2.node = null;
                            return;
                        } else if (j11 != j10) {
                            if (i10 == i11) {
                                aVar = aVar.f88215b;
                                i10 = 0;
                            }
                            pVar.onNext(aVar.f88214a[i10]);
                            i10++;
                            j10++;
                        }
                    }
                    cacheSubscription2.index = j10;
                    cacheSubscription2.offset = i10;
                    cacheSubscription2.node = aVar;
                    i12 = cacheSubscription2.addAndGet(-i12);
                    if (i12 == 0) {
                        return;
                    }
                } else {
                    cacheSubscription2.node = null;
                    Throwable th2 = this.f88212j;
                    if (th2 != null) {
                        pVar.onError(th2);
                        return;
                    } else {
                        pVar.onComplete();
                        return;
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        CacheSubscription cacheSubscription = new CacheSubscription(pVar, this);
        pVar.onSubscribe(cacheSubscription);
        N8(cacheSubscription);
        if (this.f88205c.get() || !this.f88205c.compareAndSet(false, true)) {
            S8(cacheSubscription);
        } else {
            this.f88548b.k6(this);
        }
    }

    public void onComplete() {
        this.f88213k = true;
        for (CacheSubscription S8 : (CacheSubscription[]) this.f88207e.getAndSet(f88204m)) {
            S8(S8);
        }
    }

    public void onError(Throwable th2) {
        if (this.f88213k) {
            io.reactivex.plugins.a.Y(th2);
            return;
        }
        this.f88212j = th2;
        this.f88213k = true;
        for (CacheSubscription S8 : (CacheSubscription[]) this.f88207e.getAndSet(f88204m)) {
            S8(S8);
        }
    }

    public void onNext(T t10) {
        int i10 = this.f88211i;
        if (i10 == this.f88206d) {
            a<T> aVar = new a<>(i10);
            aVar.f88214a[0] = t10;
            this.f88211i = 1;
            this.f88210h.f88215b = aVar;
            this.f88210h = aVar;
        } else {
            this.f88210h.f88214a[i10] = t10;
            this.f88211i = i10 + 1;
        }
        this.f88208f++;
        for (CacheSubscription S8 : (CacheSubscription[]) this.f88207e.get()) {
            S8(S8);
        }
    }

    public void onSubscribe(q qVar) {
        qVar.request(Long.MAX_VALUE);
    }
}
