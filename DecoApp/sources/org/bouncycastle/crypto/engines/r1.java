package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;

public class r1 implements f {

    /* renamed from: f  reason: collision with root package name */
    private static final int f50139f = 32;

    /* renamed from: g  reason: collision with root package name */
    private static final int f50140g = 8;

    /* renamed from: h  reason: collision with root package name */
    private static final int f50141h = -1640531527;

    /* renamed from: a  reason: collision with root package name */
    private int[] f50142a = new int[4];

    /* renamed from: b  reason: collision with root package name */
    private int[] f50143b = new int[32];

    /* renamed from: c  reason: collision with root package name */
    private int[] f50144c = new int[32];

    /* renamed from: d  reason: collision with root package name */
    private boolean f50145d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f50146e;

    private int c(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        byte b10 = (bArr[i10] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i11] & 255) << 16);
        return (bArr[i12 + 1] & 255) | b10 | ((bArr[i12] & 255) << 8);
    }

    private int e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int c10 = c(bArr, i10);
        int c11 = c(bArr, i10 + 4);
        for (int i12 = 31; i12 >= 0; i12--) {
            c11 -= (((c10 << 4) ^ (c10 >>> 5)) + c10) ^ this.f50144c[i12];
            c10 -= (((c11 << 4) ^ (c11 >>> 5)) + c11) ^ this.f50143b[i12];
        }
        h(c10, bArr2, i11);
        h(c11, bArr2, i11 + 4);
        return 8;
    }

    private int f(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int c10 = c(bArr, i10);
        int c11 = c(bArr, i10 + 4);
        for (int i12 = 0; i12 < 32; i12++) {
            c10 += (((c11 << 4) ^ (c11 >>> 5)) + c11) ^ this.f50143b[i12];
            c11 += (((c10 << 4) ^ (c10 >>> 5)) + c10) ^ this.f50144c[i12];
        }
        h(c10, bArr2, i11);
        h(c11, bArr2, i11 + 4);
        return 8;
    }

    private void g(byte[] bArr) {
        if (bArr.length == 16) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < 4) {
                this.f50142a[i10] = c(bArr, i11);
                i10++;
                i11 += 4;
            }
            int i12 = 0;
            for (int i13 = 0; i13 < 32; i13++) {
                int[] iArr = this.f50143b;
                int[] iArr2 = this.f50142a;
                iArr[i13] = iArr2[i12 & 3] + i12;
                i12 -= 1640531527;
                this.f50144c[i13] = iArr2[(i12 >>> 11) & 3] + i12;
            }
            return;
        }
        throw new IllegalArgumentException("Key size must be 128 bits.");
    }

    private void h(int i10, byte[] bArr, int i11) {
        int i12 = i11 + 1;
        bArr[i11] = (byte) (i10 >>> 24);
        int i13 = i12 + 1;
        bArr[i12] = (byte) (i10 >>> 16);
        bArr[i13] = (byte) (i10 >>> 8);
        bArr[i13 + 1] = (byte) i10;
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            this.f50146e = z10;
            this.f50145d = true;
            g(((n1) kVar).a());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to TEA init - " + kVar.getClass().getName());
    }

    public String b() {
        return "XTEA";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (!this.f50145d) {
            throw new IllegalStateException(b() + " not initialised");
        } else if (i10 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 8 <= bArr2.length) {
            return this.f50146e ? f(bArr, i10, bArr2, i11) : e(bArr, i10, bArr2, i11);
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public int getBlockSize() {
        return 8;
    }

    public void reset() {
    }
}
