package org.bouncycastle.crypto.prng;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;
import org.bouncycastle.crypto.signers.u;
import org.bouncycastle.util.o;
import pe.h;

public class k implements g {

    /* renamed from: a  reason: collision with root package name */
    private byte f51294a = 0;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f51295b = {-69, HttpConstants.COMMA, 98, n.f92537c, -75, -86, -44, 13, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -2, -78, -126, -53, c.f91097p1, c.f91099r1, 8, BinaryMemcacheOpcodes.FLUSHQ, c.f91092k1, 86, -24, 73, 2, 16, -60, -34, 53, -91, -20, Byte.MIN_VALUE, 18, -72, 105, -38, c.f91089h1, c.f91096o1, -52, c.f91100s1, 9, 54, 3, 97, c.f91087f1, -3, -32, -35, 5, 67, -112, -83, -56, -31, -81, 87, -101, 76, -40, 81, -82, 80, -123, 60, 10, -28, -13, -100, 38, 35, a.f91201k2, -55, -125, -105, 70, -79, -103, 100, 49, 119, -43, BinaryMemcacheOpcodes.GAT, -42, 120, -67, 94, -80, -118, 34, 56, -8, a.f91198h2, c.f91086e1, c.f91085d1, -59, -45, -9, u.f67656t, 111, -33, 4, -27, -107, 62, c.f91083b1, -122, -90, 11, -113, -15, 36, BinaryMemcacheOpcodes.APPEND, a.f91199i2, h.J, -77, -49, 126, 6, BinaryMemcacheOpcodes.INCREMENTQ, -102, 77, BinaryMemcacheOpcodes.TOUCH, -93, -37, c.f91090i1, -110, 88, 17, 39, -12, 89, -48, 78, 106, BinaryMemcacheOpcodes.QUITQ, 91, -84, -1, 7, -64, 101, 121, -4, -57, -51, 118, 66, 93, -25, HttpConstants.COLON, c.f91091j1, 122, 48, 40, BinaryMemcacheOpcodes.PREPEND, c.f91094m1, 1, -7, -47, -46, BinaryMemcacheOpcodes.APPENDQ, -23, -111, -71, 90, -19, 65, 109, -76, -61, -98, -65, 99, -6, 31, 51, 96, 71, -119, -16, -106, BinaryMemcacheOpcodes.PREPENDQ, 95, -109, HttpConstants.EQUALS, 55, 75, -39, -88, -63, 27, -10, 57, -117, -73, 12, 32, -50, -120, 110, -74, c.f91095n1, -114, -115, BinaryMemcacheOpcodes.DECREMENTQ, 41, -14, -121, -11, -21, 112, -29, -5, 85, -97, -58, 68, 74, 69, 125, -30, 107, 92, 108, 102, -87, -116, -18, -124, BinaryMemcacheOpcodes.REPLACEQ, -89, BinaryMemcacheOpcodes.GATQ, -99, -36, 103, 72, -70, c.f91088g1, -26, c.f91098q1, -85, 124, -108, 0, BinaryMemcacheOpcodes.SASL_AUTH, -17, -22, -66, -54, c.f91093l1, 79, 82, -104, 63, -62, 20, 123, HttpConstants.SEMICOLON, a.f91202l2};

    /* renamed from: c  reason: collision with root package name */
    private byte f51296c = -66;

    public void a(byte[] bArr) {
        for (byte b10 : bArr) {
            byte[] bArr2 = this.f51295b;
            byte b11 = this.f51296c;
            byte b12 = this.f51294a;
            byte b13 = bArr2[(b11 + bArr2[b12 & 255] + b10) & 255];
            this.f51296c = b13;
            byte b14 = bArr2[b12 & 255];
            bArr2[b12 & 255] = bArr2[b13 & 255];
            bArr2[b13 & 255] = b14;
            this.f51294a = (byte) ((b12 + 1) & 255);
        }
    }

    public void b(byte[] bArr) {
        c(bArr, 0, bArr.length);
    }

    public void c(byte[] bArr, int i10, int i11) {
        synchronized (this.f51295b) {
            int i12 = i11 + i10;
            while (i10 != i12) {
                byte[] bArr2 = this.f51295b;
                byte b10 = this.f51296c;
                byte b11 = this.f51294a;
                byte b12 = bArr2[(b10 + bArr2[b11 & 255]) & 255];
                this.f51296c = b12;
                bArr[i10] = bArr2[(bArr2[bArr2[b12 & 255] & 255] + 1) & 255];
                byte b13 = bArr2[b11 & 255];
                bArr2[b11 & 255] = bArr2[b12 & 255];
                bArr2[b12 & 255] = b13;
                this.f51294a = (byte) ((b11 + 1) & 255);
                i10++;
            }
        }
    }

    public void d(long j10) {
        a(o.D(j10));
    }
}
