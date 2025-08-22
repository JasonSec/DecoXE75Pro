package com.google.android.material.shape;

import androidx.annotation.NonNull;

public final class k extends g {

    /* renamed from: a  reason: collision with root package name */
    private final g f24730a;

    /* renamed from: b  reason: collision with root package name */
    private final float f24731b;

    public k(@NonNull g gVar, float f10) {
        this.f24730a = gVar;
        this.f24731b = f10;
    }

    /* access modifiers changed from: package-private */
    public boolean a() {
        return this.f24730a.a();
    }

    public void b(float f10, float f11, float f12, @NonNull p pVar) {
        this.f24730a.b(f10, f11 - this.f24731b, f12, pVar);
    }
}
