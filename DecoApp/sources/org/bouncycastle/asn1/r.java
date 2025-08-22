package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Strings;

public abstract class r extends c0 implements k0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96917b = new a(r.class, 22);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f96918a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return r.Y(f2Var.b0());
        }
    }

    r(String str, boolean z10) {
        if (str == null) {
            throw new NullPointerException("'string' cannot be null");
        } else if (!z10 || c0(str)) {
            this.f96918a = Strings.i(str);
        } else {
            throw new IllegalArgumentException("'string' contains illegal characters");
        }
    }

    r(byte[] bArr, boolean z10) {
        this.f96918a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
    }

    static r Y(byte[] bArr) {
        return new c2(bArr, false);
    }

    public static r Z(Object obj) {
        if (obj == null || (obj instanceof r)) {
            return (r) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof r) {
                return (r) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (r) f96917b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static r a0(n0 n0Var, boolean z10) {
        return (r) f96917b.f(n0Var, z10);
    }

    public static boolean c0(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) > 127) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public final boolean J(c0 c0Var) {
        if (!(c0Var instanceof r)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f96918a, ((r) c0Var).f96918a);
    }

    /* access modifiers changed from: package-private */
    public final void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 22, this.f96918a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final int Q(boolean z10) {
        return b0.i(z10, this.f96918a.length);
    }

    public final byte[] b0() {
        return org.bouncycastle.util.a.p(this.f96918a);
    }

    public final String getString() {
        return Strings.c(this.f96918a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.a.s0(this.f96918a);
    }

    public String toString() {
        return getString();
    }
}
