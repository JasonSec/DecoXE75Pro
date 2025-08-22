package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.Iterator;
import java.util.Stack;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.v;
import org.bouncycastle.util.a;
import org.bouncycastle.util.j;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class d implements v, m, m0 {
    private static final int A = 32;
    private static final int B = 64;
    private static final int C = 0;
    private static final int D = 1;
    private static final int E = 2;
    private static final int F = 3;
    private static final int G = 4;
    private static final int H = 5;
    private static final int I = 6;
    private static final int J = 7;
    private static final int K = 8;
    private static final int L = 9;
    private static final int M = 10;
    private static final int N = 11;
    private static final int O = 12;
    private static final int P = 13;
    private static final int Q = 14;
    private static final int R = 15;
    private static final byte[] S = {2, 6, 3, 10, 7, 0, 4, 13, 1, 11, 12, 5, 9, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 8};
    private static final byte[] T = {16, 12, 8, 7};
    private static final int[] U = {1779033703, -1150833019, 1013904242, -1521486534, 1359893119, -1694144372, 528734635, 1541459225};

    /* renamed from: q  reason: collision with root package name */
    private static final String f34269q = "Already outputting";

    /* renamed from: r  reason: collision with root package name */
    private static final int f34270r = 8;

    /* renamed from: s  reason: collision with root package name */
    private static final int f34271s = 7;

    /* renamed from: t  reason: collision with root package name */
    private static final int f34272t = 64;

    /* renamed from: u  reason: collision with root package name */
    private static final int f34273u = 1024;

    /* renamed from: v  reason: collision with root package name */
    private static final int f34274v = 1;

    /* renamed from: w  reason: collision with root package name */
    private static final int f34275w = 2;

    /* renamed from: x  reason: collision with root package name */
    private static final int f34276x = 4;

    /* renamed from: y  reason: collision with root package name */
    private static final int f34277y = 8;

    /* renamed from: z  reason: collision with root package name */
    private static final int f34278z = 16;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f34279a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f34280b;

    /* renamed from: c  reason: collision with root package name */
    private final int[] f34281c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f34282d;

    /* renamed from: e  reason: collision with root package name */
    private final int[] f34283e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f34284f;

    /* renamed from: g  reason: collision with root package name */
    private final Stack f34285g;

    /* renamed from: h  reason: collision with root package name */
    private final int f34286h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f34287i;

    /* renamed from: j  reason: collision with root package name */
    private long f34288j;

    /* renamed from: k  reason: collision with root package name */
    private int f34289k;

    /* renamed from: l  reason: collision with root package name */
    private int f34290l;

    /* renamed from: m  reason: collision with root package name */
    private int f34291m;

    /* renamed from: n  reason: collision with root package name */
    private long f34292n;

    /* renamed from: o  reason: collision with root package name */
    private int f34293o;

    /* renamed from: p  reason: collision with root package name */
    private int f34294p;

    public d() {
        this(32);
    }

    public d(int i10) {
        this.f34279a = new byte[64];
        this.f34280b = new int[8];
        this.f34281c = new int[8];
        this.f34282d = new int[16];
        this.f34283e = new int[16];
        this.f34284f = new byte[16];
        this.f34285g = new Stack();
        this.f34286h = i10;
        n((org.bouncycastle.crypto.params.d) null);
    }

    private d(d dVar) {
        this.f34279a = new byte[64];
        this.f34280b = new int[8];
        this.f34281c = new int[8];
        this.f34282d = new int[16];
        this.f34283e = new int[16];
        this.f34284f = new byte[16];
        this.f34285g = new Stack();
        this.f34286h = dVar.f34286h;
        i(dVar);
    }

    private void A() {
        this.f34292n = 0;
        this.f34293o = 0;
    }

    private void B() {
        int[] iArr = this.f34282d;
        int i10 = iArr[15] | 8;
        iArr[15] = i10;
        this.f34290l = i10;
        this.f34291m = iArr[14];
        this.f34292n = 0;
        this.f34287i = true;
        this.f34288j = -1;
        System.arraycopy(iArr, 0, this.f34281c, 0, 8);
    }

    private void a() {
        if (this.f34287i) {
            for (int i10 = 0; i10 < 8; i10++) {
                int[] iArr = this.f34282d;
                int i11 = i10 + 8;
                iArr[i10] = iArr[i10] ^ iArr[i11];
                iArr[i11] = iArr[i11] ^ this.f34281c[i10];
            }
            for (int i12 = 0; i12 < 16; i12++) {
                o.m(this.f34282d[i12], this.f34279a, i12 * 4);
            }
            this.f34294p = 0;
            return;
        }
        for (int i13 = 0; i13 < 8; i13++) {
            int[] iArr2 = this.f34281c;
            int[] iArr3 = this.f34282d;
            iArr2[i13] = iArr3[i13 + 8] ^ iArr3[i13];
        }
    }

    private void c() {
        long j10 = this.f34292n;
        while (j10 > 0 && (j10 & 1) != 1) {
            System.arraycopy((int[]) this.f34285g.pop(), 0, this.f34283e, 0, 8);
            System.arraycopy(this.f34281c, 0, this.f34283e, 8, 8);
            u();
            j();
            j10 >>= 1;
        }
        this.f34285g.push(a.R(this.f34281c, 8));
    }

    private void j() {
        p();
        int i10 = 0;
        while (true) {
            x();
            if (i10 < 6) {
                y();
                i10++;
            } else {
                a();
                return;
            }
        }
    }

    private void k(byte[] bArr, int i10) {
        o(64, false);
        s(bArr, i10);
        j();
        if (this.f34293o == 0) {
            c();
        }
    }

    private void l(int i10) {
        o(i10, true);
        s(this.f34279a, 0);
        j();
        z();
    }

    private void m() {
        this.f34292n++;
        this.f34293o = 0;
    }

    private void o(int i10, boolean z10) {
        int i11 = 0;
        System.arraycopy(this.f34293o == 0 ? this.f34280b : this.f34281c, 0, this.f34282d, 0, 8);
        System.arraycopy(U, 0, this.f34282d, 8, 4);
        int[] iArr = this.f34282d;
        long j10 = this.f34292n;
        iArr[12] = (int) j10;
        iArr[13] = (int) (j10 >> 32);
        iArr[14] = i10;
        int i12 = this.f34289k;
        int i13 = this.f34293o;
        int i14 = i12 + (i13 == 0 ? 1 : 0);
        if (z10) {
            i11 = 2;
        }
        iArr[15] = i14 + i11;
        int i15 = i13 + i10;
        this.f34293o = i15;
        if (i15 >= 1024) {
            m();
            int[] iArr2 = this.f34282d;
            iArr2[15] = iArr2[15] | 2;
        }
        if (z10 && this.f34285g.isEmpty()) {
            B();
        }
    }

    private void p() {
        byte b10 = 0;
        while (true) {
            byte[] bArr = this.f34284f;
            if (b10 < bArr.length) {
                bArr[b10] = b10;
                b10 = (byte) (b10 + 1);
            } else {
                return;
            }
        }
    }

    private void q(byte[] bArr) {
        for (int i10 = 0; i10 < 8; i10++) {
            this.f34280b[i10] = o.r(bArr, i10 * 4);
        }
        this.f34289k = 16;
    }

    private void r() {
        System.arraycopy(this.f34282d, 0, this.f34280b, 0, 8);
        this.f34289k = 64;
    }

    private void s(byte[] bArr, int i10) {
        for (int i11 = 0; i11 < 16; i11++) {
            this.f34283e[i11] = o.r(bArr, (i11 * 4) + i10);
        }
    }

    private void t() {
        System.arraycopy(U, 0, this.f34280b, 0, 8);
    }

    private void u() {
        System.arraycopy(this.f34280b, 0, this.f34282d, 0, 8);
        System.arraycopy(U, 0, this.f34282d, 8, 4);
        int[] iArr = this.f34282d;
        iArr[12] = 0;
        iArr[13] = 0;
        iArr[14] = 64;
        iArr[15] = this.f34289k | 4;
    }

    private void v(int i10, int i11, int i12, int i13, int i14) {
        int i15 = i10 << 1;
        int[] iArr = this.f34282d;
        int i16 = i15 + 1;
        int i17 = iArr[i11] + iArr[i12] + this.f34283e[this.f34284f[i15]];
        iArr[i11] = i17;
        int i18 = iArr[i14] ^ i17;
        byte[] bArr = T;
        iArr[i14] = j.f(i18, bArr[0]);
        int[] iArr2 = this.f34282d;
        int i19 = iArr2[i13] + iArr2[i14];
        iArr2[i13] = i19;
        iArr2[i12] = j.f(i19 ^ iArr2[i12], bArr[1]);
        int[] iArr3 = this.f34282d;
        int i20 = iArr3[i11] + iArr3[i12] + this.f34283e[this.f34284f[i16]];
        iArr3[i11] = i20;
        iArr3[i14] = j.f(iArr3[i14] ^ i20, bArr[2]);
        int[] iArr4 = this.f34282d;
        int i21 = iArr4[i13] + iArr4[i14];
        iArr4[i13] = i21;
        iArr4[i12] = j.f(i21 ^ iArr4[i12], bArr[3]);
    }

    private void w() {
        this.f34292n++;
        System.arraycopy(this.f34281c, 0, this.f34282d, 0, 8);
        System.arraycopy(U, 0, this.f34282d, 8, 4);
        int[] iArr = this.f34282d;
        long j10 = this.f34292n;
        iArr[12] = (int) j10;
        iArr[13] = (int) (j10 >> 32);
        iArr[14] = this.f34291m;
        iArr[15] = this.f34290l;
        j();
    }

    private void x() {
        v(0, 0, 4, 8, 12);
        v(1, 1, 5, 9, 13);
        v(2, 2, 6, 10, 14);
        v(3, 3, 7, 11, 15);
        v(4, 0, 5, 10, 15);
        v(5, 1, 6, 11, 12);
        v(6, 2, 7, 8, 13);
        v(7, 3, 4, 9, 14);
    }

    private void y() {
        byte b10 = 0;
        while (true) {
            byte[] bArr = this.f34284f;
            if (b10 < bArr.length) {
                bArr[b10] = S[bArr[b10]];
                b10 = (byte) (b10 + 1);
            } else {
                return;
            }
        }
    }

    private void z() {
        while (!this.f34285g.isEmpty()) {
            System.arraycopy((int[]) this.f34285g.pop(), 0, this.f34283e, 0, 8);
            System.arraycopy(this.f34281c, 0, this.f34283e, 8, 8);
            u();
            if (this.f34285g.isEmpty()) {
                B();
            }
            j();
        }
    }

    public String b() {
        return "BLAKE3";
    }

    public m copy() {
        return new d(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        return g(bArr, i10, e());
    }

    public int e() {
        return this.f34286h;
    }

    public int f(byte[] bArr, int i10, int i11) {
        int i12;
        if (!this.f34287i) {
            l(this.f34294p);
        }
        if (i11 >= 0) {
            long j10 = this.f34288j;
            if (j10 < 0 || ((long) i11) <= j10) {
                int i13 = this.f34294p;
                if (i13 < 64) {
                    int min = Math.min(i11, 64 - i13);
                    System.arraycopy(this.f34279a, this.f34294p, bArr, i10, min);
                    this.f34294p += min;
                    i10 += min;
                    i12 = i11 - min;
                } else {
                    i12 = i11;
                }
                while (i12 > 0) {
                    w();
                    int min2 = Math.min(i12, 64);
                    System.arraycopy(this.f34279a, 0, bArr, i10, min2);
                    this.f34294p += min2;
                    i10 += min2;
                    i12 -= min2;
                }
                this.f34288j -= (long) i11;
                return i11;
            }
        }
        throw new IllegalArgumentException("Insufficient bytes remaining");
    }

    public int g(byte[] bArr, int i10, int i11) {
        if (!this.f34287i) {
            int f10 = f(bArr, i10, i11);
            reset();
            return f10;
        }
        throw new IllegalStateException(f34269q);
    }

    public int h() {
        return 64;
    }

    public void i(m mVar) {
        d dVar = (d) mVar;
        this.f34292n = dVar.f34292n;
        this.f34293o = dVar.f34293o;
        this.f34289k = dVar.f34289k;
        this.f34287i = dVar.f34287i;
        this.f34288j = dVar.f34288j;
        this.f34290l = dVar.f34290l;
        this.f34291m = dVar.f34291m;
        int[] iArr = dVar.f34281c;
        int[] iArr2 = this.f34281c;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = dVar.f34280b;
        int[] iArr4 = this.f34280b;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        int[] iArr5 = dVar.f34283e;
        int[] iArr6 = this.f34283e;
        System.arraycopy(iArr5, 0, iArr6, 0, iArr6.length);
        this.f34285g.clear();
        Iterator it2 = dVar.f34285g.iterator();
        while (it2.hasNext()) {
            this.f34285g.push(a.s((int[]) it2.next()));
        }
        byte[] bArr = dVar.f34279a;
        byte[] bArr2 = this.f34279a;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f34294p = dVar.f34294p;
    }

    public void n(org.bouncycastle.crypto.params.d dVar) {
        byte[] bArr = null;
        byte[] d10 = dVar == null ? null : dVar.d();
        if (dVar != null) {
            bArr = dVar.c();
        }
        reset();
        if (d10 != null) {
            q(d10);
            a.d0(d10, (byte) 0);
            return;
        }
        t();
        if (bArr != null) {
            this.f34289k = 32;
            update(bArr, 0, bArr.length);
            doFinal(this.f34279a, 0);
            r();
            reset();
            return;
        }
        this.f34289k = 0;
    }

    public void reset() {
        A();
        this.f34294p = 0;
        this.f34287i = false;
        a.d0(this.f34279a, (byte) 0);
    }

    public void update(byte b10) {
        if (!this.f34287i) {
            byte[] bArr = this.f34279a;
            if (bArr.length - this.f34294p == 0) {
                k(bArr, 0);
                a.d0(this.f34279a, (byte) 0);
                this.f34294p = 0;
            }
            byte[] bArr2 = this.f34279a;
            int i10 = this.f34294p;
            bArr2[i10] = b10;
            this.f34294p = i10 + 1;
            return;
        }
        throw new IllegalStateException(f34269q);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037 A[LOOP:0: B:14:0x0035->B:15:0x0037, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void update(byte[] r5, int r6, int r7) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x0050
            if (r7 != 0) goto L_0x0005
            goto L_0x0050
        L_0x0005:
            boolean r0 = r4.f34287i
            if (r0 != 0) goto L_0x0048
            int r0 = r4.f34294p
            r1 = 0
            if (r0 == 0) goto L_0x002f
            int r2 = 64 - r0
            if (r2 < r7) goto L_0x001d
            byte[] r1 = r4.f34279a
            java.lang.System.arraycopy(r5, r6, r1, r0, r7)
            int r5 = r4.f34294p
            int r5 = r5 + r7
        L_0x001a:
            r4.f34294p = r5
            return
        L_0x001d:
            byte[] r3 = r4.f34279a
            java.lang.System.arraycopy(r5, r6, r3, r0, r2)
            byte[] r0 = r4.f34279a
            r4.k(r0, r1)
            r4.f34294p = r1
            byte[] r0 = r4.f34279a
            org.bouncycastle.util.a.d0(r0, r1)
            goto L_0x0030
        L_0x002f:
            r2 = r1
        L_0x0030:
            int r0 = r6 + r7
            int r0 = r0 + -64
            int r2 = r2 + r6
        L_0x0035:
            if (r2 >= r0) goto L_0x003d
            r4.k(r5, r2)
            int r2 = r2 + 64
            goto L_0x0035
        L_0x003d:
            int r7 = r7 - r2
            byte[] r0 = r4.f34279a
            int r6 = r6 + r7
            java.lang.System.arraycopy(r5, r2, r0, r1, r6)
            int r5 = r4.f34294p
            int r5 = r5 + r6
            goto L_0x001a
        L_0x0048:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Already outputting"
            r5.<init>(r6)
            throw r5
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.digests.d.update(byte[], int, int):void");
    }
}
