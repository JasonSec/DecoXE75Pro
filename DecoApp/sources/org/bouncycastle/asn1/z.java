package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.h;

public abstract class z extends c0 implements a0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f97801b = new a(z.class, 4);

    /* renamed from: c  reason: collision with root package name */
    static final byte[] f97802c = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    byte[] f97803a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 d(f0 f0Var) {
            return f0Var.h0();
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return f2Var;
        }
    }

    public z(byte[] bArr) {
        if (bArr != null) {
            this.f97803a = bArr;
            return;
        }
        throw new NullPointerException("'string' cannot be null");
    }

    static z Y(byte[] bArr) {
        return new f2(bArr);
    }

    public static z Z(Object obj) {
        if (obj == null || (obj instanceof z)) {
            return (z) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof z) {
                return (z) o10;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (z) f97801b.c((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static z a0(n0 n0Var, boolean z10) {
        return (z) f97801b.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (!(c0Var instanceof z)) {
            return false;
        }
        return org.bouncycastle.util.a.g(this.f97803a, ((z) c0Var).f97803a);
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return new f2(this.f97803a);
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return new f2(this.f97803a);
    }

    public InputStream b() {
        return new ByteArrayInputStream(this.f97803a);
    }

    public byte[] b0() {
        return this.f97803a;
    }

    public a0 c0() {
        return this;
    }

    public int hashCode() {
        return org.bouncycastle.util.a.s0(b0());
    }

    public c0 k() {
        return o();
    }

    public String toString() {
        return "#" + Strings.c(h.h(this.f97803a));
    }
}
