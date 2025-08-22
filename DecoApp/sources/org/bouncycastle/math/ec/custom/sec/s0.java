package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;
import vo.o;

public class s0 extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f100118h = new BigInteger(1, h.d("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* renamed from: g  reason: collision with root package name */
    protected int[] f100119g;

    public s0() {
        this.f100119g = o.D(17);
    }

    public s0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f100118h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP521R1FieldElement");
        }
        this.f100119g = r0.c(bigInteger);
    }

    protected s0(int[] iArr) {
        this.f100119g = iArr;
    }

    public f a(f fVar) {
        int[] D = o.D(17);
        r0.a(this.f100119g, ((s0) fVar).f100119g, D);
        return new s0(D);
    }

    public f b() {
        int[] D = o.D(17);
        r0.b(this.f100119g, D);
        return new s0(D);
    }

    public f d(f fVar) {
        int[] D = o.D(17);
        r0.g(((s0) fVar).f100119g, D);
        r0.i(D, this.f100119g, D);
        return new s0(D);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        return o.M(17, this.f100119g, ((s0) obj).f100119g);
    }

    public String f() {
        return "SecP521R1Field";
    }

    public int g() {
        return f100118h.bitLength();
    }

    public f h() {
        int[] D = o.D(17);
        r0.g(this.f100119g, D);
        return new s0(D);
    }

    public int hashCode() {
        return f100118h.hashCode() ^ a.w0(this.f100119g, 0, 17);
    }

    public boolean i() {
        return o.c0(17, this.f100119g);
    }

    public boolean j() {
        return o.d0(17, this.f100119g);
    }

    public f k(f fVar) {
        int[] D = o.D(17);
        r0.i(this.f100119g, ((s0) fVar).f100119g, D);
        return new s0(D);
    }

    public f n() {
        int[] D = o.D(17);
        r0.j(this.f100119g, D);
        return new s0(D);
    }

    public f o() {
        int[] iArr = this.f100119g;
        if (o.d0(17, iArr) || o.c0(17, iArr)) {
            return this;
        }
        int[] D = o.D(17);
        int[] D2 = o.D(17);
        r0.p(iArr, 519, D);
        r0.o(D, D2);
        if (o.M(17, iArr, D2)) {
            return new s0(D);
        }
        return null;
    }

    public f p() {
        int[] D = o.D(17);
        r0.o(this.f100119g, D);
        return new s0(D);
    }

    public f t(f fVar) {
        int[] D = o.D(17);
        r0.q(this.f100119g, ((s0) fVar).f100119g, D);
        return new s0(D);
    }

    public boolean u() {
        return o.V(this.f100119g, 0) == 1;
    }

    public BigInteger v() {
        return o.g1(17, this.f100119g);
    }
}
