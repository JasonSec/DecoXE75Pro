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
import org.bouncycastle.crypto.params.a2;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.signers.u;
import pe.h;

public class o0 implements f {

    /* renamed from: c  reason: collision with root package name */
    private static byte[] f50107c = {-39, 120, -7, -60, BinaryMemcacheOpcodes.APPENDQ, -35, -75, -19, 40, -23, -3, 121, 74, c.f91097p1, -40, -99, -58, 126, 55, -125, c.f91086e1, 118, a.f91201k2, -114, 98, 76, 100, -120, 68, -117, -5, c.f91100s1, BinaryMemcacheOpcodes.QUITQ, -102, 89, -11, -121, -77, 79, BinaryMemcacheOpcodes.REPLACEQ, 97, 69, 109, -115, 9, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 125, c.f91090i1, -67, -113, h.J, -21, -122, -73, 123, 11, -16, -107, BinaryMemcacheOpcodes.SASL_AUTH, 34, 92, 107, 78, -126, a.f91202l2, -42, 101, -109, -50, 96, -78, BinaryMemcacheOpcodes.TOUCH, c.f91094m1, 86, -64, 20, -89, -116, -15, -36, 18, c.f91096o1, -54, 31, HttpConstants.SEMICOLON, -66, -28, -47, 66, HttpConstants.EQUALS, -44, 48, -93, 60, -74, 38, 111, -65, BinaryMemcacheOpcodes.APPEND, -38, 70, 105, 7, 87, 39, -14, BinaryMemcacheOpcodes.GAT, -101, u.f67656t, -108, 67, 3, -8, 17, -57, -10, -112, -17, 62, -25, 6, -61, -43, c.f91089h1, -56, 102, BinaryMemcacheOpcodes.GATQ, a.f91199i2, 8, -24, -22, -34, Byte.MIN_VALUE, 82, -18, -9, -124, -86, c.f91093l1, -84, 53, 77, 106, c.f91085d1, -106, BinaryMemcacheOpcodes.PREPENDQ, -46, c.f91092k1, 90, BinaryMemcacheOpcodes.INCREMENTQ, 73, c.f91095n1, 75, -97, -48, 94, 4, BinaryMemcacheOpcodes.FLUSHQ, c.f91098q1, -20, -62, -32, 65, 110, BinaryMemcacheOpcodes.PREPEND, 81, -53, -52, 36, -111, -81, 80, c.f91099r1, -12, 112, 57, -103, 124, HttpConstants.COLON, -123, 35, -72, -76, 122, -4, 2, 54, 91, c.f91083b1, 85, -105, 49, c.f91087f1, 93, -6, -104, -29, -118, -110, -82, 5, -33, 41, 16, 103, 108, -70, -55, -45, 0, -26, -49, -31, -98, -88, HttpConstants.COMMA, 99, BinaryMemcacheOpcodes.DECREMENTQ, 1, 63, 88, -30, -119, -87, 13, 56, c.f91091j1, 27, -85, 51, -1, -80, -69, 72, 12, 95, -71, -79, -51, c.f91088g1, -59, -13, -37, 71, -27, -91, -100, 119, 10, -90, 32, a.f91198h2, -2, n.f92537c, -63, -83};

    /* renamed from: d  reason: collision with root package name */
    private static final int f50108d = 8;

    /* renamed from: a  reason: collision with root package name */
    private int[] f50109a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f50110b;

