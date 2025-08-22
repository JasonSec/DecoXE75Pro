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

public class b0 implements f {

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f49708g = {-4, -18, -35, 17, -49, 110, 49, BinaryMemcacheOpcodes.DECREMENTQ, -5, -60, -6, -38, 35, -59, 4, 77, -23, 119, -16, -37, -109, c.f91088g1, -103, -70, BinaryMemcacheOpcodes.QUITQ, 54, -15, -69, 20, -51, 95, -63, -7, BinaryMemcacheOpcodes.FLUSHQ, 101, 90, -30, 92, -17, BinaryMemcacheOpcodes.SASL_AUTH, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, BinaryMemcacheOpcodes.TOUCH, 60, 66, -117, 1, -114, 79, 5, -124, 2, -82, -29, 106, -113, c.f91097p1, 6, 11, -19, -104, n.f92537c, -44, -45, 31, -21, c.f91091j1, HttpConstants.COMMA, 81, -22, -56, 72, -85, -14, c.f91085d1, a.f91198h2, c.f91100s1, -3, HttpConstants.COLON, -50, -52, -75, 112, BinaryMemcacheOpcodes.APPEND, 86, 8, 12, 118, 18, -65, c.f91093l1, BinaryMemcacheOpcodes.REPLACEQ, 71, -100, -73, 93, -121, BinaryMemcacheOpcodes.INCREMENTQ, c.f91099r1, -106, 41, 16, 123, -102, -57, -13, -111, 120, 111, -99, -98, -78, -79, c.f91090i1, c.f91096o1, BinaryMemcacheOpcodes.APPENDQ, HttpConstants.EQUALS, -1, 53, -118, 126, 109, a.f91202l2, -58, Byte.MIN_VALUE, -61, -67, 13, 87, -33, -11, 36, -87, 62, -88, 67, -55, a.f91199i2, 121, -42, -10, 124, 34, -71, 3, -32, BinaryMemcacheOpcodes.PREPEND, -20, -34, 122, -108, -80, u.f67656t, -36, -24, 40, 80, 78, 51, 10, 74, -89, -105, 96, c.f91094m1, BinaryMemcacheOpcodes.GATQ, 0, 98, 68, BinaryMemcacheOpcodes.PREPENDQ, -72, 56, -126, 100, -97, 38, 65, -83, 69, 70, -110, 39, 94, 85, c.f91089h1, -116, -93, -91, 125, 105, -43, -107, HttpConstants.SEMICOLON, 7, 88, -77, h.J, -122, -84, BinaryMemcacheOpcodes.GAT, -9, 48, 55, 107, -28, -120, -39, -25, -119, -31, 27, -125, 73, 76, 63, -8, -2, -115, a.f91201k2, -86, -112, -54, -40, -123, 97, 32, c.f91092k1, 103, c.f91098q1, c.f91087f1, c.f91086e1, 9, 91, -53, -101, c.f91083b1, -48, -66, -27, 108, 82, 89, -90, c.f91095n1, -46, -26, -12, -76, -64, -47, 102, -81, -62, 57, 75, 99, -74};

