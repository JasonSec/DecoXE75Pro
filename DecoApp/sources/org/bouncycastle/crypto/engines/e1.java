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
import org.bouncycastle.util.o;
import pe.h;

public class e1 implements f {

    /* renamed from: c  reason: collision with root package name */
    private static final int f49784c = 16;

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f49785d = {-42, -112, -23, -2, -52, -31, HttpConstants.EQUALS, -73, BinaryMemcacheOpcodes.DECREMENTQ, -74, 20, -62, 40, -5, HttpConstants.COMMA, 5, c.f91086e1, 103, -102, 118, c.f91085d1, -66, 4, -61, -86, 68, BinaryMemcacheOpcodes.REPLACEQ, 38, 73, -122, 6, -103, -100, 66, 80, -12, -111, -17, -104, 122, 51, a.f91202l2, 11, 67, -19, -49, -84, 98, -28, -77, BinaryMemcacheOpcodes.TOUCH, -87, -55, 8, -24, -107, Byte.MIN_VALUE, -33, -108, -6, c.f91096o1, -113, 63, -90, 71, 7, -89, -4, -13, c.f91094m1, BinaryMemcacheOpcodes.QUITQ, -70, -125, 89, 60, BinaryMemcacheOpcodes.APPENDQ, -26, -123, 79, -88, a.f91198h2, 107, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -78, c.f91092k1, 100, -38, -117, -8, -21, BinaryMemcacheOpcodes.PREPEND, 75, 112, 86, -99, 53, BinaryMemcacheOpcodes.GATQ, 36, BinaryMemcacheOpcodes.APPEND, 94, 99, 88, -47, c.f91100s1, c.f91083b1, 34, 124, HttpConstants.SEMICOLON, 1, BinaryMemcacheOpcodes.SASL_AUTH, 120, -121, -44, 0, 70, 87, -97, -45, 39, 82, 76, 54, 2, -25, c.f91097p1, -60, -56, -98, -22, -65, -118, -46, h.J, -57, 56, -75, -93, -9, -14, -50, -7, 97, BinaryMemcacheOpcodes.INCREMENTQ, c.f91099r1, -32, -82, 93, c.f91098q1, -101, c.f91091j1, BinaryMemcacheOpcodes.PREPENDQ, 85, -83, -109, c.f91090i1, 48, -11, -116, -79, -29, BinaryMemcacheOpcodes.GAT, -10, -30, c.f91088g1, -126, 102, -54, 96, -64, 41, 35, -85, 13, a.f91201k2, 78, 111, -43, -37, 55, 69, -34, -3, -114, c.f91089h1, 3, -1, 106, c.f91093l1, 109, 108, 91, 81, -115, 27, -81, -110, -69, -35, u.f67656t, n.f92537c, 17, -39, 92, 65, 31, 16, 90, -40, 10, -63, 49, -120, -91, -51, 123, -67, c.f91087f1, c.f91095n1, -48, 18, -72, -27, -76, -80, -119, 105, -105, 74, 12, -106, 119, 126, 101, -71, -15, 9, -59, 110, -58, -124, BinaryMemcacheOpcodes.FLUSHQ, -16, 125, -20, HttpConstants.COLON, -36, 77, 32, 121, -18, 95, 62, a.f91199i2, -53, 57, 72};

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f49786e = {462357, 472066609, 943670861, 1415275113, 1886879365, -1936483679, -1464879427, -993275175, -521670923, -66909679, 404694573, 876298825, 1347903077, 1819507329, -2003855715, -1532251463, -1060647211, -589042959, -117504499, 337322537, 808926789, 1280531041, 1752135293, -2071227751, -1599623499, -1128019247, -656414995, -184876535, 269950501, 741554753, 1213159005, 1684763257};

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f49787f = {-1548633402, 1453994832, 1736282519, -1301273892};

    /* renamed from: a  reason: collision with root package name */
    private final int[] f49788a = new int[4];

    /* renamed from: b  reason: collision with root package name */
    private int[] f49789b;

    private int c(int[] iArr, int i10) {
        return j((iArr[3] ^ (iArr[1] ^ iArr[2])) ^ i10) ^ iArr[0];
    }

    private int e(int[] iArr, int i10) {
        return j((iArr[0] ^ (iArr[2] ^ iArr[3])) ^ i10) ^ iArr[1];
    }

    private int f(int[] iArr, int i10) {
        return j((iArr[1] ^ (iArr[3] ^ iArr[0])) ^ i10) ^ iArr[2];
    }

    private int g(int[] iArr, int i10) {
        return j((iArr[2] ^ (iArr[0] ^ iArr[1])) ^ i10) ^ iArr[3];
    }

    private int h(int i10) {
        return m(i10, 24) ^ (((m(i10, 2) ^ i10) ^ m(i10, 10)) ^ m(i10, 18));
    }

