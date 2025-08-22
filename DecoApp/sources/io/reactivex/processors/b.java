package io.reactivex.processors;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.a;
import org.reactivestreams.p;
import org.reactivestreams.q;

final class b<T> extends a<T> {

    /* renamed from: b  reason: collision with root package name */
    final a<T> f90491b;

    /* renamed from: c  reason: collision with root package name */
    boolean f90492c;

    /* renamed from: d  reason: collision with root package name */
    a<Object> f90493d;

    /* renamed from: e  reason: collision with root package name */
    volatile boolean f90494e;

    b(a<T> aVar) {
        this.f90491b = aVar;
    }

    @Nullable
    public Throwable N8() {
        return this.f90491b.N8();
    }

    public boolean O8() {
        return this.f90491b.O8();
    }

    public boolean P8() {
        return this.f90491b.P8();
    }

    public boolean Q8() {
        return this.f90491b.Q8();
    }

    /* access modifiers changed from: package-private */
    public void S8() {
        a<Object> aVar;
        while (true) {
            synchronized (this) {
                aVar = this.f90493d;
                if (aVar == null) {
                    this.f90492c = false;
                    return;
                }
                this.f90493d = null;
            }
            aVar.b(this.f90491b);
        }
        while (true) {
        }
    }

    /* access modifiers changed from: protected */
    public void l6(p<? super T> pVar) {
        this.f90491b.subscribe(pVar);
    }

    public void onComplete() {
        if (!this.f90494e) {
            synchronized (this) {
                if (!this.f90494e) {
                    this.f90494e = true;
                    if (this.f90492c) {
                        a<Object> aVar = this.f90493d;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f90493d = aVar;
                        }
                        aVar.c(NotificationLite.complete());
                        return;
                    }
                    this.f90492c = true;
                    this.f90491b.onComplete();
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002e, code lost:
        if (r1 == false) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0030, code lost:
        io.reactivex.plugins.a.Y(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0033, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0034, code lost:
        r2.f90491b.onError(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0039, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onError(java.lang.Throwable r3) {
        /*
            r2 = this;
            boolean r0 = r2.f90494e
            if (r0 == 0) goto L_0x0008
            io.reactivex.plugins.a.Y(r3)
            return
        L_0x0008:
            monitor-enter(r2)
            boolean r0 = r2.f90494e     // Catch:{ all -> 0x003a }
            r1 = 1
            if (r0 == 0) goto L_0x000f
            goto L_0x002d
        L_0x000f:
            r2.f90494e = r1     // Catch:{ all -> 0x003a }
            boolean r0 = r2.f90492c     // Catch:{ all -> 0x003a }
            if (r0 == 0) goto L_0x002a
            io.reactivex.internal.util.a<java.lang.Object> r0 = r2.f90493d     // Catch:{ all -> 0x003a }
            if (r0 != 0) goto L_0x0021
            io.reactivex.internal.util.a r0 = new io.reactivex.internal.util.a     // Catch:{ all -> 0x003a }
            r1 = 4
            r0.<init>(r1)     // Catch:{ all -> 0x003a }
            r2.f90493d = r0     // Catch:{ all -> 0x003a }
        L_0x0021:
            java.lang.Object r3 = io.reactivex.internal.util.NotificationLite.error(r3)     // Catch:{ all -> 0x003a }
            r0.f(r3)     // Catch:{ all -> 0x003a }
            monitor-exit(r2)     // Catch:{ all -> 0x003a }
            return
        L_0x002a:
            r2.f90492c = r1     // Catch:{ all -> 0x003a }
            r1 = 0
        L_0x002d:
            monitor-exit(r2)     // Catch:{ all -> 0x003a }
            if (r1 == 0) goto L_0x0034
            io.reactivex.plugins.a.Y(r3)
            return
        L_0x0034:
            io.reactivex.processors.a<T> r0 = r2.f90491b
            r0.onError(r3)
            return
        L_0x003a:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x003a }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.b.onError(java.lang.Throwable):void");
    }

    public void onNext(T t10) {
        if (!this.f90494e) {
            synchronized (this) {
                if (!this.f90494e) {
                    if (this.f90492c) {
                        a<Object> aVar = this.f90493d;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f90493d = aVar;
                        }
                        aVar.c(NotificationLite.next(t10));
                        return;
                    }
                    this.f90492c = true;
                    this.f90491b.onNext(t10);
                    S8();
                }
            }
        }
    }

    public void onSubscribe(q qVar) {
        boolean z10 = true;
        if (!this.f90494e) {
            synchronized (this) {
                if (!this.f90494e) {
                    if (this.f90492c) {
                        a<Object> aVar = this.f90493d;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f90493d = aVar;
                        }
                        aVar.c(NotificationLite.subscription(qVar));
                        return;
                    }
                    this.f90492c = true;
                    z10 = false;
                }
            }
        }
        if (z10) {
            qVar.cancel();
            return;
        }
        this.f90491b.onSubscribe(qVar);
        S8();
    }
}
