package io.reactivex.internal.disposables;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public final class b implements io.reactivex.disposables.b, a {

    /* renamed from: a  reason: collision with root package name */
    List<io.reactivex.disposables.b> f87957a;

    /* renamed from: b  reason: collision with root package name */
    volatile boolean f87958b;

    public b() {
    }

    public b(Iterable<? extends io.reactivex.disposables.b> iterable) {
        a.g(iterable, "resources is null");
        this.f87957a = new LinkedList();
        for (io.reactivex.disposables.b bVar : iterable) {
            a.g(bVar, "Disposable item is null");
            this.f87957a.add(bVar);
        }
    }

    public b(io.reactivex.disposables.b... bVarArr) {
        a.g(bVarArr, "resources is null");
        this.f87957a = new LinkedList();
        for (io.reactivex.disposables.b bVar : bVarArr) {
            a.g(bVar, "Disposable item is null");
            this.f87957a.add(bVar);
        }
    }

    public boolean a(io.reactivex.disposables.b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    public boolean b(io.reactivex.disposables.b bVar) {
        a.g(bVar, "d is null");
        if (!this.f87958b) {
            synchronized (this) {
                if (!this.f87958b) {
                    List list = this.f87957a;
                    if (list == null) {
                        list = new LinkedList();
                        this.f87957a = list;
                    }
                    list.add(bVar);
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
    public boolean c(io.reactivex.disposables.b r3) {
        /*
            r2 = this;
            java.lang.String r0 = "Disposable item is null"
            io.reactivex.internal.functions.a.g(r3, r0)
            boolean r0 = r2.f87958b
            r1 = 0
            if (r0 == 0) goto L_0x000b
            return r1
        L_0x000b:
            monitor-enter(r2)
            boolean r0 = r2.f87958b     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0012
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            return r1
        L_0x0012:
            java.util.List<io.reactivex.disposables.b> r0 = r2.f87957a     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0020
            boolean r3 = r0.remove(r3)     // Catch:{ all -> 0x0022 }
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.disposables.b.c(io.reactivex.disposables.b):boolean");
    }

    public boolean d(io.reactivex.disposables.b... bVarArr) {
        a.g(bVarArr, "ds is null");
        if (!this.f87958b) {
            synchronized (this) {
                if (!this.f87958b) {
                    List list = this.f87957a;
                    if (list == null) {
                        list = new LinkedList();
                        this.f87957a = list;
                    }
                    for (io.reactivex.disposables.b bVar : bVarArr) {
                        a.g(bVar, "d is null");
                        list.add(bVar);
                    }
                    return true;
                }
            }
        }
        for (io.reactivex.disposables.b dispose : bVarArr) {
            dispose.dispose();
        }
        return false;
    }

    public void dispose() {
        if (!this.f87958b) {
            synchronized (this) {
                if (!this.f87958b) {
                    this.f87958b = true;
                    List<io.reactivex.disposables.b> list = this.f87957a;
                    this.f87957a = null;
                    f(list);
                }
            }
        }
    }

    public void e() {
        if (!this.f87958b) {
            synchronized (this) {
                if (!this.f87958b) {
                    List<io.reactivex.disposables.b> list = this.f87957a;
                    this.f87957a = null;
                    f(list);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f(List<io.reactivex.disposables.b> list) {
        if (list != null) {
            ArrayList arrayList = null;
            for (io.reactivex.disposables.b dispose : list) {
                try {
                    dispose.dispose();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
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

    public boolean isDisposed() {
        return this.f87958b;
    }
}
