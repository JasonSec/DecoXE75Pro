package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Strings;

public abstract class x0 extends c0 implements k0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f97134b = new a(x0.class, 26);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f97135a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return x0.Y(f2Var.b0());
        }
    }

    x0(String str) {
        this.f97135a = Strings.i(str);
    }

    x0(byte[] bArr, boolean z10) {
        this.f97135a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
    }

    static x0 Y(byte[] bArr) {
        return new s2(bArr, false);
    }

    public static x0 Z(Object obj) {
        if (obj == null || (obj instanceof x0)) {
            return (x0) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof x0) {
                return (x0) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (x0) f97134b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static x0 a0(n0 n0Var, boolean z10) {
        return (x0) f97134b.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public final boolean J(c0 c0Var) {
        if (!(c0Var instanceof x0)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f97135a, ((x0) c0Var).f97135a);
    }

    /* access modifiers changed from: package-private */
    public final void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 26, this.f97135a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final int Q(boolean z10) {
        return b0.i(z10, this.f97135a.length);
    }

    public final byte[] b0() {
        return org.bouncycastle.util.a.p(this.f97135a);
    }

    public final String getString() {
        return Strings.c(this.f97135a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.a.s0(this.f97135a);
    }

    public String toString() {
        return getString();
    }
}
