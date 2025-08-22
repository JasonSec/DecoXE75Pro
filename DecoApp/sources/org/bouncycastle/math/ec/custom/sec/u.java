package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;
import vo.g;

public class u extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f100138h = new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"));

    /* renamed from: g  reason: collision with root package name */
    protected int[] f100139g;

    public u() {
        this.f100139g = g.j();
    }

    public u(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f100138h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192R1FieldElement");
        }
        this.f100139g = t.e(bigInteger);
    }

    protected u(int[] iArr) {
        this.f100139g = iArr;
    }

    public f a(f fVar) {
        int[] j10 = g.j();
        t.a(this.f100139g, ((u) fVar).f100139g, j10);
        return new u(j10);
    }

    public f b() {
        int[] j10 = g.j();
        t.c(this.f100139g, j10);
        return new u(j10);
    }

    public f d(f fVar) {
        int[] j10 = g.j();
        t.g(((u) fVar).f100139g, j10);
        t.i(j10, this.f100139g, j10);
        return new u(j10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        return g.o(this.f100139g, ((u) obj).f100139g);
    }

    public String f() {
        return "SecP192R1Field";
    }

    public int g() {
        return f100138h.bitLength();
    }

    public f h() {
        int[] j10 = g.j();
        t.g(this.f100139g, j10);
        return new u(j10);
    }

    public int hashCode() {
        return f100138h.hashCode() ^ a.w0(this.f100139g, 0, 6);
    }

    public boolean i() {
        return g.v(this.f100139g);
    }

    public boolean j() {
        return g.x(this.f100139g);
    }

    public f k(f fVar) {
        int[] j10 = g.j();
        t.i(this.f100139g, ((u) fVar).f100139g, j10);
        return new u(j10);
    }

    public f n() {
        int[] j10 = g.j();
        t.k(this.f100139g, j10);
        return new u(j10);
    }

    public f o() {
        int[] iArr = this.f100139g;
        if (g.x(iArr) || g.v(iArr)) {
            return this;
        }
        int[] j10 = g.j();
        int[] j11 = g.j();
        t.p(iArr, j10);
        t.i(j10, iArr, j10);
        t.q(j10, 2, j11);
        t.i(j11, j10, j11);
        t.q(j11, 4, j10);
        t.i(j10, j11, j10);
        t.q(j10, 8, j11);
        t.i(j11, j10, j11);
        t.q(j11, 16, j10);
        t.i(j10, j11, j10);
        t.q(j10, 32, j11);
        t.i(j11, j10, j11);
        t.q(j11, 64, j10);
        t.i(j10, j11, j10);
        t.q(j10, 62, j10);
        t.p(j10, j11);
        if (g.o(iArr, j11)) {
            return new u(j10);
        }
        return null;
    }

    public f p() {
        int[] j10 = g.j();
        t.p(this.f100139g, j10);
        return new u(j10);
    }

    public f t(f fVar) {
        int[] j10 = g.j();
        t.s(this.f100139g, ((u) fVar).f100139g, j10);
        return new u(j10);
    }

    public boolean u() {
        return g.s(this.f100139g, 0) == 1;
    }

    public BigInteger v() {
        return g.Q(this.f100139g);
    }
}
