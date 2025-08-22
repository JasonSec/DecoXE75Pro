package org.junit.internal.builders;

import java.util.Arrays;
import org.junit.runner.g;
import org.junit.runners.model.f;

public class a extends f {

    /* renamed from: b  reason: collision with root package name */
    private final boolean f103285b;

    public a(boolean z10) {
        this.f103285b = z10;
    }

    public g c(Class<?> cls) throws Throwable {
        for (f g10 : Arrays.asList(new f[]{i(), h(), l(), j(), k()})) {
            g g11 = g10.g(cls);
            if (g11 != null) {
                return g11;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public b h() {
        return new b(this);
    }

    /* access modifiers changed from: protected */
    public c i() {
        return new c();
    }

    /* access modifiers changed from: protected */
    public e j() {
        return new e();
    }

    /* access modifiers changed from: protected */
    public f k() {
        return new f();
    }

    /* access modifiers changed from: protected */
    public f l() {
        return this.f103285b ? new h() : new g();
    }
}
