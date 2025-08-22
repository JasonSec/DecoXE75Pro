package org.bouncycastle.crypto.macs;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.params.x1;

public class j implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private int f50546a = 8;

    /* renamed from: b  reason: collision with root package name */
    private int f50547b = 4;

    /* renamed from: c  reason: collision with root package name */
    private int f50548c = 0;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50549d = new byte[8];

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50550e = new byte[8];

    /* renamed from: f  reason: collision with root package name */
    private boolean f50551f = true;

    /* renamed from: g  reason: collision with root package name */
    private int[] f50552g = null;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f50553h = null;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f50554i = {9, 6, 3, 2, 8, 11, 1, 7, 10, 4, BinaryMemcacheOpcodes.APPEND, BinaryMemcacheOpcodes.PREPEND, 12, 0, 13, 5, 3, 7, BinaryMemcacheOpcodes.APPEND, 9, 8, 10, BinaryMemcacheOpcodes.PREPEND, 0, 5, 2, 6, 12, 11, 4, 13, 1, BinaryMemcacheOpcodes.APPEND, 4, 6, 2, 11, 3, 13, 8, 12, BinaryMemcacheOpcodes.PREPEND, 5, 10, 0, 7, 1, 9, BinaryMemcacheOpcodes.APPEND, 7, 10, 12, 13, 1, 3, 9, 0, 2, 11, 4, BinaryMemcacheOpcodes.PREPEND, 8, 5, 6, 11, 5, 1, 9, 8, 13, BinaryMemcacheOpcodes.PREPEND, 0, BinaryMemcacheOpcodes.APPEND, 4, 2, 3, 12, 7, 10, 6, 3, 10, 13, 12, 1, 2, 0, 11, 7, 5, 9, 4, 8, BinaryMemcacheOpcodes.PREPEND, BinaryMemcacheOpcodes.APPEND, 6, 1, 13, 2, 9, 7, 10, 6, 0, 8, 12, 4, 5, BinaryMemcacheOpcodes.PREPEND, 3, 11, BinaryMemcacheOpcodes.APPEND, 11, 10, BinaryMemcacheOpcodes.PREPEND, 5, 0, 12, BinaryMemcacheOpcodes.APPEND, 8, 6, 2, 3, 9, 1, 7, 13, 4};

    private byte[] d(byte[] bArr, int i10, byte[] bArr2) {
        byte[] bArr3 = new byte[(bArr.length - i10)];
        System.arraycopy(bArr, i10, bArr3, 0, bArr2.length);
        for (int i11 = 0; i11 != bArr2.length; i11++) {
            bArr3[i11] = (byte) (bArr3[i11] ^ bArr2[i11]);
        }
        return bArr3;
    }

    private int e(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] << BinaryMemcacheOpcodes.FLUSHQ) & -16777216) + ((bArr[i10 + 2] << 16) & 16711680) + ((bArr[i10 + 1] << 8) & 65280) + (bArr[i10] & 255);
    }

    private int[] f(byte[] bArr) {
        if (bArr.length == 32) {
            int[] iArr = new int[8];
            for (int i10 = 0; i10 != 8; i10++) {
                iArr[i10] = e(bArr, i10 * 4);
            }
            return iArr;
        }
        throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
    }

    private void g(int[] iArr, byte[] bArr, int i10, byte[] bArr2, int i11) {
        int e10 = e(bArr, i10);
        int e11 = e(bArr, i10 + 4);
        for (int i12 = 0; i12 < 2; i12++) {
            int i13 = 0;
            while (i13 < 8) {
                i13++;
                int i14 = e10;
                e10 = e11 ^ h(e10, iArr[i13]);
                e11 = i14;
            }
        }
        i(e10, bArr2, i11);
        i(e11, bArr2, i11 + 4);
    }

    private int h(int i10, int i11) {
        int i12 = i11 + i10;
        byte[] bArr = this.f50554i;
        int i13 = (bArr[((i12 >> 0) & 15) + 0] << 0) + (bArr[((i12 >> 4) & 15) + 16] << 4) + (bArr[((i12 >> 8) & 15) + 32] << 8) + (bArr[((i12 >> 12) & 15) + 48] << 12) + (bArr[((i12 >> 16) & 15) + 64] << 16) + (bArr[((i12 >> 20) & 15) + 80] << 20) + (bArr[((i12 >> 24) & 15) + 96] << BinaryMemcacheOpcodes.FLUSHQ) + (bArr[((i12 >> 28) & 15) + 112] << BinaryMemcacheOpcodes.TOUCH);
        return (i13 << 11) | (i13 >>> 21);
    }

    private void i(int i10, byte[] bArr, int i11) {
        bArr[i11 + 3] = (byte) (i10 >>> 24);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11] = (byte) i10;
    }

    private void j(k kVar) throws IllegalArgumentException {
        k kVar2;
        if (kVar != null) {
            if (kVar instanceof x1) {
                x1 x1Var = (x1) kVar;
                System.arraycopy(x1Var.b(), 0, this.f50554i, 0, x1Var.b().length);
                kVar2 = x1Var.a();
            } else if (kVar instanceof n1) {
                this.f50552g = f(((n1) kVar).a());
                kVar2 = null;
            } else if (kVar instanceof v1) {
                v1 v1Var = (v1) kVar;
                byte[] a10 = v1Var.a();
                byte[] bArr = this.f50550e;
                System.arraycopy(a10, 0, bArr, 0, bArr.length);
                this.f50553h = v1Var.a();
                kVar2 = v1Var.b();
            } else {
                throw new IllegalArgumentException("invalid parameter passed to GOST28147 init - " + kVar.getClass().getName());
            }
            j(kVar2);
        }
    }

    public void a(k kVar) throws IllegalArgumentException {
        reset();
        this.f50549d = new byte[this.f50546a];
        this.f50553h = null;
        j(kVar);
    }

    public String b() {
        return "GOST28147Mac";
    }

    public int c() {
        return this.f50547b;
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        while (true) {
            int i11 = this.f50548c;
            if (i11 >= this.f50546a) {
                break;
            }
            this.f50549d[i11] = 0;
            this.f50548c = i11 + 1;
        }
        byte[] bArr2 = this.f50549d;
        byte[] bArr3 = new byte[bArr2.length];
        System.arraycopy(bArr2, 0, bArr3, 0, this.f50550e.length);
        if (this.f50551f) {
            this.f50551f = false;
        } else {
            bArr3 = d(this.f50549d, 0, this.f50550e);
        }
        g(this.f50552g, bArr3, 0, this.f50550e, 0);
        byte[] bArr4 = this.f50550e;
        int i12 = this.f50547b;
        System.arraycopy(bArr4, (bArr4.length / 2) - i12, bArr, i10, i12);
        reset();
        return this.f50547b;
    }

    public void reset() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f50549d;
            if (i10 < bArr.length) {
                bArr[i10] = 0;
                i10++;
            } else {
                this.f50548c = 0;
                this.f50551f = true;
                return;
            }
        }
    }

    public void update(byte b10) throws IllegalStateException {
        int i10 = this.f50548c;
        byte[] bArr = this.f50549d;
        if (i10 == bArr.length) {
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, this.f50550e.length);
            if (this.f50551f) {
                this.f50551f = false;
                byte[] bArr3 = this.f50553h;
                if (bArr3 != null) {
                    bArr2 = d(this.f50549d, 0, bArr3);
                }
            } else {
                bArr2 = d(this.f50549d, 0, this.f50550e);
            }
            g(this.f50552g, bArr2, 0, this.f50550e, 0);
            this.f50548c = 0;
        }
        byte[] bArr4 = this.f50549d;
        int i11 = this.f50548c;
        this.f50548c = i11 + 1;
        bArr4[i11] = b10;
    }

    public void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException {
        if (i11 >= 0) {
            int i12 = this.f50546a;
            int i13 = this.f50548c;
            int i14 = i12 - i13;
            if (i11 > i14) {
                System.arraycopy(bArr, i10, this.f50549d, i13, i14);
                byte[] bArr2 = this.f50549d;
                byte[] bArr3 = new byte[bArr2.length];
                System.arraycopy(bArr2, 0, bArr3, 0, this.f50550e.length);
                if (this.f50551f) {
                    this.f50551f = false;
                    byte[] bArr4 = this.f50553h;
                    if (bArr4 != null) {
                        bArr3 = d(this.f50549d, 0, bArr4);
                    }
                } else {
                    bArr3 = d(this.f50549d, 0, this.f50550e);
                }
                g(this.f50552g, bArr3, 0, this.f50550e, 0);
                this.f50548c = 0;
                while (true) {
                    i11 -= i14;
                    i10 += i14;
                    if (i11 <= this.f50546a) {
                        break;
                    }
                    g(this.f50552g, d(bArr, i10, this.f50550e), 0, this.f50550e, 0);
                    i14 = this.f50546a;
                }
            }
            System.arraycopy(bArr, i10, this.f50549d, this.f50548c, i11);
            this.f50548c += i11;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
