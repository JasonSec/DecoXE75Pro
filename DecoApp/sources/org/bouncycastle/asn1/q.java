package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Strings;

public abstract class q extends c0 implements k0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96907b = new a(q.class, 25);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f96908a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return q.Y(f2Var.b0());
        }
    }

    q(byte[] bArr, boolean z10) {
        if (bArr != null) {
            this.f96908a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
            return;
        }
        throw new NullPointerException("'contents' cannot be null");
    }

    static q Y(byte[] bArr) {
        return new b2(bArr, false);
    }

    public static q Z(Object obj) {
        if (obj == null || (obj instanceof q)) {
            return (q) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof q) {
                return (q) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (q) f96907b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static q a0(n0 n0Var, boolean z10) {
        return (q) f96907b.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public final boolean J(c0 c0Var) {
        if (!(c0Var instanceof q)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f96908a, ((q) c0Var).f96908a);
    }

    /* access modifiers changed from: package-private */
    public final void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 25, this.f96908a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final int Q(boolean z10) {
        return b0.i(z10, this.f96908a.length);
    }

    public final byte[] b0() {
        return org.bouncycastle.util.a.p(this.f96908a);
    }

    public final String getString() {
        return Strings.c(this.f96908a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.a.s0(this.f96908a);
    }
}
