package org.bouncycastle.pqc.math.linearalgebra;

public class o {

    /* renamed from: a  reason: collision with root package name */
    private k[] f102244a;

    /* renamed from: b  reason: collision with root package name */
    private int f102245b;

    private o(int i10) {
        this.f102245b = i10;
        this.f102244a = new k[i10];
    }

    public o(int i10, k kVar) {
        this.f102245b = i10;
        this.f102244a = new k[i10];
        for (int i11 = 0; i11 < this.f102245b; i11++) {
            this.f102244a[i11] = (k) kVar.clone();
        }
    }

    public o(f fVar, l lVar) {
        int d10 = lVar.d() + 1;
        this.f102245b = d10;
        this.f102244a = new k[d10];
        int i10 = 0;
        if (lVar instanceof n) {
            while (i10 < this.f102245b) {
                if (fVar.U(i10)) {
                    this.f102244a[i10] = m.A((n) lVar);
                } else {
                    this.f102244a[i10] = m.B((n) lVar);
                }
                i10++;
            }
        } else if (lVar instanceof q) {
            while (i10 < this.f102245b) {
                if (fVar.U(i10)) {
                    this.f102244a[i10] = p.A((q) lVar);
                } else {
                    this.f102244a[i10] = p.B((q) lVar);
                }
                i10++;
            }
        } else {
            throw new IllegalArgumentException("PolynomialGF2n(Bitstring, GF2nField): B1 must be an instance of GF2nONBField or GF2nPolynomialField!");
        }
    }

    public o(o oVar) {
        int i10 = oVar.f102245b;
        this.f102244a = new k[i10];
        this.f102245b = i10;
        for (int i11 = 0; i11 < this.f102245b; i11++) {
            this.f102244a[i11] = (k) oVar.f102244a[i11].clone();
        }
    }

    public final o a(o oVar) {
        o oVar2;
        int i10 = 0;
        if (s() >= oVar.s()) {
            oVar2 = new o(s());
            while (i10 < oVar.s()) {
                oVar2.f102244a[i10] = (k) this.f102244a[i10].h(oVar.f102244a[i10]);
                i10++;
            }
            while (i10 < s()) {
                oVar2.f102244a[i10] = this.f102244a[i10];
                i10++;
            }
        } else {
            oVar2 = new o(oVar.s());
            while (i10 < s()) {
                oVar2.f102244a[i10] = (k) this.f102244a[i10].h(oVar.f102244a[i10]);
                i10++;
            }
            while (i10 < oVar.s()) {
                oVar2.f102244a[i10] = oVar.f102244a[i10];
                i10++;
            }
        }
        return oVar2;
    }

    public final void b() {
        for (int i10 = 0; i10 < this.f102245b; i10++) {
            this.f102244a[i10].m();
        }
    }

    public final k c(int i10) {
        return this.f102244a[i10];
    }

    public final o[] d(o oVar) {
        o oVar2;
        o[] oVarArr = new o[2];
        o oVar3 = new o(this);
        oVar3.r();
        int g10 = oVar.g();
        k kVar = (k) oVar.f102244a[g10].a();
        if (oVar3.g() < g10) {
            o oVar4 = new o(this);
            oVarArr[0] = oVar4;
            oVar4.b();
            oVarArr[0].r();
            oVar2 = new o(this);
            oVarArr[1] = oVar2;
        } else {
            o oVar5 = new o(this);
            oVarArr[0] = oVar5;
            oVar5.b();
            while (true) {
                int g11 = oVar3.g() - g10;
                if (g11 < 0) {
                    break;
                }
                k kVar2 = (k) oVar3.f102244a[oVar3.g()].f(kVar);
                o n10 = oVar.n(kVar2);
                n10.q(g11);
                oVar3 = oVar3.a(n10);
                oVar3.r();
                oVarArr[0].f102244a[g11] = (k) kVar2.clone();
            }
            oVarArr[1] = oVar3;
            oVar2 = oVarArr[0];
        }
        oVar2.r();
        return oVarArr;
    }

