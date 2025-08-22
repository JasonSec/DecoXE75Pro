package com.google.android.material.transition;

class c {

    /* renamed from: a  reason: collision with root package name */
    final int f25565a;

    /* renamed from: b  reason: collision with root package name */
    final int f25566b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f25567c;

    private c(int i10, int i11, boolean z10) {
        this.f25565a = i10;
        this.f25566b = i11;
        this.f25567c = z10;
    }

    static c a(int i10, int i11) {
        return new c(i10, i11, true);
    }

    static c b(int i10, int i11) {
        return new c(i10, i11, false);
    }
}
