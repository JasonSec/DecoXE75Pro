package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;
import kotlin.z0;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.k0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.signers.u;
import org.bouncycastle.util.m;
import pe.h;

public class s1 implements k0, m {

    /* renamed from: h  reason: collision with root package name */
    private static final byte[] f50169h = {62, c.f91093l1, 91, 71, -54, -32, 0, 51, 4, -47, a.f91202l2, -104, 9, -71, 109, -53, 123, 27, -7, c.f91090i1, -81, -99, 106, -91, -72, c.f91087f1, -4, BinaryMemcacheOpcodes.GAT, 8, a.f91201k2, 3, -112, 77, 78, -124, -103, -28, -50, -39, -111, -35, -74, -123, 72, -117, 41, 110, -84, -51, -63, -8, BinaryMemcacheOpcodes.GATQ, c.f91094m1, 67, 105, -58, -75, -67, -3, 57, 99, 32, -44, 56, 118, 125, -78, -89, -49, -19, 87, -59, -13, HttpConstants.COMMA, -69, 20, BinaryMemcacheOpcodes.SASL_AUTH, 6, 85, -101, -29, -17, 94, 49, 79, n.f92537c, 90, c.f91098q1, 13, -126, 81, 73, 95, -70, 88, BinaryMemcacheOpcodes.TOUCH, 74, BinaryMemcacheOpcodes.DECREMENTQ, -43, BinaryMemcacheOpcodes.QUITQ, -88, -110, 36, 31, -116, -1, -40, -82, c.f91088g1, 1, -45, -83, HttpConstants.SEMICOLON, 75, -38, 70, -21, -55, -34, -102, -113, -121, a.f91199i2, HttpConstants.COLON, Byte.MIN_VALUE, 111, c.f91089h1, -56, -79, -76, 55, -9, 10, 34, BinaryMemcacheOpcodes.REPLACEQ, 40, 124, -52, 60, -119, -57, -61, -106, 86, 7, -65, 126, -16, 11, c.f91086e1, -105, 82, 53, 65, 121, 97, -90, 76, 16, -2, u.f67656t, 38, -107, -120, -118, -80, -93, -5, -64, BinaryMemcacheOpcodes.FLUSHQ, -108, -14, -31, -27, -23, 93, -48, -36, 17, 102, 100, 92, -20, 89, 66, c.f91096o1, 18, -11, c.f91095n1, -100, -86, 35, BinaryMemcacheOpcodes.APPEND, -122, -85, -66, c.f91085d1, 2, -25, 103, -26, 68, c.f91100s1, 108, -62, -109, -97, -15, -10, -6, 54, -46, 80, a.f91198h2, -98, 98, c.f91092k1, BinaryMemcacheOpcodes.INCREMENTQ, HttpConstants.EQUALS, -42, h.J, -60, -30, BinaryMemcacheOpcodes.PREPEND, -114, -125, 119, 107, c.f91083b1, 5, 63, 12, 48, -22, 112, -73, c.f91099r1, -24, -87, 101, -115, 39, BinaryMemcacheOpcodes.PREPENDQ, -37, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -77, c.f91097p1, -12, 69, 122, BinaryMemcacheOpcodes.APPENDQ, -33, -18, 120, c.f91091j1, 96};