    /* renamed from: h  reason: collision with root package name */
    private static final byte[] f49709h = {-91, c.f91087f1, c.f91090i1, -113, BinaryMemcacheOpcodes.APPEND, 48, 56, -64, a.f91202l2, -26, -98, 57, 85, 126, 82, -111, 100, 3, 87, 90, BinaryMemcacheOpcodes.TOUCH, 96, 7, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.SASL_AUTH, c.f91093l1, -88, -47, 41, -58, c.f91098q1, 63, -32, 39, -115, 12, -126, -22, -82, -76, -102, 99, 73, -27, 66, -28, BinaryMemcacheOpcodes.INCREMENTQ, -73, -56, 6, 112, -99, 65, c.f91096o1, BinaryMemcacheOpcodes.APPENDQ, -55, -86, -4, 77, -65, c.f91085d1, c.f91094m1, -124, -43, -61, -81, c.f91086e1, -122, -89, -79, -78, 91, 70, -45, -97, -3, -44, BinaryMemcacheOpcodes.PREPEND, -100, c.f91089h1, -101, 67, -17, -39, 121, -74, a.f91201k2, n.f92537c, -63, -16, 35, -25, c.f91083b1, 94, -75, BinaryMemcacheOpcodes.GATQ, c.f91100s1, -33, -90, -2, -84, 34, -7, -30, 74, u.f67656t, 53, -54, -18, 120, 5, 107, 81, -31, 89, -93, -14, c.f91092k1, 86, 17, 106, -119, -108, 101, -116, -69, 119, 60, 123, 40, -85, -46, 49, -34, -60, 95, -52, -49, 118, HttpConstants.COMMA, -72, -40, c.f91088g1, 54, -37, 105, -77, 20, -107, -66, 98, c.f91099r1, HttpConstants.SEMICOLON, BinaryMemcacheOpcodes.DECREMENTQ, 102, -23, 92, 108, 109, -83, 55, 97, 75, -71, -29, -70, -15, c.f91097p1, -123, -125, -38, 71, -59, -80, 51, -6, -106, 111, 110, -62, -10, 80, -1, 93, -87, -114, BinaryMemcacheOpcodes.QUITQ, 27, -105, 125, -20, 88, -9, 31, -5, 124, 9, 13, 122, 103, 69, -121, -36, -24, 79, BinaryMemcacheOpcodes.GAT, 78, 4, -21, -8, -13, 62, HttpConstants.EQUALS, -67, -118, -120, -35, -51, 11, BinaryMemcacheOpcodes.REPLACEQ, -104, 2, -109, Byte.MIN_VALUE, -112, -48, 36, c.f91091j1, -53, -19, -12, -50, -103, 16, 68, h.J, -110, HttpConstants.COLON, 1, 38, 18, BinaryMemcacheOpcodes.PREPENDQ, 72, a.f91198h2, -11, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -117, -57, -42, 32, 10, 8, 0, 76, a.f91199i2, c.f91095n1};

    /* renamed from: i  reason: collision with root package name */
    protected static final int f49710i = 16;

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f49711a = {-108, 32, -123, 16, -62, -64, 1, -5, 1, -64, -62, 16, -123, 32, -108, 1};

    /* renamed from: b  reason: collision with root package name */
    private int f49712b = 32;

    /* renamed from: c  reason: collision with root package name */
    private int f49713c = (32 / 2);

    /* renamed from: d  reason: collision with root package name */
    private byte[][] f49714d = null;

    /* renamed from: e  reason: collision with root package name */
    private boolean f49715e;

    /* renamed from: f  reason: collision with root package name */
    private byte[][] f49716f = n();

    private void c(byte[] bArr, int i10) {
        org.bouncycastle.util.a.n(bArr);
        bArr[15] = (byte) i10;
        g(bArr);
    }

