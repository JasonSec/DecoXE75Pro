package org.bouncycastle.pqc.math.linearalgebra;

import java.lang.reflect.Array;
import java.security.SecureRandom;
import java.util.Random;
import java.util.Vector;

public class n extends l {

    /* renamed from: j  reason: collision with root package name */
    private static final int f102239j = 64;

    /* renamed from: f  reason: collision with root package name */
    private int f102240f;

    /* renamed from: g  reason: collision with root package name */
    private int f102241g;

    /* renamed from: h  reason: collision with root package name */
    private int f102242h;

    /* renamed from: i  reason: collision with root package name */
    int[][] f102243i;

    public n(int i10, SecureRandom secureRandom) throws RuntimeException {
        super(secureRandom);
        if (i10 >= 3) {
            this.f102228b = i10;
            int i11 = i10 / 64;
            this.f102240f = i11;
            int i12 = i10 & 63;
            this.f102241g = i12;
            if (i12 == 0) {
                this.f102241g = 64;
            } else {
                this.f102240f = i11 + 1;
            }
            i();
            if (this.f102242h < 3) {
                int i13 = this.f102228b;
                int[] iArr = new int[2];
                iArr[1] = 2;
                iArr[0] = i13;
                this.f102243i = (int[][]) Array.newInstance(Integer.TYPE, iArr);
                for (int i14 = 0; i14 < this.f102228b; i14++) {
                    int[] iArr2 = this.f102243i[i14];
                    iArr2[0] = -1;
                    iArr2[1] = -1;
                }
                h();
                b();
                this.f102230d = new Vector();
                this.f102231e = new Vector();
                return;
            }
            throw new RuntimeException("\nThe type of this field is " + this.f102242h);
        }
        throw new IllegalArgumentException("k must be at least 3");
    }

    private void h() {
        int i10;
        int i11 = this.f102242h;
        if ((i11 & 7) != 0) {
            int i12 = (this.f102228b * i11) + 1;
            int[] iArr = new int[i12];
            int j10 = i11 == 1 ? 1 : i11 == 2 ? i12 - 1 : j(i11, i12);
            int i13 = 1;
            int i14 = 0;
            while (true) {
                i10 = this.f102242h;
                if (i14 >= i10) {
                    break;
                }
                int i15 = i13;
                for (int i16 = 0; i16 < this.f102228b; i16++) {
                    iArr[i15] = i16;
                    i15 = (i15 << 1) % i12;
                    if (i15 < 0) {
                        i15 += i12;
                    }
                }
                i13 = (i13 * j10) % i12;
                if (i13 < 0) {
                    i13 += i12;
                }
                i14++;
            }
            if (i10 == 1) {
                int i17 = 1;
                while (i17 < i12 - 1) {
                    int i18 = i17 + 1;
                    int[] iArr2 = this.f102243i[iArr[i18]];
                    int i19 = i12 - i17;
                    if (iArr2[0] == -1) {
                        iArr2[0] = iArr[i19];
                    } else {
                        iArr2[1] = iArr[i19];
                    }
                    i17 = i18;
                }
                int i20 = this.f102228b >> 1;
                for (int i21 = 1; i21 <= i20; i21++) {
                    int[][] iArr3 = this.f102243i;
                    int i22 = i21 - 1;
                    int[] iArr4 = iArr3[i22];
                    if (iArr4[0] == -1) {
                        iArr4[0] = (i20 + i21) - 1;
                    } else {
                        iArr4[1] = (i20 + i21) - 1;
                    }
                    int[] iArr5 = iArr3[(i20 + i21) - 1];
                    if (iArr5[0] == -1) {
                        iArr5[0] = i22;
                    } else {
                        iArr5[1] = i22;
                    }
                }
            } else if (i10 == 2) {
                int i23 = 1;
                while (i23 < i12 - 1) {
                    int i24 = i23 + 1;
                    int[] iArr6 = this.f102243i[iArr[i24]];
                    int i25 = i12 - i23;
                    if (iArr6[0] == -1) {
                        iArr6[0] = iArr[i25];
                    } else {
                        iArr6[1] = iArr[i25];
                    }
                    i23 = i24;
                }
            } else {
                throw new RuntimeException("only type 1 or type 2 implemented");
            }
        } else {
            throw new RuntimeException("bisher nur fuer Gausssche Normalbasen implementiert");
        }
    }

