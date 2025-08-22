package io.reactivex.subjects;

import io.reactivex.annotations.Nullable;
import io.reactivex.g0;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.a;

final class b<T> extends c<T> implements a.C0563a<Object> {

    /* renamed from: a  reason: collision with root package name */
    final c<T> f90578a;

    /* renamed from: b  reason: collision with root package name */
    boolean f90579b;

    /* renamed from: c  reason: collision with root package name */
    a<Object> f90580c;

    /* renamed from: d  reason: collision with root package name */
    volatile boolean f90581d;

    b(c<T> cVar) {
        this.f90578a = cVar;
    }

    @Nullable
    public Throwable f() {
        return this.f90578a.f();
    }

    public boolean g() {
        return this.f90578a.g();
    }

    public boolean h() {
        return this.f90578a.h();
    }

    public boolean i() {
        return this.f90578a.i();
    }

    /* access modifiers changed from: package-private */
    public void k() {
        a<Object> aVar;
        while (true) {
            synchronized (this) {
                aVar = this.f90580c;
                if (aVar == null) {
                    this.f90579b = false;
                    return;
                }
                this.f90580c = null;
            }
            aVar.d(this);
        }
        while (true) {
        }
    }

    public void onComplete() {
        if (!this.f90581d) {
            synchronized (this) {
                if (!this.f90581d) {
                    this.f90581d = true;
                    if (this.f90579b) {
                        a<Object> aVar = this.f90580c;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f90580c = aVar;
                        }
                        aVar.c(NotificationLite.complete());
                        return;
                    }
                    this.f90579b = true;
                    this.f90578a.onComplete();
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
        r2.f90578a.onError(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0039, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onError(java.lang.Throwable r3) {
        /*
            r2 = this;
            boolean r0 = r2.f90581d
            if (r0 == 0) goto L_0x0008
            io.reactivex.plugins.a.Y(r3)
            return
        L_0x0008:
            monitor-enter(r2)
            boolean r0 = r2.f90581d     // Catch:{ all -> 0x003a }
            r1 = 1
            if (r0 == 0) goto L_0x000f
            goto L_0x002d
        L_0x000f:
            r2.f90581d = r1     // Catch:{ all -> 0x003a }
            boolean r0 = r2.f90579b     // Catch:{ all -> 0x003a }
            if (r0 == 0) goto L_0x002a
            io.reactivex.internal.util.a<java.lang.Object> r0 = r2.f90580c     // Catch:{ all -> 0x003a }
            if (r0 != 0) goto L_0x0021
            io.reactivex.internal.util.a r0 = new io.reactivex.internal.util.a     // Catch:{ all -> 0x003a }
            r1 = 4
            r0.<init>(r1)     // Catch:{ all -> 0x003a }
            r2.f90580c = r0     // Catch:{ all -> 0x003a }
        L_0x0021:
            java.lang.Object r3 = io.reactivex.internal.util.NotificationLite.error(r3)     // Catch:{ all -> 0x003a }
            r0.f(r3)     // Catch:{ all -> 0x003a }
            monitor-exit(r2)     // Catch:{ all -> 0x003a }
            return
        L_0x002a:
            r2.f90579b = r1     // Catch:{ all -> 0x003a }
            r1 = 0
        L_0x002d:
            monitor-exit(r2)     // Catch:{ all -> 0x003a }
            if (r1 == 0) goto L_0x0034
            io.reactivex.plugins.a.Y(r3)
            return
        L_0x0034:
            io.reactivex.subjects.c<T> r0 = r2.f90578a
            r0.onError(r3)
            return
        L_0x003a:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x003a }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.subjects.b.onError(java.lang.Throwable):void");
    }

    public void onNext(T t10) {
        if (!this.f90581d) {
            synchronized (this) {
                if (!this.f90581d) {
                    if (this.f90579b) {
                        a<Object> aVar = this.f90580c;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f90580c = aVar;
                        }
                        aVar.c(NotificationLite.next(t10));
                        return;
                    }
                    this.f90579b = true;
                    this.f90578a.onNext(t10);
                    k();
                }
            }
        }
    }

    public void onSubscribe(io.reactivex.disposables.b bVar) {
        boolean z10 = true;
        if (!this.f90581d) {
            synchronized (this) {
                if (!this.f90581d) {
                    if (this.f90579b) {
                        a<Object> aVar = this.f90580c;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f90580c = aVar;
                        }
                        aVar.c(NotificationLite.disposable(bVar));
                        return;
                    }
                    this.f90579b = true;
                    z10 = false;
                }
            }
        }
        if (z10) {
            bVar.dispose();
            return;
        }
        this.f90578a.onSubscribe(bVar);
        k();
    }

    /* access modifiers changed from: protected */
    public void subscribeActual(g0<? super T> g0Var) {
        this.f90578a.subscribe(g0Var);
    }

    public boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.f90578a);
    }
}