    private void e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] h10 = h(bArr, bArr2);
        k(h10, bArr3);
        System.arraycopy(bArr2, 0, bArr3, 0, this.f49713c);
        System.arraycopy(h10, 0, bArr2, 0, this.f49713c);
    }

    private void f(byte[] bArr, int i10, byte[] bArr2, int i11) {
        byte[][] bArr3;
        byte[] bArr4 = new byte[16];
        System.arraycopy(bArr, i10, bArr4, 0, 16);
        int i12 = 9;
        if (this.f49715e) {
            for (int i13 = 0; i13 < 9; i13++) {
                bArr4 = org.bouncycastle.util.a.P(h(this.f49714d[i13], bArr4), 16);
            }
            k(bArr4, this.f49714d[9]);
        } else {
            while (true) {
                bArr3 = this.f49714d;
                if (i12 <= 0) {
                    break;
                }
                bArr4 = org.bouncycastle.util.a.P(l(bArr3[i12], bArr4), 16);
                i12--;
            }
            k(bArr4, bArr3[0]);
        }
        System.arraycopy(bArr4, 0, bArr2, i11, 16);
    }

    private void g(byte[] bArr) {
        for (int i10 = 0; i10 < 16; i10++) {
            i(bArr);
        }
    }

    private byte[] h(byte[] bArr, byte[] bArr2) {
        byte[] P = org.bouncycastle.util.a.P(bArr, bArr.length);
        k(P, bArr2);
        j(P);
        g(P);
        return P;
    }

    private void i(byte[] bArr) {
        byte s10 = s(bArr);
        System.arraycopy(bArr, 0, bArr, 1, 15);
        bArr[0] = s10;
    }

    private void j(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = f49708g[t(bArr[i10])];
        }
    }

    private void k(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
    }

    private byte[] l(byte[] bArr, byte[] bArr2) {
        byte[] P = org.bouncycastle.util.a.P(bArr, bArr.length);
        k(P, bArr2);
        o(P);
        q(P);
        return P;
    }

    private void m(byte[] bArr) {
        int i10;
        if (bArr.length == this.f49712b) {
            this.f49714d = new byte[10][];
            for (int i11 = 0; i11 < 10; i11++) {
                this.f49714d[i11] = new byte[this.f49713c];
            }
            int i12 = this.f49713c;
            byte[] bArr2 = new byte[i12];
            byte[] bArr3 = new byte[i12];
            int i13 = 0;
            while (true) {
                i10 = this.f49713c;
                if (i13 >= i10) {
                    break;
                }
                byte[][] bArr4 = this.f49714d;
                byte[] bArr5 = bArr4[0];
                byte b10 = bArr[i13];
                bArr2[i13] = b10;
                bArr5[i13] = b10;
                byte[] bArr6 = bArr4[1];
                byte b11 = bArr[i10 + i13];
                bArr3[i13] = b11;
                bArr6[i13] = b11;
                i13++;
            }
            byte[] bArr7 = new byte[i10];
            for (int i14 = 1; i14 < 5; i14++) {
                for (int i15 = 1; i15 <= 8; i15++) {
                    c(bArr7, ((i14 - 1) * 8) + i15);
                    e(bArr7, bArr2, bArr3);
                }
                int i16 = i14 * 2;
                System.arraycopy(bArr2, 0, this.f49714d[i16], 0, this.f49713c);
                System.arraycopy(bArr3, 0, this.f49714d[i16 + 1], 0, this.f49713c);
            }
            return;
        }
        throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
    }

    private static byte[][] n() {
        byte[][] bArr = new byte[256][];
        for (int i10 = 0; i10 < 256; i10++) {
            bArr[i10] = new byte[256];
            for (int i11 = 0; i11 < 256; i11++) {
                bArr[i10][i11] = r((byte) i10, (byte) i11);
            }
        }
        return bArr;
    }

    private void o(byte[] bArr) {
        for (int i10 = 0; i10 < 16; i10++) {
            p(bArr);
        }
    }

    private void p(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 1, bArr2, 0, 15);
        bArr2[15] = bArr[0];
        byte s10 = s(bArr2);
        System.arraycopy(bArr, 1, bArr, 0, 15);
        bArr[15] = s10;
    }

    private void q(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr[i10] = f49709h[t(bArr[i10])];
        }
    }

    private static byte r(byte b10, byte b11) {
        byte b12 = 0;
        for (byte b13 = 0; b13 < 8 && b10 != 0 && b11 != 0; b13 = (byte) (b13 + 1)) {
            if ((b11 & 1) != 0) {
                b12 = (byte) (b12 ^ b10);
            }
            byte b14 = (byte) (b10 & 128);
            b10 = (byte) (b10 << 1);
            if (b14 != 0) {
                b10 = (byte) (b10 ^ 195);
            }
            b11 = (byte) (b11 >> 1);
        }
        return b12;
    }

    private byte s(byte[] bArr) {
        byte b10 = bArr[15];
        for (int i10 = 14; i10 >= 0; i10--) {
            b10 = (byte) (b10 ^ this.f49716f[t(bArr[i10])][t(this.f49711a[i10])]);
        }
        return b10;
    }

    private int t(byte b10) {
        return b10 & 255;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        if (kVar instanceof n1) {
            this.f49715e = z10;
            m(((n1) kVar).a());
        } else if (kVar != null) {
            throw new IllegalArgumentException("invalid parameter passed to GOST3412_2015 init - " + kVar.getClass().getName());
        }
    }

    public String b() {
        return "GOST3412_2015";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        if (this.f49714d == null) {
            throw new IllegalStateException("GOST3412_2015 engine not initialised");
        } else if (i10 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 16 <= bArr2.length) {
            f(bArr, i10, bArr2, i11);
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
