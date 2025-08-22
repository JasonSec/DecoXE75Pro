package org.bouncycastle.asn1;

import java.io.IOException;

public final class x extends c0 {

    /* renamed from: b  reason: collision with root package name */
    static final t0 f97132b = new a(x.class, 7);

    /* renamed from: a  reason: collision with root package name */
    private final q f97133a;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 d(f0 f0Var) {
            return new x((q) q.f96907b.d(f0Var));
        }

        /* access modifiers changed from: package-private */
        public c0 e(f2 f2Var) {
            return new x((q) q.f96907b.e(f2Var));
        }
    }

    public x(q qVar) {
        if (qVar != null) {
            this.f97133a = qVar;
            return;
        }
        throw new NullPointerException("'baseGraphicString' cannot be null");
    }

    static x Y(byte[] bArr) {
        return new x(q.Y(bArr));
    }

    public static x a0(Object obj) {
        if (obj == null || (obj instanceof x)) {
            return (x) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof x) {
                return (x) o10;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (x) f97132b.c((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct object descriptor from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static x b0(n0 n0Var, boolean z10) {
        return (x) f97132b.f(n0Var, z10);
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (!(c0Var instanceof x)) {
            return false;
        }
        return this.f97133a.J(((x) c0Var).f97133a);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.v(z10, 7);
        this.f97133a.K(b0Var, false);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) {
        return this.f97133a.Q(z10);
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        q qVar = (q) this.f97133a.W();
        return qVar == this.f97133a ? this : new x(qVar);
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        q qVar = (q) this.f97133a.X();
        return qVar == this.f97133a ? this : new x(qVar);
    }

    public q Z() {
        return this.f97133a;
    }

    public int hashCode() {
        return ~this.f97133a.hashCode();
    }
}
