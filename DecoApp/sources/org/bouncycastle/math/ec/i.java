package org.bouncycastle.math.ec;

import io.netty.util.internal.StringUtil;
import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.crypto.n;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.f;

public abstract class i {

    /* renamed from: f  reason: collision with root package name */
    protected static final f[] f100275f = new f[0];

    /* renamed from: a  reason: collision with root package name */
    protected e f100276a;

    /* renamed from: b  reason: collision with root package name */
    protected f f100277b;

    /* renamed from: c  reason: collision with root package name */
    protected f f100278c;

    /* renamed from: d  reason: collision with root package name */
    protected f[] f100279d;

    /* renamed from: e  reason: collision with root package name */
    protected Hashtable f100280e;

    class a implements p {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f100281a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f100282b;

        a(boolean z10, boolean z11) {
            this.f100281a = z10;
            this.f100282b = z11;
        }

        public q a(q qVar) {
            y yVar = qVar instanceof y ? (y) qVar : null;
            if (yVar == null) {
                yVar = new y();
            }
            if (yVar.b()) {
                return yVar;
            }
            if (!yVar.a()) {
                if (this.f100281a || i.this.D()) {
                    yVar.d();
                } else {
                    yVar.e();
                    return yVar;
                }
            }
            if (this.f100282b && !yVar.c()) {
                if (!i.this.E()) {
                    yVar.e();
                    return yVar;
                }
                yVar.f();
            }
            return yVar;
        }
    }

    public static abstract class b extends i {
        protected b(e eVar, f fVar, f fVar2) {
            super(eVar, fVar, fVar2);
        }

        protected b(e eVar, f fVar, f fVar2, f[] fVarArr) {
            super(eVar, fVar, fVar2, fVarArr);
        }

        /* access modifiers changed from: protected */
        public boolean D() {
            f fVar;
            f fVar2;
            e i10 = i();
            f fVar3 = this.f100277b;
            f o10 = i10.o();
            f q10 = i10.q();
            int s10 = i10.s();
            if (s10 == 6) {
                f fVar4 = this.f100279d[0];
                boolean i11 = fVar4.i();
                if (fVar3.j()) {
                    f p10 = this.f100278c.p();
                    if (!i11) {
                        q10 = q10.k(fVar4.p());
                    }
                    return p10.equals(q10);
                }
                f fVar5 = this.f100278c;
                f p11 = fVar3.p();
                if (i11) {
                    fVar2 = fVar5.p().a(fVar5).a(o10);
                    fVar = p11.p().a(q10);
                } else {
                    f p12 = fVar4.p();
                    f p13 = p12.p();
                    fVar2 = fVar5.a(fVar4).m(fVar5, o10, p12);
                    fVar = p11.r(q10, p13);
                }
                return fVar2.k(p11).equals(fVar);
            }
            f fVar6 = this.f100278c;
            f k10 = fVar6.a(fVar3).k(fVar6);
            if (s10 != 0) {
                if (s10 == 1) {
                    f fVar7 = this.f100279d[0];
                    if (!fVar7.i()) {
                        f k11 = fVar7.k(fVar7.p());
                        k10 = k10.k(fVar7);
                        o10 = o10.k(fVar7);
                        q10 = q10.k(k11);
                    }
                } else {
                    throw new IllegalStateException("unsupported coordinate system");
                }
            }
            return k10.equals(fVar3.a(o10).k(fVar3.p()).a(q10));
        }

        /* access modifiers changed from: protected */
        public boolean E() {
            BigInteger r10 = this.f100276a.r();
            if (d.f100196c.equals(r10)) {
                return ((f.a) B().f()).y() != 0;
            }
            if (!d.f100198e.equals(r10)) {
                return i.super.E();
            }
            i B = B();
            f f10 = B.f();
            e eVar = this.f100276a;
            f O = ((e.b) eVar).O(f10.a(eVar.o()));
            if (O == null) {
                return false;
            }
            return ((f.a) f10.k(O).a(B.g())).y() == 0;
        }

        public i F(f fVar) {
            if (v()) {
                return this;
            }
            int j10 = j();
            if (j10 == 5) {
                f n10 = n();
                f o10 = o();
                return i().j(n10, o10.a(n10).d(fVar).a(n10.k(fVar)), p());
            } else if (j10 != 6) {
                return i.super.F(fVar);
            } else {
                f n11 = n();
                f o11 = o();
                f fVar2 = p()[0];
                f k10 = n11.k(fVar.p());
                f a10 = o11.a(n11).a(k10);
                f k11 = fVar2.k(fVar);
                return i().j(k10, a10, new f[]{k11});
            }
        }

        public i G(f fVar) {
            return F(fVar);
        }

        public i H(f fVar) {
            if (v()) {
                return this;
            }
            int j10 = j();
            if (j10 != 5 && j10 != 6) {
                return i.super.H(fVar);
            }
            f n10 = n();
            return i().j(n10, o().a(n10).k(fVar).a(n10), p());
        }

        public i I(f fVar) {
            return H(fVar);
        }

        public i J(i iVar) {
            return iVar.v() ? this : a(iVar.A());
        }

