package com.google.zxing.aztec.encoder;

import com.google.zxing.common.a;

abstract class g {

    /* renamed from: b  reason: collision with root package name */
    static final g f26873b = new e((g) null, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    private final g f26874a;

    g(g gVar) {
        this.f26874a = gVar;
    }

    /* access modifiers changed from: package-private */
    public final g a(int i10, int i11) {
        return new e(this, i10, i11);
    }

    /* access modifiers changed from: package-private */
    public final g b(int i10, int i11) {
        return new b(this, i10, i11);
    }

    /* access modifiers changed from: package-private */
    public abstract void c(a aVar, byte[] bArr);

    /* access modifiers changed from: package-private */
    public final g d() {
        return this.f26874a;
    }
}
