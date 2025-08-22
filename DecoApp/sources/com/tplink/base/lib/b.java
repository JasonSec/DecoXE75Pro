package com.tplink.base.lib;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.x;
import java.util.concurrent.atomic.AtomicBoolean;

public class b<T> extends f0<T> {

    /* renamed from: n  reason: collision with root package name */
    private static final String f45051n = "SingleLiveEvent";
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final AtomicBoolean f45052m = new AtomicBoolean(false);

    class a implements g0<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g0 f45053a;

        a(g0 g0Var) {
            this.f45053a = g0Var;
        }

        public void a(@Nullable T t10) {
            if (b.this.f45052m.compareAndSet(true, false)) {
                this.f45053a.a(t10);
            }
        }
    }

    @MainThread
    public void j(@NonNull x xVar, @NonNull g0<? super T> g0Var) {
        if (h()) {
            td.a.B(f45051n, "Multiple observers registered but only one will be notified of changes.");
        }
        super.j(xVar, new a(g0Var));
    }

    @MainThread
    public void q(@Nullable T t10) {
        this.f45052m.set(true);
        super.q(t10);
    }

    @MainThread
    public void s() {
        q((Object) null);
    }
}
