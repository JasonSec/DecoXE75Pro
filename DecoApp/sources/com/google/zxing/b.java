package com.google.zxing;

import com.google.zxing.common.a;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final a f26875a;

    /* renamed from: b  reason: collision with root package name */
    private com.google.zxing.common.b f26876b;

    public b(a aVar) {
        if (aVar != null) {
            this.f26875a = aVar;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    public b a(int i10, int i11, int i12, int i13) {
        return new b(this.f26875a.a(this.f26875a.e().a(i10, i11, i12, i13)));
    }

    public com.google.zxing.common.b b() throws NotFoundException {
        if (this.f26876b == null) {
            this.f26876b = this.f26875a.b();
        }
        return this.f26876b;
    }

    public a c(int i10, a aVar) throws NotFoundException {
        return this.f26875a.c(i10, aVar);
    }

    public int d() {
        return this.f26875a.d();
    }

    public int e() {
        return this.f26875a.f();
    }

    public boolean f() {
        return this.f26875a.e().g();
    }

    public boolean g() {
        return this.f26875a.e().h();
    }

    public b h() {
        return new b(this.f26875a.a(this.f26875a.e().i()));
    }

    public b i() {
        return new b(this.f26875a.a(this.f26875a.e().j()));
    }

    public String toString() {
        try {
            return b().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
