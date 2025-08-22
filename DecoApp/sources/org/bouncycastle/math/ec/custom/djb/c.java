package org.bouncycastle.math.ec.custom.djb;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import vo.i;

public class c extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f99868h = i.U(b.f99864b);

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f99869i = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};

    /* renamed from: g  reason: collision with root package name */
    protected int[] f99870g;

    public c() {
        this.f99870g = i.l();
    }

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f99868h) >= 0) {
            throw new IllegalArgumentException("x value invalid for Curve25519FieldElement");
        }
        this.f99870g = b.f(bigInteger);
    }

    protected c(int[] iArr) {
        this.f99870g = iArr;
    }

    public f a(f fVar) {
        int[] l10 = i.l();
        b.a(this.f99870g, ((c) fVar).f99870g, l10);
        return new c(l10);
    }

    public f b() {
        int[] l10 = i.l();
        b.c(this.f99870g, l10);
        return new c(l10);
    }

    public f d(f fVar) {
        int[] l10 = i.l();
        b.h(((c) fVar).f99870g, l10);
        b.j(l10, this.f99870g, l10);
        return new c(l10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return i.q(this.f99870g, ((c) obj).f99870g);
    }

    public String f() {
        return "Curve25519Field";
    }

    public int g() {
        return f99868h.bitLength();
    }

    public f h() {
        int[] l10 = i.l();
        b.h(this.f99870g, l10);
        return new c(l10);
    }

    public int hashCode() {
        return f99868h.hashCode() ^ a.w0(this.f99870g, 0, 8);
    }

    public boolean i() {
        return i.x(this.f99870g);
    }

    public boolean j() {
        return i.z(this.f99870g);
    }

    public f k(f fVar) {
        int[] l10 = i.l();
        b.j(this.f99870g, ((c) fVar).f99870g, l10);
        return new c(l10);
    }

    public f n() {
        int[] l10 = i.l();
        b.l(this.f99870g, l10);
        return new c(l10);
    }

    public f o() {
        int[] iArr = this.f99870g;
        if (i.z(iArr) || i.x(iArr)) {
            return this;
        }
        int[] l10 = i.l();
        b.q(iArr, l10);
        b.j(l10, iArr, l10);
        b.q(l10, l10);
        b.j(l10, iArr, l10);
        int[] l11 = i.l();
        b.q(l10, l11);
        b.j(l11, iArr, l11);
        int[] l12 = i.l();
        b.r(l11, 3, l12);
        b.j(l12, l10, l12);
        b.r(l12, 4, l10);
        b.j(l10, l11, l10);
        b.r(l10, 4, l12);
        b.j(l12, l11, l12);
        b.r(l12, 15, l11);
        b.j(l11, l12, l11);
        b.r(l11, 30, l12);
        b.j(l12, l11, l12);
        b.r(l12, 60, l11);
        b.j(l11, l12, l11);
        b.r(l11, 11, l12);
        b.j(l12, l10, l12);
        b.r(l12, 120, l10);
        b.j(l10, l11, l10);
        b.q(l10, l10);
        b.q(l10, l11);
        if (i.q(iArr, l11)) {
            return new c(l10);
        }
        b.j(l10, f99869i, l10);
        b.q(l10, l11);
        if (i.q(iArr, l11)) {
            return new c(l10);
        }
        return null;
    }

    public f p() {
        int[] l10 = i.l();
        b.q(this.f99870g, l10);
        return new c(l10);
    }

    public f t(f fVar) {
        int[] l10 = i.l();
        b.u(this.f99870g, ((c) fVar).f99870g, l10);
        return new c(l10);
    }

    public boolean u() {
        return i.u(this.f99870g, 0) == 1;
    }

    public BigInteger v() {
        return i.U(this.f99870g);
    }
}
