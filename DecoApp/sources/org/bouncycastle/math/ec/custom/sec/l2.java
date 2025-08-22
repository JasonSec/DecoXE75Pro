package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import vo.l;
import vo.o;

public class l2 extends f.a {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f100039g;

    public l2() {
        this.f100039g = l.c();
    }

    public l2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            throw new IllegalArgumentException("x value invalid for SecT409FieldElement");
        }
        this.f100039g = k2.e(bigInteger);
    }

    protected l2(long[] jArr) {
        this.f100039g = jArr;
    }

    public int A() {
        return 0;
    }

    public int B() {
        return 0;
    }

    public int C() {
        return 409;
    }

    public int D() {
        return 2;
    }

    public f a(f fVar) {
        long[] c10 = l.c();
        k2.a(this.f100039g, ((l2) fVar).f100039g, c10);
        return new l2(c10);
    }

    public f b() {
        long[] c10 = l.c();
        k2.c(this.f100039g, c10);
        return new l2(c10);
    }

    public f d(f fVar) {
        return k(fVar.h());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        return l.e(this.f100039g, ((l2) obj).f100039g);
    }

    public String f() {
        return "SecT409Field";
    }

    public int g() {
        return 409;
    }

    public f h() {
        long[] c10 = l.c();
        k2.l(this.f100039g, c10);
        return new l2(c10);
    }

    public int hashCode() {
        return a.y0(this.f100039g, 0, 7) ^ 4090087;
    }

    public boolean i() {
        return l.g(this.f100039g);
    }

    public boolean j() {
        return l.h(this.f100039g);
    }

    public f k(f fVar) {
        long[] c10 = l.c();
        k2.m(this.f100039g, ((l2) fVar).f100039g, c10);
        return new l2(c10);
    }

    public f l(f fVar, f fVar2, f fVar3) {
        return m(fVar, fVar2, fVar3);
    }

    public f m(f fVar, f fVar2, f fVar3) {
        long[] jArr = this.f100039g;
        long[] jArr2 = ((l2) fVar).f100039g;
        long[] jArr3 = ((l2) fVar2).f100039g;
        long[] jArr4 = ((l2) fVar3).f100039g;
        long[] E = o.E(13);
        k2.n(jArr, jArr2, E);
        k2.n(jArr3, jArr4, E);
        long[] c10 = l.c();
        k2.o(E, c10);
        return new l2(c10);
    }

    public f n() {
        return this;
    }

    public f o() {
        long[] c10 = l.c();
        k2.q(this.f100039g, c10);
        return new l2(c10);
    }

    public f p() {
        long[] c10 = l.c();
        k2.r(this.f100039g, c10);
        return new l2(c10);
    }

    public f q(f fVar, f fVar2) {
        return r(fVar, fVar2);
    }

    public f r(f fVar, f fVar2) {
        long[] jArr = this.f100039g;
        long[] jArr2 = ((l2) fVar).f100039g;
        long[] jArr3 = ((l2) fVar2).f100039g;
        long[] E = o.E(13);
        k2.s(jArr, E);
        k2.n(jArr2, jArr3, E);
        long[] c10 = l.c();
        k2.o(E, c10);
        return new l2(c10);
    }

    public f s(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] c10 = l.c();
        k2.t(this.f100039g, i10, c10);
        return new l2(c10);
    }

    public f t(f fVar) {
        return a(fVar);
    }

    public boolean u() {
        return (this.f100039g[0] & 1) != 0;
    }

    public BigInteger v() {
        return l.k(this.f100039g);
    }

    public f w() {
        long[] c10 = l.c();
        k2.f(this.f100039g, c10);
        return new l2(c10);
    }

    public boolean x() {
        return true;
    }

    public int y() {
        return k2.u(this.f100039g);
    }

    public int z() {
        return 87;
    }
}
