package com.google.android.material.shape;

import androidx.annotation.NonNull;

public class f extends e {

    /* renamed from: a  reason: collision with root package name */
    float f24721a;

    public f() {
        this.f24721a = -1.0f;
    }

    @Deprecated
    public f(float f10) {
        this.f24721a = f10;
    }

    public void b(@NonNull p pVar, float f10, float f11, float f12) {
        pVar.r(0.0f, f12 * f11, 180.0f, 180.0f - f10);
        double d10 = (double) f12;
        double d11 = (double) f11;
        pVar.n((float) (Math.sin(Math.toRadians((double) f10)) * d10 * d11), (float) (Math.sin(Math.toRadians((double) (90.0f - f10))) * d10 * d11));
    }
}
