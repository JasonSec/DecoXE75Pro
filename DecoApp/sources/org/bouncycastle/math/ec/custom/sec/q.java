package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;
import vo.g;

public class q extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f100091h = new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37"));

    /* renamed from: g  reason: collision with root package name */
    protected int[] f100092g;

    public q() {
        this.f100092g = g.j();
    }

    public q(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f100091h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192K1FieldElement");
        }
        this.f100092g = p.d(bigInteger);
    }

    protected q(int[] iArr) {
        this.f100092g = iArr;
    }

    public f a(f fVar) {
        int[] j10 = g.j();
        p.a(this.f100092g, ((q) fVar).f100092g, j10);
        return new q(j10);
    }

    public f b() {
        int[] j10 = g.j();
        p.c(this.f100092g, j10);
        return new q(j10);
    }

    public f d(f fVar) {
        int[] j10 = g.j();
        p.f(((q) fVar).f100092g, j10);
        p.h(j10, this.f100092g, j10);
        return new q(j10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        return g.o(this.f100092g, ((q) obj).f100092g);
    }

    public String f() {
        return "SecP192K1Field";
    }

    public int g() {
        return f100091h.bitLength();
    }

    public f h() {
        int[] j10 = g.j();
        p.f(this.f100092g, j10);
        return new q(j10);
    }

    public int hashCode() {
        return f100091h.hashCode() ^ a.w0(this.f100092g, 0, 6);
    }

    public boolean i() {
        return g.v(this.f100092g);
    }

    public boolean j() {
        return g.x(this.f100092g);
    }

    public f k(f fVar) {
        int[] j10 = g.j();
        p.h(this.f100092g, ((q) fVar).f100092g, j10);
        return new q(j10);
    }

    public f n() {
        int[] j10 = g.j();
        p.j(this.f100092g, j10);
        return new q(j10);
    }

    public f o() {
        int[] iArr = this.f100092g;
        if (g.x(iArr) || g.v(iArr)) {
            return this;
        }
        int[] j10 = g.j();
        p.o(iArr, j10);
        p.h(j10, iArr, j10);
        int[] j11 = g.j();
        p.o(j10, j11);
        p.h(j11, iArr, j11);
        int[] j12 = g.j();
        p.p(j11, 3, j12);
        p.h(j12, j11, j12);
        p.p(j12, 2, j12);
        p.h(j12, j10, j12);
        p.p(j12, 8, j10);
        p.h(j10, j12, j10);
        p.p(j10, 3, j12);
        p.h(j12, j11, j12);
        int[] j13 = g.j();
        p.p(j12, 16, j13);
        p.h(j13, j10, j13);
        p.p(j13, 35, j10);
        p.h(j10, j13, j10);
        p.p(j10, 70, j13);
        p.h(j13, j10, j13);
        p.p(j13, 19, j10);
        p.h(j10, j12, j10);
        p.p(j10, 20, j10);
        p.h(j10, j12, j10);
        p.p(j10, 4, j10);
        p.h(j10, j11, j10);
        p.p(j10, 6, j10);
        p.h(j10, j11, j10);
        p.o(j10, j10);
        p.o(j10, j11);
        if (g.o(iArr, j11)) {
            return new q(j10);
        }
        return null;
    }

    public f p() {
        int[] j10 = g.j();
        p.o(this.f100092g, j10);
        return new q(j10);
    }

    public f t(f fVar) {
        int[] j10 = g.j();
        p.q(this.f100092g, ((q) fVar).f100092g, j10);
        return new q(j10);
    }

    public boolean u() {
        return g.s(this.f100092g, 0) == 1;
    }

    public BigInteger v() {
        return g.Q(this.f100092g);
    }
}
