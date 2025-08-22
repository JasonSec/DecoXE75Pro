package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.signers.u;
import org.bouncycastle.util.j;
import org.bouncycastle.util.o;
import pe.h;

public final class n1 implements f {
    private static final int A = 1;
    private static final int B = 1;
    private static final int C = 0;
    private static final int D = 1;
    private static final int E = 361;
    private static final int F = 180;
    private static final int G = 90;
    private static final int H = 333;
    private static final int I = 16;
    private static final int J = 16;
    private static final int K = 16;
    private static final int L = 256;
    private static final int M = 0;
    private static final int N = 4;
    private static final int O = 8;
    private static final int P = 40;
    private static final int Q = 33686018;
    private static final int R = 16843009;
    private static final int S = 9;

    /* renamed from: j  reason: collision with root package name */
    private static final byte[][] f50081j = {new byte[]{-87, 103, -77, -24, 4, -3, -93, 118, -102, -110, Byte.MIN_VALUE, 120, -28, -35, -47, 56, 13, -58, 53, -104, BinaryMemcacheOpcodes.FLUSHQ, -9, -20, 108, 67, c.f91096o1, 55, 38, -6, BinaryMemcacheOpcodes.REPLACEQ, -108, 72, -14, -48, -117, 48, -124, a.f91202l2, -33, 35, BinaryMemcacheOpcodes.APPENDQ, 91, HttpConstants.EQUALS, 89, -13, -82, c.f91100s1, -126, 99, 1, -125, c.f91088g1, -39, 81, -101, 124, -90, -21, -91, -66, BinaryMemcacheOpcodes.DECREMENTQ, 12, -29, 97, -64, -116, HttpConstants.COLON, -11, c.f91094m1, HttpConstants.COMMA, c.f91083b1, 11, -69, 78, -119, 107, a.f91201k2, 106, -76, -15, -31, -26, -67, 69, -30, -12, -74, 102, -52, -107, 3, 86, -44, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GATQ, a.f91199i2, -5, -61, -114, -75, -23, -49, -65, -70, -22, 119, 57, -81, 51, -55, 98, c.f91092k1, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 121, 9, -83, 36, -51, -7, -40, -27, -59, -71, 77, 68, 8, -122, -25, c.f91099r1, BinaryMemcacheOpcodes.GAT, -86, -19, 6, 112, -78, -46, 65, 123, c.f91097p1, 17, 49, -62, 39, -112, 32, -10, 96, -1, -106, 92, -79, -85, -98, -100, 82, 27, 95, -109, 10, -17, -111, -123, 73, -18, c.f91087f1, 79, -113, HttpConstants.SEMICOLON, 71, -121, 109, 70, -42, 62, 105, 100, c.f91085d1, -50, -53, c.f91089h1, -4, -105, 5, 122, -84, n.f92537c, -43, BinaryMemcacheOpcodes.PREPENDQ, 75, BinaryMemcacheOpcodes.APPEND, -89, 90, 40, 20, 63, 41, -120, 60, 76, 2, -72, -38, -80, BinaryMemcacheOpcodes.QUITQ, 85, 31, -118, 125, 87, -57, -115, c.f91095n1, -73, -60, -97, c.f91093l1, 126, BinaryMemcacheOpcodes.INCREMENTQ, 34, 18, 88, 7, -103, c.f91091j1, 110, 80, -34, a.f91198h2, 101, u.f67656t, -37, -8, -56, -88, c.f91086e1, h.J, -36, -2, c.f91090i1, c.f91098q1, -54, 16, BinaryMemcacheOpcodes.SASL_AUTH, -16, -45, 93, BinaryMemcacheOpcodes.PREPEND, 0, 111, -99, 54, 66, 74, 94, -63, -32}, new byte[]{c.f91096o1, -13, -58, -12, -37, 123, -5, -56, 74, -45, -26, 107, 69, 125, -24, 75, -42, c.f91090i1, -40, -3, 55, c.f91092k1, -15, -31, 48, BinaryMemcacheOpcodes.PREPEND, -8, 27, -121, -6, 6, 63, 94, -70, -82, 91, -118, 0, u.f67656t, -99, 109, -63, -79, BinaryMemcacheOpcodes.APPEND, Byte.MIN_VALUE, 93, -46, -43, c.f91097p1, -124, 7, 20, -75, -112, HttpConstants.COMMA, -93, -78, c.f91094m1, 76, a.f91202l2, -110, c.f91095n1, 54, 81, 56, -80, -67, 90, -4, 96, 98, -106, 108, 66, -9, 16, 124, 40, 39, -116, BinaryMemcacheOpcodes.REPLACEQ, -107, -100, -57, 36, 70, HttpConstants.SEMICOLON, 112, -54, -29, -123, -53, 17, -48, -109, -72, -90, -125, 32, -1, -97, 119, -61, -52, 3, 111, 8, -65, h.J, -25, c.f91086e1, -30, 121, 12, -86, -126, 65, HttpConstants.COLON, -22, -71, -28, -102, c.f91098q1, -105, 126, -38, 122, BinaryMemcacheOpcodes.QUITQ, 102, -108, c.f91099r1, BinaryMemcacheOpcodes.GAT, HttpConstants.EQUALS, -16, -34, -77, 11, c.f91093l1, -89, BinaryMemcacheOpcodes.TOUCH, -17, -47, a.f91201k2, 62, -113, 51, 38, 95, -20, 118, c.f91085d1, 73, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -120, -18, BinaryMemcacheOpcodes.SASL_AUTH, -60, BinaryMemcacheOpcodes.PREPENDQ, -21, -39, -59, 57, -103, -51, -83, 49, -117, 1, BinaryMemcacheOpcodes.FLUSHQ, 35, -35, 31, 78, c.f91087f1, -7, 72, 79, -14, 101, -114, 120, 92, 88, BinaryMemcacheOpcodes.APPENDQ, -115, -27, -104, 87, 103, n.f92537c, 5, 100, -81, 99, -74, -2, -11, -73, 60, -91, -50, -23, a.f91198h2, 68, -32, 77, 67, 105, 41, c.f91088g1, -84, BinaryMemcacheOpcodes.INCREMENTQ, 89, -88, 10, -98, 110, 71, -33, c.f91091j1, 53, 106, -49, -36, 34, -55, -64, -101, -119, -44, -19, -85, 18, c.f91100s1, 13, 82, -69, 2, c.f91089h1, -87, a.f91199i2, 97, BinaryMemcacheOpcodes.GATQ, -76, 80, 4, -10, -62, BinaryMemcacheOpcodes.DECREMENTQ, c.f91083b1, -122, 86, 85, 9, -66, -111}};

