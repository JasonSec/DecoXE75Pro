package org.bouncycastle.asn1;

import java.io.IOException;

public class u1 extends d {
    public u1(byte b10, int i10) {
        super(b10, i10);
    }

    public u1(int i10) {
        super(d.a0(i10), d.e0(i10));
    }

    public u1(h hVar) throws IOException {
        super(hVar.o().G(j.f96487a), 0);
    }

    public u1(byte[] bArr) {
        this(bArr, 0);
    }

    public u1(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    u1(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    public static u1 h0(d dVar) {
        return (u1) dVar.W();
    }

    static u1 i0(z zVar) {
        return new u1(zVar.b0(), true);
    }

    public static u1 j0(Object obj) {
        if (obj == null || (obj instanceof u1)) {
            return (u1) obj;
        }
        if (obj instanceof d) {
            return h0((d) obj);
        }
        if (obj instanceof byte[]) {
            try {
                return h0((d) c0.V((byte[]) obj));
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static u1 k0(n0 n0Var, boolean z10) {
        c0 m02 = n0Var.m0();
        return (z10 || (m02 instanceof u1)) ? j0(m02) : i0(z.Z(m02));
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        byte[] bArr = this.f96085a;
        int length = bArr.length - 1;
        byte b10 = bArr[length];
        byte b11 = (byte) ((255 << (bArr[0] & 255)) & b10);
        if (b10 == b11) {
            b0Var.r(z10, 3, bArr);
        } else {
            b0Var.t(z10, 3, bArr, 0, length, b11);
        }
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
    public c0 W() {
        return this;
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return this;
    }
}
