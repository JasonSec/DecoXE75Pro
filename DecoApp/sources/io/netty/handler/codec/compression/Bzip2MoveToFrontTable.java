package io.netty.handler.codec.compression;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;
import org.bouncycastle.crypto.signers.u;
import pe.h;

final class Bzip2MoveToFrontTable {
    private final byte[] mtf = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 16, 17, 18, BinaryMemcacheOpcodes.REPLACEQ, 20, BinaryMemcacheOpcodes.INCREMENTQ, BinaryMemcacheOpcodes.DECREMENTQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.FLUSHQ, BinaryMemcacheOpcodes.APPENDQ, BinaryMemcacheOpcodes.PREPENDQ, 27, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.GATQ, 31, 32, BinaryMemcacheOpcodes.SASL_AUTH, 34, 35, 36, c.f91083b1, 38, 39, 40, 41, c.f91085d1, c.f91086e1, HttpConstants.COMMA, c.f91087f1, c.f91088g1, c.f91089h1, 48, 49, c.f91090i1, 51, c.f91091j1, 53, 54, 55, 56, 57, HttpConstants.COLON, HttpConstants.SEMICOLON, 60, HttpConstants.EQUALS, 62, 63, h.J, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, a.f91201k2, a.f91202l2, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, a.f91198h2, 105, 106, 107, 108, 109, 110, 111, 112, c.f91092k1, c.f91093l1, c.f91094m1, c.f91095n1, c.f91096o1, 118, 119, 120, 121, 122, 123, 124, 125, 126, n.f92537c, Byte.MIN_VALUE, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -126, -125, -124, -123, -122, -121, -120, -119, -118, -117, -116, -115, -114, -113, -112, -111, -110, -109, -108, -107, -106, -105, -104, -103, -102, -101, -100, -99, -98, -97, c.f91097p1, c.f91099r1, c.f91100s1, -93, c.f91098q1, -91, -90, -89, -88, -87, -86, -85, -84, -83, -82, -81, -80, -79, -78, -77, -76, -75, -74, -73, -72, -71, -70, -69, u.f67656t, -67, -66, -65, -64, -63, -62, -61, -60, -59, -58, -57, -56, -55, -54, -53, -52, -51, -50, -49, -48, -47, -46, -45, -44, -43, -42, a.f91199i2, -40, -39, -38, -37, -36, -35, -34, -33, -32, -31, -30, -29, -28, -27, -26, -25, -24, -23, -22, -21, -20, -19, -18, -17, -16, -15, -14, -13, -12, -11, -10, -9, -8, -7, -6, -5, -4, -3, -2, -1};

    Bzip2MoveToFrontTable() {
    }

    /* access modifiers changed from: package-private */
    public byte indexToFront(int i10) {
        byte[] bArr = this.mtf;
        byte b10 = bArr[i10];
        System.arraycopy(bArr, 0, bArr, 1, i10);
        this.mtf[0] = b10;
        return b10;
    }

    /* access modifiers changed from: package-private */
    public int valueToFront(byte b10) {
        byte[] bArr = this.mtf;
        int i10 = 0;
        byte b11 = bArr[0];
        if (b10 != b11) {
            bArr[0] = b10;
            while (b10 != b11) {
                i10++;
                byte[] bArr2 = this.mtf;
                byte b12 = bArr2[i10];
                bArr2[i10] = b11;
                b11 = b12;
            }
        }
        return i10;
    }
}
