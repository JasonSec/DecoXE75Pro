package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;
import vo.e;

public class c extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f99918h = new BigInteger(1, h.d("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* renamed from: g  reason: collision with root package name */
    protected int[] f99919g;

    public c() {
        this.f99919g = e.j();
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f99918h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP128R1FieldElement");
        }
        this.f99919g = b.e(bigInteger);
    }

    protected c(int[] iArr) {
        this.f99919g = iArr;
    }

    public f a(f fVar) {
        int[] j10 = e.j();
        b.a(this.f99919g, ((c) fVar).f99919g, j10);
        return new c(j10);
    }

    public f b() {
        int[] j10 = e.j();
        b.c(this.f99919g, j10);
        return new c(j10);
    }

    public f d(f fVar) {
        int[] j10 = e.j();
        b.g(((c) fVar).f99919g, j10);
        b.i(j10, this.f99919g, j10);
        return new c(j10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return e.o(this.f99919g, ((c) obj).f99919g);
    }

    public String f() {
        return "SecP128R1Field";
    }

    public int g() {
        return f99918h.bitLength();
    }

    public f h() {
        int[] j10 = e.j();
        b.g(this.f99919g, j10);
        return new c(j10);
    }

    public int hashCode() {
        return f99918h.hashCode() ^ a.w0(this.f99919g, 0, 4);
    }

    public boolean i() {
        return e.v(this.f99919g);
    }

    public boolean j() {
        return e.x(this.f99919g);
    }

    public f k(f fVar) {
        int[] j10 = e.j();
        b.i(this.f99919g, ((c) fVar).f99919g, j10);
        return new c(j10);
    }

    public f n() {
        int[] j10 = e.j();
        b.k(this.f99919g, j10);
        return new c(j10);
    }

    public f o() {
        int[] iArr = this.f99919g;
        if (e.x(iArr) || e.v(iArr)) {
            return this;
        }
        int[] j10 = e.j();
        b.p(iArr, j10);
        b.i(j10, iArr, j10);
        int[] j11 = e.j();
        b.q(j10, 2, j11);
        b.i(j11, j10, j11);
        int[] j12 = e.j();
        b.q(j11, 4, j12);
        b.i(j12, j11, j12);
        b.q(j12, 2, j11);
        b.i(j11, j10, j11);
        b.q(j11, 10, j10);
        b.i(j10, j11, j10);
        b.q(j10, 10, j12);
        b.i(j12, j11, j12);
        b.p(j12, j11);
        b.i(j11, iArr, j11);
        b.q(j11, 95, j11);
        b.p(j11, j12);
        if (e.o(iArr, j12)) {
            return new c(j11);
        }
        return null;
    }

    public f p() {
        int[] j10 = e.j();
        b.p(this.f99919g, j10);
        return new c(j10);
    }

    public f t(f fVar) {
        int[] j10 = e.j();
        b.s(this.f99919g, ((c) fVar).f99919g, j10);
        return new c(j10);
    }

    public boolean u() {
        return e.s(this.f99919g, 0) == 1;
    }

    public BigInteger v() {
        return e.R(this.f99919g);
    }
}