    public final void e(int i10) {
        int i11 = this.f102245b;
        if (i10 > i11) {
            k[] kVarArr = new k[i10];
            System.arraycopy(this.f102244a, 0, kVarArr, 0, i11);
            l o10 = this.f102244a[0].o();
            k kVar = this.f102244a[0];
            if (kVar instanceof p) {
                for (int i12 = this.f102245b; i12 < i10; i12++) {
                    kVarArr[i12] = p.B((q) o10);
                }
            } else if (kVar instanceof m) {
                for (int i13 = this.f102245b; i13 < i10; i13++) {
                    kVarArr[i13] = m.B((n) o10);
                }
            }
            this.f102245b = i10;
            this.f102244a = kVarArr;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (g() != oVar.g()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f102245b; i10++) {
            if (!this.f102244a[i10].equals(oVar.f102244a[i10])) {
                return false;
            }
        }
        return true;
    }

    public final o f(o oVar) {
        o oVar2 = new o(this);
        o oVar3 = new o(oVar);
        oVar2.r();
        oVar3.r();
        o oVar4 = oVar2;
        o oVar5 = oVar3;
        while (!oVar5.h()) {
            o oVar6 = oVar5;
            oVar5 = oVar4.m(oVar5);
            oVar4 = oVar6;
        }
        return oVar4.n((k) oVar4.f102244a[oVar4.g()].a());
    }

    public final int g() {
        for (int i10 = this.f102245b - 1; i10 >= 0; i10--) {
            if (!this.f102244a[i10].b()) {
                return i10;
            }
        }
        return -1;
    }

    public final boolean h() {
        for (int i10 = 0; i10 < this.f102245b; i10++) {
            k kVar = this.f102244a[i10];
            if (kVar != null && !kVar.b()) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return g() + this.f102244a.hashCode();
    }

    public final o i(o oVar) {
        int s10 = s();
        if (s10 == oVar.s()) {
            o oVar2 = new o((s10 << 1) - 1);
            for (int i10 = 0; i10 < s(); i10++) {
                for (int i11 = 0; i11 < oVar.s(); i11++) {
                    k[] kVarArr = oVar2.f102244a;
                    int i12 = i10 + i11;
                    k kVar = kVarArr[i12];
                    if (kVar == null) {
                        kVarArr[i12] = (k) this.f102244a[i10].f(oVar.f102244a[i11]);
                    } else {
                        kVarArr[i12] = (k) kVar.h(this.f102244a[i10].f(oVar.f102244a[i11]));
                    }
                }
            }
            return oVar2;
        }
        throw new IllegalArgumentException("PolynomialGF2n.multiply: this and b must have the same size!");
    }

    public final o j(o oVar, o oVar2) {
        return i(oVar).l(oVar2);
    }

    public final o k(o oVar) throws RuntimeException, ArithmeticException {
        return d(oVar)[0];
    }

    public final o l(o oVar) throws RuntimeException, ArithmeticException {
        return m(oVar);
    }

    public final o m(o oVar) throws RuntimeException, ArithmeticException {
        return d(oVar)[1];
    }

    public final o n(k kVar) {
        o oVar = new o(s());
        for (int i10 = 0; i10 < s(); i10++) {
            oVar.f102244a[i10] = (k) this.f102244a[i10].f(kVar);
        }
        return oVar;
    }

    public final void o(int i10, k kVar) {
        if ((kVar instanceof p) || (kVar instanceof m)) {
            this.f102244a[i10] = (k) kVar.clone();
            return;
        }
        throw new IllegalArgumentException("PolynomialGF2n.set f must be an instance of either GF2nPolynomialElement or GF2nONBElement!");
    }

    public final o p(int i10) {
        if (i10 <= 0) {
            return new o(this);
        }
        o oVar = new o(this.f102245b + i10, this.f102244a[0]);
        oVar.b();
        for (int i11 = 0; i11 < this.f102245b; i11++) {
            oVar.f102244a[i11 + i10] = this.f102244a[i11];
        }
        return oVar;
    }

    public final void q(int i10) {
        if (i10 > 0) {
            int i11 = this.f102245b;
            l o10 = this.f102244a[0].o();
            e(this.f102245b + i10);
            for (int i12 = i11 - 1; i12 >= 0; i12--) {
                k[] kVarArr = this.f102244a;
                kVarArr[i12 + i10] = kVarArr[i12];
            }
            k kVar = this.f102244a[0];
            if (kVar instanceof p) {
                for (int i13 = i10 - 1; i13 >= 0; i13--) {
                    this.f102244a[i13] = p.B((q) o10);
                }
            } else if (kVar instanceof m) {
                for (int i14 = i10 - 1; i14 >= 0; i14--) {
                    this.f102244a[i14] = m.B((n) o10);
                }
            }
        }
    }

    public final void r() {
        int i10 = this.f102245b;
        while (true) {
            i10--;
            if (!this.f102244a[i10].b() || i10 <= 0) {
                int i11 = i10 + 1;
            }
        }
        int i112 = i10 + 1;
        if (i112 < this.f102245b) {
            k[] kVarArr = new k[i112];
            System.arraycopy(this.f102244a, 0, kVarArr, 0, i112);
            this.f102244a = kVarArr;
            this.f102245b = i112;
        }
    }

    public final int s() {
        return this.f102245b;
    }
}
