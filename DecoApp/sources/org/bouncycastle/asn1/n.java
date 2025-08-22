package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Strings;

public abstract class n extends c0 implements k0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96561b = new a(n.class, 27);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f96562a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return n.Y(f2Var.b0());
        }
    }

    n(String str) {
        this.f96562a = Strings.i(str);
    }

    n(byte[] bArr, boolean z10) {
        this.f96562a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
    }

    static n Y(byte[] bArr) {
        return new y1(bArr, false);
    }

    public static n Z(Object obj) {
        if (obj == null || (obj instanceof n)) {
            return (n) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof n) {
                return (n) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (n) f96561b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static n a0(n0 n0Var, boolean z10) {
        return (n) f96561b.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public final boolean J(c0 c0Var) {
        if (!(c0Var instanceof n)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f96562a, ((n) c0Var).f96562a);
    }

    /* access modifiers changed from: package-private */
    public final void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 27, this.f96562a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final int Q(boolean z10) {
        return b0.i(z10, this.f96562a.length);
    }

    public final byte[] b0() {
        return org.bouncycastle.util.a.p(this.f96562a);
    }

    public final String getString() {
        return Strings.c(this.f96562a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.a.s0(this.f96562a);
    }

    public String toString() {
        return getString();
    }
}
