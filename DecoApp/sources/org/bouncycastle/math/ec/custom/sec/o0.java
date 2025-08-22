package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;
import vo.o;

public class o0 extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f100074h = new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));

    /* renamed from: g  reason: collision with root package name */
    protected int[] f100075g;

    public o0() {
        this.f100075g = o.D(12);
    }

    public o0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f100074h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP384R1FieldElement");
        }
        this.f100075g = n0.e(bigInteger);
    }

    protected o0(int[] iArr) {
        this.f100075g = iArr;
    }

    public f a(f fVar) {
        int[] D = o.D(12);
        n0.a(this.f100075g, ((o0) fVar).f100075g, D);
        return new o0(D);
    }

    public f b() {
        int[] D = o.D(12);
        n0.c(this.f100075g, D);
        return new o0(D);
    }

    public f d(f fVar) {
        int[] D = o.D(12);
        n0.g(((o0) fVar).f100075g, D);
        n0.i(D, this.f100075g, D);
        return new o0(D);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        return o.M(12, this.f100075g, ((o0) obj).f100075g);
    }

    public String f() {
        return "SecP384R1Field";
    }

    public int g() {
        return f100074h.bitLength();
    }

    public f h() {
        int[] D = o.D(12);
        n0.g(this.f100075g, D);
        return new o0(D);
    }

    public int hashCode() {
        return f100074h.hashCode() ^ a.w0(this.f100075g, 0, 12);
    }

    public boolean i() {
        return o.c0(12, this.f100075g);
    }

    public boolean j() {
        return o.d0(12, this.f100075g);
    }

    public f k(f fVar) {
        int[] D = o.D(12);
        n0.i(this.f100075g, ((o0) fVar).f100075g, D);
        return new o0(D);
    }

    public f n() {
        int[] D = o.D(12);
        n0.j(this.f100075g, D);
        return new o0(D);
    }

    public f o() {
        int[] iArr = this.f100075g;
        if (o.d0(12, iArr) || o.c0(12, iArr)) {
            return this;
        }
        int[] D = o.D(12);
        int[] D2 = o.D(12);
        int[] D3 = o.D(12);
        int[] D4 = o.D(12);
        n0.o(iArr, D);
        n0.i(D, iArr, D);
        n0.p(D, 2, D2);
        n0.i(D2, D, D2);
        n0.o(D2, D2);
        n0.i(D2, iArr, D2);
        n0.p(D2, 5, D3);
        n0.i(D3, D2, D3);
        n0.p(D3, 5, D4);
        n0.i(D4, D2, D4);
        n0.p(D4, 15, D2);
        n0.i(D2, D4, D2);
        n0.p(D2, 2, D3);
        n0.i(D, D3, D);
        n0.p(D3, 28, D3);
        n0.i(D2, D3, D2);
        n0.p(D2, 60, D3);
        n0.i(D3, D2, D3);
        n0.p(D3, 120, D2);
        n0.i(D2, D3, D2);
        n0.p(D2, 15, D2);
        n0.i(D2, D4, D2);
        n0.p(D2, 33, D2);
        n0.i(D2, D, D2);
        n0.p(D2, 64, D2);
        n0.i(D2, iArr, D2);
        n0.p(D2, 30, D);
        n0.o(D, D2);
        if (o.M(12, iArr, D2)) {
            return new o0(D);
        }
        return null;
    }

    public f p() {
        int[] D = o.D(12);
        n0.o(this.f100075g, D);
        return new o0(D);
    }

    public f t(f fVar) {
        int[] D = o.D(12);
        n0.r(this.f100075g, ((o0) fVar).f100075g, D);
        return new o0(D);
    }

    public boolean u() {
        return o.V(this.f100075g, 0) == 1;
    }

    public BigInteger v() {
        return o.g1(12, this.f100075g);
    }
}