    /* renamed from: i  reason: collision with root package name */
    private static final byte[] f50170i = {85, -62, 99, c.f91092k1, HttpConstants.SEMICOLON, -56, 71, -122, -97, 60, -38, 91, 41, -86, -3, 119, -116, -59, -108, 12, -90, BinaryMemcacheOpcodes.PREPENDQ, BinaryMemcacheOpcodes.REPLACEQ, 0, -29, -88, BinaryMemcacheOpcodes.DECREMENTQ, c.f91093l1, h.J, -7, -8, 66, 68, 38, a.f91198h2, -106, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -39, 69, 62, 16, 118, -58, -89, -117, 57, 67, -31, HttpConstants.COLON, -75, 86, c.f91085d1, -64, 109, -77, 5, 34, 102, -65, -36, 11, -6, 98, 72, -35, 32, 17, 6, 54, -55, -63, -49, -10, 39, 82, -69, 105, -11, -44, -121, n.f92537c, -124, 76, -46, -100, 87, c.f91098q1, u.f67656t, 79, -102, -33, -2, -42, -115, 122, -21, c.f91086e1, a.f91201k2, -40, 92, c.f91099r1, 20, BinaryMemcacheOpcodes.QUITQ, -5, 35, -43, 125, 48, 103, c.f91094m1, 8, 9, -18, -73, 112, 63, 97, -78, BinaryMemcacheOpcodes.APPENDQ, -114, 78, -27, 75, -109, -113, 93, -37, -87, -83, -15, -82, c.f91088g1, -53, 13, -4, -12, c.f91087f1, 70, 110, BinaryMemcacheOpcodes.GAT, -105, -24, -47, -23, 77, 55, -91, c.f91096o1, 94, -125, -98, -85, -126, -99, -71, BinaryMemcacheOpcodes.TOUCH, -32, -51, 73, -119, 1, -74, -67, 88, 36, c.f91100s1, 95, 56, 120, -103, BinaryMemcacheOpcodes.INCREMENTQ, -112, 80, -72, -107, -28, -48, -111, -57, -50, -19, BinaryMemcacheOpcodes.PREPEND, -76, 111, c.f91097p1, -52, -16, 2, 74, 121, -61, -34, -93, -17, -22, 81, -26, 107, BinaryMemcacheOpcodes.FLUSHQ, -20, 27, HttpConstants.COMMA, Byte.MIN_VALUE, -9, c.f91095n1, -25, -1, BinaryMemcacheOpcodes.SASL_AUTH, 90, 106, a.f91202l2, BinaryMemcacheOpcodes.GATQ, 65, 49, -110, 53, -60, 51, 7, 10, -70, 126, BinaryMemcacheOpcodes.APPEND, c.f91091j1, -120, -79, -104, 124, -13, HttpConstants.EQUALS, 96, 108, 123, -54, -45, 31, c.f91090i1, 101, 4, 40, 100, -66, -123, -101, c.f91089h1, 89, -118, a.f91199i2, -80, c.f91083b1, -84, -81, 18, 3, -30, -14};

    /* renamed from: j  reason: collision with root package name */
    private static final short[] f50171j = {17623, 9916, 25195, 4958, 22409, 13794, 28981, 2479, 19832, 12051, 27588, 6897, 24102, 15437, 30874, 18348};

    /* renamed from: a  reason: collision with root package name */
    private final int[] f50172a = new int[16];

    /* renamed from: b  reason: collision with root package name */
    private final int[] f50173b = new int[2];

    /* renamed from: c  reason: collision with root package name */
    private final int[] f50174c = new int[4];

    /* renamed from: d  reason: collision with root package name */
    private int f50175d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f50176e = new byte[4];

    /* renamed from: f  reason: collision with root package name */
    private int f50177f;

    /* renamed from: g  reason: collision with root package name */
    private s1 f50178g;

    protected s1() {
    }

    protected s1(s1 s1Var) {
        i(s1Var);
    }

    private int f(int i10, int i11) {
        int i12 = i10 + i11;
        return (Integer.MAX_VALUE & i12) + (i12 >>> 31);
    }

    private void g() {
        int[] iArr = this.f50174c;
        int[] iArr2 = this.f50172a;
        iArr[0] = ((iArr2[15] & 2147450880) << 1) | (iArr2[14] & 65535);
        iArr[1] = ((iArr2[11] & 65535) << 16) | (iArr2[9] >>> 15);
        iArr[2] = ((iArr2[7] & 65535) << 16) | (iArr2[5] >>> 15);
        iArr[3] = (iArr2[0] >>> 15) | ((iArr2[2] & 65535) << 16);
    }

    private static int j(int i10) {
        return q(i10, 24) ^ (((q(i10, 2) ^ i10) ^ q(i10, 10)) ^ q(i10, 18));
    }

