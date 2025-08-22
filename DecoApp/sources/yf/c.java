package yf;

import androidx.lifecycle.f0;

public class c implements com.tplink.tpm5.component.dashboard.view.tip.base.c {

    /* renamed from: a  reason: collision with root package name */
    private final a<?> f68361a;

    /* renamed from: b  reason: collision with root package name */
    private final f0<a<?>> f68362b;

    /* renamed from: c  reason: collision with root package name */
    private final int f68363c;

    public c(a<?> aVar, f0<a<?>> f0Var, int i10) {
        this.f68361a = aVar;
        this.f68362b = f0Var;
        this.f68363c = i10;
    }

    public void a() {
        this.f68362b.n(this.f68361a);
    }

    public int b() {
        return this.f68363c;
    }

    public void clear() {
        this.f68361a.e(null);
        this.f68362b.n(this.f68361a);
    }

    public String getFlag() {
        return this.f68361a.b();
    }
}
