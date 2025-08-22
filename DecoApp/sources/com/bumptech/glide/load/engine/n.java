package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.util.m;

class n<Z> implements s<Z> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f19022a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f19023b;

    /* renamed from: c  reason: collision with root package name */
    private final s<Z> f19024c;

    /* renamed from: d  reason: collision with root package name */
    private final a f19025d;

    /* renamed from: e  reason: collision with root package name */
    private final c f19026e;

    /* renamed from: f  reason: collision with root package name */
    private int f19027f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f19028g;

    interface a {
        void d(c cVar, n<?> nVar);
    }

    n(s<Z> sVar, boolean z10, boolean z11, c cVar, a aVar) {
        this.f19024c = (s) m.d(sVar);
        this.f19022a = z10;
        this.f19023b = z11;
        this.f19026e = cVar;
        this.f19025d = (a) m.d(aVar);
    }

    public int a() {
        return this.f19024c.a();
    }

    /* access modifiers changed from: package-private */
    public synchronized void b() {
        if (!this.f19028g) {
            this.f19027f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    public synchronized void c() {
        if (this.f19027f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.f19028g) {
            this.f19028g = true;
            if (this.f19023b) {
                this.f19024c.c();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    @NonNull
    public Class<Z> d() {
        return this.f19024c.d();
    }

    /* access modifiers changed from: package-private */
    public s<Z> e() {
        return this.f19024c;
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return this.f19022a;
    }

    /* access modifiers changed from: package-private */
    public void g() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f19027f;
            if (i10 > 0) {
                z10 = true;
                int i11 = i10 - 1;
                this.f19027f = i11;
                if (i11 != 0) {
                    z10 = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z10) {
            this.f19025d.d(this.f19026e, this);
        }
    }

    @NonNull
    public Z get() {
        return this.f19024c.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f19022a + ", listener=" + this.f19025d + ", key=" + this.f19026e + ", acquired=" + this.f19027f + ", isRecycled=" + this.f19028g + ", resource=" + this.f19024c + '}';
    }
}
