package org.bouncycastle.asn1;

import java.io.IOException;

public class o1 implements o0 {

    /* renamed from: a  reason: collision with root package name */
    final int f96623a;

    /* renamed from: b  reason: collision with root package name */
    final int f96624b;

    /* renamed from: c  reason: collision with root package name */
    final j0 f96625c;

    o1(int i10, int i11, j0 j0Var) {
        this.f96623a = i10;
        this.f96624b = i11;
        this.f96625c = j0Var;
    }

    public boolean a() {
        return true;
    }

    public boolean c(int i10, int i11) {
        return this.f96623a == i10 && this.f96624b == i11;
    }

    public h d() throws IOException {
        return this.f96625c.j();
    }

    public h f(int i10, boolean z10) throws IOException {
        if (128 == u()) {
            return m(z10, i10);
        }
        throw new ASN1Exception("this method only valid for CONTEXT_SPECIFIC tags");
    }

    public c0 k() throws IOException {
        return this.f96625c.c(this.f96623a, this.f96624b);
    }

    public h m(boolean z10, int i10) throws IOException {
        return z10 ? this.f96625c.h(i10) : this.f96625c.e(i10);
    }

    public int n() {
        return this.f96624b;
    }

    public c0 o() {
        try {
            return k();
        } catch (IOException e10) {
            throw new ASN1ParsingException(e10.getMessage());
        }
    }

    public o0 p(int i10, int i11) throws IOException {
        return 64 == i10 ? new z0(i11, this.f96625c) : new o1(i10, i11, this.f96625c);
    }

    public o0 t() throws IOException {
        return this.f96625c.i();
    }

    public int u() {
        return this.f96623a;
    }

    public boolean v(int i10) {
        return this.f96623a == 128 && this.f96624b == i10;
    }
}
