package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import vo.j;
import vo.o;

public class f2 extends f.a {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f99963g;

    public f2() {
        this.f99963g = j.c();
    }

    public f2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.f99963g = e2.e(bigInteger);
    }

    protected f2(long[] jArr) {
        this.f99963g = jArr;
    }

    public int A() {
        return 7;
    }

    public int B() {
        return 12;
    }

    public int C() {
        return 283;
    }

    public int D() {
        return 3;
    }

    public f a(f fVar) {
        long[] c10 = j.c();
        e2.a(this.f99963g, ((f2) fVar).f99963g, c10);
        return new f2(c10);
    }

    public f b() {
        long[] c10 = j.c();
        e2.c(this.f99963g, c10);
        return new f2(c10);
    }

    public f d(f fVar) {
        return k(fVar.h());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        return j.e(this.f99963g, ((f2) obj).f99963g);
    }

    public String f() {
        return "SecT283Field";
    }

    public int g() {
        return 283;
    }

    public f h() {
        long[] c10 = j.c();
        e2.l(this.f99963g, c10);
        return new f2(c10);
    }

    public int hashCode() {
        return a.y0(this.f99963g, 0, 5) ^ 2831275;
    }

    public boolean i() {
        return j.g(this.f99963g);
    }

    public boolean j() {
        return j.h(this.f99963g);
    }

    public f k(f fVar) {
        long[] c10 = j.c();
        e2.m(this.f99963g, ((f2) fVar).f99963g, c10);
        return new f2(c10);
    }

    public f l(f fVar, f fVar2, f fVar3) {
        return m(fVar, fVar2, fVar3);
    }

    public f m(f fVar, f fVar2, f fVar3) {
        long[] jArr = this.f99963g;
        long[] jArr2 = ((f2) fVar).f99963g;
        long[] jArr3 = ((f2) fVar2).f99963g;
        long[] jArr4 = ((f2) fVar3).f99963g;
        long[] E = o.E(9);
        e2.n(jArr, jArr2, E);
        e2.n(jArr3, jArr4, E);
        long[] c10 = j.c();
        e2.o(E, c10);
        return new f2(c10);
    }

    public f n() {
        return this;
    }

    public f o() {
        long[] c10 = j.c();
        e2.q(this.f99963g, c10);
        return new f2(c10);
    }

    public f p() {
        long[] c10 = j.c();
        e2.r(this.f99963g, c10);
        return new f2(c10);
    }

    public f q(f fVar, f fVar2) {
        return r(fVar, fVar2);
    }

    public f r(f fVar, f fVar2) {
        long[] jArr = this.f99963g;
        long[] jArr2 = ((f2) fVar).f99963g;
        long[] jArr3 = ((f2) fVar2).f99963g;
        long[] E = o.E(9);
        e2.s(jArr, E);
        e2.n(jArr2, jArr3, E);
        long[] c10 = j.c();
        e2.o(E, c10);
        return new f2(c10);
    }

    public f s(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] c10 = j.c();
        e2.t(this.f99963g, i10, c10);
        return new f2(c10);
    }

    public f t(f fVar) {
        return a(fVar);
    }

    public boolean u() {
        return (this.f99963g[0] & 1) != 0;
    }

    public BigInteger v() {
        return j.i(this.f99963g);
    }

    public f w() {
        long[] c10 = j.c();
        e2.f(this.f99963g, c10);
        return new f2(c10);
    }

    public boolean x() {
        return true;
    }

    public int y() {
        return e2.u(this.f99963g);
    }

    public int z() {
        return 5;
    }
}