    private void c(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = ((bArr[i10 + 7] & 255) << 8) + (bArr[i10 + 6] & 255);
        int i13 = ((bArr[i10 + 5] & 255) << 8) + (bArr[i10 + 4] & 255);
        int i14 = ((bArr[i10 + 3] & 255) << 8) + (bArr[i10 + 2] & 255);
        int i15 = ((bArr[i10 + 1] & 255) << 8) + (bArr[i10 + 0] & 255);
        for (int i16 = 60; i16 >= 44; i16 -= 4) {
            i12 = g(i12, 11) - ((((~i13) & i15) + (i14 & i13)) + this.f50109a[i16 + 3]);
            i13 = g(i13, 13) - ((((~i14) & i12) + (i15 & i14)) + this.f50109a[i16 + 2]);
            i14 = g(i14, 14) - ((((~i15) & i13) + (i12 & i15)) + this.f50109a[i16 + 1]);
            i15 = g(i15, 15) - ((((~i12) & i14) + (i13 & i12)) + this.f50109a[i16]);
        }
        int[] iArr = this.f50109a;
        int i17 = i12 - iArr[i13 & 63];
        int i18 = i13 - iArr[i14 & 63];
        int i19 = i14 - iArr[i15 & 63];
        int i20 = i15 - iArr[i17 & 63];
        for (int i21 = 40; i21 >= 20; i21 -= 4) {
            i17 = g(i17, 11) - ((((~i18) & i20) + (i19 & i18)) + this.f50109a[i21 + 3]);
            i18 = g(i18, 13) - ((((~i19) & i17) + (i20 & i19)) + this.f50109a[i21 + 2]);
            i19 = g(i19, 14) - ((((~i20) & i18) + (i17 & i20)) + this.f50109a[i21 + 1]);
            i20 = g(i20, 15) - ((((~i17) & i19) + (i18 & i17)) + this.f50109a[i21]);
        }
        int[] iArr2 = this.f50109a;
        int i22 = i17 - iArr2[i18 & 63];
        int i23 = i18 - iArr2[i19 & 63];
        int i24 = i19 - iArr2[i20 & 63];
        int i25 = i20 - iArr2[i22 & 63];
        for (int i26 = 16; i26 >= 0; i26 -= 4) {
            i22 = g(i22, 11) - ((((~i23) & i25) + (i24 & i23)) + this.f50109a[i26 + 3]);
            i23 = g(i23, 13) - ((((~i24) & i22) + (i25 & i24)) + this.f50109a[i26 + 2]);
            i24 = g(i24, 14) - ((((~i25) & i23) + (i22 & i25)) + this.f50109a[i26 + 1]);
            i25 = g(i25, 15) - ((((~i22) & i24) + (i23 & i22)) + this.f50109a[i26]);
        }
        bArr2[i11 + 0] = (byte) i25;
        bArr2[i11 + 1] = (byte) (i25 >> 8);
        bArr2[i11 + 2] = (byte) i24;
        bArr2[i11 + 3] = (byte) (i24 >> 8);
        bArr2[i11 + 4] = (byte) i23;
        bArr2[i11 + 5] = (byte) (i23 >> 8);
        bArr2[i11 + 6] = (byte) i22;
        bArr2[i11 + 7] = (byte) (i22 >> 8);
    }

