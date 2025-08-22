package io.reactivex.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.a;
import io.reactivex.o;
import org.reactivestreams.p;
import org.reactivestreams.q;

public final class e<T> implements o<T>, q {

    /* renamed from: g  reason: collision with root package name */
    static final int f90595g = 4;

    /* renamed from: a  reason: collision with root package name */
    final p<? super T> f90596a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f90597b;

    /* renamed from: c  reason: collision with root package name */
    q f90598c;

    /* renamed from: d  reason: collision with root package name */
    boolean f90599d;

    /* renamed from: e  reason: collision with root package name */
    a<Object> f90600e;

    /* renamed from: f  reason: collision with root package name */
    volatile boolean f90601f;

    public e(p<? super T> pVar) {
        this(pVar, false);
    }

    public e(p<? super T> pVar, boolean z10) {
        this.f90596a = pVar;
        this.f90597b = z10;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f90600e;
                if (aVar == null) {
                    this.f90599d = false;
                    return;
                }
                this.f90600e = null;
            }
        } while (!aVar.b(this.f90596a));
    }

    public void cancel() {
        this.f90598c.cancel();
    }

    public void onComplete() {
        if (!this.f90601f) {
            synchronized (this) {
                if (!this.f90601f) {
                    if (this.f90599d) {
                        a<Object> aVar = this.f90600e;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f90600e = aVar;
                        }
                        aVar.c(NotificationLite.complete());
                        return;
                    }
                    this.f90601f = true;
                    this.f90599d = true;
                    this.f90596a.onComplete();
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0031, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0038, code lost:
        if (r1 == false) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003a, code lost:
        io.reactivex.plugins.a.Y(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x003d, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003e, code lost:
        r2.f90596a.onError(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0043, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onError(java.lang.Throwable r3) {
        /*
            r2 = this;
            boolean r0 = r2.f90601f
            if (r0 == 0) goto L_0x0008
            io.reactivex.plugins.a.Y(r3)
            return
        L_0x0008:
            monitor-enter(r2)
            boolean r0 = r2.f90601f     // Catch:{ all -> 0x0044 }
            r1 = 1
            if (r0 == 0) goto L_0x000f
            goto L_0x0037
        L_0x000f:
            boolean r0 = r2.f90599d     // Catch:{ all -> 0x0044 }
            if (r0 == 0) goto L_0x0032
            r2.f90601f = r1     // Catch:{ all -> 0x0044 }
            io.reactivex.internal.util.a<java.lang.Object> r0 = r2.f90600e     // Catch:{ all -> 0x0044 }
            if (r0 != 0) goto L_0x0021
            io.reactivex.internal.util.a r0 = new io.reactivex.internal.util.a     // Catch:{ all -> 0x0044 }
            r1 = 4
            r0.<init>(r1)     // Catch:{ all -> 0x0044 }
            r2.f90600e = r0     // Catch:{ all -> 0x0044 }
        L_0x0021:
            java.lang.Object r3 = io.reactivex.internal.util.NotificationLite.error(r3)     // Catch:{ all -> 0x0044 }
            boolean r1 = r2.f90597b     // Catch:{ all -> 0x0044 }
            if (r1 == 0) goto L_0x002d
            r0.c(r3)     // Catch:{ all -> 0x0044 }
            goto L_0x0030
        L_0x002d:
            r0.f(r3)     // Catch:{ all -> 0x0044 }
        L_0x0030:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            return
        L_0x0032:
            r2.f90601f = r1     // Catch:{ all -> 0x0044 }
            r2.f90599d = r1     // Catch:{ all -> 0x0044 }
            r1 = 0
        L_0x0037:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            if (r1 == 0) goto L_0x003e
            io.reactivex.plugins.a.Y(r3)
            return
        L_0x003e:
            org.reactivestreams.p<? super T> r0 = r2.f90596a
            r0.onError(r3)
            return
        L_0x0044:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subscribers.e.onError(java.lang.Throwable):void");
    }

    public void onNext(T t10) {
        if (!this.f90601f) {
            if (t10 == null) {
                this.f90598c.cancel();
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            synchronized (this) {
                if (!this.f90601f) {
                    if (this.f90599d) {
                        a<Object> aVar = this.f90600e;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f90600e = aVar;
                        }
                        aVar.c(NotificationLite.next(t10));
                        return;
                    }
                    this.f90599d = true;
                    this.f90596a.onNext(t10);
                    a();
                }
            }
        }
    }

    public void onSubscribe(q qVar) {
        if (SubscriptionHelper.validate(this.f90598c, qVar)) {
            this.f90598c = qVar;
            this.f90596a.onSubscribe(this);
        }
    }

    public void request(long j10) {
        this.f90598c.request(j10);
    }
}
