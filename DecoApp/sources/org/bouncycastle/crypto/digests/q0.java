package org.bouncycastle.crypto.digests;

import com.google.mlkit.common.MlKitException;
import jcifs.smb.e1;
import org.apache.commons.net.ftp.l;
import org.apache.commons.net.nntp.h;
import org.apache.commons.net.telnet.f;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.crypto.v;
import org.bouncycastle.util.m;
import org.xbill.DNS.WKSRecord;
import tj.a;

public final class q0 implements v, m {

    /* renamed from: j  reason: collision with root package name */
    private static final int f34488j = 64;

    /* renamed from: k  reason: collision with root package name */
    private static final int f34489k = 64;

    /* renamed from: l  reason: collision with root package name */
    private static final int f34490l = 10;

    /* renamed from: m  reason: collision with root package name */
    private static final int f34491m = 285;

    /* renamed from: n  reason: collision with root package name */
    private static final int[] f34492n = {24, 35, 198, e1.Y2, WKSRecord.Service.LOC_SRV, 184, 1, 79, 54, 166, 210, 245, 121, 111, 145, 82, 96, 188, 155, WKSRecord.Service.BL_IDM, 163, 12, 123, 53, 29, p1.f96724s4, l.f94883k, 194, 46, 75, 254, 87, 21, 119, 55, l.f94889q, 159, 240, 74, 218, 88, 201, 41, 10, 177, 160, 107, WKSRecord.Service.STATSRV, 189, 93, 16, f.f95296m, 203, 62, 5, 103, 228, 39, 65, WKSRecord.Service.NETBIOS_SSN, 167, 125, 149, 216, 251, f.f95302s, 124, 102, 221, 23, 71, 158, 202, 45, 191, 7, 173, 90, 131, 51, 99, 2, a.A, 113, 200, 25, 73, 217, 242, l.f94888p, 91, WKSRecord.Service.PROFILE, 154, 38, 50, 176, e1.Z2, 15, l.f94881i, 128, 190, 205, 52, 72, 255, 122, 144, 95, 32, 104, 26, 174, 180, 84, 147, 34, 100, 241, 115, 18, 64, 8, 195, f.f95304u, 219, a.K, WKSRecord.Service.EMFIS_CNTL, 61, 151, 0, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, 43, 118, 130, 214, 27, 181, 175, 106, 80, 69, 243, 48, f.f95301r, 63, 85, a.L, 234, 101, 186, 47, 192, h.f95110j, 28, 253, 77, 146, 117, 6, WKSRecord.Service.NETBIOS_DGM, 178, 230, 14, 31, 98, l.f94880h, 168, 150, 249, 197, 37, 89, WKSRecord.Service.CISCO_SYS, 114, 57, 76, 94, 120, 56, 140, 209, 165, l.f94887o, 97, 179, 33, 156, 30, 67, 199, 252, 4, 81, 153, 109, 13, 250, h.f95111k, 126, 36, 59, 171, MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR, 17, 143, 78, 183, 235, 60, 129, 148, f.f95293j, 185, 19, 44, 211, 231, 110, 196, 3, 86, 68, 127, 169, 42, a.B, 193, 83, 220, 11, 157, 108, 49, 116, f.f95294k, 70, 172, WKSRecord.Service.NETBIOS_NS, 20, l.f94886n, 22, 58, 105, 9, 112, 182, 208, f.f95303t, 204, 66, 152, 164, 40, 92, f.f95292i, WKSRecord.Service.INGRES_NET};

    /* renamed from: o  reason: collision with root package name */
    private static final long[] f34493o = new long[256];

    /* renamed from: p  reason: collision with root package name */
    private static final long[] f34494p = new long[256];

    /* renamed from: q  reason: collision with root package name */
    private static final long[] f34495q = new long[256];

    /* renamed from: r  reason: collision with root package name */
    private static final long[] f34496r = new long[256];

    /* renamed from: s  reason: collision with root package name */
    private static final long[] f34497s = new long[256];

    /* renamed from: t  reason: collision with root package name */
    private static final long[] f34498t = new long[256];

    /* renamed from: u  reason: collision with root package name */
    private static final long[] f34499u = new long[256];

