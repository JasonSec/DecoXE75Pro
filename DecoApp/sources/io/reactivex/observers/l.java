package io.reactivex.observers;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.b;
import io.reactivex.g0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.a;

public final class l<T> implements g0<T>, b {

    /* renamed from: g  reason: collision with root package name */
    static final int f90389g = 4;

    /* renamed from: a  reason: collision with root package name */
    final g0<? super T> f90390a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f90391b;

    /* renamed from: c  reason: collision with root package name */
    b f90392c;

    /* renamed from: d  reason: collision with root package name */
    boolean f90393d;

    /* renamed from: e  reason: collision with root package name */
    a<Object> f90394e;

    /* renamed from: f  reason: collision with root package name */
    volatile boolean f90395f;

    public l(@NonNull g0<? super T> g0Var) {
        this(g0Var, false);
    }

    public l(@NonNull g0<? super T> g0Var, boolean z10) {
        this.f90390a = g0Var;
        this.f90391b = z10;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f90394e;
                if (aVar == null) {
                    this.f90393d = false;
                    return;
                }
                this.f90394e = null;
            }
        } while (!aVar.a(this.f90390a));
    }

    public void dispose() {
        this.f90392c.dispose();
    }

    public boolean isDisposed() {
        return this.f90392c.isDisposed();
    }

    public void onComplete() {
        if (!this.f90395f) {
            synchronized (this) {
                if (!this.f90395f) {
                    if (this.f90393d) {
                        a<Object> aVar = this.f90394e;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f90394e = aVar;
                        }
                        aVar.c(NotificationLite.complete());
                        return;
                    }
                    this.f90395f = true;
                    this.f90393d = true;
                    this.f90390a.onComplete();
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
        r2.f90390a.onError(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0043, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onError(@io.reactivex.annotations.NonNull java.lang.Throwable r3) {
        /*
            r2 = this;
            boolean r0 = r2.f90395f
            if (r0 == 0) goto L_0x0008
            io.reactivex.plugins.a.Y(r3)
            return
        L_0x0008:
            monitor-enter(r2)
            boolean r0 = r2.f90395f     // Catch:{ all -> 0x0044 }
            r1 = 1
            if (r0 == 0) goto L_0x000f
            goto L_0x0037
        L_0x000f:
            boolean r0 = r2.f90393d     // Catch:{ all -> 0x0044 }
            if (r0 == 0) goto L_0x0032
            r2.f90395f = r1     // Catch:{ all -> 0x0044 }
            io.reactivex.internal.util.a<java.lang.Object> r0 = r2.f90394e     // Catch:{ all -> 0x0044 }
            if (r0 != 0) goto L_0x0021
            io.reactivex.internal.util.a r0 = new io.reactivex.internal.util.a     // Catch:{ all -> 0x0044 }
            r1 = 4
            r0.<init>(r1)     // Catch:{ all -> 0x0044 }
            r2.f90394e = r0     // Catch:{ all -> 0x0044 }
        L_0x0021:
            java.lang.Object r3 = io.reactivex.internal.util.NotificationLite.error(r3)     // Catch:{ all -> 0x0044 }
            boolean r1 = r2.f90391b     // Catch:{ all -> 0x0044 }
            if (r1 == 0) goto L_0x002d
            r0.c(r3)     // Catch:{ all -> 0x0044 }
            goto L_0x0030
        L_0x002d:
            r0.f(r3)     // Catch:{ all -> 0x0044 }
        L_0x0030:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            return
        L_0x0032:
            r2.f90395f = r1     // Catch:{ all -> 0x0044 }
            r2.f90393d = r1     // Catch:{ all -> 0x0044 }
            r1 = 0
        L_0x0037:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            if (r1 == 0) goto L_0x003e
            io.reactivex.plugins.a.Y(r3)
            return
        L_0x003e:
            io.reactivex.g0<? super T> r0 = r2.f90390a
            r0.onError(r3)
            return
        L_0x0044:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.observers.l.onError(java.lang.Throwable):void");
    }

    public void onNext(@NonNull T t10) {
        if (!this.f90395f) {
            if (t10 == null) {
                this.f90392c.dispose();
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            synchronized (this) {
                if (!this.f90395f) {
                    if (this.f90393d) {
                        a<Object> aVar = this.f90394e;
                        if (aVar == null) {
                            aVar = new a<>(4);
                            this.f90394e = aVar;
                        }
                        aVar.c(NotificationLite.next(t10));
                        return;
                    }
                    this.f90393d = true;
                    this.f90390a.onNext(t10);
                    a();
                }
            }
        }
    }

    public void onSubscribe(@NonNull b bVar) {
        if (DisposableHelper.validate(this.f90392c, bVar)) {
            this.f90392c = bVar;
            this.f90390a.onSubscribe(this);
        }
    }
}
