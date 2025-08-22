package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.signers.u;
import pe.h;

public abstract class o implements s {

    /* renamed from: a  reason: collision with root package name */
    protected static final int f34437a = 32;

    /* renamed from: b  reason: collision with root package name */
    private static final byte[][] f34438b = {new byte[]{99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, c.f91086e1, -2, a.f91199i2, -85, 118}, new byte[]{-54, -126, -55, 125, -6, 89, 71, -16, -83, -44, c.f91100s1, -81, -100, c.f91098q1, c.f91093l1, -64}, new byte[]{-73, -3, -109, 38, 54, 63, -9, -52, c.f91091j1, -91, -27, -15, c.f91092k1, -40, 49, BinaryMemcacheOpcodes.INCREMENTQ}, new byte[]{4, -57, 35, -61, BinaryMemcacheOpcodes.FLUSHQ, -106, 5, -102, 7, 18, Byte.MIN_VALUE, -30, -21, 39, -78, c.f91096o1}, new byte[]{9, -125, HttpConstants.COMMA, BinaryMemcacheOpcodes.PREPENDQ, 27, 110, 90, c.f91097p1, 82, HttpConstants.SEMICOLON, -42, -77, 41, -29, c.f91089h1, -124}, new byte[]{a.f91201k2, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49}, new byte[]{-48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, n.f92537c, 80, 60, -97, -88}, new byte[]{81, -93, h.J, -113, -110, -99, 56, -11, u.f67656t, -74, -38, BinaryMemcacheOpcodes.SASL_AUTH, 16, -1, -13, -46}, new byte[]{-51, 12, BinaryMemcacheOpcodes.REPLACEQ, -20, 95, -105, 68, BinaryMemcacheOpcodes.QUITQ, -60, -89, 126, HttpConstants.EQUALS, 100, 93, BinaryMemcacheOpcodes.APPENDQ, c.f91094m1}, new byte[]{96, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 79, -36, 34, c.f91085d1, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37}, new byte[]{-32, c.f91090i1, HttpConstants.COLON, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121}, new byte[]{-25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8}, new byte[]{-70, 120, c.f91083b1, c.f91088g1, BinaryMemcacheOpcodes.TOUCH, -90, -76, -58, -24, -35, c.f91095n1, 31, 75, -67, -117, -118}, new byte[]{112, 62, -75, 102, 72, 3, -10, BinaryMemcacheOpcodes.APPEND, 97, 53, 87, -71, -122, -63, BinaryMemcacheOpcodes.GAT, -98}, new byte[]{-31, -8, -104, 17, 105, -39, -114, -108, -101, BinaryMemcacheOpcodes.GATQ, -121, -23, -50, 85, 40, -33}, new byte[]{-116, c.f91099r1, -119, 13, -65, -26, 66, a.f91198h2, 65, -103, c.f91087f1, BinaryMemcacheOpcodes.PREPEND, -80, a.f91202l2, -69, BinaryMemcacheOpcodes.DECREMENTQ}};

    static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] c10 = c(i(j(bArr)));
        m(c10, bArr2);
        return c10;
    }

    private static byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = i10 + 1;
            int i13 = i11 * 4;
            int i14 = i13 + 1;
            int i15 = i13 + 2;
            int i16 = i13 + 3;
            bArr2[i10] = (byte) ((((k(bArr[i13]) ^ k(bArr[i14])) ^ bArr[i14]) ^ bArr[i15]) ^ bArr[i16]);
            int i17 = i12 + 1;
            bArr2[i12] = (byte) ((((bArr[i13] ^ k(bArr[i14])) ^ k(bArr[i15])) ^ bArr[i15]) ^ bArr[i16]);
            int i18 = i17 + 1;
            bArr2[i17] = (byte) ((((bArr[i13] ^ bArr[i14]) ^ k(bArr[i15])) ^ k(bArr[i16])) ^ bArr[i16]);
            i10 = i18 + 1;
            bArr2[i18] = (byte) ((((bArr[i13] ^ k(bArr[i13])) ^ bArr[i14]) ^ bArr[i15]) ^ k(bArr[i16]));
        }
        return bArr2;
    }

    static byte d(byte b10) {
        return f34438b[(b10 & 255) >>> 4][b10 & BinaryMemcacheOpcodes.PREPEND];
    }

    static byte[] i(byte[] bArr) {
        return new byte[]{bArr[0], bArr[5], bArr[10], bArr[15], bArr[4], bArr[9], bArr[14], bArr[3], bArr[8], bArr[13], bArr[2], bArr[7], bArr[12], bArr[1], bArr[6], bArr[11]};
    }

    static byte[] j(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        bArr2[0] = d(bArr[0]);
        bArr2[1] = d(bArr[1]);
        bArr2[2] = d(bArr[2]);
        bArr2[3] = d(bArr[3]);
        bArr2[4] = d(bArr[4]);
        bArr2[5] = d(bArr[5]);
        bArr2[6] = d(bArr[6]);
        bArr2[7] = d(bArr[7]);
        bArr2[8] = d(bArr[8]);
        bArr2[9] = d(bArr[9]);
        bArr2[10] = d(bArr[10]);
        bArr2[11] = d(bArr[11]);
        bArr2[12] = d(bArr[12]);
        bArr2[13] = d(bArr[13]);
        bArr2[14] = d(bArr[14]);
        bArr2[15] = d(bArr[15]);
        return bArr2;
    }

    static byte k(byte b10) {
        int i10 = b10 >>> 7;
        int i11 = b10 << 1;
        if (i10 > 0) {
            i11 ^= 27;
        }
        return (byte) (i11 & 255);
    }

    static byte[] l(byte[] bArr, byte[] bArr2, int i10) {
        byte[] bArr3 = new byte[16];
        int i11 = 0;
        while (i11 < 16) {
            bArr3[i11] = (byte) (bArr2[i10] ^ bArr[i11]);
            i11++;
            i10++;
        }
        return bArr3;
    }

    static void m(byte[] bArr, byte[] bArr2) {
        bArr[0] = (byte) (bArr[0] ^ bArr2[15]);
        bArr[1] = (byte) (bArr[1] ^ bArr2[14]);
        bArr[2] = (byte) (bArr[2] ^ bArr2[13]);
        bArr[3] = (byte) (bArr[3] ^ bArr2[12]);
        bArr[4] = (byte) (bArr[4] ^ bArr2[11]);
        bArr[5] = (byte) (bArr[5] ^ bArr2[10]);
        bArr[6] = (byte) (bArr[6] ^ bArr2[9]);
        bArr[7] = (byte) (bArr[7] ^ bArr2[8]);
        bArr[8] = (byte) (bArr2[7] ^ bArr[8]);
        bArr[9] = (byte) (bArr2[6] ^ bArr[9]);
        bArr[10] = (byte) (bArr2[5] ^ bArr[10]);
        bArr[11] = (byte) (bArr2[4] ^ bArr[11]);
        bArr[12] = (byte) (bArr2[3] ^ bArr[12]);
        bArr[13] = (byte) (bArr2[2] ^ bArr[13]);
        bArr[14] = (byte) (bArr2[1] ^ bArr[14]);
        bArr[15] = (byte) (bArr2[0] ^ bArr[15]);
    }

    public int e() {
        return 32;
    }
}