    /* renamed from: k  reason: collision with root package name */
    private static final int f50082k = 1;

    /* renamed from: l  reason: collision with root package name */
    private static final int f50083l = 0;

    /* renamed from: m  reason: collision with root package name */
    private static final int f50084m = 0;

    /* renamed from: n  reason: collision with root package name */
    private static final int f50085n = 1;

    /* renamed from: o  reason: collision with root package name */
    private static final int f50086o = 1;

    /* renamed from: p  reason: collision with root package name */
    private static final int f50087p = 0;

    /* renamed from: q  reason: collision with root package name */
    private static final int f50088q = 0;

    /* renamed from: r  reason: collision with root package name */
    private static final int f50089r = 1;

    /* renamed from: s  reason: collision with root package name */
    private static final int f50090s = 1;

    /* renamed from: t  reason: collision with root package name */
    private static final int f50091t = 0;

    /* renamed from: u  reason: collision with root package name */
    private static final int f50092u = 1;

    /* renamed from: v  reason: collision with root package name */
    private static final int f50093v = 1;

    /* renamed from: w  reason: collision with root package name */
    private static final int f50094w = 0;

    /* renamed from: x  reason: collision with root package name */
    private static final int f50095x = 0;

    /* renamed from: y  reason: collision with root package name */
    private static final int f50096y = 0;

    /* renamed from: z  reason: collision with root package name */
    private static final int f50097z = 0;

    /* renamed from: a  reason: collision with root package name */
    private boolean f50098a = false;

    /* renamed from: b  reason: collision with root package name */
    private int[] f50099b = new int[256];

