package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import java.lang.reflect.Array;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;
import org.bouncycastle.crypto.signers.u;
import pe.h;

public class m extends o {

    /* renamed from: e  reason: collision with root package name */
    private static final byte[][] f34397e = {new byte[]{6, -124, 112, 76, -26, 32, -64, 10, -78, -59, -2, -16, c.f91096o1, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 123, -99}, new byte[]{-117, 102, -76, -31, -120, -13, c.f91097p1, 107, 100, BinaryMemcacheOpcodes.PREPEND, 107, c.f91098q1, c.f91089h1, 8, -9, BinaryMemcacheOpcodes.QUITQ}, new byte[]{c.f91091j1, 2, -34, c.f91087f1, a.f91201k2, -14, -124, -104, -49, 2, -99, 96, -97, 2, -111, 20}, new byte[]{BinaryMemcacheOpcodes.APPEND, -42, -22, -26, c.f91088g1, 123, 79, 8, -69, -13, u.f67656t, -81, -3, 91, 79, 121}, new byte[]{-53, -49, -80, -53, 72, c.f91093l1, 68, -117, 121, -18, -51, BinaryMemcacheOpcodes.TOUCH, -66, 57, 112, 68}, new byte[]{126, -22, -51, -18, 110, -112, c.f91090i1, -73, -115, a.f91201k2, 53, -19, c.f91086e1, -118, 5, 123}, new byte[]{103, -62, -113, 67, 94, c.f91088g1, 124, -48, -30, 65, 39, 97, -38, 79, -17, 27}, new byte[]{41, 36, -39, -80, -81, -54, -52, 7, 103, 95, -3, -30, 31, -57, 11, HttpConstants.SEMICOLON}, new byte[]{-85, 77, 99, -15, -26, -122, n.f92537c, -23, -20, -37, -113, -54, -71, -44, 101, -18}, new byte[]{BinaryMemcacheOpcodes.TOUCH, 48, -65, -124, -44, -73, -51, 100, 91, c.f91085d1, h.J, 79, -83, 3, 126, 51}, new byte[]{-78, -52, 11, -71, -108, BinaryMemcacheOpcodes.QUITQ, 35, -65, 105, 2, -117, c.f91088g1, -115, -10, -104, 0}, new byte[]{-6, 4, 120, -90, -34, 111, 85, c.f91093l1, 74, -86, -98, -56, 92, -99, c.f91087f1, -118}, new byte[]{-33, -76, -97, c.f91086e1, 107, 119, c.f91085d1, 18, BinaryMemcacheOpcodes.APPEND, -6, 79, c.f91088g1, 41, 18, -97, -44}, new byte[]{BinaryMemcacheOpcodes.GATQ, c.f91099r1, 3, 68, -12, 73, c.f91100s1, 54, c.f91090i1, -42, 17, -82, -69, 106, 18, -18}, new byte[]{-81, 4, 73, -120, 75, 5, 0, -124, 95, -106, 0, -55, -100, -88, -20, -90}, new byte[]{BinaryMemcacheOpcodes.SASL_AUTH, 2, 94, -40, -99, BinaryMemcacheOpcodes.APPENDQ, -100, 79, 120, c.f91100s1, -57, -29, 39, -27, -109, -20}, new byte[]{-65, HttpConstants.COLON, -86, -8, -89, 89, -55, -73, -71, 40, c.f91088g1, -51, -126, -44, 1, c.f91094m1}, new byte[]{98, 96, 112, 13, 97, -122, -80, BinaryMemcacheOpcodes.QUITQ, 55, -14, -17, -39, 16, 48, 125, 107}, new byte[]{90, -54, 69, -62, BinaryMemcacheOpcodes.SASL_AUTH, 48, 4, 67, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, -62, -111, a.f91201k2, -10, -4, -102, -58}, new byte[]{-110, 35, -105, 60, 34, 107, a.f91198h2, -69, HttpConstants.COMMA, -81, -110, -24, 54, -47, -108, HttpConstants.COLON}};

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f34398c;

    /* renamed from: d  reason: collision with root package name */
    private int f34399d;

    public m() {
        this.f34398c = new byte[32];
    }

    public m(m mVar) {
        this.f34398c = org.bouncycastle.util.a.p(mVar.f34398c);
        this.f34399d = mVar.f34399d;
    }

