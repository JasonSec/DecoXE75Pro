package org.bouncycastle.crypto.modes;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.j0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;

public class p extends j0 {

    /* renamed from: k  reason: collision with root package name */
    static final int f50831k = 16843012;

    /* renamed from: l  reason: collision with root package name */
    static final int f50832l = 16843009;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50833b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50834c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50835d;

    /* renamed from: e  reason: collision with root package name */
    private int f50836e;

    /* renamed from: f  reason: collision with root package name */
    private final int f50837f;

    /* renamed from: g  reason: collision with root package name */
    private final f f50838g;

    /* renamed from: h  reason: collision with root package name */
    boolean f50839h = true;

    /* renamed from: i  reason: collision with root package name */
    int f50840i;

    /* renamed from: j  reason: collision with root package name */
    int f50841j;

    public p(f fVar) {
        super(fVar);
        this.f50838g = fVar;
        int blockSize = fVar.getBlockSize();
        this.f50837f = blockSize;
        if (blockSize == 8) {
            this.f50833b = new byte[fVar.getBlockSize()];
            this.f50834c = new byte[fVar.getBlockSize()];
            this.f50835d = new byte[fVar.getBlockSize()];
            return;
        }
        throw new IllegalArgumentException("GCTR only for 64 bit block ciphers");
    }

    private int h(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] << BinaryMemcacheOpcodes.FLUSHQ) & -16777216) + ((bArr[i10 + 2] << 16) & 16711680) + ((bArr[i10 + 1] << 8) & 65280) + (bArr[i10] & 255);
    }

    private void i(int i10, byte[] bArr, int i11) {
        bArr[i11 + 3] = (byte) (i10 >>> 24);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11] = (byte) i10;
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        f fVar;
        this.f50839h = true;
        this.f50840i = 0;
        this.f50841j = 0;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            int length = a10.length;
            byte[] bArr = this.f50833b;
            if (length < bArr.length) {
                System.arraycopy(a10, 0, bArr, bArr.length - a10.length, a10.length);
                int i10 = 0;
                while (true) {
                    byte[] bArr2 = this.f50833b;
                    if (i10 >= bArr2.length - a10.length) {
                        break;
                    }
                    bArr2[i10] = 0;
                    i10++;
                }
            } else {
                System.arraycopy(a10, 0, bArr, 0, bArr.length);
            }
            reset();
            if (v1Var.b() != null) {
                fVar = this.f50838g;
                kVar = v1Var.b();
            } else {
                return;
            }
        } else {
            reset();
            if (kVar != null) {
                fVar = this.f50838g;
            } else {
                return;
            }
        }
        fVar.a(true, kVar);
    }

    public String b() {
        return this.f50838g.b() + "/GCTR";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        c(bArr, i10, this.f50837f, bArr2, i11);
        return this.f50837f;
    }

    /* access modifiers changed from: protected */
    public byte f(byte b10) {
        if (this.f50836e == 0) {
            if (this.f50839h) {
                this.f50839h = false;
                this.f50838g.d(this.f50834c, 0, this.f50835d, 0);
                this.f50840i = h(this.f50835d, 0);
                this.f50841j = h(this.f50835d, 4);
            }
            int i10 = this.f50840i + f50832l;
            this.f50840i = i10;
            int i11 = this.f50841j + f50831k;
            this.f50841j = i11;
            if (i11 < f50831k && i11 > 0) {
                this.f50841j = i11 + 1;
            }
            i(i10, this.f50834c, 0);
            i(this.f50841j, this.f50834c, 4);
            this.f50838g.d(this.f50834c, 0, this.f50835d, 0);
        }
        byte[] bArr = this.f50835d;
        int i12 = this.f50836e;
        int i13 = i12 + 1;
        this.f50836e = i13;
        byte b11 = (byte) (b10 ^ bArr[i12]);
        int i14 = this.f50837f;
        if (i13 == i14) {
            this.f50836e = 0;
            byte[] bArr2 = this.f50834c;
            System.arraycopy(bArr2, i14, bArr2, 0, bArr2.length - i14);
            byte[] bArr3 = this.f50835d;
            byte[] bArr4 = this.f50834c;
            int length = bArr4.length;
            int i15 = this.f50837f;
            System.arraycopy(bArr3, 0, bArr4, length - i15, i15);
        }
        return b11;
    }

    public int getBlockSize() {
        return this.f50837f;
    }

    public void reset() {
        this.f50839h = true;
        this.f50840i = 0;
        this.f50841j = 0;
        byte[] bArr = this.f50833b;
        System.arraycopy(bArr, 0, this.f50834c, 0, bArr.length);
        this.f50836e = 0;
        this.f50838g.reset();
    }
}