    /* renamed from: c  reason: collision with root package name */
    private int[] f50100c = new int[256];

    /* renamed from: d  reason: collision with root package name */
    private int[] f50101d = new int[256];

    /* renamed from: e  reason: collision with root package name */
    private int[] f50102e = new int[256];

    /* renamed from: f  reason: collision with root package name */
    private int[] f50103f;

    /* renamed from: g  reason: collision with root package name */
    private int[] f50104g;

    /* renamed from: h  reason: collision with root package name */
    private int f50105h = 0;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f50106i = null;

    public n1() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        int[] iArr3 = new int[2];
        for (int i10 = 0; i10 < 256; i10++) {
            byte[][] bArr = f50081j;
            int i11 = bArr[0][i10] & 255;
            iArr[0] = i11;
            iArr2[0] = i(i11) & 255;
            iArr3[0] = j(i11) & 255;
            int i12 = bArr[1][i10] & 255;
            iArr[1] = i12;
            iArr2[1] = i(i12) & 255;
            int j10 = j(i12) & 255;
            iArr3[1] = j10;
            this.f50099b[i10] = (j10 << 24) | iArr[1] | (iArr2[1] << 8) | (j10 << 16);
            int[] iArr4 = this.f50100c;
            int i13 = iArr3[0];
            iArr4[i10] = i13 | (i13 << 8) | (iArr2[0] << 16) | (iArr[0] << 24);
            int[] iArr5 = this.f50101d;
            int i14 = iArr2[1];
            int i15 = iArr3[1];
            iArr5[i10] = (iArr[1] << 16) | i14 | (i15 << 8) | (i15 << 24);
            int[] iArr6 = this.f50102e;
            int i16 = iArr2[0];
            iArr6[i10] = (i16 << 24) | (iArr[0] << 8) | i16 | (iArr3[0] << 16);
        }
    }

    private int c(int i10, int[] iArr) {
        int i11;
        int i12;
        int m10 = m(i10);
        int n10 = n(i10);
        int o10 = o(i10);
        int p10 = p(i10);
        int i13 = iArr[0];
        int i14 = iArr[1];
        int i15 = iArr[2];
        int i16 = iArr[3];
        int i17 = this.f50105h & 3;
        if (i17 == 0) {
            byte[][] bArr = f50081j;
            m10 = (bArr[1][m10] & 255) ^ m(i16);
            n10 = (bArr[0][n10] & 255) ^ n(i16);
            o10 = (bArr[0][o10] & 255) ^ o(i16);
            p10 = (bArr[1][p10] & 255) ^ p(i16);
        } else if (i17 != 1) {
            if (i17 != 2) {
                if (i17 != 3) {
                    return 0;
                }
            }
            int[] iArr2 = this.f50099b;
            byte[][] bArr2 = f50081j;
            byte[] bArr3 = bArr2[0];
            i11 = (iArr2[(bArr3[(bArr3[m10] & 255) ^ m(i14)] & 255) ^ m(i13)] ^ this.f50100c[(bArr2[0][(bArr2[1][n10] & 255) ^ n(i14)] & 255) ^ n(i13)]) ^ this.f50101d[(bArr2[1][(bArr2[0][o10] & 255) ^ o(i14)] & 255) ^ o(i13)];
            int[] iArr3 = this.f50102e;
            byte[] bArr4 = bArr2[1];
            i12 = iArr3[(bArr4[(bArr4[p10] & 255) ^ p(i14)] & 255) ^ p(i13)];
            return i11 ^ i12;
        } else {
            int[] iArr4 = this.f50099b;
            byte[][] bArr5 = f50081j;
            i11 = (iArr4[(bArr5[0][m10] & 255) ^ m(i13)] ^ this.f50100c[(bArr5[0][n10] & 255) ^ n(i13)]) ^ this.f50101d[(bArr5[1][o10] & 255) ^ o(i13)];
            i12 = this.f50102e[(bArr5[1][p10] & 255) ^ p(i13)];
            return i11 ^ i12;
        }
        byte[][] bArr6 = f50081j;
        m10 = (bArr6[1][m10] & 255) ^ m(i15);
        n10 = (bArr6[1][n10] & 255) ^ n(i15);
        o10 = (bArr6[0][o10] & 255) ^ o(i15);
        p10 = (bArr6[0][p10] & 255) ^ p(i15);
        int[] iArr22 = this.f50099b;
        byte[][] bArr22 = f50081j;
        byte[] bArr32 = bArr22[0];
        i11 = (iArr22[(bArr32[(bArr32[m10] & 255) ^ m(i14)] & 255) ^ m(i13)] ^ this.f50100c[(bArr22[0][(bArr22[1][n10] & 255) ^ n(i14)] & 255) ^ n(i13)]) ^ this.f50101d[(bArr22[1][(bArr22[0][o10] & 255) ^ o(i14)] & 255) ^ o(i13)];
        int[] iArr32 = this.f50102e;
        byte[] bArr42 = bArr22[1];
        i12 = iArr32[(bArr42[(bArr42[p10] & 255) ^ p(i14)] & 255) ^ p(i13)];
        return i11 ^ i12;
    }

    private int e(int i10) {
        int[] iArr = this.f50104g;
        return iArr[(((i10 >>> 24) & 255) * 2) + 513] ^ ((iArr[((i10 & 255) * 2) + 0] ^ iArr[(((i10 >>> 8) & 255) * 2) + 1]) ^ iArr[(((i10 >>> 16) & 255) * 2) + 512]);
    }

    private int f(int i10) {
        int[] iArr = this.f50104g;
        return iArr[(((i10 >>> 16) & 255) * 2) + 513] ^ ((iArr[(((i10 >>> 24) & 255) * 2) + 0] ^ iArr[((i10 & 255) * 2) + 1]) ^ iArr[(((i10 >>> 8) & 255) * 2) + 512]);
    }

    private int g(int i10) {
        return ((i10 & 1) != 0 ? 180 : 0) ^ (i10 >> 1);
    }

    private int h(int i10) {
        int i11 = 0;
        int i12 = (i10 >> 2) ^ ((i10 & 2) != 0 ? 180 : 0);
        if ((i10 & 1) != 0) {
            i11 = 90;
        }
        return i12 ^ i11;
    }

    private int i(int i10) {
        return i10 ^ h(i10);
    }

    private int j(int i10) {
        return h(i10) ^ (g(i10) ^ i10);
    }

    private int k(int i10, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            i11 = l(i11);
        }
        int i13 = i10 ^ i11;
        for (int i14 = 0; i14 < 4; i14++) {
            i13 = l(i13);
        }
        return i13;
    }

    private int l(int i10) {
        int i11 = (i10 >>> 24) & 255;
        int i12 = 0;
        int i13 = ((i11 << 1) ^ ((i11 & 128) != 0 ? H : 0)) & 255;
        int i14 = i11 >>> 1;
        if ((i11 & 1) != 0) {
            i12 = 166;
        }
        int i15 = (i14 ^ i12) ^ i13;
        return ((((i10 << 8) ^ (i15 << 24)) ^ (i13 << 16)) ^ (i15 << 8)) ^ i11;
    }

    private int m(int i10) {
        return i10 & 255;
    }

    private int n(int i10) {
        return (i10 >>> 8) & 255;
    }

    private int o(int i10) {
        return (i10 >>> 16) & 255;
    }

    private int p(int i10) {
        return (i10 >>> 24) & 255;
    }

    private void q(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int r10 = o.r(bArr, i10) ^ this.f50103f[4];
        int r11 = o.r(bArr, i10 + 4) ^ this.f50103f[5];
        int r12 = o.r(bArr, i10 + 8) ^ this.f50103f[6];
        int r13 = o.r(bArr, i10 + 12) ^ this.f50103f[7];
        int i12 = 39;
        int i13 = 0;
        while (i13 < 16) {
            int e10 = e(r10);
            int f10 = f(r11);
            int i14 = i12 - 1;
            int i15 = e10 + f10;
            int i16 = i14 - 1;
            r12 = j.e(r12, 1) ^ (i15 + this.f50103f[i14]);
            r13 = j.f(r13 ^ (((f10 * 2) + e10) + this.f50103f[i12]), 1);
            int e11 = e(r12);
            int f11 = f(r13);
            int i17 = i16 - 1;
            r10 = j.e(r10, 1) ^ ((e11 + f11) + this.f50103f[i17]);
            r11 = j.f(r11 ^ (((f11 * 2) + e11) + this.f50103f[i16]), 1);
            i13 += 2;
            i12 = i17 - 1;
        }
        o.m(this.f50103f[0] ^ r12, bArr2, i11);
        o.m(r13 ^ this.f50103f[1], bArr2, i11 + 4);
        o.m(this.f50103f[2] ^ r10, bArr2, i11 + 8);
        o.m(this.f50103f[3] ^ r11, bArr2, i11 + 12);
    }

    private void r(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = 0;
        int r10 = o.r(bArr, i10) ^ this.f50103f[0];
        int r11 = o.r(bArr, i10 + 4) ^ this.f50103f[1];
        int r12 = o.r(bArr, i10 + 8) ^ this.f50103f[2];
        int r13 = o.r(bArr, i10 + 12) ^ this.f50103f[3];
        int i13 = 8;
        while (i12 < 16) {
            int e10 = e(r10);
            int f10 = f(r11);
            int i14 = i13 + 1;
            r12 = j.f(r12 ^ ((e10 + f10) + this.f50103f[i13]), 1);
            int i15 = e10 + (f10 * 2);
            int i16 = i14 + 1;
            r13 = j.e(r13, 1) ^ (i15 + this.f50103f[i14]);
            int e11 = e(r12);
            int f11 = f(r13);
            int i17 = i16 + 1;
            r10 = j.f(r10 ^ ((e11 + f11) + this.f50103f[i16]), 1);
            r11 = j.e(r11, 1) ^ ((e11 + (f11 * 2)) + this.f50103f[i17]);
            i12 += 2;
            i13 = i17 + 1;
        }
        o.m(this.f50103f[4] ^ r12, bArr2, i11);
        o.m(r13 ^ this.f50103f[5], bArr2, i11 + 4);
        o.m(this.f50103f[6] ^ r10, bArr2, i11 + 8);
        o.m(this.f50103f[7] ^ r11, bArr2, i11 + 12);
    }

    private void s(byte[] bArr) {
        byte b10;
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        byte b16;
        byte b17;
        byte[] bArr2 = bArr;
        int[] iArr = new int[4];
        int[] iArr2 = new int[4];
        int[] iArr3 = new int[4];
        this.f50103f = new int[40];
        for (int i10 = 0; i10 < this.f50105h; i10++) {
            int i11 = i10 * 8;
            iArr[i10] = o.r(bArr2, i11);
            int r10 = o.r(bArr2, i11 + 4);
            iArr2[i10] = r10;
            iArr3[(this.f50105h - 1) - i10] = k(iArr[i10], r10);
        }
        for (int i12 = 0; i12 < 20; i12++) {
            int i13 = Q * i12;
            int c10 = c(i13, iArr);
            int e10 = j.e(c(i13 + R, iArr2), 8);
            int i14 = c10 + e10;
            int[] iArr4 = this.f50103f;
            int i15 = i12 * 2;
            iArr4[i15] = i14;
            int i16 = i14 + e10;
            iArr4[i15 + 1] = (i16 << 9) | (i16 >>> 23);
        }
        int i17 = iArr3[0];
        int i18 = iArr3[1];
        int i19 = 2;
        int i20 = iArr3[2];
        int i21 = iArr3[3];
        this.f50104g = new int[1024];
        int i22 = 0;
        while (i22 < 256) {
            int i23 = this.f50105h & 3;
            if (i23 != 0) {
                if (i23 == 1) {
                    int[] iArr5 = this.f50104g;
                    int i24 = i22 * 2;
                    int[] iArr6 = this.f50099b;
                    byte[][] bArr3 = f50081j;
                    iArr5[i24] = iArr6[(bArr3[0][i22] & 255) ^ m(i17)];
                    this.f50104g[i24 + 1] = this.f50100c[(bArr3[0][i22] & 255) ^ n(i17)];
                    this.f50104g[i24 + 512] = this.f50101d[(bArr3[1][i22] & 255) ^ o(i17)];
                    this.f50104g[i24 + 513] = this.f50102e[(bArr3[1][i22] & 255) ^ p(i17)];
                } else if (i23 == i19) {
                    b13 = i22;
                    b12 = b13;
                    b11 = b12;
                    b10 = b11;
                    int[] iArr7 = this.f50104g;
                    int i25 = i22 * 2;
                    int[] iArr8 = this.f50099b;
                    byte[][] bArr4 = f50081j;
                    byte[] bArr5 = bArr4[0];
                    iArr7[i25] = iArr8[(bArr5[(bArr5[b12] & 255) ^ m(i18)] & 255) ^ m(i17)];
                    this.f50104g[i25 + 1] = this.f50100c[(bArr4[0][(bArr4[1][b11] & 255) ^ n(i18)] & 255) ^ n(i17)];
                    this.f50104g[i25 + 512] = this.f50101d[(bArr4[1][(bArr4[0][b10] & 255) ^ o(i18)] & 255) ^ o(i17)];
                    int[] iArr9 = this.f50102e;
                    byte[] bArr6 = bArr4[1];
                    this.f50104g[i25 + 513] = iArr9[(bArr6[(bArr6[b13] & 255) ^ p(i18)] & 255) ^ p(i17)];
                } else if (i23 == 3) {
                    b17 = i22;
                    b16 = b17;
                    b15 = b16;
                    b14 = b15;
                }
                i22++;
                i19 = 2;
            } else {
                byte[][] bArr7 = f50081j;
                b16 = (bArr7[1][i22] & 255) ^ m(i21);
                b15 = (bArr7[0][i22] & 255) ^ n(i21);
                b14 = (bArr7[0][i22] & 255) ^ o(i21);
                b17 = (bArr7[1][i22] & 255) ^ p(i21);
            }
            byte[][] bArr8 = f50081j;
            b12 = (bArr8[1][b16] & 255) ^ m(i20);
            b11 = (bArr8[1][b15] & 255) ^ n(i20);
            b10 = (bArr8[0][b14] & 255) ^ o(i20);
            b13 = (bArr8[0][b17] & 255) ^ p(i20);
            int[] iArr72 = this.f50104g;
            int i252 = i22 * 2;
            int[] iArr82 = this.f50099b;
            byte[][] bArr42 = f50081j;
            byte[] bArr52 = bArr42[0];
            iArr72[i252] = iArr82[(bArr52[(bArr52[b12] & 255) ^ m(i18)] & 255) ^ m(i17)];
            this.f50104g[i252 + 1] = this.f50100c[(bArr42[0][(bArr42[1][b11] & 255) ^ n(i18)] & 255) ^ n(i17)];
            this.f50104g[i252 + 512] = this.f50101d[(bArr42[1][(bArr42[0][b10] & 255) ^ o(i18)] & 255) ^ o(i17)];
            int[] iArr92 = this.f50102e;
            byte[] bArr62 = bArr42[1];
            this.f50104g[i252 + 513] = iArr92[(bArr62[(bArr62[b13] & 255) ^ p(i18)] & 255) ^ p(i17)];
            i22++;
            i19 = 2;
        }
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof org.bouncycastle.crypto.params.n1) {
            this.f50098a = z10;
            byte[] a10 = ((org.bouncycastle.crypto.params.n1) kVar).a();
            this.f50106i = a10;
            int length = a10.length * 8;
            if (length == 128 || length == 192 || length == 256) {
                this.f50105h = a10.length / 8;
                s(a10);
                return;
            }
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        throw new IllegalArgumentException("invalid parameter passed to Twofish init - " + kVar.getClass().getName());
    }

    public String b() {
        return "Twofish";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.f50106i == null) {
            throw new IllegalStateException("Twofish not initialised");
        } else if (i10 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 16 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        } else if (this.f50098a) {
            r(bArr, i10, bArr2, i11);
            return 16;
        } else {
            q(bArr, i10, bArr2, i11);
            return 16;
        }
    }

    public int getBlockSize() {
        return 16;
    }

    public void reset() {
        byte[] bArr = this.f50106i;
        if (bArr != null) {
            s(bArr);
        }
    }
}
