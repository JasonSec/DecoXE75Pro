package org.bouncycastle.pqc.math.linearalgebra;

import java.lang.reflect.Array;
import java.security.SecureRandom;

public final class s {

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private e f102253a;

        /* renamed from: b  reason: collision with root package name */
        private e f102254b;

        /* renamed from: c  reason: collision with root package name */
        private x f102255c;

        public a(e eVar, e eVar2, x xVar) {
            this.f102253a = eVar;
            this.f102254b = eVar2;
            this.f102255c = xVar;
        }

        public e a() {
            return this.f102253a;
        }

        public x b() {
            return this.f102255c;
        }

        public e c() {
            return this.f102254b;
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private e f102256a;

        /* renamed from: b  reason: collision with root package name */
        private int[] f102257b;

        public b(e eVar, int[] iArr) {
            this.f102256a = eVar;
            this.f102257b = iArr;
        }

        public e a() {
            return this.f102256a;
        }

        public int[] b() {
            return this.f102257b;
        }
    }

    private s() {
    }

    public static a a(e eVar, SecureRandom secureRandom) {
        e eVar2;
        boolean z10;
        int c10 = eVar.c();
        e eVar3 = null;
        while (true) {
            x xVar = new x(c10, secureRandom);
            e eVar4 = (e) eVar.h(xVar);
            e v10 = eVar4.v();
            try {
                eVar2 = (e) v10.a();
                z10 = true;
            } catch (ArithmeticException unused) {
                eVar2 = eVar3;
                z10 = false;
            }
            if (z10) {
                return new a(v10, ((e) eVar2.g(eVar4)).x(), xVar);
            }
            eVar3 = eVar2;
        }
    }

    public static e b(h hVar, y yVar) {
        h hVar2 = hVar;
        y yVar2 = yVar;
        int d10 = hVar.d();
        int i10 = 1 << d10;
        int n10 = yVar.n();
        int[] iArr = new int[2];
        iArr[1] = i10;
        int i11 = 0;
        iArr[0] = n10;
        Class cls = Integer.TYPE;
        int[][] iArr2 = (int[][]) Array.newInstance(cls, iArr);
        int[] iArr3 = new int[2];
        iArr3[1] = i10;
        iArr3[0] = n10;
        int[][] iArr4 = (int[][]) Array.newInstance(cls, iArr3);
        for (int i12 = 0; i12 < i10; i12++) {
            iArr4[0][i12] = hVar2.j(yVar2.j(i12));
        }
        for (int i13 = 1; i13 < n10; i13++) {
            for (int i14 = 0; i14 < i10; i14++) {
                iArr4[i13][i14] = hVar2.l(iArr4[i13 - 1][i14], i14);
            }
        }
        int i15 = 0;
        while (i15 < n10) {
            int i16 = i11;
            while (i16 < i10) {
                for (int i17 = i11; i17 <= i15; i17++) {
                    int[] iArr5 = iArr2[i15];
                    iArr5[i16] = hVar2.a(iArr5[i16], hVar2.l(iArr4[i17][i16], yVar2.m((n10 + i17) - i15)));
                }
                i16++;
                i11 = 0;
            }
            i15++;
            i11 = 0;
        }
        int[] iArr6 = new int[2];
        iArr6[1] = (i10 + 31) >>> 5;
        iArr6[0] = n10 * d10;
        int[][] iArr7 = (int[][]) Array.newInstance(Integer.TYPE, iArr6);
        for (int i18 = 0; i18 < i10; i18++) {
            int i19 = i18 >>> 5;
            int i20 = 1 << (i18 & 31);
            for (int i21 = 0; i21 < n10; i21++) {
                int i22 = iArr2[i21][i18];
                for (int i23 = 0; i23 < d10; i23++) {
                    if (((i22 >>> i23) & 1) != 0) {
                        int[] iArr8 = iArr7[(((i21 + 1) * d10) - i23) - 1];
                        iArr8[i19] = iArr8[i19] ^ i20;
                    }
                }
            }
        }
        return new e(i10, iArr7);
    }

    public static g c(g gVar, h hVar, y yVar, y[] yVarArr) {
        int d10 = 1 << hVar.d();
        g gVar2 = new g(d10);
        if (!gVar.d()) {
            y[] A = new y(gVar.n(hVar)).x(yVar).c(1).D(yVarArr).A(yVar);
            y yVar2 = A[0];
            y J = yVar2.J(yVar2);
            y yVar3 = A[1];
            y a10 = J.a(yVar3.J(yVar3).H(1));
            y F = a10.F(hVar.j(a10.p()));
            for (int i10 = 0; i10 < d10; i10++) {
                if (F.j(i10) == 0) {
                    gVar2.m(i10);
                }
            }
        }
        return gVar2;
    }
}
