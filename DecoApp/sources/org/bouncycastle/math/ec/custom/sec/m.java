package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;

public class m extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f100040h = new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));

    /* renamed from: g  reason: collision with root package name */
    protected int[] f100041g;

    public m() {
        this.f100041g = vo.f.h();
    }

    public m(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f100040h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R2FieldElement");
        }
        this.f100041g = l.d(bigInteger);
    }

    protected m(int[] iArr) {
        this.f100041g = iArr;
    }

    public f a(f fVar) {
        int[] h10 = vo.f.h();
        l.a(this.f100041g, ((m) fVar).f100041g, h10);
        return new m(h10);
    }

    public f b() {
        int[] h10 = vo.f.h();
        l.c(this.f100041g, h10);
        return new m(h10);
    }

    public f d(f fVar) {
        int[] h10 = vo.f.h();
        l.f(((m) fVar).f100041g, h10);
        l.h(h10, this.f100041g, h10);
        return new m(h10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        return vo.f.k(this.f100041g, ((m) obj).f100041g);
    }

    public String f() {
        return "SecP160R2Field";
    }

    public int g() {
        return f100040h.bitLength();
    }

    public f h() {
        int[] h10 = vo.f.h();
        l.f(this.f100041g, h10);
        return new m(h10);
    }

    public int hashCode() {
        return f100040h.hashCode() ^ a.w0(this.f100041g, 0, 5);
    }

    public boolean i() {
        return vo.f.p(this.f100041g);
    }

    public boolean j() {
        return vo.f.q(this.f100041g);
    }

    public f k(f fVar) {
        int[] h10 = vo.f.h();
        l.h(this.f100041g, ((m) fVar).f100041g, h10);
        return new m(h10);
    }

    public f n() {
        int[] h10 = vo.f.h();
        l.j(this.f100041g, h10);
        return new m(h10);
    }

    public f o() {
        int[] iArr = this.f100041g;
        if (vo.f.q(iArr) || vo.f.p(iArr)) {
            return this;
        }
        int[] h10 = vo.f.h();
        l.o(iArr, h10);
        l.h(h10, iArr, h10);
        int[] h11 = vo.f.h();
        l.o(h10, h11);
        l.h(h11, iArr, h11);
        int[] h12 = vo.f.h();
        l.o(h11, h12);
        l.h(h12, iArr, h12);
        int[] h13 = vo.f.h();
        l.p(h12, 3, h13);
        l.h(h13, h11, h13);
        l.p(h13, 7, h12);
        l.h(h12, h13, h12);
        l.p(h12, 3, h13);
        l.h(h13, h11, h13);
        int[] h14 = vo.f.h();
        l.p(h13, 14, h14);
        l.h(h14, h12, h14);
        l.p(h14, 31, h12);
        l.h(h12, h14, h12);
        l.p(h12, 62, h14);
        l.h(h14, h12, h14);
        l.p(h14, 3, h12);
        l.h(h12, h11, h12);
        l.p(h12, 18, h12);
        l.h(h12, h13, h12);
        l.p(h12, 2, h12);
        l.h(h12, iArr, h12);
        l.p(h12, 3, h12);
        l.h(h12, h10, h12);
        l.p(h12, 6, h12);
        l.h(h12, h11, h12);
        l.p(h12, 2, h12);
        l.h(h12, iArr, h12);
        l.o(h12, h10);
        if (vo.f.k(iArr, h10)) {
            return new m(h12);
        }
        return null;
    }

    public f p() {
        int[] h10 = vo.f.h();
        l.o(this.f100041g, h10);
        return new m(h10);
    }

    public f t(f fVar) {
        int[] h10 = vo.f.h();
        l.q(this.f100041g, ((m) fVar).f100041g, h10);
        return new m(h10);
    }

    public boolean u() {
        return vo.f.m(this.f100041g, 0) == 1;
    }

    public BigInteger v() {
        return vo.f.J(this.f100041g);
    }
}
