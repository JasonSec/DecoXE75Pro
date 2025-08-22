package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;
import vo.c;
import vo.o;

public class c0 extends f.b {

    /* renamed from: h  reason: collision with root package name */
    public static final BigInteger f99920h = new BigInteger(1, h.d("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF000000000000000000000001"));

    /* renamed from: g  reason: collision with root package name */
    protected int[] f99921g;

    public c0() {
        this.f99921g = vo.h.j();
    }

    public c0(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f99920h) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
        }
        this.f99921g = b0.e(bigInteger);
    }

    protected c0(int[] iArr) {
        this.f99921g = iArr;
    }

    private static boolean A(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] j10 = vo.h.j();
        vo.h.i(iArr2, j10);
        int[] j11 = vo.h.j();
        j11[0] = 1;
        int[] j12 = vo.h.j();
        x(iArr, j10, j11, j12, iArr3);
        int[] j13 = vo.h.j();
        int[] j14 = vo.h.j();
        for (int i10 = 1; i10 < 96; i10++) {
            vo.h.i(j10, j13);
            vo.h.i(j11, j14);
            y(j10, j11, j12, iArr3);
            if (vo.h.s(j10)) {
                b0.g(j14, iArr3);
                b0.i(iArr3, j13, iArr3);
                return true;
            }
        }
        return false;
    }

    private static void w(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7) {
        b0.i(iArr5, iArr3, iArr7);
        b0.i(iArr7, iArr, iArr7);
        b0.i(iArr4, iArr2, iArr6);
        b0.a(iArr6, iArr7, iArr6);
        b0.i(iArr4, iArr3, iArr7);
        vo.h.i(iArr6, iArr4);
        b0.i(iArr5, iArr2, iArr5);
        b0.a(iArr5, iArr7, iArr5);
        b0.p(iArr5, iArr6);
        b0.i(iArr6, iArr, iArr6);
    }

    private static void x(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5) {
        vo.h.i(iArr, iArr4);
        int[] j10 = vo.h.j();
        int[] j11 = vo.h.j();
        for (int i10 = 0; i10 < 7; i10++) {
            vo.h.i(iArr2, j10);
            vo.h.i(iArr3, j11);
            int i11 = 1 << i10;
            while (true) {
                i11--;
                if (i11 < 0) {
                    break;
                }
                y(iArr2, iArr3, iArr4, iArr5);
            }
            w(iArr, j10, j11, iArr2, iArr3, iArr4, iArr5);
        }
    }

    private static void y(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        b0.i(iArr2, iArr, iArr2);
        b0.u(iArr2, iArr2);
        b0.p(iArr, iArr4);
        b0.a(iArr3, iArr4, iArr);
        b0.i(iArr3, iArr4, iArr3);
        b0.o(o.E0(7, iArr3, 2, 0), iArr3);
    }

    private static boolean z(int[] iArr) {
        int[] j10 = vo.h.j();
        int[] j11 = vo.h.j();
        vo.h.i(iArr, j10);
        for (int i10 = 0; i10 < 7; i10++) {
            vo.h.i(j10, j11);
            b0.q(j10, 1 << i10, j10);
            b0.i(j10, j11, j10);
        }
        b0.q(j10, 95, j10);
        return vo.h.r(j10);
    }

    public f a(f fVar) {
        int[] j10 = vo.h.j();
        b0.a(this.f99921g, ((c0) fVar).f99921g, j10);
        return new c0(j10);
    }

    public f b() {
        int[] j10 = vo.h.j();
        b0.c(this.f99921g, j10);
        return new c0(j10);
    }

    public f d(f fVar) {
        int[] j10 = vo.h.j();
        b0.g(((c0) fVar).f99921g, j10);
        b0.i(j10, this.f99921g, j10);
        return new c0(j10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        return vo.h.m(this.f99921g, ((c0) obj).f99921g);
    }

    public String f() {
        return "SecP224R1Field";
    }

    public int g() {
        return f99920h.bitLength();
    }

    public f h() {
        int[] j10 = vo.h.j();
        b0.g(this.f99921g, j10);
        return new c0(j10);
    }

    public int hashCode() {
        return f99920h.hashCode() ^ a.w0(this.f99921g, 0, 7);
    }

    public boolean i() {
        return vo.h.r(this.f99921g);
    }

    public boolean j() {
        return vo.h.s(this.f99921g);
    }

    public f k(f fVar) {
        int[] j10 = vo.h.j();
        b0.i(this.f99921g, ((c0) fVar).f99921g, j10);
        return new c0(j10);
    }

    public f n() {
        int[] j10 = vo.h.j();
        b0.k(this.f99921g, j10);
        return new c0(j10);
    }

    public f o() {
        int[] iArr = this.f99921g;
        if (vo.h.s(iArr) || vo.h.r(iArr)) {
            return this;
        }
        int[] j10 = vo.h.j();
        b0.k(iArr, j10);
        int[] o10 = c.o(b0.f99911b);
        int[] j11 = vo.h.j();
        if (!z(iArr)) {
            return null;
        }
        while (!A(j10, o10, j11)) {
            b0.c(o10, o10);
        }
        b0.p(j11, o10);
        if (vo.h.m(iArr, o10)) {
            return new c0(j11);
        }
        return null;
    }

    public f p() {
        int[] j10 = vo.h.j();
        b0.p(this.f99921g, j10);
        return new c0(j10);
    }

    public f t(f fVar) {
        int[] j10 = vo.h.j();
        b0.s(this.f99921g, ((c0) fVar).f99921g, j10);
        return new c0(j10);
    }

    public boolean u() {
        return vo.h.o(this.f99921g, 0) == 1;
    }

    public BigInteger v() {
        return vo.h.M(this.f99921g);
    }
}
