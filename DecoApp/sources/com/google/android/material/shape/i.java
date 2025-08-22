package com.google.android.material.shape;

import androidx.annotation.NonNull;

public final class i extends g {

    /* renamed from: a  reason: collision with root package name */
    private final float f24729a;

    public i(float f10) {
        this.f24729a = f10 - 0.001f;
    }

    /* access modifiers changed from: package-private */
    public boolean a() {
        return true;
    }

    public void b(float f10, float f11, float f12, @NonNull p pVar) {
        float sqrt = (float) ((((double) this.f24729a) * Math.sqrt(2.0d)) / 2.0d);
        float sqrt2 = (float) Math.sqrt(Math.pow((double) this.f24729a, 2.0d) - Math.pow((double) sqrt, 2.0d));
        pVar.q(f11 - sqrt, ((float) (-((((double) this.f24729a) * Math.sqrt(2.0d)) - ((double) this.f24729a)))) + sqrt2);
        pVar.n(f11, (float) (-((((double) this.f24729a) * Math.sqrt(2.0d)) - ((double) this.f24729a))));
        pVar.n(f11 + sqrt, ((float) (-((((double) this.f24729a) * Math.sqrt(2.0d)) - ((double) this.f24729a)))) + sqrt2);
    }
}
