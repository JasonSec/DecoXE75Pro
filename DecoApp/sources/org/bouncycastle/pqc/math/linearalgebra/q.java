package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;
import java.util.Random;
import java.util.Vector;

public class q extends l {

    /* renamed from: f  reason: collision with root package name */
    f[] f102248f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f102249g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f102250h = false;

    /* renamed from: i  reason: collision with root package name */
    private int f102251i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f102252j = new int[3];

    public q(int i10, SecureRandom secureRandom) {
        super(secureRandom);
        if (i10 >= 3) {
            this.f102228b = i10;
            b();
            i();
            this.f102230d = new Vector();
            this.f102231e = new Vector();
            return;
        }
        throw new IllegalArgumentException("k must be at least 3");
    }

    public q(int i10, SecureRandom secureRandom, f fVar) throws RuntimeException {
        super(secureRandom);
        if (i10 < 3) {
            throw new IllegalArgumentException("degree must be at least 3");
        } else if (fVar.l() != i10 + 1) {
            throw new RuntimeException();
        } else if (fVar.o()) {
            this.f102228b = i10;
            this.f102229c = fVar;
            i();
            int i11 = 2;
            for (int i12 = 1; i12 < this.f102229c.l() - 1; i12++) {
                if (this.f102229c.U(i12)) {
                    i11++;
                    if (i11 == 3) {
                        this.f102251i = i12;
                    }
                    if (i11 <= 5) {
                        this.f102252j[i11 - 3] = i12;
                    }
                }
            }
            if (i11 == 3) {
                this.f102249g = true;
            }
            if (i11 == 5) {
                this.f102250h = true;
            }
            this.f102230d = new Vector();
            this.f102231e = new Vector();
        } else {
            throw new RuntimeException();
        }
    }

    public q(int i10, SecureRandom secureRandom, boolean z10) {
        super(secureRandom);
        if (i10 >= 3) {
            this.f102228b = i10;
            if (z10) {
                b();
            } else {
                h();
            }
            i();
            this.f102230d = new Vector();
            this.f102231e = new Vector();
            return;
        }
        throw new IllegalArgumentException("k must be at least 3");
    }

    private void i() {
        int i10 = this.f102228b;
        f[] fVarArr = new f[(i10 - 1)];
        this.f102248f = new f[i10];
        int i11 = 0;
        while (true) {
            f[] fVarArr2 = this.f102248f;
            if (i11 >= fVarArr2.length) {
                break;
            }
            fVarArr2[i11] = new f(this.f102228b, "ZERO");
            i11++;
        }
        for (int i12 = 0; i12 < this.f102228b - 1; i12++) {
            fVarArr[i12] = new f(1, "ONE").L(this.f102228b + i12).G(this.f102229c);
        }
        for (int i13 = 1; i13 <= Math.abs(this.f102228b >> 1); i13++) {
            int i14 = 1;
            while (true) {
                int i15 = this.f102228b;
                if (i14 > i15) {
                    break;
                }
                if (fVarArr[i15 - (i13 << 1)].U(i15 - i14)) {
                    this.f102248f[i14 - 1].I(this.f102228b - i13);
                }
                i14++;
            }
        }
        int abs = Math.abs(this.f102228b >> 1) + 1;
        while (true) {
            int i16 = this.f102228b;
            if (abs <= i16) {
                this.f102248f[((abs << 1) - i16) - 1].I(i16 - abs);
                abs++;
            } else {
                return;
            }
        }
    }

    private boolean o() {
        f fVar = new f(this.f102228b + 1);
        this.f102229c = fVar;
        fVar.I(0);
        this.f102229c.I(this.f102228b);
        boolean z10 = false;
        int i10 = 1;
        while (i10 <= this.f102228b - 3 && !z10) {
            this.f102229c.I(i10);
            int i11 = i10 + 1;
            int i12 = i11;
            while (i12 <= this.f102228b - 2 && !z10) {
                this.f102229c.I(i12);
                int i13 = i12 + 1;
                int i14 = i13;
                while (i14 <= this.f102228b - 1 && !z10) {
                    this.f102229c.I(i14);
                    if ((!(((this.f102228b & 1) != 0) | ((i10 & 1) != 0) | ((i12 & 1) != 0)) && !((i14 & 1) != 0)) || !(z10 = this.f102229c.o())) {
                        this.f102229c.H(i14);
                        i14++;
                    } else {
                        this.f102250h = true;
                        int[] iArr = this.f102252j;
                        iArr[0] = i10;
                        iArr[1] = i12;
                        iArr[2] = i14;
                        return z10;
                    }
                }
                this.f102229c.H(i12);
                i12 = i13;
            }
            this.f102229c.H(i10);
            i10 = i11;
        }
        return z10;
    }

