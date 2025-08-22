package org.bouncycastle.pqc.crypto.gmss;

import ap.a;
import ap.d;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.Vector;
import org.bouncycastle.crypto.s;

public class g extends d {
    private int[] A;
    private int[] B;
    private int C;
    private s D;
    private int E;
    private a F;
    private int[] G;

    /* renamed from: c  reason: collision with root package name */
    private int[] f101331c;

    /* renamed from: d  reason: collision with root package name */
    private byte[][] f101332d;

    /* renamed from: e  reason: collision with root package name */
    private byte[][] f101333e;

    /* renamed from: f  reason: collision with root package name */
    private byte[][][] f101334f;

    /* renamed from: g  reason: collision with root package name */
    private byte[][][] f101335g;

    /* renamed from: h  reason: collision with root package name */
    private n[][] f101336h;

    /* renamed from: i  reason: collision with root package name */
    private n[][] f101337i;

    /* renamed from: j  reason: collision with root package name */
    private Vector[] f101338j;

    /* renamed from: k  reason: collision with root package name */
    private Vector[] f101339k;

    /* renamed from: l  reason: collision with root package name */
    private Vector[][] f101340l;

    /* renamed from: m  reason: collision with root package name */
    private Vector[][] f101341m;

    /* renamed from: n  reason: collision with root package name */
    private byte[][][] f101342n;

    /* renamed from: o  reason: collision with root package name */
    private e[] f101343o;

    /* renamed from: p  reason: collision with root package name */
    private e[] f101344p;

    /* renamed from: q  reason: collision with root package name */
    private e[] f101345q;

    /* renamed from: r  reason: collision with root package name */
    private int[] f101346r;

    /* renamed from: s  reason: collision with root package name */
    private f f101347s;

    /* renamed from: t  reason: collision with root package name */
    private byte[][] f101348t;

    /* renamed from: u  reason: collision with root package name */
    private i[] f101349u;

    /* renamed from: v  reason: collision with root package name */
    private byte[][] f101350v;

    /* renamed from: w  reason: collision with root package name */
    private j[] f101351w;

    /* renamed from: x  reason: collision with root package name */
    private a f101352x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f101353y;

    /* renamed from: z  reason: collision with root package name */
    private int[] f101354z;

