package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import vo.i;

public class b2 extends f.a {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f99917g;

    public b2() {
        this.f99917g = i.m();
    }

    public b2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 239) {
            throw new IllegalArgumentException("x value invalid for SecT239FieldElement");
        }
        this.f99917g = a2.e(bigInteger);
    }

    protected b2(long[] jArr) {
        this.f99917g = jArr;
    }

    public int A() {
        return 0;
    }

    public int B() {
        return 0;
    }

    public int C() {
        return org.apache.commons.net.telnet.f.f95301r;
    }

    public int D() {
        return 2;
    }

    public f a(f fVar) {
        long[] m10 = i.m();
        a2.a(this.f99917g, ((b2) fVar).f99917g, m10);
        return new b2(m10);
    }

    public f b() {
        long[] m10 = i.m();
        a2.c(this.f99917g, m10);
        return new b2(m10);
    }

    public f d(f fVar) {
        return k(fVar.h());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        return i.r(this.f99917g, ((b2) obj).f99917g);
    }

    public String f() {
        return "SecT239Field";
    }

    public int g() {
        return org.apache.commons.net.telnet.f.f95301r;
    }

    public f h() {
        long[] m10 = i.m();
        a2.l(this.f99917g, m10);
        return new b2(m10);
    }

    public int hashCode() {
        return a.y0(this.f99917g, 0, 4) ^ 23900158;
    }

    public boolean i() {
        return i.y(this.f99917g);
    }

    public boolean j() {
        return i.A(this.f99917g);
    }

    public f k(f fVar) {
        long[] m10 = i.m();
        a2.m(this.f99917g, ((b2) fVar).f99917g, m10);
        return new b2(m10);
    }

    public f l(f fVar, f fVar2, f fVar3) {
        return m(fVar, fVar2, fVar3);
    }

    public f m(f fVar, f fVar2, f fVar3) {
        long[] jArr = this.f99917g;
        long[] jArr2 = ((b2) fVar).f99917g;
        long[] jArr3 = ((b2) fVar2).f99917g;
        long[] jArr4 = ((b2) fVar3).f99917g;
        long[] o10 = i.o();
        a2.n(jArr, jArr2, o10);
        a2.n(jArr3, jArr4, o10);
        long[] m10 = i.m();
        a2.o(o10, m10);
        return new b2(m10);
    }

    public f n() {
        return this;
    }

    public f o() {
        long[] m10 = i.m();
        a2.q(this.f99917g, m10);
        return new b2(m10);
    }

    public f p() {
        long[] m10 = i.m();
        a2.r(this.f99917g, m10);
        return new b2(m10);
    }

    public f q(f fVar, f fVar2) {
        return r(fVar, fVar2);
    }

    public f r(f fVar, f fVar2) {
        long[] jArr = this.f99917g;
        long[] jArr2 = ((b2) fVar).f99917g;
        long[] jArr3 = ((b2) fVar2).f99917g;
        long[] o10 = i.o();
        a2.s(jArr, o10);
        a2.n(jArr2, jArr3, o10);
        long[] m10 = i.m();
        a2.o(o10, m10);
        return new b2(m10);
    }

    public f s(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] m10 = i.m();
        a2.t(this.f99917g, i10, m10);
        return new b2(m10);
    }

    public f t(f fVar) {
        return a(fVar);
    }

    public boolean u() {
        return (this.f99917g[0] & 1) != 0;
    }

    public BigInteger v() {
        return i.V(this.f99917g);
    }

    public f w() {
        long[] m10 = i.m();
        a2.f(this.f99917g, m10);
        return new b2(m10);
    }

    public boolean x() {
        return true;
    }

    public int y() {
        return a2.u(this.f99917g);
    }

    public int z() {
        return 158;
    }
}
