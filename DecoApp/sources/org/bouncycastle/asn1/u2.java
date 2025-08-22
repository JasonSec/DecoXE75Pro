package org.bouncycastle.asn1;

import java.io.IOException;

public class u2 extends d {
    public u2(byte b10, int i10) {
        super(b10, i10);
    }

    public u2(int i10) {
        super(d.a0(i10), d.e0(i10));
    }

    public u2(h hVar) throws IOException {
        super(hVar.o().G(j.f96487a), 0);
    }

    public u2(byte[] bArr) {
        this(bArr, 0);
    }

    public u2(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    u2(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    static void h0(b0 b0Var, boolean z10, byte b10, byte[] bArr, int i10, int i11) throws IOException {
        b0Var.p(z10, 3, b10, bArr, i10, i11);
    }

    static void i0(b0 b0Var, boolean z10, byte[] bArr, int i10, int i11) throws IOException {
        b0Var.s(z10, 3, bArr, i10, i11);
    }

    static int j0(boolean z10, int i10) {
        return b0.i(z10, i10);
    }

    static u2 k0(z zVar) {
        return new u2(zVar.b0(), true);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 3, this.f96085a);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) {
        return b0.i(z10, this.f96085a.length);
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return this;
    }
}