        public b O() {
            i i10;
            if (v()) {
                return this;
            }
            e i11 = i();
            int s10 = i11.s();
            f fVar = this.f100277b;
            if (s10 != 0) {
                if (s10 != 1) {
                    if (s10 != 5) {
                        if (s10 != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                }
                f fVar2 = this.f100278c;
                f fVar3 = this.f100279d[0];
                i10 = i11.j(fVar.p(), fVar2.p(), new f[]{fVar3.p()});
                return (b) i10;
            }
            i10 = i11.i(fVar.p(), this.f100278c.p());
            return (b) i10;
        }

        public b P(int i10) {
            i i11;
            if (v()) {
                return this;
            }
            e i12 = i();
            int s10 = i12.s();
            f fVar = this.f100277b;
            if (s10 != 0) {
                if (s10 != 1) {
                    if (s10 != 5) {
                        if (s10 != 6) {
                            throw new IllegalStateException("unsupported coordinate system");
                        }
                    }
                }
                f fVar2 = this.f100278c;
                f fVar3 = this.f100279d[0];
                i11 = i12.j(fVar.s(i10), fVar2.s(i10), new f[]{fVar3.s(i10)});
                return (b) i11;
            }
            i11 = i12.i(fVar.s(i10), this.f100278c.s(i10));
            return (b) i11;
        }
    }

    public static abstract class c extends i {
        protected c(e eVar, f fVar, f fVar2) {
            super(eVar, fVar, fVar2);
        }

        protected c(e eVar, f fVar, f fVar2, f[] fVarArr) {
            super(eVar, fVar, fVar2, fVarArr);
        }

        /* access modifiers changed from: protected */
        public boolean D() {
            f fVar = this.f100277b;
            f fVar2 = this.f100278c;
            f o10 = this.f100276a.o();
            f q10 = this.f100276a.q();
            f p10 = fVar2.p();
            int j10 = j();
            if (j10 != 0) {
                if (j10 == 1) {
                    f fVar3 = this.f100279d[0];
                    if (!fVar3.i()) {
                        f p11 = fVar3.p();
                        f k10 = fVar3.k(p11);
                        p10 = p10.k(fVar3);
                        o10 = o10.k(p11);
                        q10 = q10.k(k10);
                    }
                } else if (j10 == 2 || j10 == 3 || j10 == 4) {
                    f fVar4 = this.f100279d[0];
                    if (!fVar4.i()) {
                        f p12 = fVar4.p();
                        f p13 = p12.p();
                        f k11 = p12.k(p13);
                        o10 = o10.k(p13);
                        q10 = q10.k(k11);
                    }
                } else {
                    throw new IllegalStateException("unsupported coordinate system");
                }
            }
            return p10.equals(fVar.p().a(o10).k(fVar).a(q10));
        }

        public i J(i iVar) {
            return iVar.v() ? this : a(iVar.A());
        }

        /* access modifiers changed from: protected */
        public boolean h() {
            return g().u();
        }
    }

    public static class d extends b {
        d(e eVar, f fVar, f fVar2) {
            super(eVar, fVar, fVar2);
        }

        d(e eVar, f fVar, f fVar2, f[] fVarArr) {
            super(eVar, fVar, fVar2, fVarArr);
        }

        public i A() {
            if (v()) {
                return this;
            }
            f fVar = this.f100277b;
            if (fVar.j()) {
                return this;
            }
            int j10 = j();
            if (j10 == 0) {
                return new d(this.f100276a, fVar, this.f100278c.a(fVar));
            } else if (j10 == 1) {
                f fVar2 = this.f100278c;
                f fVar3 = this.f100279d[0];
                return new d(this.f100276a, fVar, fVar2.a(fVar), new f[]{fVar3});
            } else if (j10 == 5) {
                return new d(this.f100276a, fVar, this.f100278c.b());
            } else if (j10 == 6) {
                f fVar4 = this.f100278c;
                f fVar5 = this.f100279d[0];
                return new d(this.f100276a, fVar, fVar4.a(fVar5), new f[]{fVar5});
            } else {
                throw new IllegalStateException("unsupported coordinate system");
            }
        }

        public i M() {
            f fVar;
            if (v()) {
                return this;
            }
            e i10 = i();
            f fVar2 = this.f100277b;
            if (fVar2.j()) {
                return i10.w();
            }
            int s10 = i10.s();
            if (s10 == 0) {
                f a10 = this.f100278c.d(fVar2).a(fVar2);
                f a11 = a10.p().a(a10).a(i10.o());
                return new d(i10, a11, fVar2.r(a11, a10.b()));
            } else if (s10 == 1) {
                f fVar3 = this.f100278c;
                f fVar4 = this.f100279d[0];
                boolean i11 = fVar4.i();
                f k10 = i11 ? fVar2 : fVar2.k(fVar4);
                if (!i11) {
                    fVar3 = fVar3.k(fVar4);
                }
                f p10 = fVar2.p();
                f a12 = p10.a(fVar3);
                f p11 = k10.p();
                f a13 = a12.a(k10);
                f m10 = a13.m(a12, p11, i10.o());
                return new d(i10, k10.k(m10), p10.p().m(k10, m10, a13), new f[]{k10.k(p11)});
            } else if (s10 == 6) {
                f fVar5 = this.f100278c;
                f fVar6 = this.f100279d[0];
                boolean i12 = fVar6.i();
                f k11 = i12 ? fVar5 : fVar5.k(fVar6);
                f p12 = i12 ? fVar6 : fVar6.p();
                f o10 = i10.o();
                f k12 = i12 ? o10 : o10.k(p12);
                f a14 = fVar5.p().a(k11).a(k12);
                if (a14.j()) {
                    return new d(i10, a14, i10.q().o());
                }
                f p13 = a14.p();
                f k13 = i12 ? a14 : a14.k(p12);
                f q10 = i10.q();
                if (q10.c() < (i10.v() >> 1)) {
                    f p14 = fVar5.a(fVar2).p();
                    fVar = p14.a(a14).a(p12).k(p14).a(q10.i() ? k12.a(p12).p() : k12.r(q10, p12.p())).a(p13);
                    if (!o10.j()) {
                        if (!o10.i()) {
                            fVar = fVar.a(o10.b().k(k13));
                        }
                        return new d(i10, p13, fVar, new f[]{k13});
                    }
                } else {
                    if (!i12) {
                        fVar2 = fVar2.k(fVar6);
                    }
                    fVar = fVar2.r(a14, k11).a(p13);
                }
                fVar = fVar.a(k13);
                return new d(i10, p13, fVar, new f[]{k13});
            } else {
                throw new IllegalStateException("unsupported coordinate system");
            }
        }

        public i N(i iVar) {
            if (v()) {
                return iVar;
            }
            if (iVar.v()) {
                return M();
            }
            e i10 = i();
            f fVar = this.f100277b;
            if (fVar.j()) {
                return iVar;
            }
            if (i10.s() != 6) {
                return M().a(iVar);
            }
            f fVar2 = iVar.f100277b;
            f fVar3 = iVar.f100279d[0];
            if (fVar2.j() || !fVar3.i()) {
                return M().a(iVar);
            }
            f fVar4 = this.f100278c;
            f fVar5 = this.f100279d[0];
            f fVar6 = iVar.f100278c;
            f p10 = fVar.p();
            f p11 = fVar4.p();
            f p12 = fVar5.p();
            f a10 = i10.o().k(p12).a(p11).a(fVar4.k(fVar5));
            f b10 = fVar6.b();
            f m10 = i10.o().a(b10).k(p12).a(p11).m(a10, p10, p12);
            f k10 = fVar2.k(p12);
            f p13 = k10.a(a10).p();
            if (p13.j()) {
                return m10.j() ? iVar.M() : i10.w();
            }
            if (m10.j()) {
                return new d(i10, m10, i10.q().o());
            }
            f k11 = m10.p().k(k10);
            f k12 = m10.k(p13).k(p12);
            return new d(i10, k11, m10.a(p13).p().m(a10, b10, k12), new f[]{k12});
        }

        public i a(i iVar) {
            f fVar;
            f fVar2;
            f fVar3;
            f fVar4;
            f fVar5;
            f fVar6;
            i iVar2 = iVar;
            if (v()) {
                return iVar2;
            }
            if (iVar.v()) {
                return this;
            }
            e i10 = i();
            int s10 = i10.s();
            f fVar7 = this.f100277b;
            f fVar8 = iVar2.f100277b;
            if (s10 == 0) {
                f fVar9 = this.f100278c;
                f fVar10 = iVar2.f100278c;
                f a10 = fVar7.a(fVar8);
                f a11 = fVar9.a(fVar10);
                if (a10.j()) {
                    return a11.j() ? M() : i10.w();
                }
                f d10 = a11.d(a10);
                f a12 = d10.p().a(d10).a(a10).a(i10.o());
                return new d(i10, a12, d10.k(fVar7.a(a12)).a(a12).a(fVar9));
            } else if (s10 == 1) {
                f fVar11 = this.f100278c;
                f fVar12 = this.f100279d[0];
                f fVar13 = iVar2.f100278c;
                f fVar14 = iVar2.f100279d[0];
                boolean i11 = fVar14.i();
                f a13 = fVar12.k(fVar13).a(i11 ? fVar11 : fVar11.k(fVar14));
                f a14 = fVar12.k(fVar8).a(i11 ? fVar7 : fVar7.k(fVar14));
                if (a14.j()) {
                    return a13.j() ? M() : i10.w();
                }
                f p10 = a14.p();
                f k10 = p10.k(a14);
                if (!i11) {
                    fVar12 = fVar12.k(fVar14);
                }
                f a15 = a13.a(a14);
                f a16 = a15.m(a13, p10, i10.o()).k(fVar12).a(k10);
                f k11 = a14.k(a16);
                if (!i11) {
                    p10 = p10.k(fVar14);
                }
                return new d(i10, k11, a13.m(fVar7, a14, fVar11).m(p10, a15, a16), new f[]{k10.k(fVar12)});
            } else if (s10 != 6) {
                throw new IllegalStateException("unsupported coordinate system");
            } else if (fVar7.j()) {
                return fVar8.j() ? i10.w() : iVar2.a(this);
            } else {
                f fVar15 = this.f100278c;
                f fVar16 = this.f100279d[0];
                f fVar17 = iVar2.f100278c;
                f fVar18 = iVar2.f100279d[0];
                boolean i12 = fVar16.i();
                if (!i12) {
                    fVar2 = fVar8.k(fVar16);
                    fVar = fVar17.k(fVar16);
                } else {
                    fVar2 = fVar8;
                    fVar = fVar17;
                }
                boolean i13 = fVar18.i();
                if (!i13) {
                    fVar7 = fVar7.k(fVar18);
                    fVar3 = fVar15.k(fVar18);
                } else {
                    fVar3 = fVar15;
                }
                f a17 = fVar3.a(fVar);
                f a18 = fVar7.a(fVar2);
                if (a18.j()) {
                    return a17.j() ? M() : i10.w();
                }
                if (fVar8.j()) {
                    i B = B();
                    f q10 = B.q();
                    f r10 = B.r();
                    f d11 = r10.a(fVar17).d(q10);
                    fVar4 = d11.p().a(d11).a(q10).a(i10.o());
                    if (fVar4.j()) {
                        return new d(i10, fVar4, i10.q().o());
                    }
                    fVar6 = d11.k(q10.a(fVar4)).a(fVar4).a(r10).d(fVar4).a(fVar4);
                    fVar5 = i10.n(d.f100195b);
                } else {
                    f p11 = a18.p();
                    f k12 = a17.k(fVar7);
                    f k13 = a17.k(fVar2);
                    f k14 = k12.k(k13);
                    if (k14.j()) {
                        return new d(i10, k14, i10.q().o());
                    }
                    f k15 = a17.k(p11);
                    f k16 = !i13 ? k15.k(fVar18) : k15;
                    f r11 = k13.a(p11).r(k16, fVar15.a(fVar16));
                    if (!i12) {
                        k16 = k16.k(fVar16);
                    }
                    fVar4 = k14;
                    f fVar19 = r11;
                    fVar5 = k16;
                    fVar6 = fVar19;
                }
                return new d(i10, fVar4, fVar6, new f[]{fVar5});
            }
        }

        /* access modifiers changed from: protected */
        public i d() {
            return new d((e) null, f(), g());
        }

        /* access modifiers changed from: protected */
        public boolean h() {
            f n10 = n();
            if (n10.j()) {
                return false;
            }
            f o10 = o();
            int j10 = j();
            return (j10 == 5 || j10 == 6) ? o10.u() != n10.u() : o10.d(n10).u();
        }

        public f r() {
            int j10 = j();
            if (j10 != 5 && j10 != 6) {
                return this.f100278c;
            }
            f fVar = this.f100277b;
            f fVar2 = this.f100278c;
            if (v() || fVar.j()) {
                return fVar2;
            }
            f k10 = fVar2.a(fVar).k(fVar);
            if (6 != j10) {
                return k10;
            }
            f fVar3 = this.f100279d[0];
            return !fVar3.i() ? k10.d(fVar3) : k10;
        }
    }

    public static class e extends c {
        e(e eVar, f fVar, f fVar2) {
            super(eVar, fVar, fVar2);
        }

        e(e eVar, f fVar, f fVar2, f[] fVarArr) {
            super(eVar, fVar, fVar2, fVarArr);
        }

        public i A() {
            if (v()) {
                return this;
            }
            e i10 = i();
            return i10.s() != 0 ? new e(i10, this.f100277b, this.f100278c.n(), this.f100279d) : new e(i10, this.f100277b, this.f100278c.n());
        }

        public i K() {
            if (v()) {
                return this;
            }
            f fVar = this.f100278c;
            if (fVar.j()) {
                return this;
            }
            e i10 = i();
            int s10 = i10.s();
            if (s10 != 0) {
                return s10 != 4 ? M().a(this) : U(false).a(this);
            }
            f fVar2 = this.f100277b;
            f V = V(fVar);
            f p10 = V.p();
            f a10 = T(fVar2.p()).a(i().o());
            f t10 = T(fVar2).k(p10).t(a10.p());
            if (t10.j()) {
                return i().w();
            }
            f h10 = t10.k(V).h();
            f k10 = t10.k(h10).k(a10);
            f t11 = p10.p().k(h10).t(k10);
            f a11 = t11.t(k10).k(k10.a(t11)).a(fVar2);
            return new e(i10, a11, fVar2.t(a11).k(t11).t(fVar));
        }

        public i L(int i10) {
            f fVar;
            int i11 = i10;
            if (i11 < 0) {
                throw new IllegalArgumentException("'e' cannot be negative");
            } else if (i11 == 0 || v()) {
                return this;
            } else {
                if (i11 == 1) {
                    return M();
                }
                e i12 = i();
                f fVar2 = this.f100278c;
                if (fVar2.j()) {
                    return i12.w();
                }
                int s10 = i12.s();
                f o10 = i12.o();
                f fVar3 = this.f100277b;
                f[] fVarArr = this.f100279d;
                f n10 = fVarArr.length < 1 ? i12.n(d.f100195b) : fVarArr[0];
                if (!n10.i() && s10 != 0) {
                    if (s10 == 1) {
                        fVar = n10.p();
                        fVar3 = fVar3.k(n10);
                        fVar2 = fVar2.k(fVar);
                    } else if (s10 == 2) {
                        fVar = null;
                    } else if (s10 == 4) {
                        o10 = S();
                    } else {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    o10 = O(n10, fVar);
                }
                int i13 = 0;
                while (i13 < i11) {
                    if (fVar2.j()) {
                        return i12.w();
                    }
                    f T = T(fVar3.p());
                    f V = V(fVar2);
                    f k10 = V.k(fVar2);
                    f V2 = V(fVar3.k(k10));
                    f V3 = V(k10.p());
                    if (!o10.j()) {
                        T = T.a(o10);
                        o10 = V(V3.k(o10));
                    }
                    f t10 = T.p().t(V(V2));
                    fVar2 = T.k(V2.t(t10)).t(V3);
                    n10 = n10.i() ? V : V.k(n10);
                    i13++;
                    fVar3 = t10;
                }
                if (s10 == 0) {
                    f h10 = n10.h();
                    f p10 = h10.p();
                    return new e(i12, fVar3.k(p10), fVar2.k(p10.k(h10)));
                } else if (s10 == 1) {
                    return new e(i12, fVar3.k(n10), fVar2, new f[]{n10.k(n10.p())});
                } else if (s10 == 2) {
                    return new e(i12, fVar3, fVar2, new f[]{n10});
                } else if (s10 == 4) {
                    return new e(i12, fVar3, fVar2, new f[]{n10, o10});
                } else {
                    throw new IllegalStateException("unsupported coordinate system");
                }
            }
        }

        public i M() {
            f fVar;
            f fVar2;
            if (v()) {
                return this;
            }
            e i10 = i();
            f fVar3 = this.f100278c;
            if (fVar3.j()) {
                return i10.w();
            }
            int s10 = i10.s();
            f fVar4 = this.f100277b;
            if (s10 == 0) {
                f d10 = T(fVar4.p()).a(i().o()).d(V(fVar3));
                f t10 = d10.p().t(V(fVar4));
                return new e(i10, t10, d10.k(fVar4.t(t10)).t(fVar3));
            } else if (s10 == 1) {
                f fVar5 = this.f100279d[0];
                boolean i11 = fVar5.i();
                f o10 = i10.o();
                if (!o10.j() && !i11) {
                    o10 = o10.k(fVar5.p());
                }
                f a10 = o10.a(T(fVar4.p()));
                f k10 = i11 ? fVar3 : fVar3.k(fVar5);
                f p10 = i11 ? fVar3.p() : k10.k(fVar3);
                f R = R(fVar4.k(p10));
                f t11 = a10.p().t(V(R));
                f V = V(k10);
                f k11 = t11.k(V);
                f V2 = V(p10);
                return new e(i10, k11, R.t(t11).k(a10).t(V(V2.p())), new f[]{V(i11 ? V(V2) : V.p()).k(k10)});
            } else if (s10 == 2) {
                f fVar6 = this.f100279d[0];
                boolean i12 = fVar6.i();
                f p11 = fVar3.p();
                f p12 = p11.p();
                f o11 = i10.o();
                f n10 = o11.n();
                if (n10.v().equals(BigInteger.valueOf(3))) {
                    f p13 = i12 ? fVar6 : fVar6.p();
                    fVar = T(fVar4.a(p13).k(fVar4.t(p13)));
                    fVar2 = p11.k(fVar4);
                } else {
                    f T = T(fVar4.p());
                    if (!i12) {
                        if (!o11.j()) {
                            f p14 = fVar6.p().p();
                            if (n10.c() < o11.c()) {
                                fVar = T.t(p14.k(n10));
                            } else {
                                o11 = p14.k(o11);
                            }
                        } else {
                            fVar = T;
                        }
                        fVar2 = fVar4.k(p11);
                    }
                    fVar = T.a(o11);
                    fVar2 = fVar4.k(p11);
                }
                f R2 = R(fVar2);
                f t12 = fVar.p().t(V(R2));
                f t13 = R2.t(t12).k(fVar).t(Q(p12));
                f V3 = V(fVar3);
                if (!i12) {
                    V3 = V3.k(fVar6);
                }
                return new e(i10, t12, t13, new f[]{V3});
            } else if (s10 == 4) {
                return U(true);
            } else {
                throw new IllegalStateException("unsupported coordinate system");
            }
        }

        public i N(i iVar) {
            if (this == iVar) {
                return K();
            }
            if (v()) {
                return iVar;
            }
            if (iVar.v()) {
                return M();
            }
            f fVar = this.f100278c;
            if (fVar.j()) {
                return iVar;
            }
            e i10 = i();
            int s10 = i10.s();
            if (s10 != 0) {
                return s10 != 4 ? M().a(iVar) : U(false).a(iVar);
            }
            f fVar2 = this.f100277b;
            f fVar3 = iVar.f100277b;
            f fVar4 = iVar.f100278c;
            f t10 = fVar3.t(fVar2);
            f t11 = fVar4.t(fVar);
            if (t10.j()) {
                return t11.j() ? K() : this;
            }
            f p10 = t10.p();
            f t12 = p10.k(V(fVar2).a(fVar3)).t(t11.p());
            if (t12.j()) {
                return i10.w();
            }
            f h10 = t12.k(t10).h();
            f k10 = t12.k(h10).k(t11);
            f t13 = V(fVar).k(p10).k(t10).k(h10).t(k10);
            f a10 = t13.t(k10).k(k10.a(t13)).a(fVar3);
            return new e(i10, a10, fVar2.t(a10).k(t13).t(fVar));
        }

        /* access modifiers changed from: protected */
        public f O(f fVar, f fVar2) {
            f o10 = i().o();
            if (o10.j() || fVar.i()) {
                return o10;
            }
            if (fVar2 == null) {
                fVar2 = fVar.p();
            }
            f p10 = fVar2.p();
            f n10 = o10.n();
            return n10.c() < o10.c() ? p10.k(n10).n() : p10.k(o10);
        }

        /* access modifiers changed from: protected */
        public f P(f fVar, f fVar2, f fVar3, f fVar4) {
            return fVar.a(fVar2).p().t(fVar3).t(fVar4);
        }

        /* access modifiers changed from: protected */
        public f Q(f fVar) {
            return R(V(fVar));
        }

        /* access modifiers changed from: protected */
        public f R(f fVar) {
            return V(V(fVar));
        }

        /* access modifiers changed from: protected */
        public f S() {
            f[] fVarArr = this.f100279d;
            f fVar = fVarArr[1];
            if (fVar != null) {
                return fVar;
            }
            f O = O(fVarArr[0], (f) null);
            fVarArr[1] = O;
            return O;
        }

        /* access modifiers changed from: protected */
        public f T(f fVar) {
            return V(fVar).a(fVar);
        }

        /* access modifiers changed from: protected */
        public e U(boolean z10) {
            f fVar = this.f100277b;
            f fVar2 = this.f100278c;
            f fVar3 = this.f100279d[0];
            f S = S();
            f a10 = T(fVar.p()).a(S);
            f V = V(fVar2);
            f k10 = V.k(fVar2);
            f V2 = V(fVar.k(k10));
            f t10 = a10.p().t(V(V2));
            f V3 = V(k10.p());
            f t11 = a10.k(V2.t(t10)).t(V3);
            f V4 = z10 ? V(V3.k(S)) : null;
            if (!fVar3.i()) {
                V = V.k(fVar3);
            }
            return new e(i(), t10, t11, new f[]{V, V4});
        }

        /* access modifiers changed from: protected */
        public f V(f fVar) {
            return fVar.a(fVar);
        }

        /* JADX WARNING: type inference failed for: r17v0, types: [org.bouncycastle.math.ec.i] */
        /* JADX WARNING: Removed duplicated region for block: B:56:0x0128  */
        /* JADX WARNING: Removed duplicated region for block: B:57:0x0136  */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public org.bouncycastle.math.ec.i a(org.bouncycastle.math.ec.i r17) {
            /*
                r16 = this;
                r0 = r16
                r1 = r17
                boolean r2 = r16.v()
                if (r2 == 0) goto L_0x000b
                return r1
            L_0x000b:
                boolean r2 = r17.v()
                if (r2 == 0) goto L_0x0012
                return r0
            L_0x0012:
                if (r0 != r1) goto L_0x0019
                org.bouncycastle.math.ec.i r1 = r16.M()
                return r1
            L_0x0019:
                org.bouncycastle.math.ec.e r2 = r16.i()
                int r3 = r2.s()
                org.bouncycastle.math.ec.f r4 = r0.f100277b
                org.bouncycastle.math.ec.f r5 = r0.f100278c
                org.bouncycastle.math.ec.f r6 = r1.f100277b
                org.bouncycastle.math.ec.f r7 = r1.f100278c
                if (r3 == 0) goto L_0x01d4
                r8 = 1
                r9 = 0
                if (r3 == r8) goto L_0x0142
                r10 = 4
                r11 = 2
                if (r3 == r11) goto L_0x003e
                if (r3 != r10) goto L_0x0036
                goto L_0x003e
            L_0x0036:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "unsupported coordinate system"
                r1.<init>(r2)
                throw r1
            L_0x003e:
                org.bouncycastle.math.ec.f[] r12 = r0.f100279d
                r12 = r12[r9]
                org.bouncycastle.math.ec.f[] r1 = r1.f100279d
                r1 = r1[r9]
                boolean r13 = r12.i()
                if (r13 != 0) goto L_0x00a3
                boolean r15 = r12.equals(r1)
                if (r15 == 0) goto L_0x00a3
                org.bouncycastle.math.ec.f r1 = r4.t(r6)
                org.bouncycastle.math.ec.f r7 = r5.t(r7)
                boolean r13 = r1.j()
                if (r13 == 0) goto L_0x0070
                boolean r1 = r7.j()
                if (r1 == 0) goto L_0x006b
                org.bouncycastle.math.ec.i r1 = r16.M()
                return r1
            L_0x006b:
                org.bouncycastle.math.ec.i r1 = r2.w()
                return r1
            L_0x0070:
                org.bouncycastle.math.ec.f r13 = r1.p()
                org.bouncycastle.math.ec.f r4 = r4.k(r13)
                org.bouncycastle.math.ec.f r6 = r6.k(r13)
                org.bouncycastle.math.ec.f r13 = r4.t(r6)
                org.bouncycastle.math.ec.f r5 = r13.k(r5)
                org.bouncycastle.math.ec.f r13 = r7.p()
                org.bouncycastle.math.ec.f r13 = r13.t(r4)
                org.bouncycastle.math.ec.f r6 = r13.t(r6)
                org.bouncycastle.math.ec.f r4 = r4.t(r6)
                org.bouncycastle.math.ec.f r4 = r4.k(r7)
                org.bouncycastle.math.ec.f r4 = r4.t(r5)
                org.bouncycastle.math.ec.f r1 = r1.k(r12)
            L_0x00a0:
                r14 = 0
                goto L_0x0126
            L_0x00a3:
                if (r13 == 0) goto L_0x00a6
                goto L_0x00b6
            L_0x00a6:
                org.bouncycastle.math.ec.f r15 = r12.p()
                org.bouncycastle.math.ec.f r6 = r15.k(r6)
                org.bouncycastle.math.ec.f r15 = r15.k(r12)
                org.bouncycastle.math.ec.f r7 = r15.k(r7)
            L_0x00b6:
                boolean r15 = r1.i()
                if (r15 == 0) goto L_0x00bd
                goto L_0x00cd
            L_0x00bd:
                org.bouncycastle.math.ec.f r14 = r1.p()
                org.bouncycastle.math.ec.f r4 = r14.k(r4)
                org.bouncycastle.math.ec.f r14 = r14.k(r1)
                org.bouncycastle.math.ec.f r5 = r14.k(r5)
            L_0x00cd:
                org.bouncycastle.math.ec.f r6 = r4.t(r6)
                org.bouncycastle.math.ec.f r7 = r5.t(r7)
                boolean r14 = r6.j()
                if (r14 == 0) goto L_0x00eb
                boolean r1 = r7.j()
                if (r1 == 0) goto L_0x00e6
                org.bouncycastle.math.ec.i r1 = r16.M()
                return r1
            L_0x00e6:
                org.bouncycastle.math.ec.i r1 = r2.w()
                return r1
            L_0x00eb:
                org.bouncycastle.math.ec.f r14 = r6.p()
                org.bouncycastle.math.ec.f r8 = r14.k(r6)
                org.bouncycastle.math.ec.f r4 = r14.k(r4)
                org.bouncycastle.math.ec.f r9 = r7.p()
                org.bouncycastle.math.ec.f r9 = r9.a(r8)
                org.bouncycastle.math.ec.f r11 = r0.V(r4)
                org.bouncycastle.math.ec.f r9 = r9.t(r11)
                org.bouncycastle.math.ec.f r4 = r4.t(r9)
                org.bouncycastle.math.ec.f r4 = r4.l(r7, r8, r5)
                if (r13 != 0) goto L_0x0116
                org.bouncycastle.math.ec.f r5 = r6.k(r12)
                goto L_0x0117
            L_0x0116:
                r5 = r6
            L_0x0117:
                if (r15 != 0) goto L_0x011e
                org.bouncycastle.math.ec.f r1 = r5.k(r1)
                goto L_0x011f
            L_0x011e:
                r1 = r5
            L_0x011f:
                if (r1 != r6) goto L_0x0123
                r6 = r9
                goto L_0x0126
            L_0x0123:
                r6 = r9
                goto L_0x00a0
            L_0x0126:
                if (r3 != r10) goto L_0x0136
                org.bouncycastle.math.ec.f r3 = r0.O(r1, r14)
                r5 = 2
                org.bouncycastle.math.ec.f[] r5 = new org.bouncycastle.math.ec.f[r5]
                r8 = 0
                r5[r8] = r1
                r7 = 1
                r5[r7] = r3
                goto L_0x013c
            L_0x0136:
                r7 = 1
                r8 = 0
                org.bouncycastle.math.ec.f[] r5 = new org.bouncycastle.math.ec.f[r7]
                r5[r8] = r1
            L_0x013c:
                org.bouncycastle.math.ec.i$e r1 = new org.bouncycastle.math.ec.i$e
                r1.<init>(r2, r6, r4, r5)
                return r1
            L_0x0142:
                r8 = r9
                org.bouncycastle.math.ec.f[] r3 = r0.f100279d
                r3 = r3[r8]
                org.bouncycastle.math.ec.f[] r1 = r1.f100279d
                r1 = r1[r8]
                boolean r8 = r3.i()
                boolean r9 = r1.i()
                if (r8 == 0) goto L_0x0156
                goto L_0x015a
            L_0x0156:
                org.bouncycastle.math.ec.f r7 = r7.k(r3)
            L_0x015a:
                if (r9 == 0) goto L_0x015d
                goto L_0x0161
            L_0x015d:
                org.bouncycastle.math.ec.f r5 = r5.k(r1)
            L_0x0161:
                org.bouncycastle.math.ec.f r7 = r7.t(r5)
                if (r8 == 0) goto L_0x0168
                goto L_0x016c
            L_0x0168:
                org.bouncycastle.math.ec.f r6 = r6.k(r3)
            L_0x016c:
                if (r9 == 0) goto L_0x016f
                goto L_0x0173
            L_0x016f:
                org.bouncycastle.math.ec.f r4 = r4.k(r1)
            L_0x0173:
                org.bouncycastle.math.ec.f r6 = r6.t(r4)
                boolean r10 = r6.j()
                if (r10 == 0) goto L_0x018d
                boolean r1 = r7.j()
                if (r1 == 0) goto L_0x0188
                org.bouncycastle.math.ec.i r1 = r16.M()
                return r1
            L_0x0188:
                org.bouncycastle.math.ec.i r1 = r2.w()
                return r1
            L_0x018d:
                if (r8 == 0) goto L_0x0191
                r3 = r1
                goto L_0x0198
            L_0x0191:
                if (r9 == 0) goto L_0x0194
                goto L_0x0198
            L_0x0194:
                org.bouncycastle.math.ec.f r3 = r3.k(r1)
            L_0x0198:
                org.bouncycastle.math.ec.f r1 = r6.p()
                org.bouncycastle.math.ec.f r8 = r1.k(r6)
                org.bouncycastle.math.ec.f r1 = r1.k(r4)
                org.bouncycastle.math.ec.f r4 = r7.p()
                org.bouncycastle.math.ec.f r4 = r4.k(r3)
                org.bouncycastle.math.ec.f r4 = r4.t(r8)
                org.bouncycastle.math.ec.f r9 = r0.V(r1)
                org.bouncycastle.math.ec.f r4 = r4.t(r9)
                org.bouncycastle.math.ec.f r6 = r6.k(r4)
                org.bouncycastle.math.ec.f r1 = r1.t(r4)
                org.bouncycastle.math.ec.f r1 = r1.l(r7, r5, r8)
                org.bouncycastle.math.ec.f r3 = r8.k(r3)
                org.bouncycastle.math.ec.i$e r4 = new org.bouncycastle.math.ec.i$e
                r5 = 1
                org.bouncycastle.math.ec.f[] r5 = new org.bouncycastle.math.ec.f[r5]
                r7 = 0
                r5[r7] = r3
                r4.<init>(r2, r6, r1, r5)
                return r4
            L_0x01d4:
                org.bouncycastle.math.ec.f r1 = r6.t(r4)
                org.bouncycastle.math.ec.f r3 = r7.t(r5)
                boolean r7 = r1.j()
                if (r7 == 0) goto L_0x01f2
                boolean r1 = r3.j()
                if (r1 == 0) goto L_0x01ed
                org.bouncycastle.math.ec.i r1 = r16.M()
                return r1
            L_0x01ed:
                org.bouncycastle.math.ec.i r1 = r2.w()
                return r1
            L_0x01f2:
                org.bouncycastle.math.ec.f r1 = r3.d(r1)
                org.bouncycastle.math.ec.f r3 = r1.p()
                org.bouncycastle.math.ec.f r3 = r3.t(r4)
                org.bouncycastle.math.ec.f r3 = r3.t(r6)
                org.bouncycastle.math.ec.f r4 = r4.t(r3)
                org.bouncycastle.math.ec.f r1 = r1.k(r4)
                org.bouncycastle.math.ec.f r1 = r1.t(r5)
                org.bouncycastle.math.ec.i$e r4 = new org.bouncycastle.math.ec.i$e
                r4.<init>(r2, r3, r1)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.i.e.a(org.bouncycastle.math.ec.i):org.bouncycastle.math.ec.i");
        }

        /* access modifiers changed from: protected */
        public i d() {
            return new e((e) null, f(), g());
        }

        public f s(int i10) {
            return (i10 == 1 && 4 == j()) ? S() : i.super.s(i10);
        }
    }

    protected i(e eVar, f fVar, f fVar2) {
        this(eVar, fVar, fVar2, m(eVar));
    }

    protected i(e eVar, f fVar, f fVar2, f[] fVarArr) {
        this.f100280e = null;
        this.f100276a = eVar;
        this.f100277b = fVar;
        this.f100278c = fVar2;
        this.f100279d = fVarArr;
    }

    protected static f[] m(e eVar) {
        int s10 = eVar == null ? 0 : eVar.s();
        if (s10 == 0 || s10 == 5) {
            return f100275f;
        }
        f n10 = eVar.n(d.f100195b);
        if (!(s10 == 1 || s10 == 2)) {
            if (s10 == 3) {
                return new f[]{n10, n10, n10};
            } else if (s10 == 4) {
                return new f[]{n10, eVar.o()};
            } else if (s10 != 6) {
                throw new IllegalArgumentException("unknown coordinate system");
            }
        }
        return new f[]{n10};
    }

    public abstract i A();

    public i B() {
        int j10;
        if (v() || (j10 = j()) == 0 || j10 == 5) {
            return this;
        }
        f s10 = s(0);
        if (s10.i()) {
            return this;
        }
        if (this.f100276a != null) {
            f G = this.f100276a.G(n.f());
            return C(s10.k(G).h().k(G));
        }
        throw new IllegalStateException("Detached points must be in affine coordinates");
    }

    /* access modifiers changed from: package-private */
    public i C(f fVar) {
        int j10 = j();
        if (j10 != 1) {
            if (j10 == 2 || j10 == 3 || j10 == 4) {
                f p10 = fVar.p();
                return c(p10, p10.k(fVar));
            } else if (j10 != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
        }
        return c(fVar, fVar);
    }

    /* access modifiers changed from: protected */
    public abstract boolean D();

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        r0 = r2.f100276a.y();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean E() {
        /*
            r2 = this;
            java.math.BigInteger r0 = org.bouncycastle.math.ec.d.f100195b
            org.bouncycastle.math.ec.e r1 = r2.f100276a
            java.math.BigInteger r1 = r1.r()
            boolean r0 = r0.equals(r1)
            r1 = 1
            if (r0 == 0) goto L_0x0010
            return r1
        L_0x0010:
            org.bouncycastle.math.ec.e r0 = r2.f100276a
            java.math.BigInteger r0 = r0.y()
            if (r0 == 0) goto L_0x0024
            org.bouncycastle.math.ec.i r0 = org.bouncycastle.math.ec.c.s(r2, r0)
            boolean r0 = r0.v()
            if (r0 == 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r1 = 0
        L_0x0024:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.i.E():boolean");
    }

    public i F(f fVar) {
        return v() ? this : i().j(n().k(fVar), o(), p());
    }

    public i G(f fVar) {
        return v() ? this : i().j(n().k(fVar), o().n(), p());
    }

    public i H(f fVar) {
        return v() ? this : i().j(n(), o().k(fVar), p());
    }

    public i I(f fVar) {
        return v() ? this : i().j(n().n(), o().k(fVar), p());
    }

    public abstract i J(i iVar);

    public i K() {
        return N(this);
    }

    public i L(int i10) {
        if (i10 >= 0) {
            i iVar = this;
            while (true) {
                i10--;
                if (i10 < 0) {
                    return iVar;
                }
                iVar = iVar.M();
            }
        } else {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
    }

    public abstract i M();

    public i N(i iVar) {
        return M().a(iVar);
    }

    public abstract i a(i iVar);

    /* access modifiers changed from: protected */
    public void b() {
        if (!w()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    /* access modifiers changed from: protected */
    public i c(f fVar, f fVar2) {
        return i().i(n().k(fVar), o().k(fVar2));
    }

    /* access modifiers changed from: protected */
    public abstract i d();

    /* JADX WARNING: Removed duplicated region for block: B:28:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean e(org.bouncycastle.math.ec.i r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L_0x0004
            return r0
        L_0x0004:
            org.bouncycastle.math.ec.e r1 = r8.i()
            org.bouncycastle.math.ec.e r2 = r9.i()
            r3 = 1
            if (r1 != 0) goto L_0x0011
            r4 = r3
            goto L_0x0012
        L_0x0011:
            r4 = r0
        L_0x0012:
            if (r2 != 0) goto L_0x0016
            r5 = r3
            goto L_0x0017
        L_0x0016:
            r5 = r0
        L_0x0017:
            boolean r6 = r8.v()
            boolean r7 = r9.v()
            if (r6 != 0) goto L_0x006f
            if (r7 == 0) goto L_0x0024
            goto L_0x006f
        L_0x0024:
            if (r4 == 0) goto L_0x0029
            if (r5 == 0) goto L_0x0029
            goto L_0x002f
        L_0x0029:
            if (r4 == 0) goto L_0x0031
            org.bouncycastle.math.ec.i r9 = r9.B()
        L_0x002f:
            r1 = r8
            goto L_0x0051
        L_0x0031:
            if (r5 == 0) goto L_0x0038
            org.bouncycastle.math.ec.i r1 = r8.B()
            goto L_0x0051
        L_0x0038:
            boolean r2 = r1.m(r2)
            if (r2 != 0) goto L_0x003f
            return r0
        L_0x003f:
            r2 = 2
            org.bouncycastle.math.ec.i[] r2 = new org.bouncycastle.math.ec.i[r2]
            r2[r0] = r8
            org.bouncycastle.math.ec.i r9 = r1.A(r9)
            r2[r3] = r9
            r1.C(r2)
            r1 = r2[r0]
            r9 = r2[r3]
        L_0x0051:
            org.bouncycastle.math.ec.f r2 = r1.q()
            org.bouncycastle.math.ec.f r4 = r9.q()
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L_0x006e
            org.bouncycastle.math.ec.f r1 = r1.r()
            org.bouncycastle.math.ec.f r9 = r9.r()
            boolean r9 = r1.equals(r9)
            if (r9 == 0) goto L_0x006e
            r0 = r3
        L_0x006e:
            return r0
        L_0x006f:
            if (r6 == 0) goto L_0x007e
            if (r7 == 0) goto L_0x007e
            if (r4 != 0) goto L_0x007d
            if (r5 != 0) goto L_0x007d
            boolean r9 = r1.m(r2)
            if (r9 == 0) goto L_0x007e
        L_0x007d:
            r0 = r3
        L_0x007e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.i.e(org.bouncycastle.math.ec.i):boolean");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        return e((i) obj);
    }

    public f f() {
        b();
        return q();
    }

    public f g() {
        b();
        return r();
    }

    /* access modifiers changed from: protected */
    public abstract boolean h();

    public int hashCode() {
        e i10 = i();
        int i11 = i10 == null ? 0 : ~i10.hashCode();
        if (v()) {
            return i11;
        }
        i B = B();
        return (i11 ^ (B.q().hashCode() * 17)) ^ (B.r().hashCode() * 257);
    }

    public e i() {
        return this.f100276a;
    }

    /* access modifiers changed from: protected */
    public int j() {
        e eVar = this.f100276a;
        if (eVar == null) {
            return 0;
        }
        return eVar.s();
    }

    public final i k() {
        return B().d();
    }

    public byte[] l(boolean z10) {
        if (v()) {
            return new byte[1];
        }
        i B = B();
        byte[] e10 = B.q().e();
        if (z10) {
            byte[] bArr = new byte[(e10.length + 1)];
            bArr[0] = (byte) (B.h() ? 3 : 2);
            System.arraycopy(e10, 0, bArr, 1, e10.length);
            return bArr;
        }
        byte[] e11 = B.r().e();
        byte[] bArr2 = new byte[(e10.length + e11.length + 1)];
        bArr2[0] = 4;
        System.arraycopy(e10, 0, bArr2, 1, e10.length);
        System.arraycopy(e11, 0, bArr2, e10.length + 1, e11.length);
        return bArr2;
    }

    public final f n() {
        return this.f100277b;
    }

    public final f o() {
        return this.f100278c;
    }

    /* access modifiers changed from: protected */
    public final f[] p() {
        return this.f100279d;
    }

    public f q() {
        return this.f100277b;
    }

    public f r() {
        return this.f100278c;
    }

    public f s(int i10) {
        if (i10 >= 0) {
            f[] fVarArr = this.f100279d;
            if (i10 < fVarArr.length) {
                return fVarArr[i10];
            }
        }
        return null;
    }

    public f[] t() {
        f[] fVarArr = this.f100279d;
        int length = fVarArr.length;
        if (length == 0) {
            return f100275f;
        }
        f[] fVarArr2 = new f[length];
        System.arraycopy(fVarArr, 0, fVarArr2, 0, length);
        return fVarArr2;
    }

    public String toString() {
        if (v()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('(');
        stringBuffer.append(n());
        stringBuffer.append(StringUtil.COMMA);
        stringBuffer.append(o());
        for (f append : this.f100279d) {
            stringBuffer.append(StringUtil.COMMA);
            stringBuffer.append(append);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    public boolean u(boolean z10, boolean z11) {
        if (v()) {
            return true;
        }
        return !((y) i().E(this, "bc_validity", new a(z10, z11))).b();
    }

    public boolean v() {
        if (!(this.f100277b == null || this.f100278c == null)) {
            f[] fVarArr = this.f100279d;
            if (fVarArr.length <= 0 || !fVarArr[0].j()) {
                return false;
            }
        }
        return true;
    }

    public boolean w() {
        int j10 = j();
        return j10 == 0 || j10 == 5 || v() || this.f100279d[0].i();
    }

    public boolean x() {
        return u(false, true);
    }

    /* access modifiers changed from: package-private */
    public boolean y() {
        return u(false, false);
    }

    public i z(BigInteger bigInteger) {
        return i().x().a(this, bigInteger);
    }
}
