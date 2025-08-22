package jcifs.internal.smb2;

import jcifs.internal.smb2.d;
import tl.g;
import ul.f;

public abstract class c<T extends d> extends b implements ul.c, f<T> {

    /* renamed from: h1  reason: collision with root package name */
    private T f91297h1;

    /* renamed from: i1  reason: collision with root package name */
    private Integer f91298i1;

    protected c(g gVar) {
        super(gVar);
    }

    public c(g gVar, int i10) {
        super(gVar, i10);
    }

    public boolean E(ul.c cVar) {
        return A0().S(getClass().getSimpleName()) && A0().S(cVar.getClass().getSimpleName());
    }

    public final void K(ul.d dVar) {
        if (dVar == null || (dVar instanceof b)) {
            this.f91297h1 = (d) dVar;
            return;
        }
        throw new IllegalArgumentException("Incompatible response");
    }

    /* renamed from: L0 */
    public T f() {
        return this.f91297h1;
    }

    public ul.c S() {
        c<?> g12 = m();
        if (g12 != null) {
            j1((c<?>) null);
            g12.x0(4);
        }
        return g12;
    }

    public boolean f0() {
        return z0() != 0;
    }

    /* access modifiers changed from: protected */
    public abstract T f1(tl.d dVar, c<T> cVar);

    public final Integer g0() {
        return this.f91298i1;
    }

    /* renamed from: g1 */
    public c<?> m() {
        return (c) super.J0();
    }

    public void h0(int i10) {
        a1(i10);
    }

    /* renamed from: h1 */
    public c<T> T() {
        return this;
    }

    /* renamed from: i1 */
    public T i0(tl.d dVar) {
        T f12 = f1(dVar, this);
        if (f12 == null) {
            return null;
        }
        f12.b0(c());
        K(f12);
        c g12 = m();
        if (g12 instanceof c) {
            f12.Y0(g12.i0(dVar));
        }
        return f12;
    }

    public void j1(c<?> cVar) {
        super.Y0(cVar);
    }

    public final void k1(Integer num) {
        this.f91298i1 = num;
    }

    public int p(byte[] bArr, int i10) {
        int p10 = super.p(bArr, i10);
        int size = size();
        int I0 = I0();
        if (size == I0) {
            return p10;
        }
        throw new IllegalStateException(String.format("Wrong size calculation have %d expect %d", new Object[]{Integer.valueOf(size), Integer.valueOf(I0)}));
    }

    public ul.c r0() {
        return new e(A0(), h(), z0());
    }

    public int s() {
        return 1;
    }

    public boolean u() {
        return false;
    }

    public void x(int i10) {
        X0(i10);
    }
}
