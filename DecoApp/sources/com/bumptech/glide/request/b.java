package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

public final class b implements RequestCoordinator, e {

    /* renamed from: a  reason: collision with root package name */
    private final Object f19687a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final RequestCoordinator f19688b;

    /* renamed from: c  reason: collision with root package name */
    private volatile e f19689c;

    /* renamed from: d  reason: collision with root package name */
    private volatile e f19690d;
    @GuardedBy("requestLock")

    /* renamed from: e  reason: collision with root package name */
    private RequestCoordinator.RequestState f19691e;
    @GuardedBy("requestLock")

    /* renamed from: f  reason: collision with root package name */
    private RequestCoordinator.RequestState f19692f;

    public b(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f19691e = requestState;
        this.f19692f = requestState;
        this.f19687a = obj;
        this.f19688b = requestCoordinator;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0015, code lost:
        r3 = r2.f19692f;
     */
    @androidx.annotation.GuardedBy("requestLock")
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean k(com.bumptech.glide.request.e r3) {
        /*
            r2 = this;
            com.bumptech.glide.request.RequestCoordinator$RequestState r0 = r2.f19691e
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = com.bumptech.glide.request.RequestCoordinator.RequestState.FAILED
            if (r0 == r1) goto L_0x000d
            com.bumptech.glide.request.e r0 = r2.f19689c
            boolean r3 = r3.equals(r0)
            return r3
        L_0x000d:
            com.bumptech.glide.request.e r0 = r2.f19690d
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x001f
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = r2.f19692f
            com.bumptech.glide.request.RequestCoordinator$RequestState r0 = com.bumptech.glide.request.RequestCoordinator.RequestState.SUCCESS
            if (r3 == r0) goto L_0x001d
            if (r3 != r1) goto L_0x001f
        L_0x001d:
            r3 = 1
            goto L_0x0020
        L_0x001f:
            r3 = 0
        L_0x0020:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.b.k(com.bumptech.glide.request.e):boolean");
    }

    @GuardedBy("requestLock")
    private boolean l() {
        RequestCoordinator requestCoordinator = this.f19688b;
        return requestCoordinator == null || requestCoordinator.j(this);
    }

    @GuardedBy("requestLock")
    private boolean m() {
        RequestCoordinator requestCoordinator = this.f19688b;
        return requestCoordinator == null || requestCoordinator.b(this);
    }

    @GuardedBy("requestLock")
    private boolean n() {
        RequestCoordinator requestCoordinator = this.f19688b;
        return requestCoordinator == null || requestCoordinator.c(this);
    }

    public boolean a() {
        boolean z10;
        synchronized (this.f19687a) {
            if (!this.f19689c.a()) {
                if (!this.f19690d.a()) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public boolean b(e eVar) {
        boolean z10;
        synchronized (this.f19687a) {
            z10 = m() && k(eVar);
        }
        return z10;
    }

    public boolean c(e eVar) {
        boolean n10;
        synchronized (this.f19687a) {
            n10 = n();
        }
        return n10;
    }

    public void clear() {
        synchronized (this.f19687a) {
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f19691e = requestState;
            this.f19689c.clear();
            if (this.f19692f != requestState) {
                this.f19692f = requestState;
                this.f19690d.clear();
            }
        }
    }

    public void d() {
        synchronized (this.f19687a) {
            RequestCoordinator.RequestState requestState = this.f19691e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f19691e = requestState2;
                this.f19689c.d();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(com.bumptech.glide.request.e r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f19687a
            monitor-enter(r0)
            com.bumptech.glide.request.e r1 = r2.f19690d     // Catch:{ all -> 0x002b }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x002b }
            if (r3 != 0) goto L_0x001e
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = com.bumptech.glide.request.RequestCoordinator.RequestState.FAILED     // Catch:{ all -> 0x002b }
            r2.f19691e = r3     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = r2.f19692f     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = com.bumptech.glide.request.RequestCoordinator.RequestState.RUNNING     // Catch:{ all -> 0x002b }
            if (r3 == r1) goto L_0x001c
            r2.f19692f = r1     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.e r3 = r2.f19690d     // Catch:{ all -> 0x002b }
            r3.d()     // Catch:{ all -> 0x002b }
        L_0x001c:
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            return
        L_0x001e:
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = com.bumptech.glide.request.RequestCoordinator.RequestState.FAILED     // Catch:{ all -> 0x002b }
            r2.f19692f = r3     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.RequestCoordinator r3 = r2.f19688b     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x0029
            r3.e(r2)     // Catch:{ all -> 0x002b }
        L_0x0029:
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            return
        L_0x002b:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.b.e(com.bumptech.glide.request.e):void");
    }

    public boolean f() {
        boolean z10;
        synchronized (this.f19687a) {
            RequestCoordinator.RequestState requestState = this.f19691e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
            z10 = requestState == requestState2 && this.f19692f == requestState2;
        }
        return z10;
    }

    public void g(e eVar) {
        synchronized (this.f19687a) {
            if (eVar.equals(this.f19689c)) {
                this.f19691e = RequestCoordinator.RequestState.SUCCESS;
            } else if (eVar.equals(this.f19690d)) {
                this.f19692f = RequestCoordinator.RequestState.SUCCESS;
            }
            RequestCoordinator requestCoordinator = this.f19688b;
            if (requestCoordinator != null) {
                requestCoordinator.g(this);
            }
        }
    }

    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f19687a) {
            RequestCoordinator requestCoordinator = this.f19688b;
            root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
        }
        return root;
    }

    public boolean h() {
        boolean z10;
        synchronized (this.f19687a) {
            RequestCoordinator.RequestState requestState = this.f19691e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
            if (requestState != requestState2) {
                if (this.f19692f != requestState2) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public boolean i(e eVar) {
        if (!(eVar instanceof b)) {
            return false;
        }
        b bVar = (b) eVar;
        return this.f19689c.i(bVar.f19689c) && this.f19690d.i(bVar.f19690d);
    }

    public boolean isRunning() {
        boolean z10;
        synchronized (this.f19687a) {
            RequestCoordinator.RequestState requestState = this.f19691e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                if (this.f19692f != requestState2) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public boolean j(e eVar) {
        boolean z10;
        synchronized (this.f19687a) {
            z10 = l() && eVar.equals(this.f19689c);
        }
        return z10;
    }

    public void o(e eVar, e eVar2) {
        this.f19689c = eVar;
        this.f19690d = eVar2;
    }

    public void pause() {
        synchronized (this.f19687a) {
            RequestCoordinator.RequestState requestState = this.f19691e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState == requestState2) {
                this.f19691e = RequestCoordinator.RequestState.PAUSED;
                this.f19689c.pause();
            }
            if (this.f19692f == requestState2) {
                this.f19692f = RequestCoordinator.RequestState.PAUSED;
                this.f19690d.pause();
            }
        }
    }
}