    private void i() throws RuntimeException {
        if ((this.f102228b & 7) != 0) {
            this.f102242h = 1;
            int i10 = 0;
            while (i10 != 1) {
                int i11 = (this.f102242h * this.f102228b) + 1;
                if (u.s(i11)) {
                    int K = u.K(2, i11);
                    int i12 = this.f102242h;
                    int i13 = this.f102228b;
                    i10 = u.n((i12 * i13) / K, i13);
                }
                this.f102242h++;
            }
            int i14 = this.f102242h - 1;
            this.f102242h = i14;
            if (i14 == 1) {
                int i15 = (this.f102228b << 1) + 1;
                if (u.s(i15)) {
                    int K2 = u.K(2, i15);
                    int i16 = this.f102228b;
                    if (u.n((i16 << 1) / K2, i16) == 1) {
                        this.f102242h++;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        throw new RuntimeException("The extension degree is divisible by 8!");
    }

    private int j(int i10, int i11) {
        int K;
        Random random = new Random();
        int i12 = 0;
        while (i12 == 0) {
            int i13 = i11 - 1;
            i12 = random.nextInt() % i13;
            if (i12 < 0) {
                i12 += i13;
            }
        }
        while (true) {
            K = u.K(i12, i11);
            if (K % i10 == 0 && K != 0) {
                break;
            }
            while (i12 == 0) {
                int i14 = i11 - 1;
                int nextInt = random.nextInt() % i14;
                if (nextInt < 0) {
                    nextInt += i14;
                }
            }
        }
        int i15 = i12;
        for (int i16 = 2; i16 <= i10 / K; i16++) {
            i15 *= i12;
        }
        return i15;
    }

    /* access modifiers changed from: protected */
    public void a(l lVar) {
        k f10;
        int i10 = this.f102228b;
        if (i10 == lVar.f102228b) {
            f[] fVarArr = new f[i10];
            for (int i11 = 0; i11 < this.f102228b; i11++) {
                fVarArr[i11] = new f(this.f102228b);
            }
            do {
                f10 = lVar.f(this.f102229c);
            } while (f10.b());
            k[] kVarArr = new p[this.f102228b];
            kVarArr[0] = (k) f10.clone();
            for (int i12 = 1; i12 < this.f102228b; i12++) {
                kVarArr[i12] = kVarArr[i12 - 1].t();
            }
            for (int i13 = 0; i13 < this.f102228b; i13++) {
                for (int i14 = 0; i14 < this.f102228b; i14++) {
                    if (kVarArr[i13].x(i14)) {
                        int i15 = this.f102228b;
                        fVarArr[(i15 - i14) - 1].I((i15 - i13) - 1);
                    }
                }
            }
            this.f102230d.addElement(lVar);
            this.f102231e.addElement(fVarArr);
            lVar.f102230d.addElement(this);
            lVar.f102231e.addElement(g(fVarArr));
            return;
        }
        throw new IllegalArgumentException("GF2nField.computeCOBMatrix: B1 has a different degree and thus cannot be coverted to!");
    }

    /* access modifiers changed from: protected */
    public void b() {
        f fVar;
        int i10 = this.f102242h;
        if (i10 == 1) {
            fVar = new f(this.f102228b + 1, "ALL");
        } else if (i10 == 2) {
            f fVar2 = new f(this.f102228b + 1, "ONE");
            f fVar3 = new f(this.f102228b + 1, "X");
            fVar3.b(fVar2);
            f fVar4 = fVar2;
            fVar = fVar3;
            int i11 = 1;
            while (i11 < this.f102228b) {
                f K = fVar.K();
                K.b(fVar4);
                i11++;
                fVar4 = fVar;
                fVar = K;
            }
        } else {
            return;
        }
        this.f102229c = fVar;
    }

    /* access modifiers changed from: protected */
    public k f(f fVar) {
        o f10;
        int g10;
        int g11;
        o oVar = new o(fVar, (l) this);
        while (oVar.g() > 1) {
            while (true) {
                m mVar = new m(this, this.f102227a);
                o oVar2 = new o(2, (k) m.B(this));
                oVar2.o(1, mVar);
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

    /* access modifiers changed from: package-private */
    public int k() {
        return this.f102241g;
    }

    /* access modifiers changed from: package-private */
    public int l() {
        return this.f102240f;
    }

    /* access modifiers changed from: package-private */
    public int[][] m(int[][] iArr) {
        int i10 = this.f102228b;
        int[] iArr2 = new int[2];
        iArr2[1] = i10;
        iArr2[0] = i10;
        Class cls = Integer.TYPE;
        int[][] iArr3 = (int[][]) Array.newInstance(cls, iArr2);
        int i11 = this.f102228b;
        int[] iArr4 = new int[2];
        iArr4[1] = i11;
        iArr4[0] = i11;
        int[][] iArr5 = (int[][]) Array.newInstance(cls, iArr4);
        for (int i12 = 0; i12 < this.f102228b; i12++) {
            iArr5[i12][i12] = 1;
        }
        for (int i13 = 0; i13 < this.f102228b; i13++) {
            int i14 = i13;
            while (true) {
                int i15 = this.f102228b;
                if (i14 >= i15) {
                    break;
                }
                iArr[(i15 - 1) - i13][i14] = iArr[i13][i13];
                i14++;
            }
        }
        return null;
    }
}
