package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;
import org.apache.commons.codec.digest.f;
import org.bouncycastle.crypto.signers.u;
import org.bouncycastle.crypto.v;
import org.bouncycastle.util.m;
import pe.h;

public class s implements v, m {

    /* renamed from: g  reason: collision with root package name */
    private static final int f34528g = 16;

    /* renamed from: h  reason: collision with root package name */
    private static final byte[] f34529h = {41, c.f91088g1, 67, -55, c.f91100s1, -40, 124, 1, HttpConstants.EQUALS, 54, a.f91202l2, c.f91099r1, -20, -16, 6, BinaryMemcacheOpcodes.REPLACEQ, 98, -89, 5, -13, -64, -57, c.f91094m1, -116, -104, -109, c.f91086e1, -39, u.f67656t, 76, -126, -54, BinaryMemcacheOpcodes.GATQ, -101, 87, 60, -3, -44, -32, BinaryMemcacheOpcodes.DECREMENTQ, 103, 66, 111, BinaryMemcacheOpcodes.FLUSHQ, -118, BinaryMemcacheOpcodes.QUITQ, -27, 18, -66, 78, -60, -42, -38, -98, -34, 73, c.f91097p1, -5, -11, -114, -69, c.f91089h1, -18, 122, -87, a.f91198h2, 121, -111, BinaryMemcacheOpcodes.INCREMENTQ, -78, 7, 63, -108, -62, 16, -119, 11, 34, 95, BinaryMemcacheOpcodes.SASL_AUTH, Byte.MIN_VALUE, n.f92537c, 93, -102, 90, -112, c.f91090i1, 39, 53, 62, -52, -25, -65, -9, -105, 3, -1, BinaryMemcacheOpcodes.APPENDQ, 48, -77, 72, -91, -75, -47, a.f91199i2, 94, -110, c.f91085d1, -84, 86, -86, -58, 79, -72, 56, -46, -106, c.f91098q1, 125, -74, 118, -4, 107, -30, -100, c.f91095n1, 4, -15, 69, -99, 112, 89, 100, c.f91092k1, -121, 32, -122, 91, -49, 101, -26, c.f91087f1, -88, 2, 27, 96, c.f91083b1, -83, -82, -80, -71, -10, BinaryMemcacheOpcodes.TOUCH, 70, 97, 105, c.f91091j1, h.J, 126, BinaryMemcacheOpcodes.PREPEND, 85, 71, -93, 35, -35, 81, -81, HttpConstants.COLON, -61, 92, -7, -50, -70, -59, -22, 38, HttpConstants.COMMA, a.f91201k2, 13, 110, -123, 40, -124, 9, -45, -33, -51, -12, 65, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 77, 82, 106, -36, 55, -56, 108, -63, -85, -6, 36, -31, 123, 8, 12, -67, -79, 74, 120, -120, -107, -117, -29, 99, -24, 109, -23, -53, -43, -2, HttpConstants.SEMICOLON, 0, BinaryMemcacheOpcodes.GAT, 57, -14, -17, -73, BinaryMemcacheOpcodes.APPEND, 102, 88, -48, -28, -90, 119, c.f91093l1, -8, -21, c.f91096o1, 75, 10, 49, 68, 80, -76, -113, -19, 31, BinaryMemcacheOpcodes.PREPENDQ, -37, -103, -115, 51, -97, 17, -125, 20};

    /* renamed from: a  reason: collision with root package name */
    private byte[] f34530a = new byte[48];

    /* renamed from: b  reason: collision with root package name */
    private int f34531b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f34532c = new byte[16];

    /* renamed from: d  reason: collision with root package name */
    private int f34533d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f34534e = new byte[16];

    /* renamed from: f  reason: collision with root package name */
    private int f34535f;

    public s() {
        reset();
    }

    public s(s sVar) {
        a(sVar);
    }

    private void a(s sVar) {
        byte[] bArr = sVar.f34530a;
        System.arraycopy(bArr, 0, this.f34530a, 0, bArr.length);
        this.f34531b = sVar.f34531b;
        byte[] bArr2 = sVar.f34532c;
        System.arraycopy(bArr2, 0, this.f34532c, 0, bArr2.length);
        this.f34533d = sVar.f34533d;
        byte[] bArr3 = sVar.f34534e;
        System.arraycopy(bArr3, 0, this.f34534e, 0, bArr3.length);
        this.f34535f = sVar.f34535f;
    }

    public String b() {
        return f.f94466a;
    }

    /* access modifiers changed from: protected */
    public void c(byte[] bArr) {
        for (int i10 = 0; i10 < 16; i10++) {
            byte[] bArr2 = this.f34530a;
            bArr2[i10 + 16] = bArr[i10];
            bArr2[i10 + 32] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 18; i12++) {
            for (int i13 = 0; i13 < 48; i13++) {
                byte[] bArr3 = this.f34530a;
                byte b10 = (byte) (f34529h[i11] ^ bArr3[i13]);
                bArr3[i13] = b10;
                i11 = b10 & 255;
            }
            i11 = (i11 + i12) % 256;
        }
    }

    public m copy() {
        return new s(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        int length = this.f34532c.length;
        int i11 = this.f34533d;
        byte b10 = (byte) (length - i11);
        while (true) {
            byte[] bArr2 = this.f34532c;
            if (i11 < bArr2.length) {
                bArr2[i11] = b10;
                i11++;
            } else {
                j(bArr2);
                c(this.f34532c);
                c(this.f34534e);
                System.arraycopy(this.f34530a, this.f34531b, bArr, i10, 16);
                reset();
                return 16;
            }
        }
    }

    public int e() {
        return 16;
    }

    public int h() {
        return 16;
    }

    public void i(m mVar) {
        a((s) mVar);
    }

    /* access modifiers changed from: protected */
    public void j(byte[] bArr) {
        byte b10 = this.f34534e[15];
        for (int i10 = 0; i10 < 16; i10++) {
            byte[] bArr2 = this.f34534e;
            b10 = (byte) (f34529h[(b10 ^ bArr[i10]) & 255] ^ bArr2[i10]);
            bArr2[i10] = b10;
        }
    }

    public void reset() {
        this.f34531b = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f34530a;
            if (i10 == bArr.length) {
                break;
            }
            bArr[i10] = 0;
            i10++;
        }
        this.f34533d = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.f34532c;
            if (i11 == bArr2.length) {
                break;
            }
            bArr2[i11] = 0;
            i11++;
        }
        this.f34535f = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr3 = this.f34534e;
            if (i12 != bArr3.length) {
                bArr3[i12] = 0;
                i12++;
            } else {
                return;
            }
        }
    }

    public void update(byte b10) {
        byte[] bArr = this.f34532c;
        int i10 = this.f34533d;
        int i11 = i10 + 1;
        this.f34533d = i11;
        bArr[i10] = b10;
        if (i11 == 16) {
            j(bArr);
            c(this.f34532c);
            this.f34533d = 0;
        }
    }

    public void update(byte[] bArr, int i10, int i11) {
        while (this.f34533d != 0 && i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
        while (i11 > 16) {
            System.arraycopy(bArr, i10, this.f34532c, 0, 16);
            j(this.f34532c);
            c(this.f34532c);
            i11 -= 16;
            i10 += 16;
        }
        while (i11 > 0) {
            update(bArr[i10]);
            i10++;
            i11--;
        }
    }
}
