package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import vo.n;

public class r2 extends f.a {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f100110g;

    public r2() {
        this.f100110g = n.c();
    }

    public r2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            throw new IllegalArgumentException("x value invalid for SecT571FieldElement");
        }
        this.f100110g = q2.h(bigInteger);
    }

    protected r2(long[] jArr) {
        this.f100110g = jArr;
    }

    public int A() {
        return 5;
    }

    public int B() {
        return 10;
    }

    public int C() {
        return 571;
    }

    public int D() {
        return 3;
    }

    public f a(f fVar) {
        long[] c10 = n.c();
        q2.b(this.f100110g, ((r2) fVar).f100110g, c10);
        return new r2(c10);
    }

    public f b() {
        long[] c10 = n.c();
        q2.f(this.f100110g, c10);
        return new r2(c10);
    }

    public f d(f fVar) {
        return k(fVar.h());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return false;
        }
        return n.e(this.f100110g, ((r2) obj).f100110g);
    }

    public String f() {
        return "SecT571Field";
    }

    public int g() {
        return 571;
    }

    public f h() {
        long[] c10 = n.c();
        q2.n(this.f100110g, c10);
        return new r2(c10);
    }

    public int hashCode() {
        return a.y0(this.f100110g, 0, 9) ^ 5711052;
    }

    public boolean i() {
        return n.g(this.f100110g);
    }

    public boolean j() {
        return n.h(this.f100110g);
    }

    public f k(f fVar) {
        long[] c10 = n.c();
        q2.o(this.f100110g, ((r2) fVar).f100110g, c10);
        return new r2(c10);
    }

    public f l(f fVar, f fVar2, f fVar3) {
        return m(fVar, fVar2, fVar3);
    }

    public f m(f fVar, f fVar2, f fVar3) {
        long[] jArr = this.f100110g;
        long[] jArr2 = ((r2) fVar).f100110g;
        long[] jArr3 = ((r2) fVar2).f100110g;
        long[] jArr4 = ((r2) fVar3).f100110g;
        long[] d10 = n.d();
        q2.p(jArr, jArr2, d10);
        q2.p(jArr3, jArr4, d10);
        long[] c10 = n.c();
        q2.t(d10, c10);
        return new r2(c10);
    }

    public f n() {
        return this;
    }

    public f o() {
        long[] c10 = n.c();
        q2.v(this.f100110g, c10);
        return new r2(c10);
    }

    public f p() {
        long[] c10 = n.c();
        q2.w(this.f100110g, c10);
        return new r2(c10);
    }

    public f q(f fVar, f fVar2) {
        return r(fVar, fVar2);
    }

    public f r(f fVar, f fVar2) {
        long[] jArr = this.f100110g;
        long[] jArr2 = ((r2) fVar).f100110g;
        long[] jArr3 = ((r2) fVar2).f100110g;
        long[] d10 = n.d();
        q2.x(jArr, d10);
        q2.p(jArr2, jArr3, d10);
        long[] c10 = n.c();
        q2.t(d10, c10);
        return new r2(c10);
    }

    public f s(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] c10 = n.c();
        q2.y(this.f100110g, i10, c10);
        return new r2(c10);
    }

    public f t(f fVar) {
        return a(fVar);
    }

    public boolean u() {
        return (this.f100110g[0] & 1) != 0;
    }

    public BigInteger v() {
        return n.i(this.f100110g);
    }

    public f w() {
        long[] c10 = n.c();
        q2.i(this.f100110g, c10);
        return new r2(c10);
    }

    public boolean x() {
        return true;
    }

    public int y() {
        return q2.z(this.f100110g);
    }

    public int z() {
        return 2;
    }
}
