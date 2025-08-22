package com.google.android.material.transition.platform;

import androidx.annotation.RequiresApi;

@RequiresApi(21)
class c {

    /* renamed from: a  reason: collision with root package name */
    final int f25699a;

    /* renamed from: b  reason: collision with root package name */
    final int f25700b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f25701c;

    private c(int i10, int i11, boolean z10) {
        this.f25699a = i10;
        this.f25700b = i11;
        this.f25701c = z10;
    }

    static c a(int i10, int i11) {
        return new c(i10, i11, true);
    }

    static c b(int i10, int i11) {
        return new c(i10, i11, false);
    }
}
