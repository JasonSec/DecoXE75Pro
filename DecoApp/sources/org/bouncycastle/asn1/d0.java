package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Strings;

public abstract class d0 extends c0 implements k0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96086b = new a(d0.class, 19);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f96087a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return d0.Y(f2Var.b0());
        }
    }

    d0(String str, boolean z10) {
        if (!z10 || c0(str)) {
            this.f96087a = Strings.i(str);
            return;
        }
        throw new IllegalArgumentException("string contains illegal characters");
    }

    d0(byte[] bArr, boolean z10) {
        this.f96087a = z10 ? org.bouncycastle.util.a.p(bArr) : bArr;
    }

    static d0 Y(byte[] bArr) {
        return new i2(bArr, false);
    }

    public static d0 Z(Object obj) {
        if (obj == null || (obj instanceof d0)) {
            return (d0) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof d0) {
                return (d0) o10;
            }
        }
        if (obj instanceof byte[]) {
            try {
                return (d0) f96086b.c((byte[]) obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static d0 a0(n0 n0Var, boolean z10) {
        return (d0) f96086b.f(n0Var, z10);
    }

    public static boolean c0(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            char charAt = str.charAt(length);
            if (charAt > 127) {
                return false;
            }
            if (('a' > charAt || charAt > 'z') && (('A' > charAt || charAt > 'Z') && !(('0' <= charAt && charAt <= '9') || charAt == ' ' || charAt == ':' || charAt == '=' || charAt == '?'))) {
                switch (charAt) {
                    case '\'':
                    case '(':
                    case ')':
                        continue;
                    default:
                        switch (charAt) {
                            case '+':
                            case ',':
                            case '-':
                            case '.':
                            case '/':
                                break;
                            default:
                                return false;
                        }
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public final boolean J(c0 c0Var) {
        if (!(c0Var instanceof d0)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f96087a, ((d0) c0Var).f96087a);
    }

    /* access modifiers changed from: package-private */
    public final void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.r(z10, 19, this.f96087a);
    }

    /* access modifiers changed from: package-private */
    public final boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public final int Q(boolean z10) {
        return b0.i(z10, this.f96087a.length);
    }

    public final byte[] b0() {
        return org.bouncycastle.util.a.p(this.f96087a);
    }

    public final String getString() {
        return Strings.c(this.f96087a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.a.s0(this.f96087a);
    }

    public String toString() {
        return getString();
    }
}
