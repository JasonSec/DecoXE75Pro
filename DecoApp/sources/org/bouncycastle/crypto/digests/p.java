package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.v;
import org.bouncycastle.util.o;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    private static final int f34453a = 32;

    static abstract class a implements v, m0 {

        /* renamed from: i  reason: collision with root package name */
        private static final int f34454i = 8192;

        /* renamed from: j  reason: collision with root package name */
        private static final byte[] f34455j = {7};

        /* renamed from: k  reason: collision with root package name */
        private static final byte[] f34456k = {11};

        /* renamed from: l  reason: collision with root package name */
        private static final byte[] f34457l = {-1, -1, 6};

        /* renamed from: m  reason: collision with root package name */
        private static final byte[] f34458m = {3, 0, 0, 0, 0, 0, 0, 0};

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f34459a = new byte[1];

        /* renamed from: b  reason: collision with root package name */
        private final c f34460b;

        /* renamed from: c  reason: collision with root package name */
        private final c f34461c;

        /* renamed from: d  reason: collision with root package name */
        private final int f34462d;

        /* renamed from: e  reason: collision with root package name */
        private byte[] f34463e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f34464f;

        /* renamed from: g  reason: collision with root package name */
        private int f34465g;

        /* renamed from: h  reason: collision with root package name */
        private int f34466h;

        a(int i10, int i11, int i12) {
            this.f34460b = new c(i10, i11);
            this.f34461c = new c(i10, i11);
            this.f34462d = i10 >> 2;
            a((byte[]) null);
        }

        private void a(byte[] bArr) {
            int length = bArr == null ? 0 : bArr.length;
            byte[] d10 = d((long) length);
            byte[] P = bArr == null ? new byte[(d10.length + length)] : org.bouncycastle.util.a.P(bArr, d10.length + length);
            this.f34463e = P;
            System.arraycopy(d10, 0, P, length, d10.length);
        }

        private static byte[] d(long j10) {
            byte b10;
            if (j10 != 0) {
                long j11 = j10;
                b10 = 1;
                while (true) {
                    j11 >>= 8;
                    if (j11 == 0) {
                        break;
                    }
                    b10 = (byte) (b10 + 1);
                }
            } else {
                b10 = 0;
            }
            byte[] bArr = new byte[(b10 + 1)];
            bArr[b10] = b10;
            for (int i10 = 0; i10 < b10; i10++) {
                bArr[i10] = (byte) ((int) (j10 >> (((b10 - i10) - 1) * 8)));
            }
            return bArr;
        }

        private void i(byte[] bArr, int i10, int i11) {
            if (!this.f34464f) {
                c cVar = this.f34465g == 0 ? this.f34460b : this.f34461c;
                int i12 = 8192 - this.f34466h;
                if (i12 >= i11) {
                    cVar.d(bArr, i10, i11);
                    this.f34466h += i11;
                    return;
                }
                if (i12 > 0) {
                    cVar.d(bArr, i10, i12);
                    this.f34466h += i12;
                }
                while (i12 < i11) {
                    if (this.f34466h == 8192) {
                        k(true);
                    }
                    int min = Math.min(i11 - i12, 8192);
                    this.f34461c.d(bArr, i10 + i12, min);
                    this.f34466h += min;
                    i12 += min;
                }
                return;
            }
            throw new IllegalStateException("attempt to absorb while squeezing");
        }

        private void j() {
            k(false);
            byte[] d10 = d((long) this.f34465g);
            this.f34460b.d(d10, 0, d10.length);
            c cVar = this.f34460b;
            byte[] bArr = f34457l;
            cVar.d(bArr, 0, bArr.length);
            this.f34460b.k();
        }

        private void k(boolean z10) {
            if (this.f34465g == 0) {
                c cVar = this.f34460b;
                byte[] bArr = f34458m;
                cVar.d(bArr, 0, bArr.length);
            } else {
                c cVar2 = this.f34461c;
                byte[] bArr2 = f34456k;
                cVar2.d(bArr2, 0, bArr2.length);
                int i10 = this.f34462d;
                byte[] bArr3 = new byte[i10];
                this.f34461c.l(bArr3, 0, i10);
                this.f34460b.d(bArr3, 0, this.f34462d);
                this.f34461c.j();
            }
            if (z10) {
                this.f34465g++;
            }
            this.f34466h = 0;
        }

        private void l() {
            this.f34460b.d(f34455j, 0, 1);
            this.f34460b.k();
        }

        private void m() {
            byte[] bArr = this.f34463e;
            i(bArr, 0, bArr.length);
            if (this.f34465g == 0) {
                l();
            } else {
                j();
            }
        }

        public void c(b bVar) {
            a(bVar.b());
            reset();
        }

        public int doFinal(byte[] bArr, int i10) {
            return g(bArr, i10, e());
        }

        public int e() {
            return this.f34462d >> 1;
        }

        public int f(byte[] bArr, int i10, int i11) {
            if (!this.f34464f) {
                m();
            }
            if (i11 >= 0) {
                this.f34460b.l(bArr, i10, i11);
                return i11;
            }
            throw new IllegalArgumentException("Invalid output length");
        }

        public int g(byte[] bArr, int i10, int i11) {
            if (!this.f34464f) {
                int f10 = f(bArr, i10, i11);
                reset();
                return f10;
            }
            throw new IllegalStateException("Already outputting");
        }

        public int h() {
            return this.f34460b.f34471b;
        }

        public void reset() {
            this.f34460b.j();
            this.f34461c.j();
            this.f34465g = 0;
            this.f34466h = 0;
            this.f34464f = false;
        }

        public void update(byte b10) {
            byte[] bArr = this.f34459a;
            bArr[0] = b10;
            update(bArr, 0, 1);
        }

        public void update(byte[] bArr, int i10, int i11) {
            i(bArr, i10, i11);
        }
    }

    public static class b implements k {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public byte[] f34467a;

        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private byte[] f34468a;

            public b a() {
                b bVar = new b();
                byte[] bArr = this.f34468a;
                if (bArr != null) {
                    byte[] unused = bVar.f34467a = bArr;
                }
                return bVar;
            }

            public a b(byte[] bArr) {
                this.f34468a = org.bouncycastle.util.a.p(bArr);
                return this;
            }
        }

        public byte[] b() {
            return org.bouncycastle.util.a.p(this.f34467a);
        }
    }

    private static class c {

        /* renamed from: g  reason: collision with root package name */
        private static long[] f34469g = {1, 32898, -9223372036854742902L, -9223372034707259392L, 32907, 2147483649L, -9223372034707259263L, -9223372036854743031L, 138, 136, 2147516425L, 2147483658L, 2147516555L, -9223372036854775669L, -9223372036854742903L, -9223372036854743037L, -9223372036854743038L, -9223372036854775680L, 32778, -9223372034707292150L, -9223372034707259263L, -9223372036854742912L, 2147483649L, -9223372034707259384L};

        /* renamed from: a  reason: collision with root package name */
        private final int f34470a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final int f34471b;

        /* renamed from: c  reason: collision with root package name */
        private final long[] f34472c = new long[25];

        /* renamed from: d  reason: collision with root package name */
        private final byte[] f34473d;

        /* renamed from: e  reason: collision with root package name */
        private int f34474e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f34475f;

        c(int i10, int i11) {
            int i12 = (1600 - (i10 << 1)) >> 3;
            this.f34471b = i12;
            this.f34470a = i11;
            this.f34473d = new byte[i12];
            j();
        }

        private void a(byte[] bArr, int i10) {
            int i11 = this.f34471b >> 3;
            for (int i12 = 0; i12 < i11; i12++) {
                long[] jArr = this.f34472c;
                jArr[i12] = jArr[i12] ^ o.v(bArr, i10);
                i10 += 8;
            }
            c();
        }

        private void b() {
            o.G(this.f34472c, 0, this.f34471b >> 3, this.f34473d, 0);
        }

        private void c() {
            c cVar = this;
            long[] jArr = cVar.f34472c;
            long j10 = jArr[0];
            boolean z10 = true;
            long j11 = jArr[1];
            long j12 = jArr[2];
            long j13 = jArr[3];
            long j14 = jArr[4];
            long j15 = jArr[5];
            long j16 = jArr[6];
            long j17 = jArr[7];
            long j18 = jArr[8];
            long j19 = jArr[9];
            long j20 = jArr[10];
            long j21 = jArr[11];
            long j22 = jArr[12];
            long j23 = jArr[13];
            long j24 = jArr[14];
            long j25 = jArr[15];
            long j26 = jArr[16];
            long j27 = jArr[17];
            long j28 = jArr[18];
            long j29 = jArr[19];
            long j30 = jArr[20];
            long j31 = jArr[21];
            long j32 = jArr[22];
            long j33 = jArr[23];
            long j34 = jArr[24];
            int length = f34469g.length - cVar.f34470a;
            int i10 = 0;
            while (i10 < cVar.f34470a) {
                long j35 = (((j10 ^ j15) ^ j20) ^ j25) ^ j30;
                long j36 = (((j11 ^ j16) ^ j21) ^ j26) ^ j31;
                long j37 = (((j12 ^ j17) ^ j22) ^ j27) ^ j32;
                long j38 = (((j13 ^ j18) ^ j23) ^ j28) ^ j33;
                long j39 = (((j14 ^ j19) ^ j24) ^ j29) ^ j34;
                long j40 = ((j36 << (z10 ? 1 : 0)) | (j36 >>> -1)) ^ j39;
                long j41 = ((j37 << z10) | (j37 >>> -1)) ^ j35;
                long j42 = ((j38 << z10) | (j38 >>> -1)) ^ j36;
                long j43 = ((j39 << z10) | (j39 >>> -1)) ^ j37;
                long j44 = ((j35 << z10) | (j35 >>> -1)) ^ j38;
                long j45 = j10 ^ j40;
                long j46 = j15 ^ j40;
                long j47 = j20 ^ j40;
                long j48 = j25 ^ j40;
                long j49 = j30 ^ j40;
                long j50 = j11 ^ j41;
                long j51 = j16 ^ j41;
                long j52 = j21 ^ j41;
                long j53 = j26 ^ j41;
                long j54 = j31 ^ j41;
                long j55 = j12 ^ j42;
                long j56 = j17 ^ j42;
                long j57 = j22 ^ j42;
                long j58 = j27 ^ j42;
                long j59 = j32 ^ j42;
                long j60 = j18 ^ j43;
                long j61 = j23 ^ j43;
                long j62 = j28 ^ j43;
                long j63 = j33 ^ j43;
                long j64 = j14 ^ j44;
                long j65 = j19 ^ j44;
                long j66 = j24 ^ j44;
                long j67 = j29 ^ j44;
                long j68 = j34 ^ j44;
                long j69 = (j50 << z10) | (j50 >>> 63);
                long j70 = (j51 << 44) | (j51 >>> 20);
                long j71 = j13 ^ j43;
                long j72 = (j65 << 20) | (j65 >>> 44);
                int i11 = length;
                long j73 = (j66 << 39) | (j66 >>> 25);
                long j74 = (j57 << 43) | (j57 >>> 21);
                long j75 = (j55 << 62) | (j55 >>> 2);
                long j76 = (j61 << 25) | (j61 >>> 39);
                long j77 = (j49 << 18) | (j49 >>> 46);
                long j78 = (j67 << 8) | (j67 >>> 56);
                long j79 = j48 << 41;
                long j80 = j48 >>> 23;
                long j81 = (j63 << 56) | (j63 >>> 8);
                long j82 = j79 | j80;
                long j83 = (j64 << 27) | (j64 >>> 37);
                long j84 = (j68 << 14) | (j68 >>> 50);
                long j85 = j54 << 2;
                long j86 = j54 >>> 62;
                long j87 = j76;
                long j88 = j85 | j86;
                long j89 = j60 << 55;
                long j90 = j60 >>> 9;
                long j91 = j88;
                long j92 = j89 | j90;
                long j93 = j53 << 45;
                long j94 = j53 >>> 19;
                long j95 = j92;
                long j96 = j93 | j94;
                long j97 = (j59 << 61) | (j59 >>> 3);
                long j98 = (j46 << 36) | (j46 >>> 28);
                long j99 = j62 << 21;
                long j100 = j62 >>> 43;
                long j101 = j96;
                long j102 = j99 | j100;
                long j103 = j58 << 15;
                long j104 = j58 >>> 49;
                long j105 = (j71 << 28) | (j71 >>> 36);
                long j106 = j103 | j104;
                long j107 = j52 << 10;
                long j108 = j52 >>> 54;
                long j109 = j106;
                long j110 = j107 | j108;
                long j111 = j56 << 6;
                long j112 = j56 >>> 58;
                long j113 = j110;
                long j114 = j111 | j112;
                long j115 = j47 << 3;
                long j116 = j47 >>> 61;
                long j117 = j114;
                long j118 = j115 | j116;
                long j119 = ((~j70) & j74) ^ j45;
                long j120 = ((~j74) & j102) ^ j70;
                j12 = j74 ^ ((~j102) & j84);
                long j121 = ((~j84) & j45) ^ j102;
                long j122 = ((~j45) & j70) ^ j84;
                long j123 = j105 ^ ((~j72) & j118);
                long j124 = j118;
                long j125 = ((~j124) & j101) ^ j72;
                long j126 = j121;
                long j127 = j101;
                long j128 = j122;
                long j129 = ((~j127) & j97) ^ j124;
                long j130 = j97;
                long j131 = j129;
                long j132 = j127 ^ ((~j130) & j105);
                long j133 = ((~j105) & j72) ^ j130;
                long j134 = j117;
                j20 = j69 ^ ((~j134) & j87);
                long j135 = j132;
                long j136 = j87;
                long j137 = ((~j136) & j78) ^ j134;
                long j138 = j78;
                long j139 = j133;
                long j140 = ((~j138) & j77) ^ j136;
                long j141 = j77;
                long j142 = j140;
                long j143 = j138 ^ ((~j141) & j69);
                long j144 = ((~j69) & j134) ^ j141;
                long j145 = j98;
                long j146 = j83 ^ ((~j145) & j113);
                long j147 = j143;
                long j148 = j113;
                long j149 = j144;
                long j150 = ((~j148) & j109) ^ j145;
                long j151 = j109;
                long j152 = j123;
                long j153 = j81;
                long j154 = j148 ^ ((~j151) & j81);
                long j155 = ((~j153) & j83) ^ j151;
                long j156 = ((~j83) & j145) ^ j153;
                long j157 = j95;
                j30 = j75 ^ ((~j157) & j73);
                long j158 = j73;
                long j159 = j155;
                long j160 = ((~j158) & j82) ^ j157;
                long j161 = j82;
                long j162 = j156;
                long j163 = ((~j161) & j91) ^ j158;
                long j164 = j91;
                long j165 = j161 ^ ((~j164) & j75);
                long j166 = j119 ^ f34469g[i11 + i10];
                i10++;
                j15 = j152;
                j22 = j142;
                j21 = j137;
                j23 = j147;
                j32 = j163;
                j31 = j160;
                j18 = j135;
                j26 = j150;
                j34 = ((~j75) & j157) ^ j164;
                j10 = j166;
                j27 = j154;
                j11 = j120;
                z10 = true;
                j33 = j165;
                j25 = j146;
                jArr = jArr;
                cVar = this;
                length = i11;
                j13 = j126;
                j14 = j128;
                j28 = j159;
                j24 = j149;
                j17 = j131;
                j16 = j125;
                long j167 = j162;
                j19 = j139;
                j29 = j167;
            }
            long[] jArr2 = jArr;
            jArr2[0] = j10;
            jArr2[1] = j11;
            jArr2[2] = j12;
            jArr2[3] = j13;
            jArr2[4] = j14;
            jArr2[5] = j15;
            jArr2[6] = j16;
            jArr2[7] = j17;
            jArr2[8] = j18;
            jArr2[9] = j19;
            jArr2[10] = j20;
            jArr2[11] = j21;
            jArr2[12] = j22;
            jArr2[13] = j23;
            jArr2[14] = j24;
            jArr2[15] = j25;
            jArr2[16] = j26;
            jArr2[17] = j27;
            jArr2[18] = j28;
            jArr2[19] = j29;
            jArr2[20] = j30;
            jArr2[21] = j31;
            jArr2[22] = j32;
            jArr2[23] = j33;
            jArr2[24] = j34;
        }

        /* access modifiers changed from: private */
        public void d(byte[] bArr, int i10, int i11) {
            int i12;
            if (!this.f34475f) {
                int i13 = 0;
                while (i13 < i11) {
                    int i14 = this.f34474e;
                    if (i14 != 0 || i13 > i11 - this.f34471b) {
                        int min = Math.min(this.f34471b - i14, i11 - i13);
                        System.arraycopy(bArr, i10 + i13, this.f34473d, this.f34474e, min);
                        int i15 = this.f34474e + min;
                        this.f34474e = i15;
                        i13 += min;
                        if (i15 == this.f34471b) {
                            a(this.f34473d, 0);
                            this.f34474e = 0;
                        }
                    } else {
                        do {
                            a(bArr, i10 + i13);
                            i12 = this.f34471b;
                            i13 += i12;
                        } while (i13 <= i11 - i12);
                    }
                }
                return;
            }
            throw new IllegalStateException("attempt to absorb while squeezing");
        }

        /* access modifiers changed from: private */
        public void j() {
            org.bouncycastle.util.a.k0(this.f34472c, 0);
            org.bouncycastle.util.a.d0(this.f34473d, (byte) 0);
            this.f34474e = 0;
            this.f34475f = false;
        }

        /* access modifiers changed from: private */
        public void k() {
            int i10 = this.f34474e;
            while (true) {
                int i11 = this.f34471b;
                if (i10 < i11) {
                    this.f34473d[i10] = 0;
                    i10++;
                } else {
                    byte[] bArr = this.f34473d;
                    int i12 = i11 - 1;
                    bArr[i12] = (byte) (bArr[i12] ^ 128);
                    a(bArr, 0);
                    b();
                    this.f34474e = this.f34471b;
                    this.f34475f = true;
                    return;
                }
            }
        }

        /* access modifiers changed from: private */
        public void l(byte[] bArr, int i10, int i11) {
            if (!this.f34475f) {
                k();
            }
            int i12 = 0;
            while (i12 < i11) {
                if (this.f34474e == 0) {
                    c();
                    b();
                    this.f34474e = this.f34471b;
                }
                int min = Math.min(this.f34474e, i11 - i12);
                System.arraycopy(this.f34473d, this.f34471b - this.f34474e, bArr, i10 + i12, min);
                this.f34474e -= min;
                i12 += min;
            }
        }
    }

    public static class d extends a {
        public d() {
            this(32);
        }

        public d(int i10) {
            super(128, 12, i10);
        }

        public String b() {
            return "KangarooTwelve";
        }

        public /* bridge */ /* synthetic */ void c(b bVar) {
            super.c(bVar);
        }

        public /* bridge */ /* synthetic */ int doFinal(byte[] bArr, int i10) {
            return super.doFinal(bArr, i10);
        }

        public /* bridge */ /* synthetic */ int e() {
            return super.e();
        }

        public /* bridge */ /* synthetic */ int f(byte[] bArr, int i10, int i11) {
            return super.f(bArr, i10, i11);
        }

        public /* bridge */ /* synthetic */ int g(byte[] bArr, int i10, int i11) {
            return super.g(bArr, i10, i11);
        }

        public /* bridge */ /* synthetic */ int h() {
            return super.h();
        }

        public /* bridge */ /* synthetic */ void reset() {
            super.reset();
        }

        public /* bridge */ /* synthetic */ void update(byte b10) {
            super.update(b10);
        }

        public /* bridge */ /* synthetic */ void update(byte[] bArr, int i10, int i11) {
            super.update(bArr, i10, i11);
        }
    }

    public static class e extends a {
        public e() {
            this(32);
        }

        public e(int i10) {
            super(256, 14, i10);
        }

        public String b() {
            return "MarsupilamiFourteen";
        }

        public /* bridge */ /* synthetic */ void c(b bVar) {
            super.c(bVar);
        }

        public /* bridge */ /* synthetic */ int doFinal(byte[] bArr, int i10) {
            return super.doFinal(bArr, i10);
        }

        public /* bridge */ /* synthetic */ int e() {
            return super.e();
        }

        public /* bridge */ /* synthetic */ int f(byte[] bArr, int i10, int i11) {
            return super.f(bArr, i10, i11);
        }

        public /* bridge */ /* synthetic */ int g(byte[] bArr, int i10, int i11) {
            return super.g(bArr, i10, i11);
        }

        public /* bridge */ /* synthetic */ int h() {
            return super.h();
        }

        public /* bridge */ /* synthetic */ void reset() {
            super.reset();
        }

        public /* bridge */ /* synthetic */ void update(byte b10) {
            super.update(b10);
        }

        public /* bridge */ /* synthetic */ void update(byte[] bArr, int i10, int i11) {
            super.update(bArr, i10, i11);
        }
    }
}
