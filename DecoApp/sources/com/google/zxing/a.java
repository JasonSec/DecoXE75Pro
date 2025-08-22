package com.google.zxing;

import com.google.zxing.common.b;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private final e f26826a;

    protected a(e eVar) {
        this.f26826a = eVar;
    }

    public abstract a a(e eVar);

    public abstract b b() throws NotFoundException;

    public abstract com.google.zxing.common.a c(int i10, com.google.zxing.common.a aVar) throws NotFoundException;

    public final int d() {
        return this.f26826a.b();
    }

    public final e e() {
        return this.f26826a;
    }

    public final int f() {
        return this.f26826a.e();
    }
}
