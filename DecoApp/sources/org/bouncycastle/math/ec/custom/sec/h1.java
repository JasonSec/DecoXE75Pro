package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import vo.g;

public class h1 extends f.a {

    /* renamed from: g  reason: collision with root package name */
    protected long[] f99989g;

    public h1() {
        this.f99989g = g.k();
    }

    public h1(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 163) {
            throw new IllegalArgumentException("x value invalid for SecT163FieldElement");
        }
        this.f99989g = g1.e(bigInteger);
    }

    protected h1(long[] jArr) {
        this.f99989g = jArr;
    }

    public int A() {
        return 6;
    }

    public int B() {
        return 7;
    }

    public int C() {
        return 163;
    }

    public int D() {
        return 3;
    }

    public f a(f fVar) {
        long[] k10 = g.k();
        g1.a(this.f99989g, ((h1) fVar).f99989g, k10);
        return new h1(k10);
    }

    public f b() {
        long[] k10 = g.k();
        g1.c(this.f99989g, k10);
        return new h1(k10);
    }

    public f d(f fVar) {
        return k(fVar.h());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        return g.p(this.f99989g, ((h1) obj).f99989g);
    }

    public String f() {
        return "SecT163Field";
    }

    public int g() {
        return 163;
    }

    public f h() {
        long[] k10 = g.k();
        g1.k(this.f99989g, k10);
        return new h1(k10);
    }

    public int hashCode() {
        return a.y0(this.f99989g, 0, 3) ^ 163763;
    }

    public boolean i() {
        return g.w(this.f99989g);
    }

    public boolean j() {
        return g.y(this.f99989g);
    }

    public f k(f fVar) {
        long[] k10 = g.k();
        g1.l(this.f99989g, ((h1) fVar).f99989g, k10);
        return new h1(k10);
    }

    public f l(f fVar, f fVar2, f fVar3) {
        return m(fVar, fVar2, fVar3);
    }

    public f m(f fVar, f fVar2, f fVar3) {
        long[] jArr = this.f99989g;
        long[] jArr2 = ((h1) fVar).f99989g;
        long[] jArr3 = ((h1) fVar2).f99989g;
        long[] jArr4 = ((h1) fVar3).f99989g;
        long[] m10 = g.m();
        g1.m(jArr, jArr2, m10);
        g1.m(jArr3, jArr4, m10);
        long[] k10 = g.k();
        g1.n(m10, k10);
        return new h1(k10);
    }

    public f n() {
        return this;
    }

    public f o() {
        long[] k10 = g.k();
        g1.p(this.f99989g, k10);
        return new h1(k10);
    }

    public f p() {
        long[] k10 = g.k();
        g1.q(this.f99989g, k10);
        return new h1(k10);
    }

    public f q(f fVar, f fVar2) {
        return r(fVar, fVar2);
    }

    public f r(f fVar, f fVar2) {
        long[] jArr = this.f99989g;
        long[] jArr2 = ((h1) fVar).f99989g;
        long[] jArr3 = ((h1) fVar2).f99989g;
        long[] m10 = g.m();
        g1.r(jArr, m10);
        g1.m(jArr2, jArr3, m10);
        long[] k10 = g.k();
        g1.n(m10, k10);
        return new h1(k10);
    }

    public f s(int i10) {
        if (i10 < 1) {
            return this;
        }
        long[] k10 = g.k();
        g1.s(this.f99989g, i10, k10);
        return new h1(k10);
    }

    public f t(f fVar) {
        return a(fVar);
    }

    public boolean u() {
        return (this.f99989g[0] & 1) != 0;
    }

    public BigInteger v() {
        return g.R(this.f99989g);
    }

    public f w() {
        long[] k10 = g.k();
        g1.f(this.f99989g, k10);
        return new h1(k10);
    }

    public boolean x() {
        return true;
    }

    public int y() {
        return g1.t(this.f99989g);
    }

    public int z() {
        return 3;
    }
}