    private g(g gVar) {
        super(true, gVar.f());
        this.f101353y = false;
        this.f101331c = org.bouncycastle.util.a.s(gVar.f101331c);
        this.f101332d = org.bouncycastle.util.a.y(gVar.f101332d);
        this.f101333e = org.bouncycastle.util.a.y(gVar.f101333e);
        this.f101334f = org.bouncycastle.util.a.z(gVar.f101334f);
        this.f101335g = org.bouncycastle.util.a.z(gVar.f101335g);
        this.f101336h = gVar.f101336h;
        this.f101337i = gVar.f101337i;
        this.f101338j = gVar.f101338j;
        this.f101339k = gVar.f101339k;
        this.f101340l = gVar.f101340l;
        this.f101341m = gVar.f101341m;
        this.f101342n = org.bouncycastle.util.a.z(gVar.f101342n);
        this.f101343o = gVar.f101343o;
        this.f101344p = gVar.f101344p;
        this.f101345q = gVar.f101345q;
        this.f101346r = gVar.f101346r;
        this.f101347s = gVar.f101347s;
        this.f101348t = org.bouncycastle.util.a.y(gVar.f101348t);
        this.f101349u = gVar.f101349u;
        this.f101350v = gVar.f101350v;
        this.f101351w = gVar.f101351w;
        this.f101352x = gVar.f101352x;
        this.f101354z = gVar.f101354z;
        this.A = gVar.A;
        this.B = gVar.B;
        this.C = gVar.C;
        this.D = gVar.D;
        this.E = gVar.E;
        this.F = gVar.F;
        this.G = gVar.G;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public g(int[] r17, byte[][] r18, byte[][] r19, byte[][][] r20, byte[][][] r21, byte[][][] r22, org.bouncycastle.pqc.crypto.gmss.n[][] r23, org.bouncycastle.pqc.crypto.gmss.n[][] r24, java.util.Vector[] r25, java.util.Vector[] r26, java.util.Vector[][] r27, java.util.Vector[][] r28, org.bouncycastle.pqc.crypto.gmss.e[] r29, org.bouncycastle.pqc.crypto.gmss.e[] r30, org.bouncycastle.pqc.crypto.gmss.e[] r31, int[] r32, byte[][] r33, org.bouncycastle.pqc.crypto.gmss.i[] r34, byte[][] r35, org.bouncycastle.pqc.crypto.gmss.j[] r36, org.bouncycastle.pqc.crypto.gmss.f r37, org.bouncycastle.pqc.crypto.gmss.a r38) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r22
            r4 = r25
            r5 = r26
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r10 = r33
            r11 = r34
            r12 = r36
            r13 = r37
            r14 = 1
            r0.<init>(r14, r13)
            r15 = 0
            r0.f101353y = r15
            org.bouncycastle.crypto.s r14 = r38.get()
            r0.D = r14
            int r14 = r14.e()
            r0.E = r14
            r0.f101347s = r13
            int[] r14 = r37.d()
            r0.A = r14
            int[] r14 = r37.b()
            r0.B = r14
            int[] r13 = r37.a()
            r0.f101354z = r13
            org.bouncycastle.pqc.crypto.gmss.f r13 = r0.f101347s
            int r13 = r13.c()
            r0.C = r13
            if (r1 != 0) goto L_0x005d
            int[] r1 = new int[r13]
            r0.f101331c = r1
            r1 = r15
        L_0x0052:
            int r13 = r0.C
            if (r1 >= r13) goto L_0x005f
            int[] r13 = r0.f101331c
            r13[r1] = r15
            int r1 = r1 + 1
            goto L_0x0052
        L_0x005d:
            r0.f101331c = r1
        L_0x005f:
            r0.f101332d = r2
            r1 = r19
            r0.f101333e = r1
            byte[][][] r1 = org.bouncycastle.util.a.z(r20)
            r0.f101334f = r1
            r1 = r21
            r0.f101335g = r1
            r1 = 2
            if (r3 != 0) goto L_0x00a6
            int r3 = r0.C
            byte[][][] r3 = new byte[r3][][]
            r0.f101342n = r3
            r3 = r15
        L_0x0079:
            int r13 = r0.C
            if (r3 >= r13) goto L_0x00a8
            byte[][][] r13 = r0.f101342n
            int[] r14 = r0.f101354z
            r14 = r14[r3]
            int r14 = r14 / r1
            double r1 = (double) r14
            double r1 = java.lang.Math.floor(r1)
            int r1 = (int) r1
            int r2 = r0.E
            r14 = 2
            int[] r12 = new int[r14]
            r14 = 1
            r12[r14] = r2
            r12[r15] = r1
            java.lang.Class r1 = java.lang.Byte.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r12)
            byte[][] r1 = (byte[][]) r1
            r13[r3] = r1
            int r3 = r3 + 1
            r2 = r18
            r12 = r36
            r1 = 2
            goto L_0x0079
        L_0x00a6:
            r0.f101342n = r3
        L_0x00a8:
            if (r4 != 0) goto L_0x00c1
            int r1 = r0.C
            java.util.Vector[] r1 = new java.util.Vector[r1]
            r0.f101338j = r1
            r1 = r15
        L_0x00b1:
            int r2 = r0.C
            if (r1 >= r2) goto L_0x00c3
            java.util.Vector[] r2 = r0.f101338j
            java.util.Vector r3 = new java.util.Vector
            r3.<init>()
            r2[r1] = r3
            int r1 = r1 + 1
            goto L_0x00b1
        L_0x00c1:
            r0.f101338j = r4
        L_0x00c3:
            if (r5 != 0) goto L_0x00e0
            int r1 = r0.C
            r2 = 1
            int r1 = r1 - r2
            java.util.Vector[] r1 = new java.util.Vector[r1]
            r0.f101339k = r1
            r1 = r15
        L_0x00ce:
            int r3 = r0.C
            int r3 = r3 - r2
            if (r1 >= r3) goto L_0x00e2
            java.util.Vector[] r2 = r0.f101339k
            java.util.Vector r3 = new java.util.Vector
            r3.<init>()
            r2[r1] = r3
            int r1 = r1 + 1
            r2 = 1
            goto L_0x00ce
        L_0x00e0:
            r0.f101339k = r5
        L_0x00e2:
            r1 = r23
            r0.f101336h = r1
            r1 = r24
            r0.f101337i = r1
            r1 = r27
            r0.f101340l = r1
            r1 = r28
            r0.f101341m = r1
            r0.f101348t = r10
            r1 = r38
            r0.f101352x = r1
            if (r11 != 0) goto L_0x0120
            int r2 = r0.C
            r3 = 1
            int r2 = r2 - r3
            org.bouncycastle.pqc.crypto.gmss.i[] r2 = new org.bouncycastle.pqc.crypto.gmss.i[r2]
            r0.f101349u = r2
            r2 = r15
        L_0x0103:
            int r4 = r0.C
            int r4 = r4 - r3
            if (r2 >= r4) goto L_0x0122
            org.bouncycastle.pqc.crypto.gmss.i[] r3 = r0.f101349u
            org.bouncycastle.pqc.crypto.gmss.i r4 = new org.bouncycastle.pqc.crypto.gmss.i
            int[] r5 = r0.f101354z
            int r11 = r2 + 1
            r5 = r5[r11]
            int[] r12 = r0.B
            r12 = r12[r11]
            org.bouncycastle.pqc.crypto.gmss.a r13 = r0.f101352x
            r4.<init>(r5, r12, r13)
            r3[r2] = r4
            r2 = r11
            r3 = 1
            goto L_0x0103
        L_0x0120:
            r0.f101349u = r11
        L_0x0122:
            r2 = r35
            r0.f101350v = r2
            int r2 = r0.C
            int[] r2 = new int[r2]
            r0.G = r2
            r2 = r15
        L_0x012d:
            int r3 = r0.C
            if (r2 >= r3) goto L_0x013f
            int[] r3 = r0.G
            int[] r4 = r0.f101354z
            r4 = r4[r2]
            r5 = 1
            int r4 = r5 << r4
            r3[r2] = r4
            int r2 = r2 + 1
            goto L_0x012d
        L_0x013f:
            r5 = 1
            ap.a r2 = new ap.a
            org.bouncycastle.crypto.s r3 = r0.D
            r2.<init>(r3)
            r0.F = r2
            int r2 = r0.C
            if (r2 <= r5) goto L_0x017d
            if (r6 != 0) goto L_0x017a
            r3 = 2
            int r2 = r2 - r3
            org.bouncycastle.pqc.crypto.gmss.e[] r2 = new org.bouncycastle.pqc.crypto.gmss.e[r2]
            r0.f101343o = r2
            r2 = r15
        L_0x0156:
            int r4 = r0.C
            int r4 = r4 - r3
            if (r2 >= r4) goto L_0x0181
            org.bouncycastle.pqc.crypto.gmss.e[] r4 = r0.f101343o
            org.bouncycastle.pqc.crypto.gmss.e r5 = new org.bouncycastle.pqc.crypto.gmss.e
            org.bouncycastle.crypto.s r6 = r38.get()
            int[] r11 = r0.A
            int r12 = r2 + 1
            r11 = r11[r12]
            int[] r13 = r0.G
            int r14 = r2 + 2
            r13 = r13[r14]
            byte[][] r14 = r0.f101333e
            r14 = r14[r2]
            r5.<init>(r6, r11, r13, r14)
            r4[r2] = r5
            r2 = r12
            goto L_0x0156
        L_0x017a:
            r0.f101343o = r6
            goto L_0x0181
        L_0x017d:
            org.bouncycastle.pqc.crypto.gmss.e[] r2 = new org.bouncycastle.pqc.crypto.gmss.e[r15]
            r0.f101343o = r2
        L_0x0181:
            if (r7 != 0) goto L_0x01af
            int r2 = r0.C
            r3 = 1
            int r2 = r2 - r3
            org.bouncycastle.pqc.crypto.gmss.e[] r2 = new org.bouncycastle.pqc.crypto.gmss.e[r2]
            r0.f101344p = r2
            r2 = r15
        L_0x018c:
            int r4 = r0.C
            int r4 = r4 - r3
            if (r2 >= r4) goto L_0x01b1
            org.bouncycastle.pqc.crypto.gmss.e[] r3 = r0.f101344p
            org.bouncycastle.pqc.crypto.gmss.e r4 = new org.bouncycastle.pqc.crypto.gmss.e
            org.bouncycastle.crypto.s r5 = r38.get()
            int[] r6 = r0.A
            r6 = r6[r2]
            int[] r7 = r0.G
            int r11 = r2 + 1
            r7 = r7[r11]
            byte[][] r12 = r0.f101332d
            r12 = r12[r2]
            r4.<init>(r5, r6, r7, r12)
            r3[r2] = r4
            r2 = r11
            r3 = 1
            goto L_0x018c
        L_0x01af:
            r0.f101344p = r7
        L_0x01b1:
            if (r8 != 0) goto L_0x01db
            int r2 = r0.C
            r3 = 1
            int r2 = r2 - r3
            org.bouncycastle.pqc.crypto.gmss.e[] r2 = new org.bouncycastle.pqc.crypto.gmss.e[r2]
            r0.f101345q = r2
            r2 = r15
        L_0x01bc:
            int r4 = r0.C
            int r4 = r4 - r3
            if (r2 >= r4) goto L_0x01dd
            org.bouncycastle.pqc.crypto.gmss.e[] r3 = r0.f101345q
            org.bouncycastle.pqc.crypto.gmss.e r4 = new org.bouncycastle.pqc.crypto.gmss.e
            org.bouncycastle.crypto.s r5 = r38.get()
            int[] r6 = r0.A
            r6 = r6[r2]
            int[] r7 = r0.G
            int r8 = r2 + 1
            r7 = r7[r8]
            r4.<init>((org.bouncycastle.crypto.s) r5, (int) r6, (int) r7)
            r3[r2] = r4
            r2 = r8
            r3 = 1
            goto L_0x01bc
        L_0x01db:
            r0.f101345q = r8
        L_0x01dd:
            if (r9 != 0) goto L_0x01f6
            int r2 = r0.C
            r3 = 1
            int r2 = r2 - r3
            int[] r2 = new int[r2]
            r0.f101346r = r2
            r2 = r15
        L_0x01e8:
            int r4 = r0.C
            int r4 = r4 - r3
            if (r2 >= r4) goto L_0x01f8
            int[] r3 = r0.f101346r
            r4 = -1
            r3[r2] = r4
            int r2 = r2 + 1
            r3 = 1
            goto L_0x01e8
        L_0x01f6:
            r0.f101346r = r9
        L_0x01f8:
            int r2 = r0.E
            byte[] r3 = new byte[r2]
            byte[] r2 = new byte[r2]
            r2 = r36
            if (r2 != 0) goto L_0x0244
            int r2 = r0.C
            r4 = 1
            int r2 = r2 - r4
            org.bouncycastle.pqc.crypto.gmss.j[] r2 = new org.bouncycastle.pqc.crypto.gmss.j[r2]
            r0.f101351w = r2
            r2 = r15
        L_0x020b:
            int r5 = r0.C
            int r5 = r5 - r4
            if (r2 >= r5) goto L_0x0246
            r5 = r18[r2]
            int r6 = r0.E
            java.lang.System.arraycopy(r5, r15, r3, r15, r6)
            ap.a r5 = r0.F
            r5.c(r3)
            ap.a r5 = r0.F
            byte[] r5 = r5.c(r3)
            org.bouncycastle.pqc.crypto.gmss.j[] r6 = r0.f101351w
            org.bouncycastle.pqc.crypto.gmss.j r7 = new org.bouncycastle.pqc.crypto.gmss.j
            org.bouncycastle.crypto.s r8 = r38.get()
            int[] r9 = r0.A
            r9 = r9[r2]
            int[] r11 = r0.f101354z
            int r12 = r2 + 1
            r11 = r11[r12]
            r7.<init>((org.bouncycastle.crypto.s) r8, (int) r9, (int) r11)
            r6[r2] = r7
            org.bouncycastle.pqc.crypto.gmss.j[] r6 = r0.f101351w
            r6 = r6[r2]
            r2 = r10[r2]
            r6.f(r5, r2)
            r2 = r12
            goto L_0x020b
        L_0x0244:
            r0.f101351w = r2
        L_0x0246:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.gmss.g.<init>(int[], byte[][], byte[][], byte[][][], byte[][][], byte[][][], org.bouncycastle.pqc.crypto.gmss.n[][], org.bouncycastle.pqc.crypto.gmss.n[][], java.util.Vector[], java.util.Vector[], java.util.Vector[][], java.util.Vector[][], org.bouncycastle.pqc.crypto.gmss.e[], org.bouncycastle.pqc.crypto.gmss.e[], org.bouncycastle.pqc.crypto.gmss.e[], int[], byte[][], org.bouncycastle.pqc.crypto.gmss.i[], byte[][], org.bouncycastle.pqc.crypto.gmss.j[], org.bouncycastle.pqc.crypto.gmss.f, org.bouncycastle.pqc.crypto.gmss.a):void");
    }

    public g(byte[][] bArr, byte[][] bArr2, byte[][][] bArr3, byte[][][] bArr4, n[][] nVarArr, n[][] nVarArr2, Vector[] vectorArr, Vector[] vectorArr2, Vector[][] vectorArr3, Vector[][] vectorArr4, byte[][] bArr5, byte[][] bArr6, f fVar, a aVar) {
        this((int[]) null, bArr, bArr2, bArr3, bArr4, (byte[][][]) null, nVarArr, nVarArr2, vectorArr, vectorArr2, vectorArr3, vectorArr4, (e[]) null, (e[]) null, (e[]) null, (int[]) null, bArr5, (i[]) null, bArr6, (j[]) null, fVar, aVar);
    }

    private void g(int i10) {
        int i11;
        byte[] bArr;
        int i12 = this.f101331c[i10];
        int i13 = this.f101354z[i10];
        int i14 = this.B[i10];
        int i15 = 0;
        while (true) {
            i11 = i13 - i14;
            if (i15 >= i11) {
                break;
            }
            this.f101336h[i10][i15].m(this.F);
            i15++;
        }
        int p10 = p(i12);
        byte[] bArr2 = new byte[this.E];
        byte[] c10 = this.F.c(this.f101332d[i10]);
        int i16 = (i12 >>> (p10 + 1)) & 1;
        int i17 = this.E;
        byte[] bArr3 = new byte[i17];
        int i18 = i13 - 1;
        if (p10 < i18 && i16 == 0) {
            System.arraycopy(this.f101334f[i10][p10], 0, bArr3, 0, i17);
        }
        int i19 = this.E;
        byte[] bArr4 = new byte[i19];
        if (p10 == 0) {
            if (i10 == this.C - 1) {
                bArr = new d(c10, this.f101352x.get(), this.A[i10]).c();
            } else {
                byte[] bArr5 = new byte[i19];
                System.arraycopy(this.f101332d[i10], 0, bArr5, 0, i19);
                this.F.c(bArr5);
                byte[] a10 = this.f101344p[i10].a();
                this.f101344p[i10].e(bArr5);
                bArr = a10;
            }
            System.arraycopy(bArr, 0, this.f101334f[i10][0], 0, this.E);
        } else {
            int i20 = i19 << 1;
            byte[] bArr6 = new byte[i20];
            int i21 = p10 - 1;
            System.arraycopy(this.f101334f[i10][i21], 0, bArr6, 0, i19);
            byte[] bArr7 = this.f101342n[i10][(int) Math.floor((double) (i21 / 2))];
            int i22 = this.E;
            System.arraycopy(bArr7, 0, bArr6, i22, i22);
            this.D.update(bArr6, 0, i20);
            this.f101334f[i10][p10] = new byte[this.D.e()];
            this.D.doFinal(this.f101334f[i10][p10], 0);
            for (int i23 = 0; i23 < p10; i23++) {
                if (i23 < i11) {
                    if (this.f101336h[i10][i23].n()) {
                        System.arraycopy(this.f101336h[i10][i23].b(), 0, this.f101334f[i10][i23], 0, this.E);
                        this.f101336h[i10][i23].a();
                    } else {
                        System.err.println("Treehash (" + i10 + AppInfo.f17638o + i23 + ") not finished when needed in AuthPathComputation");
                    }
                }
                if (i23 < i18 && i23 >= i11) {
                    int i24 = i23 - i11;
                    if (this.f101340l[i10][i24].size() > 0) {
                        System.arraycopy(this.f101340l[i10][i24].lastElement(), 0, this.f101334f[i10][i23], 0, this.E);
                        Vector vector = this.f101340l[i10][i24];
                        vector.removeElementAt(vector.size() - 1);
                    }
                }
                if (i23 < i11 && ((1 << i23) * 3) + i12 < this.G[i10]) {
                    this.f101336h[i10][i23].i();
                }
            }
        }
        if (p10 < i18 && i16 == 0) {
            System.arraycopy(bArr3, 0, this.f101342n[i10][(int) Math.floor((double) (p10 / 2))], 0, this.E);
        }
        if (i10 == this.C - 1) {
            for (int i25 = 1; i25 <= i11 / 2; i25++) {
                int l10 = l(i10);
                if (l10 >= 0) {
                    try {
                        byte[] bArr8 = new byte[this.E];
                        System.arraycopy(this.f101336h[i10][l10].e(), 0, bArr8, 0, this.E);
                        this.f101336h[i10][l10].l(this.F, new d(this.F.c(bArr8), this.f101352x.get(), this.A[i10]).c());
                    } catch (Exception e10) {
                        System.out.println(e10);
                    }
                }
            }
            return;
        }
        this.f101346r[i10] = l(i10);
    }

    private int l(int i10) {
        int i11 = -1;
        for (int i12 = 0; i12 < this.f101354z[i10] - this.B[i10]; i12++) {
            if (this.f101336h[i10][i12].o() && !this.f101336h[i10][i12].n() && (i11 == -1 || this.f101336h[i10][i12].d() < this.f101336h[i10][i11].d())) {
                i11 = i12;
            }
        }
        return i11;
    }

    private int p(int i10) {
        if (i10 == 0) {
            return -1;
        }
        int i11 = 0;
        int i12 = 1;
        while (i10 % i12 == 0) {
            i12 *= 2;
            i11++;
        }
        return i11 - 1;
    }

    private void u(int i10) {
        int i11 = this.C;
        if (i10 == i11 - 1) {
            int[] iArr = this.f101331c;
            iArr[i10] = iArr[i10] + 1;
        }
        if (this.f101331c[i10] != this.G[i10]) {
            w(i10);
        } else if (i11 != 1) {
            v(i10);
            this.f101331c[i10] = 0;
        }
    }

    private void v(int i10) {
        if (i10 > 0) {
            int[] iArr = this.f101331c;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
            int i12 = i10;
            boolean z10 = true;
            do {
                i12--;
                if (this.f101331c[i12] < this.G[i12]) {
                    z10 = false;
                }
                if (!z10) {
                    break;
                }
            } while (i12 > 0);
            if (!z10) {
                this.F.c(this.f101332d[i10]);
                this.f101351w[i11].h();
                if (i10 > 1) {
                    e[] eVarArr = this.f101343o;
                    int i13 = i11 - 1;
                    eVarArr[i13] = eVarArr[i13].f();
                }
                e[] eVarArr2 = this.f101344p;
                eVarArr2[i11] = eVarArr2[i11].f();
                if (this.f101346r[i11] >= 0) {
                    e[] eVarArr3 = this.f101345q;
                    eVarArr3[i11] = eVarArr3[i11].f();
                    try {
                        this.f101336h[i11][this.f101346r[i11]].l(this.F, this.f101345q[i11].a());
                        this.f101336h[i11][this.f101346r[i11]].n();
                    } catch (Exception e10) {
                        System.out.println(e10);
                    }
                }
                x(i10);
                this.f101350v[i11] = this.f101351w[i11].b();
                for (int i14 = 0; i14 < this.f101354z[i10] - this.B[i10]; i14++) {
                    n[] nVarArr = this.f101336h[i10];
                    n[][] nVarArr2 = this.f101337i;
                    nVarArr[i14] = nVarArr2[i11][i14];
                    nVarArr2[i11][i14] = this.f101349u[i11].g()[i14];
                }
                for (int i15 = 0; i15 < this.f101354z[i10]; i15++) {
                    System.arraycopy(this.f101335g[i11][i15], 0, this.f101334f[i10][i15], 0, this.E);
                    System.arraycopy(this.f101349u[i11].a()[i15], 0, this.f101335g[i11][i15], 0, this.E);
                }
                for (int i16 = 0; i16 < this.B[i10] - 1; i16++) {
                    Vector[] vectorArr = this.f101340l[i10];
                    Vector[][] vectorArr2 = this.f101341m;
                    vectorArr[i16] = vectorArr2[i11][i16];
                    vectorArr2[i11][i16] = this.f101349u[i11].b()[i16];
                }
                Vector[] vectorArr3 = this.f101338j;
                Vector[] vectorArr4 = this.f101339k;
                vectorArr3[i10] = vectorArr4[i11];
                vectorArr4[i11] = this.f101349u[i11].d();
                this.f101348t[i11] = this.f101349u[i11].c();
                int i17 = this.E;
                byte[] bArr = new byte[i17];
                byte[] bArr2 = new byte[i17];
                System.arraycopy(this.f101332d[i11], 0, bArr2, 0, i17);
                this.F.c(bArr2);
                this.F.c(bArr2);
                this.f101351w[i11].f(this.F.c(bArr2), this.f101348t[i11]);
                u(i11);
            }
        }
    }

    private void w(int i10) {
        g(i10);
        if (i10 > 0) {
            if (i10 > 1) {
                e[] eVarArr = this.f101343o;
                int i11 = (i10 - 1) - 1;
                eVarArr[i11] = eVarArr[i11].f();
            }
            e[] eVarArr2 = this.f101344p;
            int i12 = i10 - 1;
            eVarArr2[i12] = eVarArr2[i12].f();
            int floor = (int) Math.floor(((double) (n(i10) * 2)) / ((double) (this.f101354z[i12] - this.B[i12])));
            int i13 = this.f101331c[i10];
            if (i13 % floor == 1) {
                if (i13 > 1 && this.f101346r[i12] >= 0) {
                    try {
                        this.f101336h[i12][this.f101346r[i12]].l(this.F, this.f101345q[i12].a());
                        this.f101336h[i12][this.f101346r[i12]].n();
                    } catch (Exception e10) {
                        System.out.println(e10);
                    }
                }
                this.f101346r[i12] = l(i12);
                int i14 = this.f101346r[i12];
                if (i14 >= 0) {
                    this.f101345q[i12] = new e(this.f101352x.get(), this.A[i12], floor, this.f101336h[i12][i14].e());
                    e[] eVarArr3 = this.f101345q;
                    eVarArr3[i12] = eVarArr3[i12].f();
                }
            } else if (this.f101346r[i12] >= 0) {
                e[] eVarArr4 = this.f101345q;
                eVarArr4[i12] = eVarArr4[i12].f();
            }
            this.f101351w[i12].h();
            if (this.f101331c[i10] == 1) {
                this.f101349u[i12].h(new Vector());
            }
            x(i10);
        }
    }

    private void x(int i10) {
        byte[] bArr = new byte[this.E];
        int i11 = i10 - 1;
        byte[] c10 = this.F.c(this.f101333e[i11]);
        if (i10 == this.C - 1) {
            this.f101349u[i11].k(this.f101333e[i11], new d(c10, this.f101352x.get(), this.A[i10]).c());
            return;
        }
        this.f101349u[i11].k(this.f101333e[i11], this.f101343o[i11].a());
        this.f101343o[i11].e(this.f101333e[i11]);
    }

    public byte[][][] h() {
        return org.bouncycastle.util.a.z(this.f101334f);
    }

    public byte[][] i() {
        return org.bouncycastle.util.a.y(this.f101332d);
    }

    public int j(int i10) {
        return this.f101331c[i10];
    }

    public int[] k() {
        return this.f101331c;
    }

    public a m() {
        return this.f101352x;
    }

    public int n(int i10) {
        return this.G[i10];
    }

    public byte[] o(int i10) {
        return this.f101350v[i10];
    }

    public boolean q() {
        return this.f101353y;
    }

    public void s() {
        this.f101353y = true;
    }

    public g t() {
        g gVar = new g(this);
        gVar.u(this.f101347s.c() - 1);
        return gVar;
    }
}