    private boolean p() {
        this.f102229c = new f(this.f102228b + 1);
        do {
            this.f102229c.B();
            this.f102229c.I(this.f102228b);
            this.f102229c.I(0);
        } while (!this.f102229c.o());
        return true;
    }

    private boolean q() {
        f fVar = new f(this.f102228b + 1);
        this.f102229c = fVar;
        boolean z10 = false;
        fVar.I(0);
        this.f102229c.I(this.f102228b);
        for (int i10 = 1; i10 < this.f102228b && !z10; i10++) {
            this.f102229c.I(i10);
            boolean o10 = this.f102229c.o();
            if (o10) {
                this.f102249g = true;
                this.f102251i = i10;
                return o10;
            }
            this.f102229c.H(i10);
            z10 = this.f102229c.o();
        }
        return z10;
    }

    /* access modifiers changed from: protected */
    public void a(l lVar) {
        k f10;
        k[] kVarArr;
        int i10 = this.f102228b;
        if (i10 == lVar.f102228b) {
            boolean z10 = lVar instanceof n;
            if (z10) {
                lVar.a(this);
                return;
            }
            f[] fVarArr = new f[i10];
            for (int i11 = 0; i11 < this.f102228b; i11++) {
                fVarArr[i11] = new f(this.f102228b);
            }
            do {
                f10 = lVar.f(this.f102229c);
            } while (f10.b());
            if (f10 instanceof m) {
                int i12 = this.f102228b;
                kVarArr = new m[i12];
                kVarArr[i12 - 1] = m.A((n) lVar);
            } else {
                int i13 = this.f102228b;
                kVarArr = new p[i13];
                kVarArr[i13 - 1] = p.A((q) lVar);
            }
            int i14 = this.f102228b;
            kVarArr[i14 - 2] = f10;
            for (int i15 = i14 - 3; i15 >= 0; i15--) {
                kVarArr[i15] = (k) kVarArr[i15 + 1].f(f10);
            }
            if (z10) {
                for (int i16 = 0; i16 < this.f102228b; i16++) {
                    int i17 = 0;
                    while (true) {
                        int i18 = this.f102228b;
                        if (i17 >= i18) {
                            break;
                        }
                        if (kVarArr[i16].x((i18 - i17) - 1)) {
                            int i19 = this.f102228b;
                            fVarArr[(i19 - i17) - 1].I((i19 - i16) - 1);
                        }
                        i17++;
                    }
                }
            } else {
                for (int i20 = 0; i20 < this.f102228b; i20++) {
                    for (int i21 = 0; i21 < this.f102228b; i21++) {
                        if (kVarArr[i20].x(i21)) {
                            int i22 = this.f102228b;
                            fVarArr[(i22 - i21) - 1].I((i22 - i20) - 1);
                        }
                    }
                }
            }
            this.f102230d.addElement(lVar);
            this.f102231e.addElement(fVarArr);
            lVar.f102230d.addElement(this);
            lVar.f102231e.addElement(g(fVarArr));
            return;
        }
        throw new IllegalArgumentException("GF2nPolynomialField.computeCOBMatrix: B1 has a different degree and thus cannot be coverted to!");
    }

    /* access modifiers changed from: protected */
    public void b() {
        if (!q() && !o()) {
            p();
        }
    }

    /* access modifiers changed from: protected */
    public k f(f fVar) {
        o f10;
        int g10;
        int g11;
        o oVar = new o(fVar, (l) this);
        while (oVar.g() > 1) {
            while (true) {
                p pVar = new p(this, (Random) this.f102227a);
                o oVar2 = new o(2, (k) p.B(this));
                oVar2.o(1, pVar);
                o oVar3 = new o(oVar2);
                for (int i10 = 1; i10 <= this.f102228b - 1; i10++) {
                    oVar3 = oVar3.j(oVar3, oVar).a(oVar2);
                }
                f10 = oVar3.f(oVar);
                g10 = f10.g();
                g11 = oVar.g();
                if (g10 != 0 && g10 != g11) {
                    break;
                }
            }
            oVar = (g10 << 1) > g11 ? oVar.k(f10) : new o(f10);
        }
        return oVar.c(0);
    }

    /* access modifiers changed from: protected */
    public void h() {
        if (!q() && !o()) {
            p();
        }
    }

    public int[] j() throws RuntimeException {
        if (this.f102250h) {
            int[] iArr = new int[3];
            System.arraycopy(this.f102252j, 0, iArr, 0, 3);
            return iArr;
        }
        throw new RuntimeException();
    }

    public f k(int i10) {
        return new f(this.f102248f[i10]);
    }

    public int l() throws RuntimeException {
        if (this.f102249g) {
            return this.f102251i;
        }
        throw new RuntimeException();
    }

    public boolean m() {
        return this.f102250h;
    }

    public boolean n() {
        return this.f102249g;
    }
}
