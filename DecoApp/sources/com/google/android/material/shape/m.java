package com.google.android.material.shape;

import androidx.annotation.NonNull;

public class m extends e {

    /* renamed from: a  reason: collision with root package name */
    float f24733a;

    public m() {
        this.f24733a = -1.0f;
    }

    @Deprecated
    public m(float f10) {
        this.f24733a = f10;
    }

    public void b(@NonNull p pVar, float f10, float f11, float f12) {
        pVar.r(0.0f, f12 * f11, 180.0f, 180.0f - f10);
        float f13 = f12 * 2.0f * f11;
        pVar.a(0.0f, 0.0f, f13, f13, 180.0f, f10);
    }
}
