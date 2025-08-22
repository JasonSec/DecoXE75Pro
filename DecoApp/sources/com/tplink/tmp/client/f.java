package com.tplink.tmp.client;

import com.tplink.tmp.business.g;
import com.tplink.tmp.tmp.h0;
import io.reactivex.z;

public final class f implements g.b, h0.a {

    /* renamed from: a  reason: collision with root package name */
    private final h0 f57897a;

    /* renamed from: b  reason: collision with root package name */
    private g f57898b;

    public f(h0 h0Var) {
        this.f57897a = h0Var;
        h0Var.F0(this);
    }

    public z<byte[]> a(byte[] bArr) {
        return this.f57897a.o0(bArr);
    }

    public void b(g gVar) {
        this.f57898b = gVar;
    }

    public void c(Throwable th2) {
        g gVar = this.f57898b;
        if (gVar != null) {
            gVar.u(th2);
        }
    }

    public void close() {
        this.f57897a.I();
    }

    public void reset() {
        this.f57897a.u0((Throwable) null);
    }
}
