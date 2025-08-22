package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.v;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public abstract class r implements v, m, g {

    /* renamed from: o  reason: collision with root package name */
    private static final int f34512o = 128;

    /* renamed from: p  reason: collision with root package name */
    static final long[] f34513p = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* renamed from: a  reason: collision with root package name */
    private byte[] f34514a;

    /* renamed from: b  reason: collision with root package name */
    private int f34515b;

    /* renamed from: c  reason: collision with root package name */
    private long f34516c;

    /* renamed from: d  reason: collision with root package name */
    private long f34517d;

    /* renamed from: e  reason: collision with root package name */
    protected long f34518e;

    /* renamed from: f  reason: collision with root package name */
    protected long f34519f;

    /* renamed from: g  reason: collision with root package name */
    protected long f34520g;

    /* renamed from: h  reason: collision with root package name */
    protected long f34521h;

    /* renamed from: i  reason: collision with root package name */
    protected long f34522i;

    /* renamed from: j  reason: collision with root package name */
    protected long f34523j;

    /* renamed from: k  reason: collision with root package name */
    protected long f34524k;

    /* renamed from: l  reason: collision with root package name */
    protected long f34525l;

    /* renamed from: m  reason: collision with root package name */
    private long[] f34526m;

    /* renamed from: n  reason: collision with root package name */
    private int f34527n;

    protected r() {
        this.f34514a = new byte[8];
        this.f34526m = new long[80];
        this.f34515b = 0;
        reset();
    }

    protected r(r rVar) {
        this.f34514a = new byte[8];
        this.f34526m = new long[80];
        p(rVar);
    }

    private long c(long j10, long j11, long j12) {
        return ((~j10) & j12) ^ (j11 & j10);
    }

    private long j(long j10, long j11, long j12) {
        return ((j10 & j12) ^ (j10 & j11)) ^ (j11 & j12);
    }

    private long k(long j10) {
        return (j10 >>> 7) ^ (((j10 << 63) | (j10 >>> 1)) ^ ((j10 << 56) | (j10 >>> 8)));
    }

    private long l(long j10) {
        return (j10 >>> 6) ^ (((j10 << 45) | (j10 >>> 19)) ^ ((j10 << 3) | (j10 >>> 61)));
    }

    private long m(long j10) {
        return ((j10 >>> 39) | (j10 << 25)) ^ (((j10 << 36) | (j10 >>> 28)) ^ ((j10 << 30) | (j10 >>> 34)));
    }

    private long n(long j10) {
        return ((j10 >>> 41) | (j10 << 23)) ^ (((j10 << 50) | (j10 >>> 14)) ^ ((j10 << 46) | (j10 >>> 18)));
    }

    private void o() {
        long j10 = this.f34516c;
        if (j10 > 2305843009213693951L) {
            this.f34517d += j10 >>> 61;
            this.f34516c = j10 & 2305843009213693951L;
        }
    }

    public int h() {
        return 128;
    }

    /* access modifiers changed from: protected */
    public void p(r rVar) {
        byte[] bArr = rVar.f34514a;
        System.arraycopy(bArr, 0, this.f34514a, 0, bArr.length);
        this.f34515b = rVar.f34515b;
        this.f34516c = rVar.f34516c;
        this.f34517d = rVar.f34517d;
        this.f34518e = rVar.f34518e;
        this.f34519f = rVar.f34519f;
        this.f34520g = rVar.f34520g;
        this.f34521h = rVar.f34521h;
        this.f34522i = rVar.f34522i;
        this.f34523j = rVar.f34523j;
        this.f34524k = rVar.f34524k;
        this.f34525l = rVar.f34525l;
        long[] jArr = rVar.f34526m;
        System.arraycopy(jArr, 0, this.f34526m, 0, jArr.length);
        this.f34527n = rVar.f34527n;
    }

    public void q() {
        o();
        long j10 = this.f34516c << 3;
        long j11 = this.f34517d;
        byte b10 = Byte.MIN_VALUE;
        while (true) {
            update(b10);
            if (this.f34515b != 0) {
                b10 = 0;
            } else {
                u(j10, j11);
                t();
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public int r() {
        return (this.f34527n * 8) + 96;
    }

    public void reset() {
        this.f34516c = 0;
        this.f34517d = 0;
        int i10 = 0;
        this.f34515b = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f34514a;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.f34527n = 0;
        while (true) {
            long[] jArr = this.f34526m;
            if (i10 != jArr.length) {
                jArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void s(byte[] bArr) {
        System.arraycopy(this.f34514a, 0, bArr, 0, this.f34515b);
        o.h(this.f34515b, bArr, 8);
        o.z(this.f34516c, bArr, 12);
        o.z(this.f34517d, bArr, 20);
        o.z(this.f34518e, bArr, 28);
        o.z(this.f34519f, bArr, 36);
        o.z(this.f34520g, bArr, 44);
        o.z(this.f34521h, bArr, 52);
        o.z(this.f34522i, bArr, 60);
        o.z(this.f34523j, bArr, 68);
        o.z(this.f34524k, bArr, 76);
        o.z(this.f34525l, bArr, 84);
        o.h(this.f34527n, bArr, 92);
        for (int i10 = 0; i10 < this.f34527n; i10++) {
            o.z(this.f34526m[i10], bArr, (i10 * 8) + 96);
        }
    }

    /* access modifiers changed from: protected */
    public void t() {
        o();
        for (int i10 = 16; i10 <= 79; i10++) {
            long[] jArr = this.f34526m;
            long l10 = l(jArr[i10 - 2]);
            long[] jArr2 = this.f34526m;
            jArr[i10] = l10 + jArr2[i10 - 7] + k(jArr2[i10 - 15]) + this.f34526m[i10 - 16];
        }
        long j10 = this.f34518e;
        long j11 = this.f34519f;
        long j12 = this.f34520g;
        long j13 = this.f34521h;
        long j14 = this.f34522i;
        long j15 = this.f34523j;
        long j16 = this.f34524k;
        long j17 = j15;
        long j18 = j13;
        int i11 = 0;
        long j19 = j11;
        long j20 = j12;
        long j21 = j14;
        int i12 = 0;
        long j22 = this.f34525l;
        long j23 = j16;
        long j24 = j10;
        long j25 = j23;
        while (i12 < 10) {
            int i13 = i12;
            long j26 = j21;
            long[] jArr3 = f34513p;
            int i14 = i11 + 1;
            long n10 = j22 + n(j21) + c(j21, j17, j25) + jArr3[i11] + this.f34526m[i11];
            long m10 = n10 + m(j24) + j(j24, j19, j20);
            long j27 = j18 + n10;
            long j28 = j27;
            int i15 = i14 + 1;
            long n11 = j25 + n(j27) + c(j27, j26, j17) + jArr3[i14] + this.f34526m[i14];
            long j29 = m10;
            long j30 = j20 + n11;
            long m11 = n11 + m(m10) + j(m10, j24, j19);
            long n12 = n(j30);
            long j31 = j30;
            long j32 = m11;
            int i16 = i15 + 1;
            long c10 = j17 + n12 + c(j30, j28, j26) + jArr3[i15] + this.f34526m[i15];
            long j33 = j19 + c10;
            long m12 = c10 + m(j32) + j(j32, j29, j24);
            long n13 = n(j33);
            long j34 = j33;
            long j35 = m12;
            int i17 = i16 + 1;
            long c11 = j26 + n13 + c(j33, j31, j28) + jArr3[i16] + this.f34526m[i16];
            long j36 = j24 + c11;
            long m13 = c11 + m(j35) + j(j35, j32, j29);
            long n14 = n(j36);
            long j37 = j36;
            long j38 = m13;
            int i18 = i17 + 1;
            long c12 = j28 + n14 + c(j36, j34, j31) + jArr3[i17] + this.f34526m[i17];
            long j39 = j35;
            long j40 = j35;
            long j41 = j29 + c12;
            long m14 = c12 + m(j38) + j(j38, j39, j32);
            long n15 = n(j41);
            long j42 = j41;
            long j43 = m14;
            int i19 = i18 + 1;
            long c13 = j31 + n15 + c(j41, j37, j34) + jArr3[i18] + this.f34526m[i18];
            long j44 = j32 + c13;
            long m15 = c13 + m(j43) + j(j43, j38, j40);
            long n16 = n(j44);
            j25 = j44;
            long j45 = m15;
            int i20 = i19 + 1;
            long c14 = j34 + n16 + c(j44, j42, j37) + jArr3[i19] + this.f34526m[i19];
            long j46 = j40 + c14;
            long j47 = j43;
            long j48 = j43;
            long j49 = j46;
            long m16 = c14 + m(j45) + j(j45, j47, j38);
            long n17 = n(j49);
            j17 = j49;
            j19 = m16;
            long c15 = j37 + n17 + c(j49, j25, j42) + jArr3[i20] + this.f34526m[i20];
            long m17 = c15 + m(j19) + j(j19, j45, j48);
            i12 = i13 + 1;
            j21 = j38 + c15;
            j20 = j45;
            j22 = j42;
            j18 = j48;
            i11 = i20 + 1;
            j24 = m17;
        }
        this.f34518e += j24;
        this.f34519f += j19;
        this.f34520g += j20;
        this.f34521h += j18;
        this.f34522i += j21;
        this.f34523j += j17;
        this.f34524k += j25;
        this.f34525l += j22;
        this.f34527n = 0;
        for (int i21 = 0; i21 < 16; i21++) {
            this.f34526m[i21] = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void u(long j10, long j11) {
        if (this.f34527n > 14) {
            t();
        }
        long[] jArr = this.f34526m;
        jArr[14] = j11;
        jArr[15] = j10;
    }

    public void update(byte b10) {
        byte[] bArr = this.f34514a;
        int i10 = this.f34515b;
        int i11 = i10 + 1;
        this.f34515b = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            v(bArr, 0);
            this.f34515b = 0;
        }
        this.f34516c++;
    }

    public void update(byte[] bArr, int i10, int i11) {
        while (this.f34515b != 0 && i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        while (i11 > this.f34514a.length) {
            v(bArr, i10);
            byte[] bArr2 = this.f34514a;
            i10 += bArr2.length;
            i11 -= bArr2.length;
            this.f34516c += (long) bArr2.length;
        }
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }

    /* access modifiers changed from: protected */
    public void v(byte[] bArr, int i10) {
        this.f34526m[this.f34527n] = o.d(bArr, i10);
        int i11 = this.f34527n + 1;
        this.f34527n = i11;
        if (i11 == 16) {
            t();
        }
    }

    /* access modifiers changed from: protected */
    public void w(byte[] bArr) {
        int a10 = o.a(bArr, 8);
        this.f34515b = a10;
        System.arraycopy(bArr, 0, this.f34514a, 0, a10);
        this.f34516c = o.d(bArr, 12);
        this.f34517d = o.d(bArr, 20);
        this.f34518e = o.d(bArr, 28);
        this.f34519f = o.d(bArr, 36);
        this.f34520g = o.d(bArr, 44);
        this.f34521h = o.d(bArr, 52);
        this.f34522i = o.d(bArr, 60);
        this.f34523j = o.d(bArr, 68);
        this.f34524k = o.d(bArr, 76);
        this.f34525l = o.d(bArr, 84);
        this.f34527n = o.a(bArr, 92);
        for (int i10 = 0; i10 < this.f34527n; i10++) {
            this.f34526m[i10] = o.d(bArr, (i10 * 8) + 96);
        }
    }
}
