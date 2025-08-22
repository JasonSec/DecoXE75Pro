package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import vo.e;

public class v0 extends f.a {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f100152g;

    public v0() {
        this.f100152g = e.k();
    }

    public v0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            throw new IllegalArgumentException("x value invalid for SecT113FieldElement");
        }
        this.f100152g = u0.e(bigInteger);
    }

    protected v0(long[] jArr) {
        this.f100152g = jArr;
    }

    public int A() {
        return 0;
    }

    public int B() {
        return 0;
    }

    public int C() {
        return 113;
    }

    public int D() {
        return 2;
    }

    public f a(f fVar) {
        long[] k10 = e.k();
        u0.a(this.f100152g, ((v0) fVar).f100152g, k10);
        return new v0(k10);
    }

    public f b() {
        long[] k10 = e.k();
        u0.c(this.f100152g, k10);
        return new v0(k10);
    }

    public f d(f fVar) {
        return k(fVar.h());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        return e.p(this.f100152g, ((v0) obj).f100152g);
    }

    public String f() {
        return "SecT113Field";
    }

    public int g() {
        return 113;
    }

    public f h() {
        long[] k10 = e.k();
        u0.j(this.f100152g, k10);
        return new v0(k10);
    }

    public int hashCode() {
        return a.y0(this.f100152g, 0, 2) ^ 113009;
    }

    public boolean i() {
        return e.w(this.f100152g);
    }

    public boolean j() {
        return e.y(this.f100152g);
    }

    public f k(f fVar) {
        long[] k10 = e.k();
        u0.k(this.f100152g, ((v0) fVar).f100152g, k10);
        return new v0(k10);
    }

    public f l(f fVar, f fVar2, f fVar3) {
        return m(fVar, fVar2, fVar3);
    }

    public f m(f fVar, f fVar2, f fVar3) {
        long[] jArr = this.f100152g;
        long[] jArr2 = ((v0) fVar).f100152g;
        long[] jArr3 = ((v0) fVar2).f100152g;
        long[] jArr4 = ((v0) fVar3).f100152g;
        long[] m10 = e.m();
        u0.l(jArr, jArr2, m10);
        u0.l(jArr3, jArr4, m10);
        long[] k10 = e.k();
        u0.m(m10, k10);
        return new v0(k10);
    }

    public f n() {
        return this;
    }

    public f o() {
        long[] k10 = e.k();
        u0.o(this.f100152g, k10);
        return new v0(k10);
    }

    public f p() {
        long[] k10 = e.k();
        u0.p(this.f100152g, k10);
        return new v0(k10);
    }

    public f q(f fVar, f fVar2) {
        return r(fVar, fVar2);
    }

    public f r(f fVar, f fVar2) {
        long[] jArr = this.f100152g;
        long[] jArr2 = ((v0) fVar).f100152g;
        long[] jArr3 = ((v0) fVar2).f100152g;
        long[] m10 = e.m();
        u0.q(jArr, m10);
        u0.l(jArr2, jArr3, m10);
        long[] k10 = e.k();
        u0.m(m10, k10);
        return new v0(k10);
    }

    public f s(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] k10 = e.k();
        u0.r(this.f100152g, i10, k10);
        return new v0(k10);
    }

    public f t(f fVar) {
        return a(fVar);
    }

    public boolean u() {
        return (this.f100152g[0] & 1) != 0;
    }

    public BigInteger v() {
        return e.S(this.f100152g);
    }

    public f w() {
        long[] k10 = e.k();
        u0.f(this.f100152g, k10);
        return new v0(k10);
    }

    public boolean x() {
        return true;
    }

    public int y() {
        return u0.s(this.f100152g);
    }

    public int z() {
        return 9;
    }
}
