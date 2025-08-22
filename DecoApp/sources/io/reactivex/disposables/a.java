package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.k;
import java.util.ArrayList;

public final class a implements b, io.reactivex.internal.disposables.a {

    /* renamed from: a  reason: collision with root package name */
    k<b> f87937a;

    /* renamed from: b  reason: collision with root package name */
    volatile boolean f87938b;

    public a() {
    }

    public a(@NonNull Iterable<? extends b> iterable) {
        io.reactivex.internal.functions.a.g(iterable, "disposables is null");
        this.f87937a = new k<>();
        for (b bVar : iterable) {
            io.reactivex.internal.functions.a.g(bVar, "A Disposable item in the disposables sequence is null");
            this.f87937a.a(bVar);
        }
    }

    public a(@NonNull b... bVarArr) {
        io.reactivex.internal.functions.a.g(bVarArr, "disposables is null");
        this.f87937a = new k<>(bVarArr.length + 1);
        for (b bVar : bVarArr) {
            io.reactivex.internal.functions.a.g(bVar, "A Disposable in the disposables array is null");
            this.f87937a.a(bVar);
        }
    }

    public boolean a(@NonNull b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    public boolean b(@NonNull b bVar) {
        io.reactivex.internal.functions.a.g(bVar, "disposable is null");
        if (!this.f87938b) {
            synchronized (this) {
                if (!this.f87938b) {
                    k<b> kVar = this.f87937a;
                    if (kVar == null) {
                        kVar = new k<>();
                        this.f87937a = kVar;
                    }
                    kVar.a(bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0021, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean c(@io.reactivex.annotations.NonNull io.reactivex.disposables.b r3) {
        /*
            r2 = this;
            java.lang.String r0 = "disposables is null"
            io.reactivex.internal.functions.a.g(r3, r0)
            boolean r0 = r2.f87938b
            r1 = 0
            if (r0 == 0) goto L_0x000b
            return r1
        L_0x000b:
            monitor-enter(r2)
            boolean r0 = r2.f87938b     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0012
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            return r1
        L_0x0012:
            io.reactivex.internal.util.k<io.reactivex.disposables.b> r0 = r2.f87937a     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0020
            boolean r3 = r0.e(r3)     // Catch:{ all -> 0x0022 }
            if (r3 != 0) goto L_0x001d
            goto L_0x0020
        L_0x001d:
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            r3 = 1
            return r3
        L_0x0020:
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            return r1
        L_0x0022:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.disposables.a.c(io.reactivex.disposables.b):boolean");
    }

    public boolean d(@NonNull b... bVarArr) {
        io.reactivex.internal.functions.a.g(bVarArr, "disposables is null");
        if (!this.f87938b) {
            synchronized (this) {
                if (!this.f87938b) {
                    k<b> kVar = this.f87937a;
                    if (kVar == null) {
                        kVar = new k<>(bVarArr.length + 1);
                        this.f87937a = kVar;
                    }
                    for (b bVar : bVarArr) {
                        io.reactivex.internal.functions.a.g(bVar, "A Disposable in the disposables array is null");
                        kVar.a(bVar);
                    }
                    return true;
                }
            }
        }
        for (b dispose : bVarArr) {
            dispose.dispose();
        }
        return false;
    }

    public void dispose() {
        if (!this.f87938b) {
            synchronized (this) {
                if (!this.f87938b) {
                    this.f87938b = true;
                    k<b> kVar = this.f87937a;
                    this.f87937a = null;
                    f(kVar);
                }
            }
        }
    }

    public void e() {
        if (!this.f87938b) {
            synchronized (this) {
                if (!this.f87938b) {
                    k<b> kVar = this.f87937a;
                    this.f87937a = null;
                    f(kVar);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f(k<b> kVar) {
        if (kVar != null) {
            ArrayList arrayList = null;
            for (Object obj : kVar.b()) {
                if (obj instanceof b) {
                    try {
                        ((b) obj).dispose();
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th2);
                    }
                }
            }
            if (arrayList == null) {
                return;
            }
            if (arrayList.size() == 1) {
                throw ExceptionHelper.f((Throwable) arrayList.get(0));
            }
            throw new CompositeException((Iterable<? extends Throwable>) arrayList);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0016, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int g() {
        /*
            r2 = this;
            boolean r0 = r2.f87938b
            r1 = 0
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            monitor-enter(r2)
            boolean r0 = r2.f87938b     // Catch:{ all -> 0x0017 }
            if (r0 == 0) goto L_0x000d
            monitor-exit(r2)     // Catch:{ all -> 0x0017 }
            return r1
        L_0x000d:
            io.reactivex.internal.util.k<io.reactivex.disposables.b> r0 = r2.f87937a     // Catch:{ all -> 0x0017 }
            if (r0 == 0) goto L_0x0015
            int r1 = r0.g()     // Catch:{ all -> 0x0017 }
        L_0x0015:
            monitor-exit(r2)     // Catch:{ all -> 0x0017 }
            return r1
        L_0x0017:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0017 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.disposables.a.g():int");
    }

    public boolean isDisposed() {
        return this.f87938b;
    }
}
