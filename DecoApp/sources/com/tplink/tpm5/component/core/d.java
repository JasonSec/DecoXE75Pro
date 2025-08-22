package com.tplink.tpm5.component.core;

import androidx.annotation.CallSuper;
import androidx.multidex.c;
import dagger.hilt.android.internal.managers.f;
import dl.g;

abstract class d extends c implements dl.c {

    /* renamed from: a  reason: collision with root package name */
    private boolean f60575a = false;

    /* renamed from: b  reason: collision with root package name */
    private final dagger.hilt.android.internal.managers.d f60576b = new dagger.hilt.android.internal.managers.d(new a());

    class a implements f {
        a() {
        }

        public Object get() {
            return c.a().a(new dagger.hilt.android.internal.modules.c(d.this)).b();
        }
    }

    d() {
    }

    public final Object Q() {
        return j0().Q();
    }

    /* renamed from: a */
    public final dagger.hilt.android.internal.managers.d j0() {
        return this.f60576b;
    }

    /* access modifiers changed from: protected */
    public void b() {
        if (!this.f60575a) {
            this.f60575a = true;
            ((f) Q()).a((MeshApplication) g.a(this));
        }
    }

    @CallSuper
    public void onCreate() {
        b();
        super.onCreate();
    }
}
