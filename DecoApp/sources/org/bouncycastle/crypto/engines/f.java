package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import java.lang.reflect.Array;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.signers.u;
import org.bouncycastle.util.encoders.h;

public class f implements org.bouncycastle.crypto.f {

    /* renamed from: b  reason: collision with root package name */
    private static final byte[][] f49790b = {h.d("517cc1b727220a94fe13abe8fa9a6ee0"), h.d("6db14acc9e21c820ff28b1d5ef5de2b0"), h.d("db92371d2126e9700324977504e8c90e")};

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f49791c = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, c.f91086e1, -2, a.f91199i2, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, c.f91100s1, -81, -100, c.f91098q1, c.f91093l1, -64, -73, -3, -109, 38, 54, 63, -9, -52, c.f91091j1, -91, -27, -15, c.f91092k1, -40, 49, BinaryMemcacheOpcodes.INCREMENTQ, 4, -57, 35, -61, BinaryMemcacheOpcodes.FLUSHQ, -106, 5, -102, 7, 18, Byte.MIN_VALUE, -30, -21, 39, -78, c.f91096o1, 9, -125, HttpConstants.COMMA, BinaryMemcacheOpcodes.PREPENDQ, 27, 110, 90, c.f91097p1, 82, HttpConstants.SEMICOLON, -42, -77, 41, -29, c.f91089h1, -124, a.f91201k2, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, n.f92537c, 80, 60, -97, -88, 81, -93, pe.h.J, -113, -110, -99, 56, -11, u.f67656t, -74, -38, BinaryMemcacheOpcodes.SASL_AUTH, 16, -1, -13, -46, -51, 12, BinaryMemcacheOpcodes.REPLACEQ, -20, 95, -105, 68, BinaryMemcacheOpcodes.QUITQ, -60, -89, 126, HttpConstants.EQUALS, 100, 93, BinaryMemcacheOpcodes.APPENDQ, c.f91094m1, 96, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 79, -36, 34, c.f91085d1, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, c.f91090i1, HttpConstants.COLON, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, c.f91083b1, c.f91088g1, BinaryMemcacheOpcodes.TOUCH, -90, -76, -58, -24, -35, c.f91095n1, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, BinaryMemcacheOpcodes.APPEND, 97, 53, 87, -71, -122, -63, BinaryMemcacheOpcodes.GAT, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, BinaryMemcacheOpcodes.GATQ, -121, -23, -50, 85, 40, -33, -116, c.f91099r1, -119, 13, -65, -26, 66, a.f91198h2, 65, -103, c.f91087f1, BinaryMemcacheOpcodes.PREPEND, -80, a.f91202l2, -69, BinaryMemcacheOpcodes.DECREMENTQ};

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f49792d = {-30, 78, a.f91202l2, -4, -108, -62, 74, -52, 98, 13, 106, 70, 60, 77, -117, -47, 94, -6, 100, -53, -76, -105, -66, c.f91086e1, u.f67656t, 119, c.f91088g1, 3, -45, BinaryMemcacheOpcodes.APPENDQ, 89, -63, BinaryMemcacheOpcodes.GAT, 6, 65, 107, 85, -16, -103, 105, -22, -100, BinaryMemcacheOpcodes.FLUSHQ, -82, 99, -33, -25, -69, 0, c.f91094m1, 102, -5, -106, 76, -123, -28, HttpConstants.COLON, 9, 69, -86, BinaryMemcacheOpcodes.PREPEND, -18, 16, -21, c.f91087f1, n.f92537c, -12, 41, -84, -49, -83, -111, -115, 120, -56, -107, -7, c.f91089h1, -50, -51, 8, 122, -120, 56, 92, -125, c.f91085d1, 40, 71, -37, -72, -57, -109, c.f91098q1, 18, a.f91201k2, -1, -121, BinaryMemcacheOpcodes.APPEND, 49, 54, BinaryMemcacheOpcodes.SASL_AUTH, 88, 72, 1, -114, 55, c.f91095n1, c.f91090i1, -54, -23, -79, -73, -85, 12, a.f91199i2, -60, 86, 66, 38, 7, -104, 96, -39, -74, -71, 17, pe.h.J, -20, 32, -116, -67, c.f91097p1, -55, -124, 4, 73, 35, -15, 79, 80, 31, BinaryMemcacheOpcodes.REPLACEQ, -36, -40, -64, -98, 87, -29, -61, 123, 101, HttpConstants.SEMICOLON, 2, -113, 62, -24, c.f91083b1, -110, -27, BinaryMemcacheOpcodes.INCREMENTQ, -35, -3, BinaryMemcacheOpcodes.QUITQ, -87, -65, -44, -102, 126, -59, 57, 103, -2, 118, -99, 67, -89, -31, -48, -11, a.f91198h2, -14, 27, c.f91091j1, 112, 5, -93, -118, -43, 121, -122, -88, 48, -58, 81, 75, BinaryMemcacheOpcodes.GATQ, -90, 39, -10, 53, -46, 110, 36, BinaryMemcacheOpcodes.DECREMENTQ, -126, 95, -38, -26, c.f91096o1, c.f91100s1, -17, HttpConstants.COMMA, -78, BinaryMemcacheOpcodes.TOUCH, -97, 93, 111, Byte.MIN_VALUE, 10, c.f91093l1, 68, -101, 108, -112, 11, 91, 51, 125, 90, 82, -13, 97, c.f91099r1, -9, -80, -42, 63, 124, 109, -19, 20, -32, -91, HttpConstants.EQUALS, 34, -77, -8, -119, -34, c.f91092k1, BinaryMemcacheOpcodes.PREPENDQ, -81, -70, -75, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE};

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f49793e = {82, 9, 106, -43, 48, 54, -91, 56, -65, pe.h.J, -93, -98, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -13, a.f91199i2, -5, 124, -29, 57, -126, -101, c.f91089h1, -1, -121, c.f91091j1, -114, 67, 68, -60, -34, -23, -53, a.f91202l2, 123, -108, c.f91090i1, -90, -62, 35, HttpConstants.EQUALS, -18, 76, -107, 11, 66, -6, -61, 78, 8, c.f91088g1, c.f91099r1, 102, 40, -39, 36, -78, 118, 91, c.f91100s1, 73, 109, -117, -47, c.f91083b1, c.f91093l1, -8, -10, 100, -122, a.f91198h2, -104, BinaryMemcacheOpcodes.DECREMENTQ, -44, c.f91098q1, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, BinaryMemcacheOpcodes.INCREMENTQ, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, u.f67656t, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, HttpConstants.COMMA, BinaryMemcacheOpcodes.GATQ, -113, -54, 63, BinaryMemcacheOpcodes.PREPEND, 2, -63, -81, -67, 3, 1, BinaryMemcacheOpcodes.REPLACEQ, -118, 107, HttpConstants.COLON, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, c.f91094m1, -106, -84, c.f91095n1, 34, -25, -83, 53, -123, -30, -7, 55, -24, BinaryMemcacheOpcodes.TOUCH, c.f91096o1, -33, 110, 71, -15, BinaryMemcacheOpcodes.PREPENDQ, c.f91092k1, BinaryMemcacheOpcodes.GAT, 41, -59, -119, 111, -73, 98, BinaryMemcacheOpcodes.APPEND, -86, BinaryMemcacheOpcodes.FLUSHQ, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, Byte.MIN_VALUE, -20, 95, 96, 81, n.f92537c, -87, BinaryMemcacheOpcodes.APPENDQ, -75, 74, 13, c.f91087f1, -27, 122, -97, -109, -55, -100, -17, c.f91097p1, -32, HttpConstants.SEMICOLON, 77, -82, c.f91085d1, -11, -80, -56, -21, -69, 60, -125, a.f91201k2, -103, 97, BinaryMemcacheOpcodes.QUITQ, c.f91086e1, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, BinaryMemcacheOpcodes.SASL_AUTH, 12, 125};

    /* renamed from: f  reason: collision with root package name */
    private static final byte[] f49794f = {48, a.f91198h2, -103, 27, -121, -71, BinaryMemcacheOpcodes.SASL_AUTH, 120, 80, 57, -37, -31, c.f91093l1, 9, 98, 60, 62, 126, 94, -114, -15, c.f91097p1, -52, -93, c.f91085d1, BinaryMemcacheOpcodes.GAT, -5, -74, -42, 32, -60, -115, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 101, -11, -119, -53, -99, 119, -58, 87, 67, 86, BinaryMemcacheOpcodes.QUITQ, -44, pe.h.J, BinaryMemcacheOpcodes.PREPENDQ, 77, -64, 99, 108, -29, -73, -56, 100, 106, a.f91201k2, -86, 56, -104, 12, -12, -101, -19, n.f92537c, 34, 118, -81, -35, HttpConstants.COLON, 11, 88, 103, -120, 6, -61, 53, 13, 1, -117, -116, -62, -26, 95, 2, 36, c.f91096o1, -109, 102, BinaryMemcacheOpcodes.GATQ, -27, -30, a.f91202l2, -40, 16, -50, 122, -24, 8, HttpConstants.COMMA, 18, -105, c.f91090i1, -85, -76, 39, 10, 35, -33, -17, -54, -39, -72, -6, -36, 49, 107, -47, -83, BinaryMemcacheOpcodes.APPENDQ, 73, -67, 81, -106, -18, -28, -88, 65, -38, -1, -51, 85, -122, 54, -66, 97, 82, -8, -69, BinaryMemcacheOpcodes.APPEND, -126, 72, 105, -102, -32, 71, -98, 92, 4, 75, c.f91091j1, BinaryMemcacheOpcodes.INCREMENTQ, 121, 38, -89, -34, 41, -82, -110, a.f91199i2, -124, -23, -46, -70, 93, -13, -59, -80, -65, c.f91098q1, HttpConstants.SEMICOLON, c.f91092k1, 68, 70, c.f91086e1, -4, -21, 111, -43, -10, 20, -2, 124, 112, 90, 125, -3, c.f91089h1, BinaryMemcacheOpcodes.FLUSHQ, -125, BinaryMemcacheOpcodes.DECREMENTQ, -91, -111, 31, 5, -107, c.f91095n1, -87, -63, 91, 74, -123, 109, BinaryMemcacheOpcodes.REPLACEQ, 7, 79, 78, 69, -78, BinaryMemcacheOpcodes.PREPEND, -55, BinaryMemcacheOpcodes.TOUCH, -90, u.f67656t, -20, c.f91094m1, -112, 123, -49, 89, -113, c.f91099r1, -7, c.f91087f1, -14, -79, 0, -108, 55, -97, -48, c.f91088g1, -100, 110, 40, 63, Byte.MIN_VALUE, -16, HttpConstants.EQUALS, -45, c.f91083b1, -118, -75, -25, 66, -77, -57, -22, -9, 76, 17, 51, 3, c.f91100s1, -84, 96};

    /* renamed from: g  reason: collision with root package name */
    protected static final int f49795g = 16;

    /* renamed from: a  reason: collision with root package name */
    private byte[][] f49796a;

    protected static void c(byte[] bArr) {
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        byte b12 = bArr[2];
        byte b13 = bArr[3];
        byte b14 = bArr[4];
        byte b15 = bArr[5];
        byte b16 = bArr[6];
        byte b17 = bArr[7];
        byte b18 = bArr[8];
        byte b19 = bArr[9];
        byte b20 = bArr[10];
        byte b21 = bArr[11];
        byte b22 = bArr[12];
        byte b23 = bArr[13];
        byte b24 = bArr[14];
        byte b25 = bArr[15];
        bArr[0] = (byte) ((((((b13 ^ b14) ^ b16) ^ b18) ^ b19) ^ b23) ^ b24);
        bArr[1] = (byte) ((((((b12 ^ b15) ^ b17) ^ b18) ^ b19) ^ b22) ^ b25);
        bArr[2] = (byte) ((((((b11 ^ b14) ^ b16) ^ b20) ^ b21) ^ b22) ^ b25);
        bArr[3] = (byte) ((((((b10 ^ b15) ^ b17) ^ b20) ^ b21) ^ b23) ^ b24);
        byte b26 = b10 ^ b12;
        bArr[4] = (byte) (((((b26 ^ b15) ^ b18) ^ b21) ^ b24) ^ b25);
        byte b27 = b11 ^ b13;
        bArr[5] = (byte) (((((b27 ^ b14) ^ b19) ^ b20) ^ b24) ^ b25);
        bArr[6] = (byte) (((((b26 ^ b17) ^ b19) ^ b20) ^ b22) ^ b23);
        bArr[7] = (byte) (((((b27 ^ b16) ^ b18) ^ b21) ^ b22) ^ b23);
        byte b28 = b10 ^ b11;
        bArr[8] = (byte) (((((b28 ^ b14) ^ b17) ^ b20) ^ b23) ^ b25);
        bArr[9] = (byte) (((((b28 ^ b15) ^ b16) ^ b21) ^ b22) ^ b24);
        byte b29 = b12 ^ b13;
        bArr[10] = (byte) (((((b29 ^ b15) ^ b16) ^ b18) ^ b23) ^ b25);
        bArr[11] = (byte) (((((b29 ^ b14) ^ b17) ^ b19) ^ b22) ^ b24);
        byte b30 = b11 ^ b12;
        bArr[12] = (byte) (((((b30 ^ b16) ^ b17) ^ b19) ^ b21) ^ b22);
        byte b31 = b10 ^ b13;
        bArr[13] = (byte) (((((b31 ^ b16) ^ b17) ^ b18) ^ b20) ^ b23);
        bArr[14] = (byte) (((((b31 ^ b14) ^ b15) ^ b19) ^ b21) ^ b24);
        bArr[15] = (byte) (((((b30 ^ b14) ^ b15) ^ b18) ^ b20) ^ b25);
    }

    protected static void e(byte[] bArr, byte[] bArr2) {
        p(bArr, bArr2);
        l(bArr);
        c(bArr);
    }

    protected static void f(byte[] bArr, byte[] bArr2) {
        p(bArr, bArr2);
        k(bArr);
        c(bArr);
    }

    protected static byte g(byte b10) {
        return f49791c[b10 & 255];
    }

    protected static byte h(byte b10) {
        return f49792d[b10 & 255];
    }

    protected static byte i(byte b10) {
        return f49793e[b10 & 255];
    }

    protected static byte j(byte b10) {
        return f49794f[b10 & 255];
    }

    protected static void k(byte[] bArr) {
        bArr[0] = g(bArr[0]);
        bArr[1] = h(bArr[1]);
        bArr[2] = i(bArr[2]);
        bArr[3] = j(bArr[3]);
        bArr[4] = g(bArr[4]);
        bArr[5] = h(bArr[5]);
        bArr[6] = i(bArr[6]);
        bArr[7] = j(bArr[7]);
        bArr[8] = g(bArr[8]);
        bArr[9] = h(bArr[9]);
        bArr[10] = i(bArr[10]);
        bArr[11] = j(bArr[11]);
        bArr[12] = g(bArr[12]);
        bArr[13] = h(bArr[13]);
        bArr[14] = i(bArr[14]);
        bArr[15] = j(bArr[15]);
    }

    protected static void l(byte[] bArr) {
        bArr[0] = i(bArr[0]);
        bArr[1] = j(bArr[1]);
        bArr[2] = g(bArr[2]);
        bArr[3] = h(bArr[3]);
        bArr[4] = i(bArr[4]);
        bArr[5] = j(bArr[5]);
        bArr[6] = g(bArr[6]);
        bArr[7] = h(bArr[7]);
        bArr[8] = i(bArr[8]);
        bArr[9] = j(bArr[9]);
        bArr[10] = g(bArr[10]);
        bArr[11] = h(bArr[11]);
        bArr[12] = i(bArr[12]);
        bArr[13] = j(bArr[13]);
        bArr[14] = g(bArr[14]);
        bArr[15] = h(bArr[15]);
    }

    protected static byte[][] m(boolean z10, byte[] bArr) {
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i10 = (length >>> 3) - 2;
        byte[][] bArr2 = f49790b;
        byte[] bArr3 = bArr2[i10];
        byte[] bArr4 = bArr2[(i10 + 1) % 3];
        byte[] bArr5 = bArr2[(i10 + 2) % 3];
        byte[] bArr6 = new byte[16];
        byte[] bArr7 = new byte[16];
        System.arraycopy(bArr, 0, bArr6, 0, 16);
        System.arraycopy(bArr, 16, bArr7, 0, length - 16);
        byte[] bArr8 = new byte[16];
        byte[] bArr9 = new byte[16];
        byte[] bArr10 = new byte[16];
        byte[] bArr11 = new byte[16];
        System.arraycopy(bArr6, 0, bArr8, 0, 16);
        System.arraycopy(bArr8, 0, bArr9, 0, 16);
        f(bArr9, bArr3);
        p(bArr9, bArr7);
        System.arraycopy(bArr9, 0, bArr10, 0, 16);
        e(bArr10, bArr4);
        p(bArr10, bArr8);
        System.arraycopy(bArr10, 0, bArr11, 0, 16);
        f(bArr11, bArr5);
        p(bArr11, bArr9);
        int i11 = (i10 * 2) + 12;
        int[] iArr = new int[2];
        iArr[1] = 16;
        iArr[0] = i11 + 1;
        byte[][] bArr12 = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        n(bArr12[0], bArr8, bArr9, 19);
        n(bArr12[1], bArr9, bArr10, 19);
        n(bArr12[2], bArr10, bArr11, 19);
        n(bArr12[3], bArr11, bArr8, 19);
        n(bArr12[4], bArr8, bArr9, 31);
        n(bArr12[5], bArr9, bArr10, 31);
        n(bArr12[6], bArr10, bArr11, 31);
        n(bArr12[7], bArr11, bArr8, 31);
        n(bArr12[8], bArr8, bArr9, 67);
        n(bArr12[9], bArr9, bArr10, 67);
        n(bArr12[10], bArr10, bArr11, 67);
        n(bArr12[11], bArr11, bArr8, 67);
        n(bArr12[12], bArr8, bArr9, 97);
        if (i11 > 12) {
            n(bArr12[13], bArr9, bArr10, 97);
            n(bArr12[14], bArr10, bArr11, 97);
            if (i11 > 14) {
                n(bArr12[15], bArr11, bArr8, 97);
                n(bArr12[16], bArr8, bArr9, 109);
            }
        }
        if (!z10) {
            o(bArr12);
            for (int i12 = 1; i12 < i11; i12++) {
                c(bArr12[i12]);
            }
        }
        return bArr12;
    }

    protected static void n(byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) {
        int i11 = i10 >>> 3;
        byte b10 = i10 & 7;
        int i12 = 8 - b10;
        byte b11 = bArr3[15 - i11] & 255;
        int i13 = 0;
        while (i13 < 16) {
            byte b12 = bArr3[(i13 - i11) & 15] & 255;
            bArr[i13] = (byte) (((b11 << i12) | (b12 >>> b10)) ^ (bArr2[i13] & 255));
            i13++;
            b11 = b12;
        }
    }

    protected static void o(byte[][] bArr) {
        int length = bArr.length;
        int i10 = length / 2;
        int i11 = length - 1;
        for (int i12 = 0; i12 < i10; i12++) {
            byte[] bArr2 = bArr[i12];
            int i13 = i11 - i12;
            bArr[i12] = bArr[i13];
            bArr[i13] = bArr2;
        }
    }

    protected static void p(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < 16; i10++) {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        if (kVar instanceof n1) {
            this.f49796a = m(z10, ((n1) kVar).a());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to ARIA init - " + kVar.getClass().getName());
    }

    public String b() {
        return "ARIA";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        if (this.f49796a == null) {
            throw new IllegalStateException("ARIA engine not initialised");
        } else if (i10 > bArr.length - 16) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 <= bArr2.length - 16) {
            byte[] bArr3 = new byte[16];
            System.arraycopy(bArr, i10, bArr3, 0, 16);
            int length = this.f49796a.length - 3;
            int i12 = 0;
            while (i12 < length) {
                int i13 = i12 + 1;
                f(bArr3, this.f49796a[i12]);
                e(bArr3, this.f49796a[i13]);
                i12 = i13 + 1;
            }
            int i14 = i12 + 1;
            f(bArr3, this.f49796a[i12]);
            p(bArr3, this.f49796a[i14]);
            l(bArr3);
            p(bArr3, this.f49796a[i14 + 1]);
            System.arraycopy(bArr3, 0, bArr2, i11, 16);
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