    /* renamed from: v  reason: collision with root package name */
    private static final long[] f34500v = new long[256];

    /* renamed from: w  reason: collision with root package name */
    private static final int f34501w = 32;

    /* renamed from: x  reason: collision with root package name */
    private static final short[] f34502x;

    /* renamed from: a  reason: collision with root package name */
    private final long[] f34503a = new long[11];

    /* renamed from: b  reason: collision with root package name */
    private byte[] f34504b = new byte[64];

    /* renamed from: c  reason: collision with root package name */
    private int f34505c = 0;

    /* renamed from: d  reason: collision with root package name */
    private short[] f34506d = new short[32];

    /* renamed from: e  reason: collision with root package name */
    private long[] f34507e = new long[8];

    /* renamed from: f  reason: collision with root package name */
    private long[] f34508f = new long[8];

    /* renamed from: g  reason: collision with root package name */
    private long[] f34509g = new long[8];

    /* renamed from: h  reason: collision with root package name */
    private long[] f34510h = new long[8];

    /* renamed from: i  reason: collision with root package name */
    private long[] f34511i = new long[8];

    static {
        short[] sArr = new short[32];
        f34502x = sArr;
        sArr[31] = 8;
    }

    public q0() {
        for (int i10 = 0; i10 < 256; i10++) {
            int i11 = f34492n[i10];
            int m10 = m(i11 << 1);
            int m11 = m(m10 << 1);
            int i12 = m11 ^ i11;
            int m12 = m(m11 << 1);
            int i13 = m12 ^ i11;
            int i14 = i11;
            f34493o[i10] = n(i11, i14, m11, i11, m12, i12, m10, i13);
            int i15 = i11;
            f34494p[i10] = n(i13, i14, i15, m11, i11, m12, i12, m10);
            int i16 = i11;
            f34495q[i10] = n(m10, i13, i15, i16, m11, i11, m12, i12);
            int i17 = i11;
            f34496r[i10] = n(i12, m10, i13, i16, i17, m11, i11, m12);
            int i18 = i11;
            f34497s[i10] = n(m12, i12, m10, i13, i17, i18, m11, i11);
            int i19 = i11;
            f34498t[i10] = n(i11, m12, i12, m10, i13, i18, i19, m11);
            int i20 = i11;
            f34499u[i10] = n(m11, i11, m12, i12, m10, i13, i19, i20);
            f34500v[i10] = n(i11, m11, i11, m12, i12, m10, i13, i20);
        }
        this.f34503a[0] = 0;
        for (int i21 = 1; i21 <= 10; i21++) {
            int i22 = (i21 - 1) * 8;
            this.f34503a[i21] = (((((((f34493o[i22] & -72057594037927936L) ^ (f34494p[i22 + 1] & 71776119061217280L)) ^ (f34495q[i22 + 2] & 280375465082880L)) ^ (f34496r[i22 + 3] & 1095216660480L)) ^ (f34497s[i22 + 4] & 4278190080L)) ^ (f34498t[i22 + 5] & 16711680)) ^ (f34499u[i22 + 6] & 65280)) ^ (f34500v[i22 + 7] & 255);
        }
    }

    public q0(q0 q0Var) {
        i(q0Var);
    }