    private static int k(int i10) {
        return q(i10, 30) ^ (((q(i10, 8) ^ i10) ^ q(i10, 14)) ^ q(i10, 22));
    }

    private void l(int i10) {
        int i11 = this.f50172a[0];
        int f10 = f(f(f(f(f(f(i11, p(i11, 8)), p(this.f50172a[4], 20)), p(this.f50172a[10], 21)), p(this.f50172a[13], 17)), p(this.f50172a[15], 15)), i10);
        int[] iArr = this.f50172a;
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = iArr[4];
        iArr[4] = iArr[5];
        iArr[5] = iArr[6];
        iArr[6] = iArr[7];
        iArr[7] = iArr[8];
        iArr[8] = iArr[9];
        iArr[9] = iArr[10];
        iArr[10] = iArr[11];
        iArr[11] = iArr[12];
        iArr[12] = iArr[13];
        iArr[13] = iArr[14];
        iArr[14] = iArr[15];
        iArr[15] = f10;
    }

    private void m() {
        int i10 = this.f50172a[0];
        int f10 = f(f(f(f(f(i10, p(i10, 8)), p(this.f50172a[4], 20)), p(this.f50172a[10], 21)), p(this.f50172a[13], 17)), p(this.f50172a[15], 15));
        int[] iArr = this.f50172a;
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = iArr[4];
        iArr[4] = iArr[5];
        iArr[5] = iArr[6];
        iArr[6] = iArr[7];
        iArr[7] = iArr[8];
        iArr[8] = iArr[9];
        iArr[9] = iArr[10];
        iArr[10] = iArr[11];
        iArr[11] = iArr[12];
        iArr[12] = iArr[13];
        iArr[13] = iArr[14];
        iArr[14] = iArr[15];
        iArr[15] = f10;
    }

    private static int n(byte b10, short s10, byte b11) {
        return ((b10 & 255) << BinaryMemcacheOpcodes.QUITQ) | ((s10 & z0.f92958d) << 8) | (b11 & 255);
    }

