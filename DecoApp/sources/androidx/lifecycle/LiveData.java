package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.util.Iterator;
import java.util.Map;

public abstract class LiveData<T> {

    /* renamed from: k  reason: collision with root package name */
    static final int f11895k = -1;

    /* renamed from: l  reason: collision with root package name */
    static final Object f11896l = new Object();

    /* renamed from: a  reason: collision with root package name */
    final Object f11897a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.arch.core.internal.b<g0<? super T>, LiveData<T>.defpackage.c> f11898b;

    /* renamed from: c  reason: collision with root package name */
    int f11899c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11900d;

    /* renamed from: e  reason: collision with root package name */
    private volatile Object f11901e;

    /* renamed from: f  reason: collision with root package name */
    volatile Object f11902f;

    /* renamed from: g  reason: collision with root package name */
    private int f11903g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f11904h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f11905i;

    /* renamed from: j  reason: collision with root package name */
    private final Runnable f11906j;

    class LifecycleBoundObserver extends LiveData<T>.defpackage.c implements u {
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        final x f11907e;

        LifecycleBoundObserver(@NonNull x xVar, g0<? super T> g0Var) {
            super(g0Var);
            this.f11907e = xVar;
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f11907e.getLifecycle().c(this);
        }

        /* access modifiers changed from: package-private */
        public boolean d(x xVar) {
            return this.f11907e == xVar;
        }

        /* access modifiers changed from: package-private */
        public boolean e() {
            return this.f11907e.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED);
        }

