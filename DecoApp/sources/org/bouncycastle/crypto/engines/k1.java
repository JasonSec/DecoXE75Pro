package org.bouncycastle.crypto.engines;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;

public class k1 implements f {

    /* renamed from: g  reason: collision with root package name */
    private static final int f49939g = 32;

    /* renamed from: h  reason: collision with root package name */
    private static final int f49940h = 8;

    /* renamed from: i  reason: collision with root package name */
    private static final int f49941i = -1640531527;

    /* renamed from: j  reason: collision with root package name */
    private static final int f49942j = -957401312;

    /* renamed from: a  reason: collision with root package name */
    private int f49943a;

    /* renamed from: b  reason: collision with root package name */
    private int f49944b;

    /* renamed from: c  reason: collision with root package name */
    private int f49945c;

    /* renamed from: d  reason: collision with root package name */
    private int f49946d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f49947e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f49948f;

    private int c(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        byte b10 = (bArr[i10] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i11] & 255) << 16);
        return (bArr[i12 + 1] & 255) | b10 | ((bArr[i12] & 255) << 8);
    }

    private int e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int c10 = c(bArr, i10);
        int c11 = c(bArr, i10 + 4);
        int i12 = f49942j;
        for (int i13 = 0; i13 != 32; i13++) {
            c11 -= (((c10 << 4) + this.f49945c) ^ (c10 + i12)) ^ ((c10 >>> 5) + this.f49946d);
            c10 -= (((c11 << 4) + this.f49943a) ^ (c11 + i12)) ^ ((c11 >>> 5) + this.f49944b);
            i12 += 1640531527;
        }
        h(c10, bArr2, i11);
        h(c11, bArr2, i11 + 4);
        return 8;
    }

    private int f(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int c10 = c(bArr, i10);
        int c11 = c(bArr, i10 + 4);
        int i12 = c10;
        int i13 = 0;
        for (int i14 = 0; i14 != 32; i14++) {
            i13 -= 1640531527;
            i12 += (((c11 << 4) + this.f49943a) ^ (c11 + i13)) ^ ((c11 >>> 5) + this.f49944b);
            c11 += (((i12 << 4) + this.f49945c) ^ (i12 + i13)) ^ ((i12 >>> 5) + this.f49946d);
        }
        h(i12, bArr2, i11);
        h(c11, bArr2, i11 + 4);
        return 8;
    }

    private void g(byte[] bArr) {
        if (bArr.length == 16) {
            this.f49943a = c(bArr, 0);
            this.f49944b = c(bArr, 4);
            this.f49945c = c(bArr, 8);
            this.f49946d = c(bArr, 12);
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
            this.f49948f = z10;
            this.f49947e = true;
            g(((n1) kVar).a());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to TEA init - " + kVar.getClass().getName());
    }

    public String b() {
        return "TEA";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (!this.f49947e) {
            throw new IllegalStateException(b() + " not initialised");
        } else if (i10 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 8 <= bArr2.length) {
            return this.f49948f ? f(bArr, i10, bArr2, i11) : e(bArr, i10, bArr2, i11);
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
