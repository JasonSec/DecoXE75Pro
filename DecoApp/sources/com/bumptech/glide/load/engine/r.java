package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.q;
import com.bumptech.glide.util.m;
import com.bumptech.glide.util.pool.a;
import com.bumptech.glide.util.pool.c;

final class r<Z> implements s<Z>, a.f {

    /* renamed from: e  reason: collision with root package name */
    private static final q.a<r<?>> f19066e = com.bumptech.glide.util.pool.a.e(20, new a());

    /* renamed from: a  reason: collision with root package name */
    private final c f19067a = c.a();

    /* renamed from: b  reason: collision with root package name */
    private s<Z> f19068b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f19069c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f19070d;

    class a implements a.d<r<?>> {
        a() {
        }

        /* renamed from: a */
        public r<?> create() {
            return new r<>();
        }
    }

    r() {
    }

    private void b(s<Z> sVar) {
        this.f19070d = false;
        this.f19069c = true;
        this.f19068b = sVar;
    }

    @NonNull
    static <Z> r<Z> f(s<Z> sVar) {
        r<Z> rVar = (r) m.d(f19066e.acquire());
        rVar.b(sVar);
        return rVar;
    }

    private void g() {
        this.f19068b = null;
        f19066e.a(this);
    }

    public int a() {
        return this.f19068b.a();
    }

    public synchronized void c() {
        this.f19067a.c();
        this.f19070d = true;
        if (!this.f19069c) {
            this.f19068b.c();
            g();
        }
    }

    @NonNull
    public Class<Z> d() {
        return this.f19068b.d();
    }

    @NonNull
    public c e() {
        return this.f19067a;
    }

    @NonNull
    public Z get() {
        return this.f19068b.get();
    }

    /* access modifiers changed from: package-private */
    public synchronized void h() {
        this.f19067a.c();
        if (this.f19069c) {
            this.f19069c = false;
            if (this.f19070d) {
                c();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }
}
