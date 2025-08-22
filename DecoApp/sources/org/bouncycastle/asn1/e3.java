package org.bouncycastle.asn1;

import java.io.IOException;

class e3 extends o1 {

    /* renamed from: d  reason: collision with root package name */
    private final boolean f96104d;

    e3(int i10, int i11, boolean z10, j0 j0Var) {
        super(i10, i11, j0Var);
        this.f96104d = z10;
    }

    public boolean a() {
        return this.f96104d;
    }

    public h d() throws IOException {
        if (this.f96104d) {
            return this.f96625c.j();
        }
        throw new IOException("Explicit tags must be constructed (see X.690 8.14.2)");
    }

    public c0 k() throws IOException {
        return this.f96625c.b(this.f96623a, this.f96624b, this.f96104d);
    }

    public h m(boolean z10, int i10) throws IOException {
        if (!z10) {
            return this.f96104d ? this.f96625c.d(i10) : this.f96625c.f(i10);
        }
        if (this.f96104d) {
            return this.f96625c.h(i10);
        }
        throw new IOException("Explicit tags must be constructed (see X.690 8.14.2)");
    }

    public o0 p(int i10, int i11) throws IOException {
        return 64 == i10 ? (t2) this.f96625c.b(i10, i11, this.f96104d) : new e3(i10, i11, this.f96104d, this.f96625c);
    }

    public o0 t() throws IOException {
        if (this.f96104d) {
            return this.f96625c.i();
        }
        throw new IOException("Explicit tags must be constructed (see X.690 8.14.2)");
    }
}
