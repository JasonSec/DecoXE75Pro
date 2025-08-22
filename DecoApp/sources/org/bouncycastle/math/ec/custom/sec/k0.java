package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;
import vo.i;

public class k0 extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f100023h = new BigInteger(1, h.d("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));

    /* renamed from: g  reason: collision with root package name */
    protected int[] f100024g;

    public k0() {
        this.f100024g = i.l();
    }

    public k0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f100023h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256R1FieldElement");
        }
        this.f100024g = j0.e(bigInteger);
    }

    protected k0(int[] iArr) {
        this.f100024g = iArr;
    }

    public f a(f fVar) {
        int[] l10 = i.l();
        j0.a(this.f100024g, ((k0) fVar).f100024g, l10);
        return new k0(l10);
    }

    public f b() {
        int[] l10 = i.l();
        j0.c(this.f100024g, l10);
        return new k0(l10);
    }

    public f d(f fVar) {
        int[] l10 = i.l();
        j0.g(((k0) fVar).f100024g, l10);
        j0.i(l10, this.f100024g, l10);
        return new k0(l10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        return i.q(this.f100024g, ((k0) obj).f100024g);
    }

    public String f() {
        return "SecP256R1Field";
    }

    public int g() {
        return f100023h.bitLength();
    }

    public f h() {
        int[] l10 = i.l();
        j0.g(this.f100024g, l10);
        return new k0(l10);
    }

    public int hashCode() {
        return f100023h.hashCode() ^ a.w0(this.f100024g, 0, 8);
    }

    public boolean i() {
        return i.x(this.f100024g);
    }

    public boolean j() {
        return i.z(this.f100024g);
    }

    public f k(f fVar) {
        int[] l10 = i.l();
        j0.i(this.f100024g, ((k0) fVar).f100024g, l10);
        return new k0(l10);
    }

    public f n() {
        int[] l10 = i.l();
        j0.k(this.f100024g, l10);
        return new k0(l10);
    }

    public f o() {
        int[] iArr = this.f100024g;
        if (i.z(iArr) || i.x(iArr)) {
            return this;
        }
        int[] l10 = i.l();
        int[] l11 = i.l();
        j0.p(iArr, l10);
        j0.i(l10, iArr, l10);
        j0.q(l10, 2, l11);
        j0.i(l11, l10, l11);
        j0.q(l11, 4, l10);
        j0.i(l10, l11, l10);
        j0.q(l10, 8, l11);
        j0.i(l11, l10, l11);
        j0.q(l11, 16, l10);
        j0.i(l10, l11, l10);
        j0.q(l10, 32, l10);
        j0.i(l10, iArr, l10);
        j0.q(l10, 96, l10);
        j0.i(l10, iArr, l10);
        j0.q(l10, 94, l10);
        j0.p(l10, l11);
        if (i.q(iArr, l11)) {
            return new k0(l10);
        }
        return null;
    }

    public f p() {
        int[] l10 = i.l();
        j0.p(this.f100024g, l10);
        return new k0(l10);
    }

    public f t(f fVar) {
        int[] l10 = i.l();
        j0.s(this.f100024g, ((k0) fVar).f100024g, l10);
        return new k0(l10);
    }

    public boolean u() {
        return i.u(this.f100024g, 0) == 1;
    }

    public BigInteger v() {
        return i.U(this.f100024g);
    }
}
