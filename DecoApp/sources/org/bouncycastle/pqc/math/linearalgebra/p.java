package org.bouncycastle.pqc.math.linearalgebra;

import java.math.BigInteger;
import java.util.Random;
import jcifs.ntlmssp.a;

public class p extends k {

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f102246d = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536, 131072, 262144, 524288, 1048576, 2097152, 4194304, 8388608, 16777216, a.f91728w, 67108864, 134217728, 268435456, 536870912, 1073741824, Integer.MIN_VALUE, 0};

    /* renamed from: c  reason: collision with root package name */
    private f f102247c;

    public p(p pVar) {
        this.f102225a = pVar.f102225a;
        this.f102226b = pVar.f102226b;
        this.f102247c = new f(pVar.f102247c);
    }

    public p(q qVar, Random random) {
        this.f102225a = qVar;
        this.f102226b = qVar.d();
        this.f102247c = new f(this.f102226b);
        I(random);
    }

    public p(q qVar, f fVar) {
        this.f102225a = qVar;
        this.f102226b = qVar.d();
        f fVar2 = new f(fVar);
        this.f102247c = fVar2;
        fVar2.i(this.f102226b);
    }

    public p(q qVar, byte[] bArr) {
        this.f102225a = qVar;
        this.f102226b = qVar.d();
        f fVar = new f(this.f102226b, bArr);
        this.f102247c = fVar;
        fVar.i(this.f102226b);
    }

    public p(q qVar, int[] iArr) {
        this.f102225a = qVar;
        this.f102226b = qVar.d();
        f fVar = new f(this.f102226b, iArr);
        this.f102247c = fVar;
        fVar.i(qVar.f102228b);
    }

    public static p A(q qVar) {
        return new p(qVar, new f(qVar.d(), new int[]{1}));
    }

    public static p B(q qVar) {
        return new p(qVar, new f(qVar.d()));
    }

    private f C() {
        return new f(this.f102247c);
    }

    private p D() throws RuntimeException {
        if ((this.f102226b & 1) != 0) {
            p pVar = new p(this);
            for (int i10 = 1; i10 <= ((this.f102226b - 1) >> 1); i10++) {
                pVar.w();
                pVar.w();
                pVar.e(this);
            }
            return pVar;
        }
        throw new RuntimeException();
    }

    private void I(Random random) {
        this.f102247c.i(this.f102226b);
        this.f102247c.C(random);
    }

    private void J(int[] iArr) {
        int i10 = this.f102226b;
        int i11 = i10 - iArr[2];
        int i12 = i10 - iArr[1];
        int i13 = i10 - iArr[0];
        for (int l10 = this.f102247c.l() - 1; l10 >= this.f102226b; l10--) {
            if (this.f102247c.U(l10)) {
                this.f102247c.c0(l10);
                this.f102247c.c0(l10 - i11);
                this.f102247c.c0(l10 - i12);
                this.f102247c.c0(l10 - i13);
                this.f102247c.c0(l10 - this.f102226b);
            }
        }
        this.f102247c.D();
        this.f102247c.i(this.f102226b);
    }

    private void K() {
        if (this.f102247c.l() <= this.f102226b) {
            int l10 = this.f102247c.l();
            int i10 = this.f102226b;
            if (l10 < i10) {
                this.f102247c.i(i10);
            }
        } else if (((q) this.f102225a).n()) {
            try {
                int l11 = ((q) this.f102225a).l();
                if (this.f102226b - l11 > 32) {
                    int l12 = this.f102247c.l();
                    int i11 = this.f102226b;
                    if (l12 <= (i11 << 1)) {
                        this.f102247c.F(i11, l11);
                        return;
                    }
                }
                L(l11);
            } catch (RuntimeException unused) {
                throw new RuntimeException("GF2nPolynomialElement.reduce: the field polynomial is not a trinomial");
            }
        } else if (((q) this.f102225a).m()) {
            try {
                int[] j10 = ((q) this.f102225a).j();
                if (this.f102226b - j10[2] > 32) {
                    int l13 = this.f102247c.l();
                    int i12 = this.f102226b;
                    if (l13 <= (i12 << 1)) {
                        this.f102247c.E(i12, j10);
                        return;
                    }
                }
                J(j10);
            } catch (RuntimeException unused2) {
                throw new RuntimeException("GF2nPolynomialElement.reduce: the field polynomial is not a pentanomial");
            }
        } else {
            f G = this.f102247c.G(this.f102225a.e());
            this.f102247c = G;
            G.i(this.f102226b);
        }
    }

    private void L(int i10) {
        int i11 = this.f102226b - i10;
        int l10 = this.f102247c.l();
        while (true) {
            l10--;
            if (l10 < this.f102226b) {
                this.f102247c.D();
                this.f102247c.i(this.f102226b);
                return;
            } else if (this.f102247c.U(l10)) {
                this.f102247c.c0(l10);
                this.f102247c.c0(l10 - i11);
                this.f102247c.c0(l10 - this.f102226b);
            }
        }
    }

    public p E() throws ArithmeticException {
        if (!b()) {
            f fVar = new f(this.f102226b + 32, "ONE");
            fVar.D();
            f fVar2 = new f(this.f102226b + 32);
            fVar2.D();
            f C = C();
            f e10 = this.f102225a.e();
            C.D();
            while (!C.p()) {
                C.D();
                e10.D();
                int l10 = C.l() - e10.l();
                if (l10 < 0) {
                    l10 = -l10;
                    fVar.D();
                    f fVar3 = fVar2;
                    fVar2 = fVar;
                    fVar = fVar3;
                    f fVar4 = e10;
                    e10 = C;
                    C = fVar4;
                }
                C.M(e10, l10);
                fVar.M(fVar2, l10);
            }
            fVar.D();
            return new p((q) this.f102225a, fVar);
        }
        throw new ArithmeticException();
    }

    public p F() throws ArithmeticException {
        if (!b()) {
            f fVar = new f(this.f102226b, "ONE");
            f fVar2 = new f(this.f102226b);
            f C = C();
            f e10 = this.f102225a.e();
            while (true) {
                if (!C.U(0)) {
                    C.P();
                    if (fVar.U(0)) {
                        fVar.b(this.f102225a.e());
                    }
                    fVar.P();
                } else if (C.p()) {
                    return new p((q) this.f102225a, fVar);
                } else {
                    C.D();
                    e10.D();
                    if (C.l() < e10.l()) {
                        f fVar3 = fVar2;
                        fVar2 = fVar;
                        fVar = fVar3;
                        f fVar4 = e10;
                        e10 = C;
                        C = fVar4;
                    }
                    C.b(e10);
                    fVar.b(fVar2);
                }
            }
        } else {
            throw new ArithmeticException();
        }
    }

    public p G() throws ArithmeticException {
        if (!b()) {
            int d10 = this.f102225a.d() - 1;
            p pVar = new p(this);
            pVar.f102247c.i((this.f102226b << 1) + 32);
            pVar.f102247c.D();
            int i10 = 1;
            for (int l10 = u.l(d10) - 1; l10 >= 0; l10--) {
                p pVar2 = new p(pVar);
                for (int i11 = 1; i11 <= i10; i11++) {
                    pVar2.R();
                }
                pVar.k(pVar2);
                i10 <<= 1;
                if ((f102246d[l10] & d10) != 0) {
                    pVar.R();
                    pVar.k(this);
                    i10++;
                }
            }
            pVar.R();
            return pVar;
        }
        throw new ArithmeticException();
    }

    public p H(int i10) {
        if (i10 == 1) {
            return new p(this);
        }
        p A = A((q) this.f102225a);
        if (i10 == 0) {
            return A;
        }
        p pVar = new p(this);
        pVar.f102247c.i((pVar.f102226b << 1) + 32);
        pVar.f102247c.D();
        for (int i11 = 0; i11 < this.f102226b; i11++) {
            if (((1 << i11) & i10) != 0) {
                A.k(pVar);
            }
            pVar.t();
        }
        return A;
    }

    public p M() {
        p pVar = new p(this);
        pVar.P();
        pVar.K();
        return pVar;
    }

    public p N() {
        p pVar = new p(this);
        pVar.Q();
        pVar.K();
        return pVar;
    }

    public p O() {
        p pVar = new p(this);
        pVar.R();
        pVar.K();
        return pVar;
    }

    public void P() {
        this.f102247c.Q();
        K();
    }

    public void Q() {
        f fVar = new f(this.f102226b);
        int i10 = 0;
        while (true) {
            int i11 = this.f102226b;
            if (i10 < i11) {
                if (this.f102247c.a0(((q) this.f102225a).f102248f[(i11 - i10) - 1])) {
                    fVar.I(i10);
                }
                i10++;
            } else {
                this.f102247c = fVar;
                return;
            }
        }
    }

    public void R() {
        this.f102247c.R();
        K();
    }

    public r a() throws ArithmeticException {
        return F();
    }

    public boolean b() {
        return this.f102247c.q();
    }

    public Object clone() {
        return new p(this);
    }

    public String d(int i10) {
        return this.f102247c.Y(i10);
    }

    public void e(r rVar) throws RuntimeException {
        if (rVar instanceof p) {
            p pVar = (p) rVar;
            if (this.f102225a.equals(pVar.f102225a)) {
                this.f102247c.b(pVar.f102247c);
                return;
            }
            throw new RuntimeException();
        }
        throw new RuntimeException();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        l lVar = this.f102225a;
        if (lVar == pVar.f102225a || lVar.e().equals(pVar.f102225a.e())) {
            return this.f102247c.equals(pVar.f102247c);
        }
        return false;
    }

    public r f(r rVar) throws RuntimeException {
        p pVar = new p(this);
        pVar.k(rVar);
        return pVar;
    }

    public r h(r rVar) throws RuntimeException {
        p pVar = new p(this);
        pVar.e(rVar);
        return pVar;
    }

    public int hashCode() {
        return this.f102225a.hashCode() + this.f102247c.hashCode();
    }

    public boolean i() {
        return this.f102247c.p();
    }

    public BigInteger j() {
        return this.f102247c.W();
    }

    public void k(r rVar) throws RuntimeException {
        if (rVar instanceof p) {
            p pVar = (p) rVar;
            if (!this.f102225a.equals(pVar.f102225a)) {
                throw new RuntimeException();
            } else if (equals(rVar)) {
                w();
            } else {
                this.f102247c = this.f102247c.y(pVar.f102247c);
                K();
            }
        } else {
            throw new RuntimeException();
        }
    }

    /* access modifiers changed from: package-private */
    public void l() {
        this.f102247c.d();
    }

    /* access modifiers changed from: package-private */
    public void m() {
        this.f102247c.f();
    }

    public k p() {
        p pVar = new p(this);
        pVar.q();
        return pVar;
    }

    public void q() {
        this.f102247c.n();
    }

    public byte[] r() {
        return this.f102247c.V();
    }

    public k s() throws RuntimeException {
        p B;
        p pVar;
        if (b()) {
            return B((q) this.f102225a);
        }
        if ((this.f102226b & 1) == 1) {
            return D();
        }
        do {
            p pVar2 = new p((q) this.f102225a, new Random());
            B = B((q) this.f102225a);
            pVar = (p) pVar2.clone();
            for (int i10 = 1; i10 < this.f102226b; i10++) {
                B.w();
                pVar.w();
                B.e(pVar.f(this));
                pVar.e(pVar2);
            }
        } while (pVar.b());
        if (equals(B.t().h(B))) {
            return B;
        }
        throw new RuntimeException();
    }

    public k t() {
        return O();
    }

    public String toString() {
        return this.f102247c.Y(16);
    }

    public k u() {
        p pVar = new p(this);
        pVar.v();
        return pVar;
    }

    public void v() {
        this.f102247c.i((this.f102226b << 1) + 32);
        this.f102247c.D();
        for (int i10 = 0; i10 < this.f102225a.d() - 1; i10++) {
            w();
        }
    }

    public void w() {
        R();
    }

    /* access modifiers changed from: package-private */
    public boolean x(int i10) {
        return this.f102247c.U(i10);
    }

    public boolean y() {
        return this.f102247c.U(0);
    }

    public int z() {
        p pVar = new p(this);
        for (int i10 = 1; i10 < this.f102226b; i10++) {
            pVar.w();
            pVar.e(this);
        }
        return pVar.i() ? 1 : 0;
    }
}
