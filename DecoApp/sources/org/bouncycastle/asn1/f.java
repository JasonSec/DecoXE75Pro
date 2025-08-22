package org.bouncycastle.asn1;

import java.io.IOException;

public class f extends c0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f96344b = new a(f.class, 1);

    /* renamed from: c  reason: collision with root package name */
    private static final byte f96345c = 0;

    /* renamed from: d  reason: collision with root package name */
    private static final byte f96346d = -1;

    /* renamed from: e  reason: collision with root package name */
    public static final f f96347e = new f((byte) 0);

    /* renamed from: f  reason: collision with root package name */
    public static final f f96348f = new f((byte) -1);

    /* renamed from: a  reason: collision with root package name */
    private final byte f96349a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return f.Y(f2Var.b0());
        }
    }

    private f(byte b10) {
        this.f96349a = b10;
    }

    static f Y(byte[] bArr) {
        if (bArr.length == 1) {
            byte b10 = bArr[0];
            return b10 != -1 ? b10 != 0 ? new f(b10) : f96347e : f96348f;
        }
        throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
    }

    public static f Z(int i10) {
        return i10 != 0 ? f96348f : f96347e;
    }

    public static f a0(Object obj) {
        if (obj == null || (obj instanceof f)) {
            return (f) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return (f) f96344b.c((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct boolean from byte[]: " + e10.getMessage());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static f b0(n0 n0Var, boolean z10) {
        return (f) f96344b.f(n0Var, z10);
    }

    public static f c0(boolean z10) {
        return z10 ? f96348f : f96347e;
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        return (c0Var instanceof f) && d0() == ((f) c0Var).d0();
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.o(z10, 1, this.f96349a);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) {
        return b0.i(z10, 1);
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return d0() ? f96348f : f96347e;
    }

    public boolean d0() {
        return this.f96349a != 0;
    }

    public int hashCode() {
        return d0() ? 1 : 0;
    }

    public String toString() {
        return d0() ? "TRUE" : "FALSE";
    }
}
