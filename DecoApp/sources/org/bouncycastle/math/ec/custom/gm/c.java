package org.bouncycastle.math.ec.custom.gm;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;
import vo.i;

public class c extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f99883h = new BigInteger(1, h.d("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"));

    /* renamed from: g  reason: collision with root package name */
    protected int[] f99884g;

    public c() {
        this.f99884g = i.l();
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f99883h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        this.f99884g = b.e(bigInteger);
    }

    protected c(int[] iArr) {
        this.f99884g = iArr;
    }

    public f a(f fVar) {
        int[] l10 = i.l();
        b.a(this.f99884g, ((c) fVar).f99884g, l10);
        return new c(l10);
    }

    public f b() {
        int[] l10 = i.l();
        b.c(this.f99884g, l10);
        return new c(l10);
    }

    public f d(f fVar) {
        int[] l10 = i.l();
        b.g(((c) fVar).f99884g, l10);
        b.i(l10, this.f99884g, l10);
        return new c(l10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return i.q(this.f99884g, ((c) obj).f99884g);
    }

    public String f() {
        return "SM2P256V1Field";
    }

    public int g() {
        return f99883h.bitLength();
    }

    public f h() {
        int[] l10 = i.l();
        b.g(this.f99884g, l10);
        return new c(l10);
    }

    public int hashCode() {
        return f99883h.hashCode() ^ a.w0(this.f99884g, 0, 8);
    }

    public boolean i() {
        return i.x(this.f99884g);
    }

    public boolean j() {
        return i.z(this.f99884g);
    }

    public f k(f fVar) {
        int[] l10 = i.l();
        b.i(this.f99884g, ((c) fVar).f99884g, l10);
        return new c(l10);
    }

    public f n() {
        int[] l10 = i.l();
        b.k(this.f99884g, l10);
        return new c(l10);
    }

    public f o() {
        int[] iArr = this.f99884g;
        if (i.z(iArr) || i.x(iArr)) {
            return this;
        }
        int[] l10 = i.l();
        b.p(iArr, l10);
        b.i(l10, iArr, l10);
        int[] l11 = i.l();
        b.q(l10, 2, l11);
        b.i(l11, l10, l11);
        int[] l12 = i.l();
        b.q(l11, 2, l12);
        b.i(l12, l10, l12);
        b.q(l12, 6, l10);
        b.i(l10, l12, l10);
        int[] l13 = i.l();
        b.q(l10, 12, l13);
        b.i(l13, l10, l13);
        b.q(l13, 6, l10);
        b.i(l10, l12, l10);
        b.p(l10, l12);
        b.i(l12, iArr, l12);
        b.q(l12, 31, l13);
        b.i(l13, l12, l10);
        b.q(l13, 32, l13);
        b.i(l13, l10, l13);
        b.q(l13, 62, l13);
        b.i(l13, l10, l13);
        b.q(l13, 4, l13);
        b.i(l13, l11, l13);
        b.q(l13, 32, l13);
        b.i(l13, iArr, l13);
        b.q(l13, 62, l13);
        b.p(l13, l11);
        if (i.q(iArr, l11)) {
            return new c(l13);
        }
        return null;
    }

    public f p() {
        int[] l10 = i.l();
        b.p(this.f99884g, l10);
        return new c(l10);
    }

    public f t(f fVar) {
        int[] l10 = i.l();
        b.s(this.f99884g, ((c) fVar).f99884g, l10);
        return new c(l10);
    }

    public boolean u() {
        return i.u(this.f99884g, 0) == 1;
    }

    public BigInteger v() {
        return i.U(this.f99884g);
    }
}
