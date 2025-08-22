package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import jcifs.smb.e1;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import vo.i;

public class v1 extends f.a {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f100153g;

    public v1() {
        this.f100153g = i.m();
    }

    public v1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 233) {
            throw new IllegalArgumentException("x value invalid for SecT233FieldElement");
        }
        this.f100153g = u1.e(bigInteger);
    }

    protected v1(long[] jArr) {
        this.f100153g = jArr;
    }

    public int A() {
        return 0;
    }

    public int B() {
        return 0;
    }

    public int C() {
        return e1.Z2;
    }

    public int D() {
        return 2;
    }

    public f a(f fVar) {
        long[] m10 = i.m();
        u1.a(this.f100153g, ((v1) fVar).f100153g, m10);
        return new v1(m10);
    }

    public f b() {
        long[] m10 = i.m();
        u1.c(this.f100153g, m10);
        return new v1(m10);
    }

    public f d(f fVar) {
        return k(fVar.h());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return false;
        }
        return i.r(this.f100153g, ((v1) obj).f100153g);
    }

    public String f() {
        return "SecT233Field";
    }

    public int g() {
        return e1.Z2;
    }

    public f h() {
        long[] m10 = i.m();
        u1.l(this.f100153g, m10);
        return new v1(m10);
    }

    public int hashCode() {
        return a.y0(this.f100153g, 0, 4) ^ 2330074;
    }

    public boolean i() {
        return i.y(this.f100153g);
    }

    public boolean j() {
        return i.A(this.f100153g);
    }

    public f k(f fVar) {
        long[] m10 = i.m();
        u1.m(this.f100153g, ((v1) fVar).f100153g, m10);
        return new v1(m10);
    }

    public f l(f fVar, f fVar2, f fVar3) {
        return m(fVar, fVar2, fVar3);
    }

    public f m(f fVar, f fVar2, f fVar3) {
        long[] jArr = this.f100153g;
        long[] jArr2 = ((v1) fVar).f100153g;
        long[] jArr3 = ((v1) fVar2).f100153g;
        long[] jArr4 = ((v1) fVar3).f100153g;
        long[] o10 = i.o();
        u1.n(jArr, jArr2, o10);
        u1.n(jArr3, jArr4, o10);
        long[] m10 = i.m();
        u1.o(o10, m10);
        return new v1(m10);
    }

    public f n() {
        return this;
    }

    public f o() {
        long[] m10 = i.m();
        u1.q(this.f100153g, m10);
        return new v1(m10);
    }

    public f p() {
        long[] m10 = i.m();
        u1.r(this.f100153g, m10);
        return new v1(m10);
    }

    public f q(f fVar, f fVar2) {
        return r(fVar, fVar2);
    }

    public f r(f fVar, f fVar2) {
        long[] jArr = this.f100153g;
        long[] jArr2 = ((v1) fVar).f100153g;
        long[] jArr3 = ((v1) fVar2).f100153g;
        long[] o10 = i.o();
        u1.s(jArr, o10);
        u1.n(jArr2, jArr3, o10);
        long[] m10 = i.m();
        u1.o(o10, m10);
        return new v1(m10);
    }

    public f s(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] m10 = i.m();
        u1.t(this.f100153g, i10, m10);
        return new v1(m10);
    }

    public f t(f fVar) {
        return a(fVar);
    }

    public boolean u() {
        return (this.f100153g[0] & 1) != 0;
    }

    public BigInteger v() {
        return i.V(this.f100153g);
    }

    public f w() {
        long[] m10 = i.m();
        u1.f(this.f100153g, m10);
        return new v1(m10);
    }

    public boolean x() {
        return true;
    }

    public int y() {
        return u1.u(this.f100153g);
    }

    public int z() {
        return 74;
    }
}
