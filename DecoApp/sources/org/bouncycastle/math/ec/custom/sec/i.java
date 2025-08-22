package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;

public class i extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f99990h = new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFF"));

    /* renamed from: g  reason: collision with root package name */
    protected int[] f99991g;

    public i() {
        this.f99991g = vo.f.h();
    }

    public i(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f99990h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R1FieldElement");
        }
        this.f99991g = h.d(bigInteger);
    }

    protected i(int[] iArr) {
        this.f99991g = iArr;
    }

    public f a(f fVar) {
        int[] h10 = vo.f.h();
        h.a(this.f99991g, ((i) fVar).f99991g, h10);
        return new i(h10);
    }

    public f b() {
        int[] h10 = vo.f.h();
        h.c(this.f99991g, h10);
        return new i(h10);
    }

    public f d(f fVar) {
        int[] h10 = vo.f.h();
        h.f(((i) fVar).f99991g, h10);
        h.h(h10, this.f99991g, h10);
        return new i(h10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        return vo.f.k(this.f99991g, ((i) obj).f99991g);
    }

    public String f() {
        return "SecP160R1Field";
    }

    public int g() {
        return f99990h.bitLength();
    }

    public f h() {
        int[] h10 = vo.f.h();
        h.f(this.f99991g, h10);
        return new i(h10);
    }

    public int hashCode() {
        return f99990h.hashCode() ^ a.w0(this.f99991g, 0, 5);
    }

    public boolean i() {
        return vo.f.p(this.f99991g);
    }

    public boolean j() {
        return vo.f.q(this.f99991g);
    }

    public f k(f fVar) {
        int[] h10 = vo.f.h();
        h.h(this.f99991g, ((i) fVar).f99991g, h10);
        return new i(h10);
    }

    public f n() {
        int[] h10 = vo.f.h();
        h.j(this.f99991g, h10);
        return new i(h10);
    }

    public f o() {
        int[] iArr = this.f99991g;
        if (vo.f.q(iArr) || vo.f.p(iArr)) {
            return this;
        }
        int[] h10 = vo.f.h();
        h.o(iArr, h10);
        h.h(h10, iArr, h10);
        int[] h11 = vo.f.h();
        h.p(h10, 2, h11);
        h.h(h11, h10, h11);
        h.p(h11, 4, h10);
        h.h(h10, h11, h10);
        h.p(h10, 8, h11);
        h.h(h11, h10, h11);
        h.p(h11, 16, h10);
        h.h(h10, h11, h10);
        h.p(h10, 32, h11);
        h.h(h11, h10, h11);
        h.p(h11, 64, h10);
        h.h(h10, h11, h10);
        h.o(h10, h11);
        h.h(h11, iArr, h11);
        h.p(h11, 29, h11);
        h.o(h11, h10);
        if (vo.f.k(iArr, h10)) {
            return new i(h11);
        }
        return null;
    }

    public f p() {
        int[] h10 = vo.f.h();
        h.o(this.f99991g, h10);
        return new i(h10);
    }

    public f t(f fVar) {
        int[] h10 = vo.f.h();
        h.q(this.f99991g, ((i) fVar).f99991g, h10);
        return new i(h10);
    }

    public boolean u() {
        return vo.f.m(this.f99991g, 0) == 1;
    }

    public BigInteger v() {
        return vo.f.J(this.f99991g);
    }
}
