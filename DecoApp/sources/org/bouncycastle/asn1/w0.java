package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Strings;

public abstract class w0 extends c0 implements k0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f97129b = new a(w0.class, 21);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f97130a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return w0.Y(f2Var.b0());
        }
    }

    w0(byte[] bArr, boolean z10) {
        this.f97130a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
    }

    static w0 Y(byte[] bArr) {
        return new r2(bArr, false);
    }

    public static w0 Z(Object obj) {
        if (obj == null || (obj instanceof w0)) {
            return (w0) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof w0) {
                return (w0) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (w0) f97129b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static w0 a0(n0 n0Var, boolean z10) {
        return (w0) f97129b.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public final boolean J(c0 c0Var) {
        if (!(c0Var instanceof w0)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f97130a, ((w0) c0Var).f97130a);
    }

    /* access modifiers changed from: package-private */
    public final void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 21, this.f97130a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final int Q(boolean z10) {
        return b0.i(z10, this.f97130a.length);
    }

    public final byte[] b0() {
        return org.bouncycastle.util.a.p(this.f97130a);
    }

    public final String getString() {
        return Strings.c(this.f97130a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.a.s0(this.f97130a);
    }
}
