package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import jcifs.internal.smb1.c;
import org.bouncycastle.util.m;
import pe.h;

public class u1 extends s1 {

    /* renamed from: l  reason: collision with root package name */
    private static final byte[] f50204l = {34, c.f91089h1, 36, c.f91085d1, 109, h.J, h.J, h.J, h.J, h.J, h.J, h.J, h.J, 82, 16, 48};

    /* renamed from: m  reason: collision with root package name */
    private static final byte[] f50205m = {34, c.f91089h1, c.f91083b1, c.f91085d1, 109, h.J, h.J, h.J, h.J, h.J, h.J, h.J, h.J, 82, 16, 48};

    /* renamed from: n  reason: collision with root package name */
    private static final byte[] f50206n = {35, c.f91089h1, 36, c.f91085d1, 109, h.J, h.J, h.J, h.J, h.J, h.J, h.J, h.J, 82, 16, 48};

    /* renamed from: o  reason: collision with root package name */
    private static final byte[] f50207o = {35, c.f91089h1, c.f91083b1, c.f91085d1, 109, h.J, h.J, h.J, h.J, h.J, h.J, h.J, h.J, 82, 16, 48};

    /* renamed from: k  reason: collision with root package name */
    private byte[] f50208k;

    protected u1() {
        this.f50208k = f50204l;
    }

    protected u1(int i10) {
        if (i10 == 32) {
            this.f50208k = f50205m;
        } else if (i10 == 64) {
            this.f50208k = f50206n;
        } else if (i10 == 128) {
            this.f50208k = f50207o;
        } else {
            throw new IllegalArgumentException("Unsupported length: " + i10);
        }
    }

    protected u1(u1 u1Var) {
        super(u1Var);
    }

    private static int x(byte b10, byte b11, byte b12, byte b13) {
        return ((b10 & 255) << BinaryMemcacheOpcodes.QUITQ) | ((b11 & 255) << 16) | ((b12 & 255) << 8) | (b13 & 255);
    }

    public String b() {
        return "Zuc-256";
    }

    public m copy() {
        return new u1(this);
    }

    public void i(m mVar) {
        super.i(mVar);
        this.f50208k = ((u1) mVar).f50208k;
    }

    /* access modifiers changed from: protected */
    public int s() {
        return 625;
    }

    /* access modifiers changed from: protected */
    public void w(int[] iArr, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        if (bArr3 == null || bArr3.length != 32) {
            throw new IllegalArgumentException("A key of 32 bytes is needed");
        } else if (bArr4 == null || bArr4.length != 25) {
            throw new IllegalArgumentException("An IV of 25 bytes is needed");
        } else {
            iArr[0] = x(bArr3[0], this.f50208k[0], bArr3[21], bArr3[16]);
            iArr[1] = x(bArr3[1], this.f50208k[1], bArr3[22], bArr3[17]);
            iArr[2] = x(bArr3[2], this.f50208k[2], bArr3[23], bArr3[18]);
            iArr[3] = x(bArr3[3], this.f50208k[3], bArr3[24], bArr3[19]);
            iArr[4] = x(bArr3[4], this.f50208k[4], bArr3[25], bArr3[20]);
            iArr[5] = x(bArr4[0], (byte) (this.f50208k[5] | (bArr4[17] & 63)), bArr3[5], bArr3[26]);
            iArr[6] = x(bArr4[1], (byte) (this.f50208k[6] | (bArr4[18] & 63)), bArr3[6], bArr3[27]);
            iArr[7] = x(bArr4[10], (byte) (this.f50208k[7] | (bArr4[19] & 63)), bArr3[7], bArr4[2]);
            iArr[8] = x(bArr3[8], (byte) (this.f50208k[8] | (bArr4[20] & 63)), bArr4[3], bArr4[11]);
            iArr[9] = x(bArr3[9], (byte) ((bArr4[21] & 63) | this.f50208k[9]), bArr4[12], bArr4[4]);
            iArr[10] = x(bArr4[5], (byte) (this.f50208k[10] | (bArr4[22] & 63)), bArr3[10], bArr3[28]);
            iArr[11] = x(bArr3[11], (byte) (this.f50208k[11] | (bArr4[23] & 63)), bArr4[6], bArr4[13]);
            iArr[12] = x(bArr3[12], (byte) (this.f50208k[12] | (bArr4[24] & 63)), bArr4[7], bArr4[14]);
            iArr[13] = x(bArr3[13], this.f50208k[13], bArr4[15], bArr4[8]);
            iArr[14] = x(bArr3[14], (byte) (this.f50208k[14] | ((bArr3[31] >>> 4) & BinaryMemcacheOpcodes.PREPEND)), bArr4[16], bArr4[9]);
            iArr[15] = x(bArr3[15], (byte) (this.f50208k[15] | (bArr3[31] & BinaryMemcacheOpcodes.PREPEND)), bArr3[30], bArr3[29]);
        }
    }
}
