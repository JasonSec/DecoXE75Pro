package org.bouncycastle.pqc.crypto.rainbow;

import java.lang.reflect.Array;
import java.security.SecureRandom;
import org.bouncycastle.crypto.d;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.y;
import org.bouncycastle.pqc.crypto.rainbow.util.a;
import org.bouncycastle.pqc.crypto.rainbow.util.b;

public class c implements d {

    /* renamed from: g  reason: collision with root package name */
    private boolean f101743g = false;

    /* renamed from: h  reason: collision with root package name */
    private SecureRandom f101744h;

    /* renamed from: i  reason: collision with root package name */
    private b f101745i;

    /* renamed from: j  reason: collision with root package name */
    private short[][] f101746j;

    /* renamed from: k  reason: collision with root package name */
    private short[][] f101747k;

    /* renamed from: l  reason: collision with root package name */
    private short[] f101748l;

    /* renamed from: m  reason: collision with root package name */
    private short[][] f101749m;

    /* renamed from: n  reason: collision with root package name */
    private short[][] f101750n;

    /* renamed from: o  reason: collision with root package name */
    private short[] f101751o;

    /* renamed from: p  reason: collision with root package name */
    private int f101752p;

    /* renamed from: q  reason: collision with root package name */
    private a[] f101753q;

    /* renamed from: r  reason: collision with root package name */
    private int[] f101754r;

    /* renamed from: s  reason: collision with root package name */
    private short[][] f101755s;

    /* renamed from: t  reason: collision with root package name */
    private short[][] f101756t;

    /* renamed from: u  reason: collision with root package name */
    private short[] f101757u;

