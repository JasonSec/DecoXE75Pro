package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Strings;

public abstract class v extends c0 implements k0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f97125b = new a(v.class, 18);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f97126a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return v.Y(f2Var.b0());
        }
    }

    v(String str, boolean z10) {
        if (!z10 || c0(str)) {
            this.f97126a = Strings.i(str);
            return;
        }
        throw new IllegalArgumentException("string contains illegal characters");
    }

    v(byte[] bArr, boolean z10) {
        this.f97126a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
    }

    static v Y(byte[] bArr) {
        return new e2(bArr, false);
    }

    public static v Z(Object obj) {
        if (obj == null || (obj instanceof v)) {
            return (v) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof v) {
                return (v) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (v) f97125b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static v a0(n0 n0Var, boolean z10) {
        return (v) f97125b.f(n0Var, z10);
    }

    public static boolean c0(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            char charAt = str.charAt(length);
            if (charAt > 127) {
                return false;
            }
            if (('0' > charAt || charAt > '9') && charAt != ' ') {
                return false;
            }
        }
        return true;
    }

    static boolean d0(byte[] bArr) {
        for (byte b10 : bArr) {
            if (b10 != 32) {
                switch (b10) {
                    case 48:
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                        break;
                    default:
                        return false;
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public final boolean J(c0 c0Var) {
        if (!(c0Var instanceof v)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f97126a, ((v) c0Var).f97126a);
    }

    /* access modifiers changed from: package-private */
    public final void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 18, this.f97126a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final int Q(boolean z10) {
        return b0.i(z10, this.f97126a.length);
    }

    public final byte[] b0() {
        return org.bouncycastle.util.a.p(this.f97126a);
    }

    public final String getString() {
        return Strings.c(this.f97126a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.a.s0(this.f97126a);
    }

    public String toString() {
        return getString();
    }
}
