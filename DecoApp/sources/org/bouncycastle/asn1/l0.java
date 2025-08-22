package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Strings;

public abstract class l0 extends c0 implements k0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96509b = new a(l0.class, 20);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f96510a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return l0.Y(f2Var.b0());
        }
    }

    l0(String str) {
        this.f96510a = Strings.i(str);
    }

    l0(byte[] bArr, boolean z10) {
        this.f96510a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
    }

    static l0 Y(byte[] bArr) {
        return new m2(bArr, false);
    }

    public static l0 Z(Object obj) {
        if (obj == null || (obj instanceof l0)) {
            return (l0) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof l0) {
                return (l0) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (l0) f96509b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static l0 a0(n0 n0Var, boolean z10) {
        return (l0) f96509b.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public final boolean J(c0 c0Var) {
        if (!(c0Var instanceof l0)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f96510a, ((l0) c0Var).f96510a);
    }

    /* access modifiers changed from: package-private */
    public final void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 20, this.f96510a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final int Q(boolean z10) {
        return b0.i(z10, this.f96510a.length);
    }

    public final byte[] b0() {
        return org.bouncycastle.util.a.p(this.f96510a);
    }

    public final String getString() {
        return Strings.c(this.f96510a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.a.s0(this.f96510a);
    }

    public String toString() {
        return getString();
    }
}