    private int i(int i10) {
        return m(i10, 23) ^ (m(i10, 13) ^ i10);
    }

    private int j(int i10) {
        return h(n(i10));
    }

    private int k(int i10) {
        return i(n(i10));
    }

    private int[] l(boolean z10, byte[] bArr) {
        int[] iArr = new int[32];
        int a10 = o.a(bArr, 12);
        int[] iArr2 = {o.a(bArr, 0), o.a(bArr, 4), o.a(bArr, 8), a10};
        int i10 = iArr2[0];
        int[] iArr3 = f49787f;
        int i11 = i10 ^ iArr3[0];
        int i12 = iArr2[1] ^ iArr3[1];
        int i13 = iArr2[2] ^ iArr3[2];
        int i14 = a10 ^ iArr3[3];
        int[] iArr4 = {i11, i12, i13, i14};
        if (z10) {
            int i15 = (i12 ^ i13) ^ i14;
            int[] iArr5 = f49786e;
            int k10 = k(i15 ^ iArr5[0]) ^ i11;
            iArr[0] = k10;
            int k11 = k((k10 ^ (iArr4[2] ^ iArr4[3])) ^ iArr5[1]) ^ iArr4[1];
            iArr[1] = k11;
            int k12 = k((k11 ^ (iArr4[3] ^ iArr[0])) ^ iArr5[2]) ^ iArr4[2];
            iArr[2] = k12;
            iArr[3] = k((k12 ^ (iArr[0] ^ iArr[1])) ^ iArr5[3]) ^ iArr4[3];
            for (int i16 = 4; i16 < 32; i16++) {
                iArr[i16] = iArr[i16 - 4] ^ k(((iArr[i16 - 3] ^ iArr[i16 - 2]) ^ iArr[i16 - 1]) ^ f49786e[i16]);
            }
        } else {
            int i17 = (i12 ^ i13) ^ i14;
            int[] iArr6 = f49786e;
            int k13 = k(i17 ^ iArr6[0]) ^ i11;
            iArr[31] = k13;
            int k14 = k((k13 ^ (iArr4[2] ^ iArr4[3])) ^ iArr6[1]) ^ iArr4[1];
            iArr[30] = k14;
            int k15 = k((k14 ^ (iArr4[3] ^ iArr[31])) ^ iArr6[2]) ^ iArr4[2];
            iArr[29] = k15;
            iArr[28] = k((k15 ^ (iArr[31] ^ iArr[30])) ^ iArr6[3]) ^ iArr4[3];
            for (int i18 = 27; i18 >= 0; i18--) {
                iArr[i18] = iArr[i18 + 4] ^ k(((iArr[i18 + 3] ^ iArr[i18 + 2]) ^ iArr[i18 + 1]) ^ f49786e[31 - i18]);
            }
        }
        return iArr;
    }

    private int m(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    private int n(int i10) {
        byte[] bArr = f49785d;
        return (bArr[i10 & 255] & 255) | ((bArr[(i10 >> 24) & 255] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[(i10 >> 16) & 255] & 255) << 16) | ((bArr[(i10 >> 8) & 255] & 255) << 8);
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        if (kVar instanceof n1) {
            byte[] a10 = ((n1) kVar).a();
            if (a10.length == 16) {
                this.f49789b = l(z10, a10);
                return;
            }
            throw new IllegalArgumentException("SM4 requires a 128 bit key");
        }
        throw new IllegalArgumentException("invalid parameter passed to SM4 init - " + kVar.getClass().getName());
    }

    public String b() {
        return "SM4";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        if (this.f49789b == null) {
            throw new IllegalStateException("SM4 not initialised");
        } else if (i10 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 16 <= bArr2.length) {
            this.f49788a[0] = o.a(bArr, i10);
            this.f49788a[1] = o.a(bArr, i10 + 4);
            this.f49788a[2] = o.a(bArr, i10 + 8);
            this.f49788a[3] = o.a(bArr, i10 + 12);
            for (int i12 = 0; i12 < 32; i12 += 4) {
                int[] iArr = this.f49788a;
                iArr[0] = c(iArr, this.f49789b[i12]);
                int[] iArr2 = this.f49788a;
                iArr2[1] = e(iArr2, this.f49789b[i12 + 1]);
                int[] iArr3 = this.f49788a;
                iArr3[2] = f(iArr3, this.f49789b[i12 + 2]);
                int[] iArr4 = this.f49788a;
                iArr4[3] = g(iArr4, this.f49789b[i12 + 3]);
            }
            o.h(this.f49788a[3], bArr2, i11);
            o.h(this.f49788a[2], bArr2, i11 + 4);
            o.h(this.f49788a[1], bArr2, i11 + 8);
            o.h(this.f49788a[0], bArr2, i11 + 12);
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
