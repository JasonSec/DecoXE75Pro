package com.airbnb.lottie;

import androidx.annotation.Nullable;
import java.util.Arrays;

public final class m<V> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final V f16861a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Throwable f16862b;

    public m(V v10) {
        this.f16861a = v10;
        this.f16862b = null;
    }

    public m(Throwable th2) {
        this.f16862b = th2;
        this.f16861a = null;
    }

    @Nullable
    public Throwable a() {
        return this.f16862b;
    }

    @Nullable
    public V b() {
        return this.f16861a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (b() != null && b().equals(mVar.b())) {
            return true;
        }
        if (a() == null || mVar.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }
}