        public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
            Lifecycle.State b10 = this.f11907e.getLifecycle().b();
            if (b10 == Lifecycle.State.DESTROYED) {
                LiveData.this.o(this.f11911a);
                return;
            }
            Lifecycle.State state = null;
            while (state != b10) {
                b(e());
                state = b10;
                b10 = this.f11907e.getLifecycle().b();
            }
        }
    }

    class a implements Runnable {
        a() {
        }

        public void run() {
            Object obj;
            synchronized (LiveData.this.f11897a) {
                obj = LiveData.this.f11902f;
                LiveData.this.f11902f = LiveData.f11896l;
            }
            LiveData.this.q(obj);
        }
    }

    private class b extends LiveData<T>.defpackage.c {
        b(g0<? super T> g0Var) {
            super(g0Var);
        }

        /* access modifiers changed from: package-private */
        public boolean e() {
            return true;
        }
    }

    private abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final g0<? super T> f11911a;

        /* renamed from: b  reason: collision with root package name */
        boolean f11912b;

        /* renamed from: c  reason: collision with root package name */
        int f11913c = -1;

        c(g0<? super T> g0Var) {
            this.f11911a = g0Var;
        }

        /* access modifiers changed from: package-private */
        public void b(boolean z10) {
            if (z10 != this.f11912b) {
                this.f11912b = z10;
                LiveData.this.c(z10 ? 1 : -1);
                if (this.f11912b) {
                    LiveData.this.e(this);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
        }

        /* access modifiers changed from: package-private */
        public boolean d(x xVar) {
            return false;
        }

        /* access modifiers changed from: package-private */
        public abstract boolean e();
    }

    public LiveData() {
        this.f11897a = new Object();
        this.f11898b = new androidx.arch.core.internal.b<>();
        this.f11899c = 0;
        Object obj = f11896l;
        this.f11902f = obj;
        this.f11906j = new a();
        this.f11901e = obj;
        this.f11903g = -1;
    }

    public LiveData(T t10) {
        this.f11897a = new Object();
        this.f11898b = new androidx.arch.core.internal.b<>();
        this.f11899c = 0;
        this.f11902f = f11896l;
        this.f11906j = new a();
        this.f11901e = t10;
        this.f11903g = 0;
    }

    static void b(String str) {
        if (!androidx.arch.core.executor.a.f().c()) {
            throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
        }
    }

    private void d(LiveData<T>.defpackage.c cVar) {
        if (cVar.f11912b) {
            if (!cVar.e()) {
                cVar.b(false);
                return;
            }
            int i10 = cVar.f11913c;
            int i11 = this.f11903g;
            if (i10 < i11) {
                cVar.f11913c = i11;
                cVar.f11911a.a(this.f11901e);
            }
        }
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public void c(int i10) {
        int i11 = this.f11899c;
        this.f11899c = i10 + i11;
        if (!this.f11900d) {
            this.f11900d = true;
            while (true) {
                try {
                    int i12 = this.f11899c;
                    if (i11 != i12) {
                        boolean z10 = i11 == 0 && i12 > 0;
                        boolean z11 = i11 > 0 && i12 == 0;
                        if (z10) {
                            l();
                        } else if (z11) {
                            m();
                        }
                        i11 = i12;
                    } else {
                        return;
                    }
                } finally {
                    this.f11900d = false;
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void e(@Nullable LiveData<T>.defpackage.c cVar) {
        if (this.f11904h) {
            this.f11905i = true;
            return;
        }
        this.f11904h = true;
        do {
            this.f11905i = false;
            if (cVar == null) {
                androidx.arch.core.internal.b<K, V>.d d10 = this.f11898b.d();
                while (d10.hasNext()) {
                    d((c) ((Map.Entry) d10.next()).getValue());
                    if (this.f11905i) {
                        break;
                    }
                }
            } else {
                d(cVar);
                cVar = null;
            }
        } while (this.f11905i);
        this.f11904h = false;
    }

    @Nullable
    public T f() {
        T t10 = this.f11901e;
        if (t10 != f11896l) {
            return t10;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public int g() {
        return this.f11903g;
    }

    public boolean h() {
        return this.f11899c > 0;
    }

    public boolean i() {
        return this.f11898b.size() > 0;
    }

    @MainThread
    public void j(@NonNull x xVar, @NonNull g0<? super T> g0Var) {
        b("observe");
        if (xVar.getLifecycle().b() != Lifecycle.State.DESTROYED) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(xVar, g0Var);
            c k10 = this.f11898b.k(g0Var, lifecycleBoundObserver);
            if (k10 != null && !k10.d(xVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (k10 == null) {
                xVar.getLifecycle().a(lifecycleBoundObserver);
            }
        }
    }

    @MainThread
    public void k(@NonNull g0<? super T> g0Var) {
        b("observeForever");
        b bVar = new b(g0Var);
        c k10 = this.f11898b.k(g0Var, bVar);
        if (k10 instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        } else if (k10 == null) {
            bVar.b(true);
        }
    }

    /* access modifiers changed from: protected */
    public void l() {
    }

    /* access modifiers changed from: protected */
    public void m() {
    }

    /* access modifiers changed from: protected */
    public void n(T t10) {
        boolean z10;
        synchronized (this.f11897a) {
            z10 = this.f11902f == f11896l;
            this.f11902f = t10;
        }
        if (z10) {
            androidx.arch.core.executor.a.f().d(this.f11906j);
        }
    }

    @MainThread
    public void o(@NonNull g0<? super T> g0Var) {
        b("removeObserver");
        c m10 = this.f11898b.m(g0Var);
        if (m10 != null) {
            m10.c();
            m10.b(false);
        }
    }

    @MainThread
    public void p(@NonNull x xVar) {
        b("removeObservers");
        Iterator<Map.Entry<g0<? super T>, LiveData<T>.defpackage.c>> it2 = this.f11898b.iterator();
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            if (((c) next.getValue()).d(xVar)) {
                o((g0) next.getKey());
            }
        }
    }

    /* access modifiers changed from: protected */
    @MainThread
    public void q(T t10) {
        b("setValue");
        this.f11903g++;
        this.f11901e = t10;
        e((LiveData<T>.defpackage.c) null);
    }
}
