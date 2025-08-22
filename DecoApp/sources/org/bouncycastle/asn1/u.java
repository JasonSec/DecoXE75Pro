package org.bouncycastle.asn1;

import java.io.IOException;

public abstract class u extends c0 {

    /* renamed from: a  reason: collision with root package name */
    static final t0 f97076a = new a(u.class, 5);

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return u.Y(f2Var.b0());
        }
    }

    u() {
    }

    static u Y(byte[] bArr) {
        if (bArr.length == 0) {
            return d2.f96091b;
        }
        throw new IllegalStateException("malformed NULL encoding encountered");
    }

    public static u Z(Object obj) {
        if (obj instanceof u) {
            return (u) obj;
        }
        if (obj == null) {
            return null;
        }
        try {
            return (u) f97076a.c((byte[]) obj);
        } catch (IOException e10) {
            throw new IllegalArgumentException("failed to construct NULL from byte[]: " + e10.getMessage());
        }
    }

    public static u a0(n0 n0Var, boolean z10) {
        return (u) f97076a.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        return c0Var instanceof u;
    }

    public int hashCode() {
        return -1;
    }

    public String toString() {
        return "NULL";
    }
}
