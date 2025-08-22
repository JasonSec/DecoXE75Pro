package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.paddings.a;

public class c implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50507a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50508b;

    /* renamed from: c  reason: collision with root package name */
    private int f50509c;

    /* renamed from: d  reason: collision with root package name */
    private f f50510d;

    /* renamed from: e  reason: collision with root package name */
    private a f50511e;

    /* renamed from: f  reason: collision with root package name */
    private int f50512f;

    public c(f fVar) {
        this(fVar, (fVar.getBlockSize() * 8) / 2, (a) null);
    }

    public c(f fVar, int i10) {
        this(fVar, i10, (a) null);
    }

    public c(f fVar, int i10, a aVar) {
        if (i10 % 8 == 0) {
            this.f50510d = new org.bouncycastle.crypto.modes.c(fVar);
            this.f50511e = aVar;
            this.f50512f = i10 / 8;
            this.f50507a = new byte[fVar.getBlockSize()];
            this.f50508b = new byte[fVar.getBlockSize()];
            this.f50509c = 0;
            return;
        }
        throw new IllegalArgumentException("MAC size must be multiple of 8");
    }

    public c(f fVar, a aVar) {
        this(fVar, (fVar.getBlockSize() * 8) / 2, aVar);
    }

    public void a(k kVar) {
        reset();
        this.f50510d.a(true, kVar);
    }

    public String b() {
        return this.f50510d.b();
    }

    public int c() {
        return this.f50512f;
    }

    public int doFinal(byte[] bArr, int i10) {
        int blockSize = this.f50510d.getBlockSize();
        if (this.f50511e == null) {
            while (true) {
                int i11 = this.f50509c;
                if (i11 >= blockSize) {
                    break;
                }
                this.f50508b[i11] = 0;
                this.f50509c = i11 + 1;
            }
        } else {
            if (this.f50509c == blockSize) {
                this.f50510d.d(this.f50508b, 0, this.f50507a, 0);
                this.f50509c = 0;
            }
            this.f50511e.d(this.f50508b, this.f50509c);
        }
        this.f50510d.d(this.f50508b, 0, this.f50507a, 0);
        System.arraycopy(this.f50507a, 0, bArr, i10, this.f50512f);
        reset();
        return this.f50512f;
    }

    public void reset() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f50508b;
            if (i10 < bArr.length) {
                bArr[i10] = 0;
                i10++;
            } else {
                this.f50509c = 0;
                this.f50510d.reset();
                return;
            }
        }
    }

    public void update(byte b10) {
        int i10 = this.f50509c;
        byte[] bArr = this.f50508b;
        if (i10 == bArr.length) {
            this.f50510d.d(bArr, 0, this.f50507a, 0);
            this.f50509c = 0;
        }
        byte[] bArr2 = this.f50508b;
        int i11 = this.f50509c;
        this.f50509c = i11 + 1;
        bArr2[i11] = b10;
    }

    public void update(byte[] bArr, int i10, int i11) {
        if (i11 >= 0) {
            int blockSize = this.f50510d.getBlockSize();
            int i12 = this.f50509c;
            int i13 = blockSize - i12;
            if (i11 > i13) {
                System.arraycopy(bArr, i10, this.f50508b, i12, i13);
                this.f50510d.d(this.f50508b, 0, this.f50507a, 0);
                this.f50509c = 0;
                i11 -= i13;
                i10 += i13;
                while (i11 > blockSize) {
                    this.f50510d.d(bArr, i10, this.f50507a, 0);
                    i11 -= blockSize;
                    i10 += blockSize;
                }
            }
            System.arraycopy(bArr, i10, this.f50508b, this.f50509c, i11);
            this.f50509c += i11;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
