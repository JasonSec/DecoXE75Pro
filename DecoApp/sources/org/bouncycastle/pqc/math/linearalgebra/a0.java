package org.bouncycastle.pqc.math.linearalgebra;

public class a0 {

    /* renamed from: a  reason: collision with root package name */
    private h f102202a;

    /* renamed from: b  reason: collision with root package name */
    private y f102203b;

    /* renamed from: c  reason: collision with root package name */
    protected y[] f102204c;

    /* renamed from: d  reason: collision with root package name */
    protected y[] f102205d;

    public a0(h hVar, y yVar) {
        this.f102202a = hVar;
        this.f102203b = yVar;
        b();
        a();
    }

    private void a() {
        int m10;
        int n10 = this.f102203b.n();
        y[] yVarArr = new y[n10];
        int i10 = n10 - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            yVarArr[i11] = new y(this.f102204c[i11]);
        }
        this.f102205d = new y[n10];
        while (i10 >= 0) {
            this.f102205d[i10] = new y(this.f102202a, i10);
            i10--;
        }
        for (int i12 = 0; i12 < n10; i12++) {
            if (yVarArr[i12].m(i12) == 0) {
                int i13 = i12 + 1;
                boolean z10 = false;
                while (i13 < n10) {
                    if (yVarArr[i13].m(i12) != 0) {
                        e(yVarArr, i12, i13);
                        e(this.f102205d, i12, i13);
                        i13 = n10;
                        z10 = true;
                    }
                    i13++;
                }
                if (!z10) {
                    throw new ArithmeticException("Squaring matrix is not invertible.");
                }
            }
            int j10 = this.f102202a.j(yVarArr[i12].m(i12));
            yVarArr[i12].E(j10);
            this.f102205d[i12].E(j10);
            for (int i14 = 0; i14 < n10; i14++) {
                if (!(i14 == i12 || (m10 = yVarArr[i14].m(i12)) == 0)) {
                    y F = yVarArr[i12].F(m10);
                    y F2 = this.f102205d[i12].F(m10);
                    yVarArr[i14].d(F);
                    this.f102205d[i14].d(F2);
                }
            }
        }
    }

    private void b() {
        int i10;
        int n10 = this.f102203b.n();
        this.f102204c = new y[n10];
        int i11 = 0;
        while (true) {
            i10 = n10 >> 1;
            if (i11 >= i10) {
                break;
            }
            int i12 = i11 << 1;
            int[] iArr = new int[(i12 + 1)];
            iArr[i12] = 1;
            this.f102204c[i11] = new y(this.f102202a, iArr);
            i11++;
        }
        while (i10 < n10) {
            int i13 = i10 << 1;
            int[] iArr2 = new int[(i13 + 1)];
            iArr2[i13] = 1;
            this.f102204c[i10] = new y(this.f102202a, iArr2).t(this.f102203b);
            i10++;
        }
    }

    private static void e(y[] yVarArr, int i10, int i11) {
        y yVar = yVarArr[i10];
        yVarArr[i10] = yVarArr[i11];
        yVarArr[i11] = yVar;
    }

    public y[] c() {
        return this.f102205d;
    }

    public y[] d() {
        return this.f102204c;
    }
}