    private static int o(byte b10, byte b11, byte b12, byte b13) {
        return ((b10 & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((b11 & 255) << 16) | ((b12 & 255) << 8) | (b13 & 255);
    }

    private static int p(int i10, int i11) {
        return ((i10 >>> (31 - i11)) | (i10 << i11)) & Integer.MAX_VALUE;
    }

    static int q(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    public static void r(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >> 24);
        bArr[i11 + 1] = (byte) (i10 >> 16);
        bArr[i11 + 2] = (byte) (i10 >> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    private void t() {
        r(u(), this.f50176e, 0);
    }

    private void v(byte[] bArr, byte[] bArr2) {
        w(this.f50172a, bArr, bArr2);
        int[] iArr = this.f50173b;
        iArr[0] = 0;
        iArr[1] = 0;
        int i10 = 32;
        while (true) {
            g();
            if (i10 > 0) {
                l(h() >>> 1);
                i10--;
            } else {
                h();
                m();
                return;
            }
        }
    }

    public void a(boolean z10, k kVar) {
        byte[] bArr;
        byte[] bArr2 = null;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            bArr = v1Var.a();
            kVar = v1Var.b();
        } else {
            bArr = null;
        }
        if (kVar instanceof n1) {
            bArr2 = ((n1) kVar).a();
        }
        this.f50175d = 0;
        this.f50177f = 0;
        v(bArr2, bArr);
        this.f50178g = (s1) copy();
    }

    public String b() {
        return "Zuc-128";
    }

    public int c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (this.f50178g == null) {
            throw new IllegalStateException(b() + " not initialised");
        } else if (i10 + i11 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i12 + i11 <= bArr2.length) {
            for (int i13 = 0; i13 < i11; i13++) {
                bArr2[i13 + i12] = e(bArr[i13 + i10]);
            }
            return i11;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public m copy() {
        return new s1(this);
    }

    public byte e(byte b10) {
        if (this.f50175d == 0) {
            t();
        }
        byte[] bArr = this.f50176e;
        int i10 = this.f50175d;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        this.f50175d = (i10 + 1) % 4;
        return b11;
    }

    /* access modifiers changed from: package-private */
    public int h() {
        int[] iArr = this.f50174c;
        int i10 = iArr[0];
        int[] iArr2 = this.f50173b;
        int i11 = iArr2[0];
        int i12 = iArr2[1];
        int i13 = (i10 ^ i11) + i12;
        int i14 = i11 + iArr[1];
        int i15 = iArr[2] ^ i12;
        int j10 = j((i14 << 16) | (i15 >>> 16));
        int k10 = k((i15 << 16) | (i14 >>> 16));
        int[] iArr3 = this.f50173b;
        byte[] bArr = f50169h;
        byte b10 = bArr[j10 >>> 24];
        byte[] bArr2 = f50170i;
        iArr3[0] = o(b10, bArr2[(j10 >>> 16) & 255], bArr[(j10 >>> 8) & 255], bArr2[j10 & 255]);
        this.f50173b[1] = o(bArr[k10 >>> 24], bArr2[(k10 >>> 16) & 255], bArr[(k10 >>> 8) & 255], bArr2[k10 & 255]);
        return i13;
    }

    public void i(m mVar) {
        s1 s1Var = (s1) mVar;
        int[] iArr = s1Var.f50172a;
        int[] iArr2 = this.f50172a;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = s1Var.f50173b;
        int[] iArr4 = this.f50173b;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        int[] iArr5 = s1Var.f50174c;
        int[] iArr6 = this.f50174c;
        System.arraycopy(iArr5, 0, iArr6, 0, iArr6.length);
        byte[] bArr = s1Var.f50176e;
        byte[] bArr2 = this.f50176e;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f50175d = s1Var.f50175d;
        this.f50177f = s1Var.f50177f;
        this.f50178g = s1Var;
    }

    public void reset() {
        s1 s1Var = this.f50178g;
        if (s1Var != null) {
            i(s1Var);
        }
    }

    /* access modifiers changed from: protected */
    public int s() {
        return 2047;
    }

    /* access modifiers changed from: protected */
    public int u() {
        int i10 = this.f50177f;
        this.f50177f = i10 + 1;
        if (i10 < s()) {
            g();
            int h10 = h() ^ this.f50174c[3];
            m();
            return h10;
        }
        throw new IllegalStateException("Too much data processed by singleKey/IV");
    }

    /* access modifiers changed from: protected */
    public void w(int[] iArr, byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 16) {
            throw new IllegalArgumentException("A key of 16 bytes is needed");
        } else if (bArr2 == null || bArr2.length != 16) {
            throw new IllegalArgumentException("An IV of 16 bytes is needed");
        } else {
            int[] iArr2 = this.f50172a;
            byte b10 = bArr[0];
            short[] sArr = f50171j;
            iArr2[0] = n(b10, sArr[0], bArr2[0]);
            this.f50172a[1] = n(bArr[1], sArr[1], bArr2[1]);
            this.f50172a[2] = n(bArr[2], sArr[2], bArr2[2]);
            this.f50172a[3] = n(bArr[3], sArr[3], bArr2[3]);
            this.f50172a[4] = n(bArr[4], sArr[4], bArr2[4]);
            this.f50172a[5] = n(bArr[5], sArr[5], bArr2[5]);
            this.f50172a[6] = n(bArr[6], sArr[6], bArr2[6]);
            this.f50172a[7] = n(bArr[7], sArr[7], bArr2[7]);
            this.f50172a[8] = n(bArr[8], sArr[8], bArr2[8]);
            this.f50172a[9] = n(bArr[9], sArr[9], bArr2[9]);
            this.f50172a[10] = n(bArr[10], sArr[10], bArr2[10]);
            this.f50172a[11] = n(bArr[11], sArr[11], bArr2[11]);
            this.f50172a[12] = n(bArr[12], sArr[12], bArr2[12]);
            this.f50172a[13] = n(bArr[13], sArr[13], bArr2[13]);
            this.f50172a[14] = n(bArr[14], sArr[14], bArr2[14]);
            this.f50172a[15] = n(bArr[15], sArr[15], bArr2[15]);
        }
    }
}
