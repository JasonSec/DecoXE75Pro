package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import java.lang.reflect.Array;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;
import org.apache.commons.net.ftp.l;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.signers.u;
import org.bouncycastle.util.o;
import pe.h;

public class c implements f {

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f49738d = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, jcifs.internal.smb1.c.f91086e1, -2, a.f91199i2, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, jcifs.internal.smb1.c.f91100s1, -81, -100, jcifs.internal.smb1.c.f91098q1, jcifs.internal.smb1.c.f91093l1, -64, -73, -3, -109, 38, 54, 63, -9, -52, jcifs.internal.smb1.c.f91091j1, -91, -27, -15, jcifs.internal.smb1.c.f91092k1, -40, 49, BinaryMemcacheOpcodes.INCREMENTQ, 4, -57, 35, -61, BinaryMemcacheOpcodes.FLUSHQ, -106, 5, -102, 7, 18, Byte.MIN_VALUE, -30, -21, 39, -78, jcifs.internal.smb1.c.f91096o1, 9, -125, HttpConstants.COMMA, BinaryMemcacheOpcodes.PREPENDQ, 27, 110, 90, jcifs.internal.smb1.c.f91097p1, 82, HttpConstants.SEMICOLON, -42, -77, 41, -29, jcifs.internal.smb1.c.f91089h1, -124, a.f91201k2, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, n.f92537c, 80, 60, -97, -88, 81, -93, h.J, -113, -110, -99, 56, -11, u.f67656t, -74, -38, BinaryMemcacheOpcodes.SASL_AUTH, 16, -1, -13, -46, -51, 12, BinaryMemcacheOpcodes.REPLACEQ, -20, 95, -105, 68, BinaryMemcacheOpcodes.QUITQ, -60, -89, 126, HttpConstants.EQUALS, 100, 93, BinaryMemcacheOpcodes.APPENDQ, jcifs.internal.smb1.c.f91094m1, 96, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 79, -36, 34, jcifs.internal.smb1.c.f91085d1, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, jcifs.internal.smb1.c.f91090i1, HttpConstants.COLON, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, jcifs.internal.smb1.c.f91083b1, jcifs.internal.smb1.c.f91088g1, BinaryMemcacheOpcodes.TOUCH, -90, -76, -58, -24, -35, jcifs.internal.smb1.c.f91095n1, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, BinaryMemcacheOpcodes.APPEND, 97, 53, 87, -71, -122, -63, BinaryMemcacheOpcodes.GAT, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, BinaryMemcacheOpcodes.GATQ, -121, -23, -50, 85, 40, -33, -116, jcifs.internal.smb1.c.f91099r1, -119, 13, -65, -26, 66, a.f91198h2, 65, -103, jcifs.internal.smb1.c.f91087f1, BinaryMemcacheOpcodes.PREPEND, -80, a.f91202l2, -69, BinaryMemcacheOpcodes.DECREMENTQ};

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f49739e = {82, 9, 106, -43, 48, 54, -91, 56, -65, h.J, -93, -98, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -13, a.f91199i2, -5, 124, -29, 57, -126, -101, jcifs.internal.smb1.c.f91089h1, -1, -121, jcifs.internal.smb1.c.f91091j1, -114, 67, 68, -60, -34, -23, -53, a.f91202l2, 123, -108, jcifs.internal.smb1.c.f91090i1, -90, -62, 35, HttpConstants.EQUALS, -18, 76, -107, 11, 66, -6, -61, 78, 8, jcifs.internal.smb1.c.f91088g1, jcifs.internal.smb1.c.f91099r1, 102, 40, -39, 36, -78, 118, 91, jcifs.internal.smb1.c.f91100s1, 73, 109, -117, -47, jcifs.internal.smb1.c.f91083b1, jcifs.internal.smb1.c.f91093l1, -8, -10, 100, -122, a.f91198h2, -104, BinaryMemcacheOpcodes.DECREMENTQ, -44, jcifs.internal.smb1.c.f91098q1, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, BinaryMemcacheOpcodes.INCREMENTQ, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, u.f67656t, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, HttpConstants.COMMA, BinaryMemcacheOpcodes.GATQ, -113, -54, 63, BinaryMemcacheOpcodes.PREPEND, 2, -63, -81, -67, 3, 1, BinaryMemcacheOpcodes.REPLACEQ, -118, 107, HttpConstants.COLON, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, jcifs.internal.smb1.c.f91094m1, -106, -84, jcifs.internal.smb1.c.f91095n1, 34, -25, -83, 53, -123, -30, -7, 55, -24, BinaryMemcacheOpcodes.TOUCH, jcifs.internal.smb1.c.f91096o1, -33, 110, 71, -15, BinaryMemcacheOpcodes.PREPENDQ, jcifs.internal.smb1.c.f91092k1, BinaryMemcacheOpcodes.GAT, 41, -59, -119, 111, -73, 98, BinaryMemcacheOpcodes.APPEND, -86, BinaryMemcacheOpcodes.FLUSHQ, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, Byte.MIN_VALUE, -20, 95, 96, 81, n.f92537c, -87, BinaryMemcacheOpcodes.APPENDQ, -75, 74, 13, jcifs.internal.smb1.c.f91087f1, -27, 122, -97, -109, -55, -100, -17, jcifs.internal.smb1.c.f91097p1, -32, HttpConstants.SEMICOLON, 77, -82, jcifs.internal.smb1.c.f91085d1, -11, -80, -56, -21, -69, 60, -125, a.f91201k2, -103, 97, BinaryMemcacheOpcodes.QUITQ, jcifs.internal.smb1.c.f91086e1, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, BinaryMemcacheOpcodes.SASL_AUTH, 12, 125};

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f49740f = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, l.f94880h, 179, 125, 250, org.apache.commons.net.telnet.f.f95301r, 197, 145};

    /* renamed from: g  reason: collision with root package name */
    private static final int f49741g = -2139062144;

    /* renamed from: h  reason: collision with root package name */
    private static final int f49742h = 2139062143;

    /* renamed from: i  reason: collision with root package name */
    private static final int f49743i = 27;

    /* renamed from: j  reason: collision with root package name */
    private static final int f49744j = -1061109568;

    /* renamed from: k  reason: collision with root package name */
    private static final int f49745k = 1061109567;

    /* renamed from: l  reason: collision with root package name */
    private static final int f49746l = 16;

    /* renamed from: a  reason: collision with root package name */
    private int f49747a;

    /* renamed from: b  reason: collision with root package name */
    private int[][] f49748b = null;

    /* renamed from: c  reason: collision with root package name */
    private boolean f49749c;

    private static int c(int i10) {
        return (((i10 & f49741g) >>> 7) * 27) ^ ((f49742h & i10) << 1);
    }

    private static int e(int i10) {
        int i11 = i10 & f49744j;
        int i12 = i11 ^ (i11 >>> 1);
        return (i12 >>> 5) ^ (((f49745k & i10) << 2) ^ (i12 >>> 2));
    }

    private void f(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        int r10 = o.r(bArr3, i10 + 0);
        int r11 = o.r(bArr3, i10 + 4);
        int r12 = o.r(bArr3, i10 + 8);
        int r13 = o.r(bArr3, i10 + 12);
        int i12 = this.f49747a;
        int[] iArr2 = iArr[i12];
        int i13 = r10 ^ iArr2[0];
        int i14 = r11 ^ iArr2[1];
        int i15 = r12 ^ iArr2[2];
        int i16 = i12 - 1;
        int i17 = r13 ^ iArr2[3];
        while (true) {
            byte[] bArr5 = f49739e;
            int i18 = i13 & 255;
            if (i16 > 1) {
                int i19 = i((((bArr5[i18] & 255) ^ ((bArr5[(i17 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i15 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i14 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][0];
                int i20 = i((((bArr5[i14 & 255] & 255) ^ ((bArr5[(i13 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i17 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i15 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][1];
                int i21 = i((((bArr5[i15 & 255] & 255) ^ ((bArr5[(i14 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i13 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i17 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][2];
                int i22 = i16 - 1;
                int i23 = i((((bArr5[i17 & 255] & 255) ^ ((bArr5[(i15 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i14 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i13 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][3];
                int i24 = i((((bArr5[i19 & 255] & 255) ^ ((bArr5[(i23 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i21 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i20 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i22][0];
                int i25 = i((((bArr5[i20 & 255] & 255) ^ ((bArr5[(i19 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i23 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i21 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i22][1];
                int i26 = i22 - 1;
                i17 = i((((bArr5[i23 & 255] & 255) ^ ((bArr5[(i21 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i20 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i19 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i22][3];
                i13 = i24;
                i14 = i25;
                i15 = i((((bArr5[i21 & 255] & 255) ^ ((bArr5[(i20 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i19 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i23 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i22][2];
                i16 = i26;
            } else {
                int i27 = i((((bArr5[i18] & 255) ^ ((bArr5[(i17 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i15 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i14 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][0];
                int i28 = i((((bArr5[i14 & 255] & 255) ^ ((bArr5[(i13 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i17 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i15 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][1];
                int i29 = i((((bArr5[i15 & 255] & 255) ^ ((bArr5[(i14 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i13 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i17 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][2];
                int i30 = i((((bArr5[i17 & 255] & 255) ^ ((bArr5[(i15 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i14 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i13 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][3];
                byte b10 = (((bArr5[i27 & 255] & 255) ^ ((bArr5[(i30 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i29 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i28 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ);
                int[] iArr3 = iArr[0];
                byte b11 = b10 ^ iArr3[0];
                byte b12 = ((((bArr5[i28 & 255] & 255) ^ ((bArr5[(i27 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i30 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i29 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr3[1];
                byte b13 = ((((bArr5[i29 & 255] & 255) ^ ((bArr5[(i28 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i27 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i30 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr3[2];
                byte b14 = ((((bArr5[i30 & 255] & 255) ^ ((bArr5[(i29 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i28 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i27 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr3[3];
                o.m(b11, bArr4, i11 + 0);
                o.m(b12, bArr4, i11 + 4);
                o.m(b13, bArr4, i11 + 8);
                o.m(b14, bArr4, i11 + 12);
                return;
            }
        }
    }

    private void g(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        int r10 = o.r(bArr3, i10 + 0);
        int r11 = o.r(bArr3, i10 + 4);
        int r12 = o.r(bArr3, i10 + 8);
        int r13 = o.r(bArr3, i10 + 12);
        int[] iArr2 = iArr[0];
        int i12 = r10 ^ iArr2[0];
        int i13 = r11 ^ iArr2[1];
        int i14 = r12 ^ iArr2[2];
        int i15 = r13 ^ iArr2[3];
        int i16 = 1;
        while (i16 < this.f49747a - 1) {
            byte[] bArr5 = f49738d;
            int j10 = j((((bArr5[i12 & 255] & 255) ^ ((bArr5[(i13 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i14 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i15 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][0];
            int j11 = j((((bArr5[i13 & 255] & 255) ^ ((bArr5[(i14 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i15 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i12 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][1];
            int j12 = j((((bArr5[i14 & 255] & 255) ^ ((bArr5[(i15 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i12 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i13 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][2];
            int i17 = i16 + 1;
            int j13 = j((((bArr5[i15 & 255] & 255) ^ ((bArr5[(i12 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i13 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i14 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][3];
            int j14 = j((((bArr5[j10 & 255] & 255) ^ ((bArr5[(j11 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(j12 >> 16) & 255] & 255) << 16)) ^ (bArr5[(j13 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i17][0];
            int j15 = j((((bArr5[j11 & 255] & 255) ^ ((bArr5[(j12 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(j13 >> 16) & 255] & 255) << 16)) ^ (bArr5[(j10 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i17][1];
            int i18 = i17 + 1;
            i15 = j((((bArr5[j13 & 255] & 255) ^ ((bArr5[(j10 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(j11 >> 16) & 255] & 255) << 16)) ^ (bArr5[(j12 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i17][3];
            i12 = j14;
            i13 = j15;
            i14 = j((((bArr5[j12 & 255] & 255) ^ ((bArr5[(j13 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(j10 >> 16) & 255] & 255) << 16)) ^ (bArr5[(j11 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i17][2];
            i16 = i18;
        }
        byte[] bArr6 = f49738d;
        int j16 = j((((bArr6[i12 & 255] & 255) ^ ((bArr6[(i13 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(i14 >> 16) & 255] & 255) << 16)) ^ (bArr6[(i15 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][0];
        int j17 = j((((bArr6[i13 & 255] & 255) ^ ((bArr6[(i14 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(i15 >> 16) & 255] & 255) << 16)) ^ (bArr6[(i12 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][1];
        int j18 = j((((bArr6[i14 & 255] & 255) ^ ((bArr6[(i15 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(i12 >> 16) & 255] & 255) << 16)) ^ (bArr6[(i13 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][2];
        int j19 = j((((bArr6[i15 & 255] & 255) ^ ((bArr6[(i12 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(i13 >> 16) & 255] & 255) << 16)) ^ (bArr6[(i14 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr[i16][3];
        int[] iArr3 = iArr[i16 + 1];
        byte b10 = ((((bArr6[j16 & 255] & 255) ^ ((bArr6[(j17 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(j18 >> 16) & 255] & 255) << 16)) ^ (bArr6[(j19 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr3[0];
        byte b11 = ((((bArr6[j17 & 255] & 255) ^ ((bArr6[(j18 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(j19 >> 16) & 255] & 255) << 16)) ^ (bArr6[(j16 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr3[1];
        byte b12 = ((((bArr6[j18 & 255] & 255) ^ ((bArr6[(j19 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(j16 >> 16) & 255] & 255) << 16)) ^ (bArr6[(j17 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr3[2];
        byte b13 = ((((bArr6[j19 & 255] & 255) ^ ((bArr6[(j16 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(j17 >> 16) & 255] & 255) << 16)) ^ (bArr6[(j18 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ)) ^ iArr3[3];
        o.m(b10, bArr4, i11 + 0);
        o.m(b11, bArr4, i11 + 4);
        o.m(b12, bArr4, i11 + 8);
        o.m(b13, bArr4, i11 + 12);
    }

    private int[][] h(byte[] bArr, boolean z10) {
        byte[] bArr2 = bArr;
        int length = bArr2.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i10 = length >>> 2;
        int i11 = i10 + 6;
        this.f49747a = i11;
        int[] iArr = new int[2];
        iArr[1] = 4;
        iArr[0] = i11 + 1;
        int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        int i12 = 8;
        char c10 = 3;
        if (i10 == 4) {
            int r10 = o.r(bArr2, 0);
            iArr2[0][0] = r10;
            int r11 = o.r(bArr2, 4);
            iArr2[0][1] = r11;
            int r12 = o.r(bArr2, 8);
            iArr2[0][2] = r12;
            int r13 = o.r(bArr2, 12);
            iArr2[0][3] = r13;
            for (int i13 = 1; i13 <= 10; i13++) {
                r10 ^= l(k(r13, 8)) ^ f49740f[i13 - 1];
                int[] iArr3 = iArr2[i13];
                iArr3[0] = r10;
                r11 ^= r10;
                iArr3[1] = r11;
                r12 ^= r11;
                iArr3[2] = r12;
                r13 ^= r12;
                iArr3[3] = r13;
            }
        } else if (i10 == 6) {
            int r14 = o.r(bArr2, 0);
            iArr2[0][0] = r14;
            int r15 = o.r(bArr2, 4);
            iArr2[0][1] = r15;
            int r16 = o.r(bArr2, 8);
            iArr2[0][2] = r16;
            int r17 = o.r(bArr2, 12);
            iArr2[0][3] = r17;
            int r18 = o.r(bArr2, 16);
            int r19 = o.r(bArr2, 20);
            int i14 = 1;
            int i15 = 1;
            while (true) {
                int[] iArr4 = iArr2[i14];
                iArr4[0] = r18;
                iArr4[1] = r19;
                int l10 = l(k(r19, 8)) ^ i15;
                int i16 = i15 << 1;
                int i17 = r14 ^ l10;
                int[] iArr5 = iArr2[i14];
                iArr5[2] = i17;
                int i18 = r15 ^ i17;
                iArr5[3] = i18;
                int i19 = r16 ^ i18;
                int[] iArr6 = iArr2[i14 + 1];
                iArr6[0] = i19;
                int i20 = r17 ^ i19;
                iArr6[1] = i20;
                int i21 = r18 ^ i20;
                iArr6[2] = i21;
                int i22 = r19 ^ i21;
                iArr6[3] = i22;
                int l11 = l(k(i22, 8)) ^ i16;
                i15 = i16 << 1;
                r14 = i17 ^ l11;
                int[] iArr7 = iArr2[i14 + 2];
                iArr7[0] = r14;
                r15 = i18 ^ r14;
                iArr7[1] = r15;
                r16 = i19 ^ r15;
                iArr7[2] = r16;
                r17 = i20 ^ r16;
                iArr7[3] = r17;
                i14 += 3;
                if (i14 >= 13) {
                    break;
                }
                r18 = i21 ^ r17;
                r19 = i22 ^ r18;
            }
        } else if (i10 == 8) {
            int r20 = o.r(bArr2, 0);
            iArr2[0][0] = r20;
            int r21 = o.r(bArr2, 4);
            iArr2[0][1] = r21;
            int r22 = o.r(bArr2, 8);
            iArr2[0][2] = r22;
            int r23 = o.r(bArr2, 12);
            iArr2[0][3] = r23;
            int r24 = o.r(bArr2, 16);
            iArr2[1][0] = r24;
            int r25 = o.r(bArr2, 20);
            iArr2[1][1] = r25;
            int r26 = o.r(bArr2, 24);
            iArr2[1][2] = r26;
            int r27 = o.r(bArr2, 28);
            iArr2[1][3] = r27;
            int i23 = 2;
            int i24 = 1;
            while (true) {
                int l12 = l(k(r27, i12)) ^ i24;
                i24 <<= 1;
                r20 ^= l12;
                int[] iArr8 = iArr2[i23];
                iArr8[0] = r20;
                r21 ^= r20;
                iArr8[1] = r21;
                r22 ^= r21;
                iArr8[2] = r22;
                r23 ^= r22;
                iArr8[c10] = r23;
                int i25 = i23 + 1;
                if (i25 >= 15) {
                    break;
                }
                r24 ^= l(r23);
                int[] iArr9 = iArr2[i25];
                iArr9[0] = r24;
                r25 ^= r24;
                iArr9[1] = r25;
                r26 ^= r25;
                iArr9[2] = r26;
                r27 ^= r26;
                iArr9[3] = r27;
                i23 = i25 + 1;
                i12 = 8;
                c10 = 3;
            }
        } else {
            throw new IllegalStateException("Should never get here");
        }
        if (!z10) {
            for (int i26 = 1; i26 < this.f49747a; i26++) {
                for (int i27 = 0; i27 < 4; i27++) {
                    int[] iArr10 = iArr2[i26];
                    iArr10[i27] = i(iArr10[i27]);
                }
            }
        }
        return iArr2;
    }

    private static int i(int i10) {
        int k10 = k(i10, 8) ^ i10;
        int c10 = i10 ^ c(k10);
        int e10 = k10 ^ e(c10);
        return c10 ^ (e10 ^ k(e10, 16));
    }

    private static int j(int i10) {
        int k10 = k(i10, 8);
        int i11 = i10 ^ k10;
        return c(i11) ^ (k10 ^ k(i11, 16));
    }

    private static int k(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    private static int l(int i10) {
        byte[] bArr = f49738d;
        return (bArr[(i10 >> 24) & 255] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10 & 255] & 255) | ((bArr[(i10 >> 8) & 255] & 255) << 8) | ((bArr[(i10 >> 16) & 255] & 255) << 16);
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            this.f49748b = h(((n1) kVar).a(), z10);
            this.f49749c = z10;
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to AES init - " + kVar.getClass().getName());
    }

    public String b() {
        return "AES";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[][] iArr = this.f49748b;
        if (iArr == null) {
            throw new IllegalStateException("AES engine not initialised");
        } else if (i10 > bArr.length - 16) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 <= bArr2.length - 16) {
            if (this.f49749c) {
                g(bArr, i10, bArr2, i11, iArr);
            } else {
                f(bArr, i10, bArr2, i11, iArr);
            }
            return 16;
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
