package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;

public class y extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f100179h = new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f100180i = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};

    /* renamed from: g  reason: collision with root package name */
    protected int[] f100181g;

    public y() {
        this.f100181g = vo.h.j();
    }

    public y(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f100179h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
        }
        this.f100181g = x.d(bigInteger);
    }

    protected y(int[] iArr) {
        this.f100181g = iArr;
    }

    public f a(f fVar) {
        int[] j10 = vo.h.j();
        x.a(this.f100181g, ((y) fVar).f100181g, j10);
        return new y(j10);
    }

    public f b() {
        int[] j10 = vo.h.j();
        x.c(this.f100181g, j10);
        return new y(j10);
    }

    public f d(f fVar) {
        int[] j10 = vo.h.j();
        x.f(((y) fVar).f100181g, j10);
        x.h(j10, this.f100181g, j10);
        return new y(j10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        return vo.h.m(this.f100181g, ((y) obj).f100181g);
    }

    public String f() {
        return "SecP224K1Field";
    }

    public int g() {
        return f100179h.bitLength();
    }

    public f h() {
        int[] j10 = vo.h.j();
        x.f(this.f100181g, j10);
        return new y(j10);
    }

    public int hashCode() {
        return f100179h.hashCode() ^ a.w0(this.f100181g, 0, 7);
    }

    public boolean i() {
        return vo.h.r(this.f100181g);
    }

    public boolean j() {
        return vo.h.s(this.f100181g);
    }

    public f k(f fVar) {
        int[] j10 = vo.h.j();
        x.h(this.f100181g, ((y) fVar).f100181g, j10);
        return new y(j10);
    }

    public f n() {
        int[] j10 = vo.h.j();
        x.j(this.f100181g, j10);
        return new y(j10);
    }

    public f o() {
        int[] iArr = this.f100181g;
        if (vo.h.s(iArr) || vo.h.r(iArr)) {
            return this;
        }
        int[] j10 = vo.h.j();
        x.o(iArr, j10);
        x.h(j10, iArr, j10);
        x.o(j10, j10);
        x.h(j10, iArr, j10);
        int[] j11 = vo.h.j();
        x.o(j10, j11);
        x.h(j11, iArr, j11);
        int[] j12 = vo.h.j();
        x.p(j11, 4, j12);
        x.h(j12, j11, j12);
        int[] j13 = vo.h.j();
        x.p(j12, 3, j13);
        x.h(j13, j10, j13);
        x.p(j13, 8, j13);
        x.h(j13, j12, j13);
        x.p(j13, 4, j12);
        x.h(j12, j11, j12);
        x.p(j12, 19, j11);
        x.h(j11, j13, j11);
        int[] j14 = vo.h.j();
        x.p(j11, 42, j14);
        x.h(j14, j11, j14);
        x.p(j14, 23, j11);
        x.h(j11, j12, j11);
        x.p(j11, 84, j12);
        x.h(j12, j14, j12);
        x.p(j12, 20, j12);
        x.h(j12, j13, j12);
        x.p(j12, 3, j12);
        x.h(j12, iArr, j12);
        x.p(j12, 2, j12);
        x.h(j12, iArr, j12);
        x.p(j12, 4, j12);
        x.h(j12, j10, j12);
        x.o(j12, j12);
        x.o(j12, j14);
        if (vo.h.m(iArr, j14)) {
            return new y(j12);
        }
        x.h(j12, f100180i, j12);
        x.o(j12, j14);
        if (vo.h.m(iArr, j14)) {
            return new y(j12);
        }
        return null;
    }

    public f p() {
        int[] j10 = vo.h.j();
        x.o(this.f100181g, j10);
        return new y(j10);
    }

    public f t(f fVar) {
        int[] j10 = vo.h.j();
        x.q(this.f100181g, ((y) fVar).f100181g, j10);
        return new y(j10);
    }

    public boolean u() {
        return vo.h.o(this.f100181g, 0) == 1;
    }

    public BigInteger v() {
        return vo.h.M(this.f100181g);
    }
}
