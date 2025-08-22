package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import vo.i;

public class p1 extends f.a {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f100090g;

    public p1() {
        this.f100090g = i.m();
    }

    public p1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.f100090g = o1.e(bigInteger);
    }

    protected p1(long[] jArr) {
        this.f100090g = jArr;
    }

    public int A() {
        return 0;
    }

    public int B() {
        return 0;
    }

    public int C() {
        return 193;
    }

    public int D() {
        return 2;
    }

    public f a(f fVar) {
        long[] m10 = i.m();
        o1.a(this.f100090g, ((p1) fVar).f100090g, m10);
        return new p1(m10);
    }

    public f b() {
        long[] m10 = i.m();
        o1.c(this.f100090g, m10);
        return new p1(m10);
    }

    public f d(f fVar) {
        return k(fVar.h());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        return i.r(this.f100090g, ((p1) obj).f100090g);
    }

    public String f() {
        return "SecT193Field";
    }

    public int g() {
        return 193;
    }

    public f h() {
        long[] m10 = i.m();
        o1.l(this.f100090g, m10);
        return new p1(m10);
    }

    public int hashCode() {
        return a.y0(this.f100090g, 0, 4) ^ 1930015;
    }

    public boolean i() {
        return i.y(this.f100090g);
    }

    public boolean j() {
        return i.A(this.f100090g);
    }

    public f k(f fVar) {
        long[] m10 = i.m();
        o1.m(this.f100090g, ((p1) fVar).f100090g, m10);
        return new p1(m10);
    }

    public f l(f fVar, f fVar2, f fVar3) {
        return m(fVar, fVar2, fVar3);
    }

    public f m(f fVar, f fVar2, f fVar3) {
        long[] jArr = this.f100090g;
        long[] jArr2 = ((p1) fVar).f100090g;
        long[] jArr3 = ((p1) fVar2).f100090g;
        long[] jArr4 = ((p1) fVar3).f100090g;
        long[] o10 = i.o();
        o1.n(jArr, jArr2, o10);
        o1.n(jArr3, jArr4, o10);
        long[] m10 = i.m();
        o1.o(o10, m10);
        return new p1(m10);
    }

    public f n() {
        return this;
    }

    public f o() {
        long[] m10 = i.m();
        o1.q(this.f100090g, m10);
        return new p1(m10);
    }

    public f p() {
        long[] m10 = i.m();
        o1.r(this.f100090g, m10);
        return new p1(m10);
    }

    public f q(f fVar, f fVar2) {
        return r(fVar, fVar2);
    }

    public f r(f fVar, f fVar2) {
        long[] jArr = this.f100090g;
        long[] jArr2 = ((p1) fVar).f100090g;
        long[] jArr3 = ((p1) fVar2).f100090g;
        long[] o10 = i.o();
        o1.s(jArr, o10);
        o1.n(jArr2, jArr3, o10);
        long[] m10 = i.m();
        o1.o(o10, m10);
        return new p1(m10);
    }

    public f s(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] m10 = i.m();
        o1.t(this.f100090g, i10, m10);
        return new p1(m10);
    }

    public f t(f fVar) {
        return a(fVar);
    }

    public boolean u() {
        return (this.f100090g[0] & 1) != 0;
    }

    public BigInteger v() {
        return i.V(this.f100090g);
    }

    public f w() {
        long[] m10 = i.m();
        o1.f(this.f100090g, m10);
        return new p1(m10);
    }

    public boolean x() {
        return true;
    }

    public int y() {
        return o1.u(this.f100090g);
    }

    public int z() {
        return 15;
    }
}