    private void c(short[][][] sArr) {
        int length = sArr.length;
        int length2 = sArr[0].length;
        int[] iArr = new int[2];
        iArr[1] = ((length2 + 1) * length2) / 2;
        iArr[0] = length;
        this.f101755s = (short[][]) Array.newInstance(Short.TYPE, iArr);
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = 0;
            for (int i12 = 0; i12 < length2; i12++) {
                for (int i13 = i12; i13 < length2; i13++) {
                    short[][] sArr2 = this.f101755s;
                    if (i13 == i12) {
                        sArr2[i10][i11] = sArr[i10][i12][i13];
                    } else {
                        short[] sArr3 = sArr2[i10];
                        short[][] sArr4 = sArr[i10];
                        sArr3[i11] = b.a(sArr4[i12][i13], sArr4[i13][i12]);
                    }
                    i11++;
                }
            }
        }
    }

    private void d() {
        a aVar = new a();
        int[] iArr = this.f101754r;
        int i10 = 0;
        int i11 = iArr[iArr.length - 1] - iArr[0];
        int i12 = iArr[iArr.length - 1];
        int i13 = 3;
        int[] iArr2 = new int[3];
        iArr2[2] = i12;
        iArr2[1] = i12;
        iArr2[0] = i11;
        short[][][] sArr = (short[][][]) Array.newInstance(Short.TYPE, iArr2);
        int[] iArr3 = new int[2];
        iArr3[1] = i12;
        iArr3[0] = i11;
        this.f101756t = (short[][]) Array.newInstance(Short.TYPE, iArr3);
        this.f101757u = new short[i11];
        short[] sArr2 = new short[i12];
        int i14 = 0;
        int i15 = 0;
        while (true) {
            a[] aVarArr = this.f101753q;
            if (i14 >= aVarArr.length) {
                break;
            }
            short[][][] a10 = aVarArr[i14].a();
            short[][][] b10 = this.f101753q[i14].b();
            short[][] d10 = this.f101753q[i14].d();
            short[] c10 = this.f101753q[i14].c();
            int length = a10[i10].length;
            int length2 = b10[i10].length;
            while (i10 < length) {
                for (int i16 = 0; i16 < length; i16++) {
                    int i17 = 0;
                    while (i17 < length2) {
                        int i18 = i11;
                        int i19 = i12;
                        int i20 = i16 + length2;
                        short[] g10 = aVar.g(a10[i10][i16][i17], this.f101749m[i20]);
                        int i21 = i15 + i10;
                        int i22 = i14;
                        sArr[i21] = aVar.a(sArr[i21], aVar.h(g10, this.f101749m[i17]));
                        short[] g11 = aVar.g(this.f101751o[i17], g10);
                        short[][] sArr3 = this.f101756t;
                        sArr3[i21] = aVar.b(g11, sArr3[i21]);
                        short[] g12 = aVar.g(this.f101751o[i20], aVar.g(a10[i10][i16][i17], this.f101749m[i17]));
                        short[][] sArr4 = this.f101756t;
                        sArr4[i21] = aVar.b(g12, sArr4[i21]);
                        short e10 = b.e(a10[i10][i16][i17], this.f101751o[i20]);
                        short[] sArr5 = this.f101757u;
                        sArr5[i21] = b.a(sArr5[i21], b.e(e10, this.f101751o[i17]));
                        i17++;
                        i12 = i19;
                        i11 = i18;
                        a10 = a10;
                        i14 = i22;
                        c10 = c10;
                    }
                    int i23 = i12;
                    int i24 = i11;
                    int i25 = i14;
                    short[][][] sArr6 = a10;
                    short[] sArr7 = c10;
                }
                int i26 = i12;
                int i27 = i11;
                int i28 = i14;
                short[][][] sArr8 = a10;
                short[] sArr9 = c10;
                for (int i29 = 0; i29 < length2; i29++) {
                    for (int i30 = 0; i30 < length2; i30++) {
                        short[] g13 = aVar.g(b10[i10][i29][i30], this.f101749m[i29]);
                        int i31 = i15 + i10;
                        sArr[i31] = aVar.a(sArr[i31], aVar.h(g13, this.f101749m[i30]));
                        short[] g14 = aVar.g(this.f101751o[i30], g13);
                        short[][] sArr10 = this.f101756t;
                        sArr10[i31] = aVar.b(g14, sArr10[i31]);
                        short[] g15 = aVar.g(this.f101751o[i29], aVar.g(b10[i10][i29][i30], this.f101749m[i30]));
                        short[][] sArr11 = this.f101756t;
                        sArr11[i31] = aVar.b(g15, sArr11[i31]);
                        short e11 = b.e(b10[i10][i29][i30], this.f101751o[i29]);
                        short[] sArr12 = this.f101757u;
                        sArr12[i31] = b.a(sArr12[i31], b.e(e11, this.f101751o[i30]));
                    }
                }
                for (int i32 = 0; i32 < length2 + length; i32++) {
                    short[] g16 = aVar.g(d10[i10][i32], this.f101749m[i32]);
                    short[][] sArr13 = this.f101756t;
                    int i33 = i15 + i10;
                    sArr13[i33] = aVar.b(g16, sArr13[i33]);
                    short[] sArr14 = this.f101757u;
                    sArr14[i33] = b.a(sArr14[i33], b.e(d10[i10][i32], this.f101751o[i32]));
                }
                short[] sArr15 = this.f101757u;
                int i34 = i15 + i10;
                sArr15[i34] = b.a(sArr15[i34], sArr9[i10]);
                i10++;
                i12 = i26;
                i11 = i27;
                a10 = sArr8;
                i14 = i28;
                c10 = sArr9;
            }
            int i35 = i12;
            int i36 = i11;
            i15 += length;
            i14++;
            i10 = 0;
            i13 = 3;
        }
        int i37 = i12;
        int i38 = i11;
        int[] iArr4 = new int[i13];
        iArr4[2] = i37;
        iArr4[1] = i37;
        iArr4[0] = i38;
        short[][][] sArr16 = (short[][][]) Array.newInstance(Short.TYPE, iArr4);
        int[] iArr5 = new int[2];
        iArr5[1] = i37;
        iArr5[0] = i38;
        short[][] sArr17 = (short[][]) Array.newInstance(Short.TYPE, iArr5);
        int i39 = i38;
        short[] sArr18 = new short[i39];
        for (int i40 = 0; i40 < i39; i40++) {
            int i41 = 0;
            while (true) {
                short[][] sArr19 = this.f101746j;
                if (i41 >= sArr19.length) {
                    break;
                }
                sArr16[i40] = aVar.a(sArr16[i40], aVar.f(sArr19[i40][i41], sArr[i41]));
                sArr17[i40] = aVar.b(sArr17[i40], aVar.g(this.f101746j[i40][i41], this.f101756t[i41]));
                sArr18[i40] = b.a(sArr18[i40], b.e(this.f101746j[i40][i41], this.f101757u[i41]));
                i41++;
            }
            sArr18[i40] = b.a(sArr18[i40], this.f101748l[i40]);
        }
        this.f101756t = sArr17;
        this.f101757u = sArr18;
        c(sArr16);
    }

    private void f() {
        this.f101753q = new a[this.f101752p];
        int i10 = 0;
        while (i10 < this.f101752p) {
            a[] aVarArr = this.f101753q;
            int[] iArr = this.f101754r;
            int i11 = i10 + 1;
            aVarArr[i10] = new a(iArr[i10], iArr[i11], this.f101744h);
            i10 = i11;
        }
    }

    private void g() {
        int[] iArr = this.f101754r;
        int i10 = iArr[iArr.length - 1] - iArr[0];
        int[] iArr2 = new int[2];
        iArr2[1] = i10;
        iArr2[0] = i10;
        this.f101746j = (short[][]) Array.newInstance(Short.TYPE, iArr2);
        this.f101747k = null;
        a aVar = new a();
        while (this.f101747k == null) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < i10; i12++) {
                    this.f101746j[i11][i12] = (short) (this.f101744h.nextInt() & 255);
                }
            }
            this.f101747k = aVar.e(this.f101746j);
        }
        this.f101748l = new short[i10];
        for (int i13 = 0; i13 < i10; i13++) {
            this.f101748l[i13] = (short) (this.f101744h.nextInt() & 255);
        }
    }

    private void h() {
        int[] iArr = this.f101754r;
        int i10 = iArr[iArr.length - 1];
        int[] iArr2 = new int[2];
        iArr2[1] = i10;
        iArr2[0] = i10;
        this.f101749m = (short[][]) Array.newInstance(Short.TYPE, iArr2);
        this.f101750n = null;
        a aVar = new a();
        while (this.f101750n == null) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < i10; i12++) {
                    this.f101749m[i11][i12] = (short) (this.f101744h.nextInt() & 255);
                }
            }
            this.f101750n = aVar.e(this.f101749m);
        }
        this.f101751o = new short[i10];
        for (int i13 = 0; i13 < i10; i13++) {
            this.f101751o[i13] = (short) (this.f101744h.nextInt() & 255);
        }
    }

    private void j() {
        i(new b(n.f(), new e()));
    }

    private void k() {
        g();
        h();
        f();
        d();
    }

    public void a(y yVar) {
        i(yVar);
    }

    public org.bouncycastle.crypto.c b() {
        return e();
    }

    public org.bouncycastle.crypto.c e() {
        if (!this.f101743g) {
            j();
        }
        k();
        f fVar = new f(this.f101747k, this.f101748l, this.f101750n, this.f101751o, this.f101754r, this.f101753q);
        int[] iArr = this.f101754r;
        return new org.bouncycastle.crypto.c((org.bouncycastle.crypto.params.c) new g(iArr[iArr.length - 1] - iArr[0], this.f101755s, this.f101756t, this.f101757u), (org.bouncycastle.crypto.params.c) fVar);
    }

    public void i(y yVar) {
        b bVar = (b) yVar;
        this.f101745i = bVar;
        this.f101744h = bVar.a();
        this.f101754r = this.f101745i.c().d();
        this.f101752p = this.f101745i.c().c();
        this.f101743g = true;
    }
}
