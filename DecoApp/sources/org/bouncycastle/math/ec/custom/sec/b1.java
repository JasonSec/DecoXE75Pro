package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import vo.g;
import vo.o;

public class b1 extends f.a {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f99916g;

    public b1() {
        this.f99916g = g.k();
    }

    public b1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            throw new IllegalArgumentException("x value invalid for SecT131FieldElement");
        }
        this.f99916g = a1.e(bigInteger);
    }

    protected b1(long[] jArr) {
        this.f99916g = jArr;
    }

    public int A() {
        return 3;
    }

    public int B() {
        return 8;
    }

    public int C() {
        return 131;
    }

    public int D() {
        return 3;
    }

    public f a(f fVar) {
        long[] k10 = g.k();
        a1.a(this.f99916g, ((b1) fVar).f99916g, k10);
        return new b1(k10);
    }

    public f b() {
        long[] k10 = g.k();
        a1.c(this.f99916g, k10);
        return new b1(k10);
    }

    public f d(f fVar) {
        return k(fVar.h());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        return g.p(this.f99916g, ((b1) obj).f99916g);
    }

    public String f() {
        return "SecT131Field";
    }

    public int g() {
        return 131;
    }

    public f h() {
        long[] k10 = g.k();
        a1.k(this.f99916g, k10);
        return new b1(k10);
    }

    public int hashCode() {
        return a.y0(this.f99916g, 0, 3) ^ 131832;
    }

    public boolean i() {
        return g.w(this.f99916g);
    }

    public boolean j() {
        return g.y(this.f99916g);
    }

    public f k(f fVar) {
        long[] k10 = g.k();
        a1.l(this.f99916g, ((b1) fVar).f99916g, k10);
        return new b1(k10);
    }

    public f l(f fVar, f fVar2, f fVar3) {
        return m(fVar, fVar2, fVar3);
    }

    public f m(f fVar, f fVar2, f fVar3) {
        long[] jArr = this.f99916g;
        long[] jArr2 = ((b1) fVar).f99916g;
        long[] jArr3 = ((b1) fVar2).f99916g;
        long[] jArr4 = ((b1) fVar3).f99916g;
        long[] E = o.E(5);
        a1.m(jArr, jArr2, E);
        a1.m(jArr3, jArr4, E);
        long[] k10 = g.k();
        a1.n(E, k10);
        return new b1(k10);
    }

    public f n() {
        return this;
    }

    public f o() {
        long[] k10 = g.k();
        a1.p(this.f99916g, k10);
        return new b1(k10);
    }

    public f p() {
        long[] k10 = g.k();
        a1.q(this.f99916g, k10);
        return new b1(k10);
    }

    public f q(f fVar, f fVar2) {
        return r(fVar, fVar2);
    }

    public f r(f fVar, f fVar2) {
        long[] jArr = this.f99916g;
        long[] jArr2 = ((b1) fVar).f99916g;
        long[] jArr3 = ((b1) fVar2).f99916g;
        long[] E = o.E(5);
        a1.r(jArr, E);
        a1.m(jArr2, jArr3, E);
        long[] k10 = g.k();
        a1.n(E, k10);
        return new b1(k10);
    }

    public f s(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] k10 = g.k();
        a1.s(this.f99916g, i10, k10);
        return new b1(k10);
    }

    public f t(f fVar) {
        return a(fVar);
    }

    public boolean u() {
        return (this.f99916g[0] & 1) != 0;
    }

    public BigInteger v() {
        return g.R(this.f99916g);
    }

    public f w() {
        long[] k10 = g.k();
        a1.f(this.f99916g, k10);
        return new b1(k10);
    }

    public boolean x() {
        return true;
    }

    public int y() {
        return a1.t(this.f99916g);
    }

    public int z() {
        return 2;
    }
}
