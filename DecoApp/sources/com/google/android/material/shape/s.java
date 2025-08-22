package com.google.android.material.shape;

import androidx.annotation.NonNull;

public class s extends g {

    /* renamed from: a  reason: collision with root package name */
    private final float f24821a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f24822b;

    public s(float f10, boolean z10) {
        this.f24821a = f10;
        this.f24822b = z10;
    }

    public void b(float f10, float f11, float f12, @NonNull p pVar) {
        if (this.f24822b) {
            pVar.n(f11 - (this.f24821a * f12), 0.0f);
            float f13 = this.f24821a;
            pVar.o(f11, f13 * f12, (f13 * f12) + f11, 0.0f);
            pVar.n(f10, 0.0f);
            return;
        }
        float f14 = this.f24821a;
        pVar.o(f11 - (f14 * f12), 0.0f, f11, (-f14) * f12);
        pVar.o(f11 + (this.f24821a * f12), 0.0f, f10, 0.0f);
    }
}