    private void e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = ((bArr[i10 + 7] & 255) << 8) + (bArr[i10 + 6] & 255);
        int i13 = ((bArr[i10 + 5] & 255) << 8) + (bArr[i10 + 4] & 255);
        int i14 = ((bArr[i10 + 3] & 255) << 8) + (bArr[i10 + 2] & 255);
        int i15 = ((bArr[i10 + 1] & 255) << 8) + (bArr[i10 + 0] & 255);
        for (int i16 = 0; i16 <= 16; i16 += 4) {
            i15 = g(i15 + ((~i12) & i14) + (i13 & i12) + this.f50109a[i16], 1);
            i14 = g(i14 + ((~i15) & i13) + (i12 & i15) + this.f50109a[i16 + 1], 2);
            i13 = g(i13 + ((~i14) & i12) + (i15 & i14) + this.f50109a[i16 + 2], 3);
            i12 = g(i12 + ((~i13) & i15) + (i14 & i13) + this.f50109a[i16 + 3], 5);
        }
        int[] iArr = this.f50109a;
        int i17 = i15 + iArr[i12 & 63];
        int i18 = i14 + iArr[i17 & 63];
        int i19 = i13 + iArr[i18 & 63];
        int i20 = i12 + iArr[i19 & 63];
        for (int i21 = 20; i21 <= 40; i21 += 4) {
            i17 = g(i17 + ((~i20) & i18) + (i19 & i20) + this.f50109a[i21], 1);
            i18 = g(i18 + ((~i17) & i19) + (i20 & i17) + this.f50109a[i21 + 1], 2);
            i19 = g(i19 + ((~i18) & i20) + (i17 & i18) + this.f50109a[i21 + 2], 3);
            i20 = g(i20 + ((~i19) & i17) + (i18 & i19) + this.f50109a[i21 + 3], 5);
        }
        int[] iArr2 = this.f50109a;
        int i22 = i17 + iArr2[i20 & 63];
        int i23 = i18 + iArr2[i22 & 63];
        int i24 = i19 + iArr2[i23 & 63];
        int i25 = i20 + iArr2[i24 & 63];
        for (int i26 = 44; i26 < 64; i26 += 4) {
            i22 = g(i22 + ((~i25) & i23) + (i24 & i25) + this.f50109a[i26], 1);
            i23 = g(i23 + ((~i22) & i24) + (i25 & i22) + this.f50109a[i26 + 1], 2);
            i24 = g(i24 + ((~i23) & i25) + (i22 & i23) + this.f50109a[i26 + 2], 3);
            i25 = g(i25 + ((~i24) & i22) + (i23 & i24) + this.f50109a[i26 + 3], 5);
        }
        bArr2[i11 + 0] = (byte) i22;
        bArr2[i11 + 1] = (byte) (i22 >> 8);
        bArr2[i11 + 2] = (byte) i23;
        bArr2[i11 + 3] = (byte) (i23 >> 8);
        bArr2[i11 + 4] = (byte) i24;
        bArr2[i11 + 5] = (byte) (i24 >> 8);
        bArr2[i11 + 6] = (byte) i25;
        bArr2[i11 + 7] = (byte) (i25 >> 8);
    }

    private int[] f(byte[] bArr, int i10) {
        int[] iArr = new int[128];
        for (int i11 = 0; i11 != bArr.length; i11++) {
            iArr[i11] = bArr[i11] & 255;
        }
        int length = bArr.length;
        if (length < 128) {
            int i12 = iArr[length - 1];
            int i13 = 0;
            while (true) {
                int i14 = i13 + 1;
                i12 = f50107c[(i12 + iArr[i13]) & 255] & 255;
                int i15 = length + 1;
                iArr[length] = i12;
                if (i15 >= 128) {
                    break;
                }
                length = i15;
                i13 = i14;
            }
        }
        int i16 = (i10 + 7) >> 3;
        int i17 = 128 - i16;
        int i18 = f50107c[(255 >> ((-i10) & 7)) & iArr[i17]] & 255;
        iArr[i17] = i18;
        for (int i19 = i17 - 1; i19 >= 0; i19--) {
            i18 = f50107c[i18 ^ iArr[i19 + i16]] & 255;
            iArr[i19] = i18;
        }
        int[] iArr2 = new int[64];
        for (int i20 = 0; i20 != 64; i20++) {
            int i21 = i20 * 2;
            iArr2[i20] = iArr[i21] + (iArr[i21 + 1] << 8);
        }
        return iArr2;
    }

    private int g(int i10, int i11) {
        int i12 = i10 & 65535;
        return (i12 >> (16 - i11)) | (i12 << i11);
    }

    public void a(boolean z10, k kVar) {
        this.f50110b = z10;
        if (kVar instanceof a2) {
            a2 a2Var = (a2) kVar;
            this.f50109a = f(a2Var.a(), a2Var.b());
        } else if (kVar instanceof n1) {
            byte[] a10 = ((n1) kVar).a();
            this.f50109a = f(a10, a10.length * 8);
        } else {
            throw new IllegalArgumentException("invalid parameter passed to RC2 init - " + kVar.getClass().getName());
        }
    }

    public String b() {
        return "RC2";
    }

    public final int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.f50109a == null) {
            throw new IllegalStateException("RC2 engine not initialised");
        } else if (i10 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 8 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        } else if (this.f50110b) {
            e(bArr, i10, bArr2, i11);
            return 8;
        } else {
            c(bArr, i10, bArr2, i11);
            return 8;
        }
    }

    public int getBlockSize() {
        return 8;
    }

    public void reset() {
    }
}
