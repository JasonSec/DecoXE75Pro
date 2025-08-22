package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.n;

public abstract class l extends c0 {

    /* renamed from: f  reason: collision with root package name */
    static final t0 f96503f = new a(l.class, 8);

    /* renamed from: a  reason: collision with root package name */
    y f96504a;

    /* renamed from: b  reason: collision with root package name */
    t f96505b;

    /* renamed from: c  reason: collision with root package name */
    c0 f96506c;

    /* renamed from: d  reason: collision with root package name */
    int f96507d;

    /* renamed from: e  reason: collision with root package name */
    c0 f96508e;

    static class a extends t0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* access modifiers changed from: package-private */
        public c0 d(f0 f0Var) {
            return f0Var.g0();
        }
    }

    l(f0 f0Var) {
        int i10 = 0;
        c0 j02 = j0(f0Var, 0);
        if (j02 instanceof y) {
            this.f96504a = (y) j02;
            j02 = j0(f0Var, 1);
            i10 = 1;
        }
        if (j02 instanceof t) {
            this.f96505b = (t) j02;
            i10++;
            j02 = j0(f0Var, i10);
        }
        if (!(j02 instanceof n0)) {
            this.f96506c = j02;
            i10++;
            j02 = j0(f0Var, i10);
        }
        if (f0Var.size() != i10 + 1) {
            throw new IllegalArgumentException("input sequence too large");
        } else if (j02 instanceof n0) {
            n0 n0Var = (n0) j02;
            this.f96507d = Z(n0Var.n());
            this.f96508e = f0(n0Var);
        } else {
            throw new IllegalArgumentException("No tagged object found in sequence. Structure doesn't seem to be of type External");
        }
    }

    l(y yVar, t tVar, c0 c0Var, int i10, c0 c0Var2) {
        this.f96504a = yVar;
        this.f96505b = tVar;
        this.f96506c = c0Var;
        this.f96507d = Z(i10);
        this.f96508e = a0(i10, c0Var2);
    }

    l(y yVar, t tVar, c0 c0Var, n2 n2Var) {
        this.f96504a = yVar;
        this.f96505b = tVar;
        this.f96506c = c0Var;
        this.f96507d = Z(n2Var.n());
        this.f96508e = f0(n2Var);
    }

    private static int Z(int i10) {
        if (i10 >= 0 && i10 <= 2) {
            return i10;
        }
        throw new IllegalArgumentException("invalid encoding value: " + i10);
    }

    private static c0 a0(int i10, c0 c0Var) {
        t0 t0Var;
        if (i10 == 1) {
            t0Var = z.f97801b;
        } else if (i10 != 2) {
            return c0Var;
        } else {
            t0Var = d.f96083b;
        }
        return t0Var.b(c0Var);
    }

    private static c0 f0(n0 n0Var) {
        int u10 = n0Var.u();
        int n10 = n0Var.n();
        if (128 != u10) {
            throw new IllegalArgumentException("invalid tag: " + v0.k(u10, n10));
        } else if (n10 == 0) {
            return n0Var.h0().o();
        } else {
            if (n10 == 1) {
                return z.a0(n0Var, false);
            }
            if (n10 == 2) {
                return d.c0(n0Var, false);
            }
            throw new IllegalArgumentException("invalid tag: " + v0.k(u10, n10));
        }
    }

    public static l h0(Object obj) {
        if (obj == null || (obj instanceof l)) {
            return (l) obj;
        }
        if (obj instanceof h) {
            c0 o10 = ((h) obj).o();
            if (o10 instanceof l) {
                return (l) o10;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (l) f96503f.c((byte[]) obj);
            } catch (IOException e10) {
                throw new IllegalArgumentException("failed to construct external from byte[]: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static l i0(n0 n0Var, boolean z10) {
        return (l) f96503f.f(n0Var, z10);
    }

    private static c0 j0(f0 f0Var, int i10) {
        if (f0Var.size() > i10) {
            return f0Var.c0(i10).o();
        }
        throw new IllegalArgumentException("too few objects in input sequence");
    }

    /* access modifiers changed from: package-private */
    public boolean J(c0 c0Var) {
        if (this == c0Var) {
            return true;
        }
        if (!(c0Var instanceof l)) {
            return false;
        }
        l lVar = (l) c0Var;
        return n.a(this.f96504a, lVar.f96504a) && n.a(this.f96505b, lVar.f96505b) && n.a(this.f96506c, lVar.f96506c) && this.f96507d == lVar.f96507d && this.f96508e.T(lVar.f96508e);
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        b0Var.v(z10, 40);
        Y().K(b0Var, false);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return true;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        return Y().Q(z10);
    }

    /* access modifiers changed from: package-private */
    public c0 W() {
        return new v1(this.f96504a, this.f96505b, this.f96506c, this.f96507d, this.f96508e);
    }

    /* access modifiers changed from: package-private */
    public c0 X() {
        return new w2(this.f96504a, this.f96505b, this.f96506c, this.f96507d, this.f96508e);
    }

    /* access modifiers changed from: package-private */
    public abstract f0 Y();

    public c0 b0() {
        return this.f96506c;
    }

    public y c0() {
        return this.f96504a;
    }

    public int d0() {
        return this.f96507d;
    }

    public c0 e0() {
        return this.f96508e;
    }

    public t g0() {
        return this.f96505b;
    }

    public int hashCode() {
        return (((n.b(this.f96504a) ^ n.b(this.f96505b)) ^ n.b(this.f96506c)) ^ this.f96507d) ^ this.f96508e.hashCode();
    }
}