    private long a(byte[] bArr, int i10) {
        return (((long) bArr[i10 + 7]) & 255) | ((((long) bArr[i10 + 0]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
    }

    private void c(long j10, byte[] bArr, int i10) {
        for (int i11 = 0; i11 < 8; i11++) {
            bArr[i10 + i11] = (byte) ((int) ((j10 >> (56 - (i11 * 8))) & 255));
        }
    }

    private byte[] j() {
        byte[] bArr = new byte[32];
        for (int i10 = 0; i10 < 32; i10++) {
            bArr[i10] = (byte) (this.f34506d[i10] & 255);
        }
        return bArr;
    }

    private void k() {
        byte[] j10 = j();
        byte[] bArr = this.f34504b;
        int i10 = this.f34505c;
        int i11 = i10 + 1;
        this.f34505c = i11;
        bArr[i10] = (byte) (bArr[i10] | 128);
        if (i11 == bArr.length) {
            p(bArr, 0);
        }
        if (this.f34505c > 32) {
            while (this.f34505c != 0) {
                update((byte) 0);
            }
        }
        while (this.f34505c <= 32) {
            update((byte) 0);
        }
        System.arraycopy(j10, 0, this.f34504b, 32, j10.length);
        p(this.f34504b, 0);
    }

    private void l() {
        int i10 = 0;
        for (int length = this.f34506d.length - 1; length >= 0; length--) {
            short[] sArr = this.f34506d;
            int i11 = (sArr[length] & 255) + f34502x[length] + i10;
            i10 = i11 >>> 8;
            sArr[length] = (short) (i11 & 255);
        }
    }

    private int m(int i10) {
        return ((long) i10) >= 256 ? i10 ^ f34491m : i10;
    }

    private long n(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        return (((((((((long) i11) << 48) ^ (((long) i10) << 56)) ^ (((long) i12) << 40)) ^ (((long) i13) << 32)) ^ (((long) i14) << 24)) ^ (((long) i15) << 16)) ^ (((long) i16) << 8)) ^ ((long) i17);
    }

    private void p(byte[] bArr, int i10) {
        for (int i11 = 0; i11 < this.f34511i.length; i11++) {
            this.f34510h[i11] = a(this.f34504b, i11 * 8);
        }
        o();
        this.f34505c = 0;
        org.bouncycastle.util.a.d0(this.f34504b, (byte) 0);
    }

    public String b() {
        return "Whirlpool";
    }

    public m copy() {
        return new q0(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        k();
        for (int i11 = 0; i11 < 8; i11++) {
            c(this.f34507e[i11], bArr, (i11 * 8) + i10);
        }
        reset();
        return e();
    }

    public int e() {
        return 64;
    }

    public int h() {
        return 64;
    }

    public void i(m mVar) {
        q0 q0Var = (q0) mVar;
        long[] jArr = q0Var.f34503a;
        long[] jArr2 = this.f34503a;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        byte[] bArr = q0Var.f34504b;
        byte[] bArr2 = this.f34504b;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f34505c = q0Var.f34505c;
        short[] sArr = q0Var.f34506d;
        short[] sArr2 = this.f34506d;
        System.arraycopy(sArr, 0, sArr2, 0, sArr2.length);
        long[] jArr3 = q0Var.f34507e;
        long[] jArr4 = this.f34507e;
        System.arraycopy(jArr3, 0, jArr4, 0, jArr4.length);
        long[] jArr5 = q0Var.f34508f;
        long[] jArr6 = this.f34508f;
        System.arraycopy(jArr5, 0, jArr6, 0, jArr6.length);
        long[] jArr7 = q0Var.f34509g;
        long[] jArr8 = this.f34509g;
        System.arraycopy(jArr7, 0, jArr8, 0, jArr8.length);
        long[] jArr9 = q0Var.f34510h;
        long[] jArr10 = this.f34510h;
        System.arraycopy(jArr9, 0, jArr10, 0, jArr10.length);
        long[] jArr11 = q0Var.f34511i;
        long[] jArr12 = this.f34511i;
        System.arraycopy(jArr11, 0, jArr12, 0, jArr12.length);
    }

    /* access modifiers changed from: protected */
    public void o() {
        long[] jArr;
        for (int i10 = 0; i10 < 8; i10++) {
            long[] jArr2 = this.f34511i;
            long j10 = this.f34510h[i10];
            long[] jArr3 = this.f34508f;
            long j11 = this.f34507e[i10];
            jArr3[i10] = j11;
            jArr2[i10] = j10 ^ j11;
        }
        int i11 = 1;
        while (i11 <= 10) {
            int i12 = 0;
            while (i12 < 8) {
                long[] jArr4 = this.f34509g;
                jArr4[i12] = 0;
                long[] jArr5 = f34493o;
                long[] jArr6 = this.f34508f;
                long j12 = jArr5[((int) (jArr6[(i12 + 0) & 7] >>> 56)) & 255] ^ 0;
                jArr4[i12] = j12;
                long j13 = j12 ^ f34494p[((int) (jArr6[(i12 - 1) & 7] >>> 48)) & 255];
                jArr4[i12] = j13;
                long j14 = j13 ^ f34495q[((int) (jArr6[(i12 - 2) & 7] >>> 40)) & 255];
                jArr4[i12] = j14;
                long j15 = j14 ^ f34496r[((int) (jArr6[(i12 - 3) & 7] >>> 32)) & 255];
                jArr4[i12] = j15;
                long j16 = j15 ^ f34497s[((int) (jArr6[(i12 - 4) & 7] >>> 24)) & 255];
                jArr4[i12] = j16;
                long j17 = j16 ^ f34498t[((int) (jArr6[(i12 - 5) & 7] >>> 16)) & 255];
                jArr4[i12] = j17;
                long j18 = j17 ^ f34499u[((int) (jArr6[(i12 - 6) & 7] >>> 8)) & 255];
                jArr4[i12] = j18;
                jArr4[i12] = j18 ^ f34500v[((int) jArr6[(i12 - 7) & 7]) & 255];
                i12++;
                i11 = i11;
            }
            int i13 = i11;
            long[] jArr7 = this.f34509g;
            long[] jArr8 = this.f34508f;
            System.arraycopy(jArr7, 0, jArr8, 0, jArr8.length);
            long[] jArr9 = this.f34508f;
            jArr9[0] = jArr9[0] ^ this.f34503a[i13];
            int i14 = 0;
            while (true) {
                jArr = this.f34509g;
                if (i14 >= 8) {
                    break;
                }
                long j19 = this.f34508f[i14];
                jArr[i14] = j19;
                long[] jArr10 = f34493o;
                long[] jArr11 = this.f34511i;
                long j20 = j19 ^ jArr10[((int) (jArr11[(i14 + 0) & 7] >>> 56)) & 255];
                jArr[i14] = j20;
                long j21 = j20 ^ f34494p[((int) (jArr11[(i14 - 1) & 7] >>> 48)) & 255];
                jArr[i14] = j21;
                long j22 = j21 ^ f34495q[((int) (jArr11[(i14 - 2) & 7] >>> 40)) & 255];
                jArr[i14] = j22;
                long j23 = j22 ^ f34496r[((int) (jArr11[(i14 - 3) & 7] >>> 32)) & 255];
                jArr[i14] = j23;
                long j24 = j23 ^ f34497s[((int) (jArr11[(i14 - 4) & 7] >>> 24)) & 255];
                jArr[i14] = j24;
                long j25 = j24 ^ f34498t[((int) (jArr11[(i14 - 5) & 7] >>> 16)) & 255];
                jArr[i14] = j25;
                long j26 = j25 ^ f34499u[((int) (jArr11[(i14 - 6) & 7] >>> 8)) & 255];
                jArr[i14] = j26;
                jArr[i14] = j26 ^ f34500v[((int) jArr11[(i14 - 7) & 7]) & 255];
                i14++;
            }
            long[] jArr12 = this.f34511i;
            System.arraycopy(jArr, 0, jArr12, 0, jArr12.length);
            i11 = i13 + 1;
        }
        for (int i15 = 0; i15 < 8; i15++) {
            long[] jArr13 = this.f34507e;
            jArr13[i15] = jArr13[i15] ^ (this.f34511i[i15] ^ this.f34510h[i15]);
        }
    }

    public void reset() {
        this.f34505c = 0;
        org.bouncycastle.util.a.o0(this.f34506d, 0);
        org.bouncycastle.util.a.d0(this.f34504b, (byte) 0);
        org.bouncycastle.util.a.k0(this.f34507e, 0);
        org.bouncycastle.util.a.k0(this.f34508f, 0);
        org.bouncycastle.util.a.k0(this.f34509g, 0);
        org.bouncycastle.util.a.k0(this.f34510h, 0);
        org.bouncycastle.util.a.k0(this.f34511i, 0);
    }

    public void update(byte b10) {
        byte[] bArr = this.f34504b;
        int i10 = this.f34505c;
        bArr[i10] = b10;
        int i11 = i10 + 1;
        this.f34505c = i11;
        if (i11 == bArr.length) {
            p(bArr, 0);
        }
        l();
    }

    public void update(byte[] bArr, int i10, int i11) {
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }
}
