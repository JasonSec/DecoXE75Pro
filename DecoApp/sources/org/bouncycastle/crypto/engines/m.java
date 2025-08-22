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
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.signers.u;
import pe.h;

public class m implements f {

    /* renamed from: g  reason: collision with root package name */
    private static final int f50068g = 16;

    /* renamed from: h  reason: collision with root package name */
    private static final int f50069h = 255;

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f50070i = {-1600231809, 1003262091, -1233459112, 1286239154, -957401297, -380665154, 1426019237, -237801700, 283453434, -563598051, -1336506174, -1276722691};

    /* renamed from: j  reason: collision with root package name */
    private static final byte[] f50071j = {112, -126, HttpConstants.COMMA, -20, -77, 39, -64, -27, -28, -123, 87, 53, -22, 12, -82, 65, 35, -17, 107, -109, 69, BinaryMemcacheOpcodes.APPENDQ, -91, BinaryMemcacheOpcodes.SASL_AUTH, -19, BinaryMemcacheOpcodes.APPEND, 79, 78, BinaryMemcacheOpcodes.GAT, 101, -110, -67, -122, -72, -81, -113, 124, -21, 31, -50, 62, 48, -36, 95, 94, -59, 11, BinaryMemcacheOpcodes.PREPENDQ, -90, -31, 57, -54, -43, 71, 93, HttpConstants.EQUALS, -39, 1, 90, -42, 81, 86, 108, 77, -117, 13, -102, 102, -5, -52, -80, c.f91087f1, c.f91095n1, 18, c.f91086e1, 32, -16, -79, -124, -103, -33, 76, -53, -62, c.f91091j1, 126, 118, 5, 109, -73, -87, 49, -47, BinaryMemcacheOpcodes.QUITQ, 4, a.f91199i2, 20, 88, HttpConstants.COLON, 97, -34, 27, 17, BinaryMemcacheOpcodes.TOUCH, c.f91090i1, BinaryMemcacheOpcodes.PREPEND, -100, BinaryMemcacheOpcodes.DECREMENTQ, a.f91201k2, BinaryMemcacheOpcodes.FLUSHQ, -14, 34, -2, 68, -49, -78, -61, -75, 122, -111, 36, 8, -24, -88, 96, -4, 105, 80, -86, -48, c.f91097p1, 125, c.f91099r1, -119, 98, -105, a.f91202l2, 91, BinaryMemcacheOpcodes.GATQ, -107, -32, -1, 100, -46, 16, -60, 0, 72, -93, -9, c.f91096o1, -37, -118, 3, -26, -38, 9, 63, -35, -108, -121, 92, -125, 2, -51, 74, -112, 51, c.f91094m1, 103, -10, -13, -99, n.f92537c, -65, -30, 82, -101, -40, 38, -56, 55, -58, HttpConstants.SEMICOLON, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -106, 111, 75, BinaryMemcacheOpcodes.REPLACEQ, -66, 99, c.f91088g1, -23, 121, -89, -116, -97, 110, u.f67656t, -114, 41, -11, -7, -74, c.f91089h1, -3, -76, 89, 120, -104, 6, 106, -25, 70, c.f91092k1, -70, -44, c.f91083b1, -85, 66, -120, c.f91100s1, -115, -6, c.f91093l1, 7, -71, 85, -8, -18, -84, 10, 54, 73, c.f91085d1, a.f91198h2, 60, 56, -15, c.f91098q1, h.J, 40, -45, 123, -69, -55, 67, -63, BinaryMemcacheOpcodes.INCREMENTQ, -29, -83, -12, 119, -57, Byte.MIN_VALUE, -98};

    /* renamed from: a  reason: collision with root package name */
    private boolean f50072a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f50073b;

    /* renamed from: c  reason: collision with root package name */
    private int[] f50074c = new int[96];

    /* renamed from: d  reason: collision with root package name */
    private int[] f50075d = new int[8];

    /* renamed from: e  reason: collision with root package name */
    private int[] f50076e = new int[12];

    /* renamed from: f  reason: collision with root package name */
    private int[] f50077f = new int[4];