    private int n(byte[] bArr, byte[] bArr2, int i10) {
        byte[][] bArr3 = (byte[][]) Array.newInstance(Byte.TYPE, new int[]{2, 16});
        byte[][] bArr4 = (byte[][]) Array.newInstance(Byte.TYPE, new int[]{2, 16});
        System.arraycopy(bArr, 0, bArr3[0], 0, 16);
        System.arraycopy(bArr, 16, bArr3[1], 0, 16);
        byte[] bArr5 = bArr3[0];
        byte[][] bArr6 = f34397e;
        bArr3[0] = o.a(bArr5, bArr6[0]);
        bArr3[1] = o.a(bArr3[1], bArr6[1]);
        bArr3[0] = o.a(bArr3[0], bArr6[2]);
        bArr3[1] = o.a(bArr3[1], bArr6[3]);
        o(bArr3, bArr4);
        bArr3[0] = o.a(bArr4[0], bArr6[4]);
        bArr3[1] = o.a(bArr4[1], bArr6[5]);
        bArr3[0] = o.a(bArr3[0], bArr6[6]);
        bArr3[1] = o.a(bArr3[1], bArr6[7]);
        o(bArr3, bArr4);
        bArr3[0] = o.a(bArr4[0], bArr6[8]);
        bArr3[1] = o.a(bArr4[1], bArr6[9]);
        bArr3[0] = o.a(bArr3[0], bArr6[10]);
        bArr3[1] = o.a(bArr3[1], bArr6[11]);
        o(bArr3, bArr4);
        bArr3[0] = o.a(bArr4[0], bArr6[12]);
        bArr3[1] = o.a(bArr4[1], bArr6[13]);
        bArr3[0] = o.a(bArr3[0], bArr6[14]);
        bArr3[1] = o.a(bArr3[1], bArr6[15]);
        o(bArr3, bArr4);
        bArr3[0] = o.a(bArr4[0], bArr6[16]);
        bArr3[1] = o.a(bArr4[1], bArr6[17]);
        bArr3[0] = o.a(bArr3[0], bArr6[18]);
        bArr3[1] = o.a(bArr3[1], bArr6[19]);
        o(bArr3, bArr4);
        bArr3[0] = o.l(bArr4[0], bArr, 0);
        bArr3[1] = o.l(bArr4[1], bArr, 16);
        System.arraycopy(bArr3[0], 0, bArr2, i10, 16);
        System.arraycopy(bArr3[1], 0, bArr2, i10 + 16, 16);
        return 32;
    }

    private void o(byte[][] bArr, byte[][] bArr2) {
        System.arraycopy(bArr[0], 0, bArr2[0], 0, 4);
        System.arraycopy(bArr[1], 0, bArr2[0], 4, 4);
        System.arraycopy(bArr[0], 4, bArr2[0], 8, 4);
        System.arraycopy(bArr[1], 4, bArr2[0], 12, 4);
        System.arraycopy(bArr[0], 8, bArr2[1], 0, 4);
        System.arraycopy(bArr[1], 8, bArr2[1], 4, 4);
        System.arraycopy(bArr[0], 12, bArr2[1], 8, 4);
        System.arraycopy(bArr[1], 12, bArr2[1], 12, 4);
    }

    public String b() {
        return "Haraka-256";
    }

    public int doFinal(byte[] bArr, int i10) {
        if (this.f34399d != 32) {
            throw new IllegalStateException("input must be exactly 32 bytes");
        } else if (bArr.length - i10 >= 32) {
            int n10 = n(this.f34398c, bArr, i10);
            reset();
            return n10;
        } else {
            throw new IllegalArgumentException("output too short to receive digest");
        }
    }

    public void reset() {
        this.f34399d = 0;
        org.bouncycastle.util.a.n(this.f34398c);
    }

    public void update(byte b10) {
        int i10 = this.f34399d;
        if (i10 + 1 <= 32) {
            byte[] bArr = this.f34398c;
            this.f34399d = i10 + 1;
            bArr[i10] = b10;
            return;
        }
        throw new IllegalArgumentException("total input cannot be more than 32 bytes");
    }

    public void update(byte[] bArr, int i10, int i11) {
        int i12 = this.f34399d;
        if (i12 + i11 <= 32) {
            System.arraycopy(bArr, i10, this.f34398c, i12, i11);
            this.f34399d += i11;
            return;
        }
        throw new IllegalArgumentException("total input cannot be more than 32 bytes");
    }
}
