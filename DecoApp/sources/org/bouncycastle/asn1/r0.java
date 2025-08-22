package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Strings;

public abstract class r0 extends c0 implements k0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96919b = new a(r0.class, 12);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f96920a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return r0.Y(f2Var.b0());
        }
    }

    r0(String str) {
        this(Strings.m(str), false);
    }

    r0(byte[] bArr, boolean z10) {
        this.f96920a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
    }

    static r0 Y(byte[] bArr) {
        return new p2(bArr, false);
    }

    public static r0 Z(Object obj) {
        if (obj == null || (obj instanceof r0)) {
            return (r0) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof r0) {
                return (r0) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (r0) f96919b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static r0 a0(n0 n0Var, boolean z10) {
        return (r0) f96919b.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public final boolean J(c0 c0Var) {
        if (!(c0Var instanceof r0)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f96920a, ((r0) c0Var).f96920a);
    }

    /* access modifiers changed from: package-private */
    public final void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 12, this.f96920a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final int Q(boolean z10) {
        return b0.i(z10, this.f96920a.length);
    }

    public final String getString() {
        return Strings.d(this.f96920a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.a.s0(this.f96920a);
    }

    public String toString() {
        return getString();
    }
}