    private int c(byte[] bArr, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            i11 = (i11 << 8) + (bArr[i12 + i10] & 255);
        }
        return i11;
    }

    private void e(int[] iArr, int[] iArr2, int i10) {
        int i11 = iArr[0] ^ iArr2[i10 + 0];
        int s10 = s(i11 & 255) | (r((i11 >>> 8) & 255) << 8) | (q((i11 >>> 16) & 255) << 16);
        byte[] bArr = f50071j;
        int i12 = iArr[1] ^ iArr2[i10 + 1];
        int k10 = k((q((i12 >>> 24) & 255) << 24) | (bArr[i12 & 255] & 255) | (s((i12 >>> 8) & 255) << 8) | (r((i12 >>> 16) & 255) << 16), 8);
        int i13 = (((bArr[(i11 >>> 24) & 255] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | s10) ^ k10;
        int k11 = k(k10, 8) ^ i13;
        int n10 = n(i13, 8) ^ k11;
        iArr[2] = (k(k11, 16) ^ n10) ^ iArr[2];
        iArr[3] = k(n10, 8) ^ iArr[3];
        int i14 = iArr[2] ^ iArr2[i10 + 2];
        int s11 = ((bArr[(i14 >>> 24) & 255] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | s(i14 & 255) | (r((i14 >>> 8) & 255) << 8) | (q((i14 >>> 16) & 255) << 16);
        int i15 = iArr2[i10 + 3] ^ iArr[3];
        int k12 = k((q((i15 >>> 24) & 255) << 24) | (bArr[i15 & 255] & 255) | (s((i15 >>> 8) & 255) << 8) | (r((i15 >>> 16) & 255) << 16), 8);
        int i16 = s11 ^ k12;
        int k13 = k(k12, 8) ^ i16;
        int n11 = n(i16, 8) ^ k13;
        iArr[0] = (k(k13, 16) ^ n11) ^ iArr[0];
        iArr[1] = iArr[1] ^ k(n11, 8);
    }

    private void f(int[] iArr, int[] iArr2, int i10) {
        int k10 = iArr[1] ^ k(iArr[0] & iArr2[i10 + 0], 1);
        iArr[1] = k10;
        iArr[0] = (k10 | iArr2[i10 + 1]) ^ iArr[0];
        int i11 = iArr[2];
        int i12 = iArr2[i10 + 3];
        int i13 = iArr[3];
        int i14 = i11 ^ (i12 | i13);
        iArr[2] = i14;
        iArr[3] = k(iArr2[i10 + 2] & i14, 1) ^ i13;
    }

    private static void g(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        int i13 = i12 + 2;
        int i14 = i11 + 0;
        int i15 = i11 + 1;
        int i16 = 32 - i10;
        iArr2[i13] = (iArr[i14] << i10) | (iArr[i15] >>> i16);
        int i17 = i12 + 3;
        int i18 = i11 + 2;
        iArr2[i17] = (iArr[i15] << i10) | (iArr[i18] >>> i16);
        int i19 = i12 + 0;
        int i20 = i11 + 3;
        iArr2[i19] = (iArr[i18] << i10) | (iArr[i20] >>> i16);
        int i21 = i12 + 1;
        iArr2[i21] = (iArr[i20] << i10) | (iArr[i14] >>> i16);
        iArr[i14] = iArr2[i13];
        iArr[i15] = iArr2[i17];
        iArr[i18] = iArr2[i19];
        iArr[i20] = iArr2[i21];
    }

    private static void h(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        int i13 = i12 + 2;
        int i14 = i11 + 1;
        int i15 = i10 - 32;
        int i16 = i11 + 2;
        int i17 = 64 - i10;
        iArr2[i13] = (iArr[i14] << i15) | (iArr[i16] >>> i17);
        int i18 = i12 + 3;
        int i19 = i11 + 3;
        iArr2[i18] = (iArr[i16] << i15) | (iArr[i19] >>> i17);
        int i20 = i12 + 0;
        int i21 = i11 + 0;
        iArr2[i20] = (iArr[i19] << i15) | (iArr[i21] >>> i17);
        int i22 = i12 + 1;
        iArr2[i22] = (iArr[i14] >>> i17) | (iArr[i21] << i15);
        iArr[i21] = iArr2[i13];
        iArr[i14] = iArr2[i18];
        iArr[i16] = iArr2[i20];
        iArr[i19] = iArr2[i22];
    }

    private void i(int i10, byte[] bArr, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            bArr[(3 - i12) + i11] = (byte) i10;
            i10 >>>= 8;
        }
    }

    private byte j(byte b10, int i10) {
        return (byte) (((b10 & 255) >>> (8 - i10)) | (b10 << i10));
    }

    private static int k(int i10, int i11) {
        return (i10 << i11) + (i10 >>> (32 - i11));
    }

    private int l(byte[] bArr, int i10, byte[] bArr2, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            this.f50077f[i12] = c(bArr, (i12 * 4) + i10);
            int[] iArr = this.f50077f;
            iArr[i12] = iArr[i12] ^ this.f50075d[i12];
        }
        e(this.f50077f, this.f50074c, 0);
        e(this.f50077f, this.f50074c, 4);
        e(this.f50077f, this.f50074c, 8);
        f(this.f50077f, this.f50076e, 0);
        e(this.f50077f, this.f50074c, 12);
        e(this.f50077f, this.f50074c, 16);
        e(this.f50077f, this.f50074c, 20);
        f(this.f50077f, this.f50076e, 4);
        e(this.f50077f, this.f50074c, 24);
        e(this.f50077f, this.f50074c, 28);
        e(this.f50077f, this.f50074c, 32);
        int[] iArr2 = this.f50077f;
        int i13 = iArr2[2];
        int[] iArr3 = this.f50075d;
        int i14 = iArr3[4] ^ i13;
        iArr2[2] = i14;
        iArr2[3] = iArr2[3] ^ iArr3[5];
        iArr2[0] = iArr2[0] ^ iArr3[6];
        iArr2[1] = iArr3[7] ^ iArr2[1];
        i(i14, bArr2, i11);
        i(this.f50077f[3], bArr2, i11 + 4);
        i(this.f50077f[0], bArr2, i11 + 8);
        i(this.f50077f[1], bArr2, i11 + 12);
        return 16;
    }

    private int m(byte[] bArr, int i10, byte[] bArr2, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            this.f50077f[i12] = c(bArr, (i12 * 4) + i10);
            int[] iArr = this.f50077f;
            iArr[i12] = iArr[i12] ^ this.f50075d[i12];
        }
        e(this.f50077f, this.f50074c, 0);
        e(this.f50077f, this.f50074c, 4);
        e(this.f50077f, this.f50074c, 8);
        f(this.f50077f, this.f50076e, 0);
        e(this.f50077f, this.f50074c, 12);
        e(this.f50077f, this.f50074c, 16);
        e(this.f50077f, this.f50074c, 20);
        f(this.f50077f, this.f50076e, 4);
        e(this.f50077f, this.f50074c, 24);
        e(this.f50077f, this.f50074c, 28);
        e(this.f50077f, this.f50074c, 32);
        f(this.f50077f, this.f50076e, 8);
        e(this.f50077f, this.f50074c, 36);
        e(this.f50077f, this.f50074c, 40);
        e(this.f50077f, this.f50074c, 44);
        int[] iArr2 = this.f50077f;
        int i13 = iArr2[2];
        int[] iArr3 = this.f50075d;
        int i14 = i13 ^ iArr3[4];
        iArr2[2] = i14;
        iArr2[3] = iArr2[3] ^ iArr3[5];
        iArr2[0] = iArr2[0] ^ iArr3[6];
        iArr2[1] = iArr3[7] ^ iArr2[1];
        i(i14, bArr2, i11);
        i(this.f50077f[3], bArr2, i11 + 4);
        i(this.f50077f[0], bArr2, i11 + 8);
        i(this.f50077f[1], bArr2, i11 + 12);
        return 16;
    }

    private static int n(int i10, int i11) {
        return (i10 >>> i11) + (i10 << (32 - i11));
    }

    private static void o(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        int i13 = i12 + 0;
        int i14 = i11 + 0;
        int i15 = i11 + 1;
        int i16 = 32 - i10;
        iArr2[i13] = (iArr[i14] << i10) | (iArr[i15] >>> i16);
        int i17 = i12 + 1;
        int i18 = i11 + 2;
        iArr2[i17] = (iArr[i15] << i10) | (iArr[i18] >>> i16);
        int i19 = i12 + 2;
        int i20 = i11 + 3;
        iArr2[i19] = (iArr[i18] << i10) | (iArr[i20] >>> i16);
        int i21 = i12 + 3;
        iArr2[i21] = (iArr[i20] << i10) | (iArr[i14] >>> i16);
        iArr[i14] = iArr2[i13];
        iArr[i15] = iArr2[i17];
        iArr[i18] = iArr2[i19];
        iArr[i20] = iArr2[i21];
    }

    private static void p(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        int i13 = i12 + 0;
        int i14 = i11 + 1;
        int i15 = i10 - 32;
        int i16 = i11 + 2;
        int i17 = 64 - i10;
        iArr2[i13] = (iArr[i14] << i15) | (iArr[i16] >>> i17);
        int i18 = i12 + 1;
        int i19 = i11 + 3;
        iArr2[i18] = (iArr[i16] << i15) | (iArr[i19] >>> i17);
        int i20 = i12 + 2;
        int i21 = i11 + 0;
        iArr2[i20] = (iArr[i19] << i15) | (iArr[i21] >>> i17);
        int i22 = i12 + 3;
        iArr2[i22] = (iArr[i14] >>> i17) | (iArr[i21] << i15);
        iArr[i21] = iArr2[i13];
        iArr[i14] = iArr2[i18];
        iArr[i16] = iArr2[i20];
        iArr[i19] = iArr2[i22];
    }

    private int q(int i10) {
        return j(f50071j[i10], 1) & 255;
    }

    private int r(int i10) {
        return j(f50071j[i10], 7) & 255;
    }

    private int s(int i10) {
        return f50071j[j((byte) i10, 1) & 255] & 255;
    }

    private void t(boolean z10, byte[] bArr) {
        byte[] bArr2 = bArr;
        int[] iArr = new int[8];
        int[] iArr2 = new int[4];
        int[] iArr3 = new int[4];
        int[] iArr4 = new int[4];
        int length = bArr2.length;
        if (length != 16) {
            if (length == 24) {
                iArr[0] = c(bArr2, 0);
                iArr[1] = c(bArr2, 4);
                iArr[2] = c(bArr2, 8);
                iArr[3] = c(bArr2, 12);
                iArr[4] = c(bArr2, 16);
                int c10 = c(bArr2, 20);
                iArr[5] = c10;
                iArr[6] = ~iArr[4];
                iArr[7] = ~c10;
            } else if (length == 32) {
                iArr[0] = c(bArr2, 0);
                iArr[1] = c(bArr2, 4);
                iArr[2] = c(bArr2, 8);
                iArr[3] = c(bArr2, 12);
                iArr[4] = c(bArr2, 16);
                iArr[5] = c(bArr2, 20);
                iArr[6] = c(bArr2, 24);
                iArr[7] = c(bArr2, 28);
            } else {
                throw new IllegalArgumentException("key sizes are only 16/24/32 bytes.");
            }
            this.f50073b = false;
        } else {
            this.f50073b = true;
            iArr[0] = c(bArr2, 0);
            iArr[1] = c(bArr2, 4);
            iArr[2] = c(bArr2, 8);
            iArr[3] = c(bArr2, 12);
            iArr[7] = 0;
            iArr[6] = 0;
            iArr[5] = 0;
            iArr[4] = 0;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            iArr2[i10] = iArr[i10] ^ iArr[i10 + 4];
        }
        e(iArr2, f50070i, 0);
        for (int i11 = 0; i11 < 4; i11++) {
            iArr2[i11] = iArr2[i11] ^ iArr[i11];
        }
        e(iArr2, f50070i, 4);
        if (this.f50073b) {
            int[] iArr5 = this.f50075d;
            if (z10) {
                iArr5[0] = iArr[0];
                iArr5[1] = iArr[1];
                iArr5[2] = iArr[2];
                iArr5[3] = iArr[3];
                o(15, iArr, 0, this.f50074c, 4);
                o(30, iArr, 0, this.f50074c, 12);
                o(15, iArr, 0, iArr4, 0);
                int[] iArr6 = this.f50074c;
                iArr6[18] = iArr4[2];
                iArr6[19] = iArr4[3];
                o(17, iArr, 0, this.f50076e, 4);
                o(17, iArr, 0, this.f50074c, 24);
                o(17, iArr, 0, this.f50074c, 32);
                int[] iArr7 = this.f50074c;
                iArr7[0] = iArr2[0];
                iArr7[1] = iArr2[1];
                iArr7[2] = iArr2[2];
                iArr7[3] = iArr2[3];
                o(15, iArr2, 0, iArr7, 8);
                o(15, iArr2, 0, this.f50076e, 0);
                o(15, iArr2, 0, iArr4, 0);
                int[] iArr8 = this.f50074c;
                iArr8[16] = iArr4[0];
                iArr8[17] = iArr4[1];
                o(15, iArr2, 0, iArr8, 20);
                p(34, iArr2, 0, this.f50074c, 28);
                o(17, iArr2, 0, this.f50075d, 4);
                return;
            }
            iArr5[4] = iArr[0];
            iArr5[5] = iArr[1];
            iArr5[6] = iArr[2];
            iArr5[7] = iArr[3];
            g(15, iArr, 0, this.f50074c, 28);
            g(30, iArr, 0, this.f50074c, 20);
            g(15, iArr, 0, iArr4, 0);
            int[] iArr9 = this.f50074c;
            iArr9[16] = iArr4[0];
            iArr9[17] = iArr4[1];
            g(17, iArr, 0, this.f50076e, 0);
            g(17, iArr, 0, this.f50074c, 8);
            g(17, iArr, 0, this.f50074c, 0);
            int[] iArr10 = this.f50074c;
            iArr10[34] = iArr2[0];
            iArr10[35] = iArr2[1];
            iArr10[32] = iArr2[2];
            iArr10[33] = iArr2[3];
            g(15, iArr2, 0, iArr10, 24);
            g(15, iArr2, 0, this.f50076e, 4);
            g(15, iArr2, 0, iArr4, 0);
            int[] iArr11 = this.f50074c;
            iArr11[18] = iArr4[2];
            iArr11[19] = iArr4[3];
            g(15, iArr2, 0, iArr11, 12);
            h(34, iArr2, 0, this.f50074c, 4);
            o(17, iArr2, 0, this.f50075d, 0);
            return;
        }
        for (int i12 = 0; i12 < 4; i12++) {
            iArr3[i12] = iArr2[i12] ^ iArr[i12 + 4];
        }
        e(iArr3, f50070i, 8);
        int[] iArr12 = this.f50075d;
        if (z10) {
            iArr12[0] = iArr[0];
            iArr12[1] = iArr[1];
            iArr12[2] = iArr[2];
            iArr12[3] = iArr[3];
            p(45, iArr, 0, this.f50074c, 16);
            o(15, iArr, 0, this.f50076e, 4);
            o(17, iArr, 0, this.f50074c, 32);
            p(34, iArr, 0, this.f50074c, 44);
            o(15, iArr, 4, this.f50074c, 4);
            o(15, iArr, 4, this.f50076e, 0);
            o(30, iArr, 4, this.f50074c, 24);
            p(34, iArr, 4, this.f50074c, 36);
            o(15, iArr2, 0, this.f50074c, 8);
            o(30, iArr2, 0, this.f50074c, 20);
            int[] iArr13 = this.f50076e;
            iArr13[8] = iArr2[1];
            iArr13[9] = iArr2[2];
            iArr13[10] = iArr2[3];
            iArr13[11] = iArr2[0];
            p(49, iArr2, 0, this.f50074c, 40);
            int[] iArr14 = this.f50074c;
            iArr14[0] = iArr3[0];
            iArr14[1] = iArr3[1];
            iArr14[2] = iArr3[2];
            iArr14[3] = iArr3[3];
            o(30, iArr3, 0, iArr14, 12);
            o(30, iArr3, 0, this.f50074c, 28);
            p(51, iArr3, 0, this.f50075d, 4);
            return;
        }
        iArr12[4] = iArr[0];
        iArr12[5] = iArr[1];
        iArr12[6] = iArr[2];
        iArr12[7] = iArr[3];
        h(45, iArr, 0, this.f50074c, 28);
        g(15, iArr, 0, this.f50076e, 4);
        g(17, iArr, 0, this.f50074c, 12);
        h(34, iArr, 0, this.f50074c, 0);
        g(15, iArr, 4, this.f50074c, 40);
        g(15, iArr, 4, this.f50076e, 8);
        g(30, iArr, 4, this.f50074c, 20);
        h(34, iArr, 4, this.f50074c, 8);
        g(15, iArr2, 0, this.f50074c, 36);
        g(30, iArr2, 0, this.f50074c, 24);
        int[] iArr15 = this.f50076e;
        iArr15[2] = iArr2[1];
        iArr15[3] = iArr2[2];
        iArr15[0] = iArr2[3];
        iArr15[1] = iArr2[0];
        h(49, iArr2, 0, this.f50074c, 4);
        int[] iArr16 = this.f50074c;
        iArr16[46] = iArr3[0];
        iArr16[47] = iArr3[1];
        iArr16[44] = iArr3[2];
        iArr16[45] = iArr3[3];
        g(30, iArr3, 0, iArr16, 32);
        g(30, iArr3, 0, this.f50074c, 16);
        p(51, iArr3, 0, this.f50075d, 0);
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            t(z10, ((n1) kVar).a());
            this.f50072a = true;
            return;
        }
        throw new IllegalArgumentException("only simple KeyParameter expected.");
    }

    public String b() {
        return "Camellia";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws IllegalStateException {
        if (!this.f50072a) {
            throw new IllegalStateException("Camellia is not initialized");
        } else if (i10 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 16 <= bArr2.length) {
            return this.f50073b ? l(bArr, i10, bArr2, i11) : m(bArr, i10, bArr2, i11);
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public int getBlockSize() {
        return 16;
    }

    public void reset() {
    }
}
