package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;
import vo.i;

public class g0 extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f99971h = new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFC2F"));

    /* renamed from: g  reason: collision with root package name */
    protected int[] f99972g;

    public g0() {
        this.f99972g = i.l();
    }

    public g0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f99971h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256K1FieldElement");
        }
        this.f99972g = f0.d(bigInteger);
    }

    protected g0(int[] iArr) {
        this.f99972g = iArr;
    }

    public f a(f fVar) {
        int[] l10 = i.l();
        f0.a(this.f99972g, ((g0) fVar).f99972g, l10);
        return new g0(l10);
    }

    public f b() {
        int[] l10 = i.l();
        f0.c(this.f99972g, l10);
        return new g0(l10);
    }

    public f d(f fVar) {
        int[] l10 = i.l();
        f0.f(((g0) fVar).f99972g, l10);
        f0.h(l10, this.f99972g, l10);
        return new g0(l10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        return i.q(this.f99972g, ((g0) obj).f99972g);
    }

    public String f() {
        return "SecP256K1Field";
    }

    public int g() {
        return f99971h.bitLength();
    }

    public f h() {
        int[] l10 = i.l();
        f0.f(this.f99972g, l10);
        return new g0(l10);
    }

    public int hashCode() {
        return f99971h.hashCode() ^ a.w0(this.f99972g, 0, 8);
    }

    public boolean i() {
        return i.x(this.f99972g);
    }

    public boolean j() {
        return i.z(this.f99972g);
    }

    public f k(f fVar) {
        int[] l10 = i.l();
        f0.h(this.f99972g, ((g0) fVar).f99972g, l10);
        return new g0(l10);
    }

    public f n() {
        int[] l10 = i.l();
        f0.j(this.f99972g, l10);
        return new g0(l10);
    }

    public f o() {
        int[] iArr = this.f99972g;
        if (i.z(iArr) || i.x(iArr)) {
            return this;
        }
        int[] l10 = i.l();
        f0.o(iArr, l10);
        f0.h(l10, iArr, l10);
        int[] l11 = i.l();
        f0.o(l10, l11);
        f0.h(l11, iArr, l11);
        int[] l12 = i.l();
        f0.p(l11, 3, l12);
        f0.h(l12, l11, l12);
        f0.p(l12, 3, l12);
        f0.h(l12, l11, l12);
        f0.p(l12, 2, l12);
        f0.h(l12, l10, l12);
        int[] l13 = i.l();
        f0.p(l12, 11, l13);
        f0.h(l13, l12, l13);
        f0.p(l13, 22, l12);
        f0.h(l12, l13, l12);
        int[] l14 = i.l();
        f0.p(l12, 44, l14);
        f0.h(l14, l12, l14);
        int[] l15 = i.l();
        f0.p(l14, 88, l15);
        f0.h(l15, l14, l15);
        f0.p(l15, 44, l14);
        f0.h(l14, l12, l14);
        f0.p(l14, 3, l12);
        f0.h(l12, l11, l12);
        f0.p(l12, 23, l12);
        f0.h(l12, l13, l12);
        f0.p(l12, 6, l12);
        f0.h(l12, l10, l12);
        f0.p(l12, 2, l12);
        f0.o(l12, l10);
        if (i.q(iArr, l10)) {
            return new g0(l12);
        }
        return null;
    }

    public f p() {
        int[] l10 = i.l();
        f0.o(this.f99972g, l10);
        return new g0(l10);
    }

    public f t(f fVar) {
        int[] l10 = i.l();
        f0.q(this.f99972g, ((g0) fVar).f99972g, l10);
        return new g0(l10);
    }

    public boolean u() {
        return i.u(this.f99972g, 0) == 1;
    }

    public BigInteger v() {
        return i.U(this.f99972g);
    }
}
