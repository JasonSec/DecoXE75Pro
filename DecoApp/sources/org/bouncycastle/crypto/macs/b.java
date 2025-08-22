package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.modes.c;

public class b implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50502a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50503b;

    /* renamed from: c  reason: collision with root package name */
    private int f50504c;

    /* renamed from: d  reason: collision with root package name */
    private f f50505d;

    /* renamed from: e  reason: collision with root package name */
    private int f50506e;

    public b(f fVar) {
        this(fVar, (fVar.getBlockSize() * 8) / 2);
    }

    public b(f fVar, int i10) {
        if (i10 % 8 == 0) {
            this.f50505d = new c(fVar);
            this.f50506e = i10 / 8;
            this.f50502a = new byte[fVar.getBlockSize()];
            this.f50503b = new byte[fVar.getBlockSize()];
            this.f50504c = 0;
            return;
        }
        throw new IllegalArgumentException("MAC size must be multiple of 8");
    }

    public void a(k kVar) {
        reset();
        this.f50505d.a(true, kVar);
    }

    public String b() {
        return this.f50505d.b();
    }

    public int c() {
        return this.f50506e;
    }

    public int doFinal(byte[] bArr, int i10) {
        int blockSize = this.f50505d.getBlockSize();
        while (true) {
            int i11 = this.f50504c;
            if (i11 < blockSize) {
                this.f50503b[i11] = 0;
                this.f50504c = i11 + 1;
            } else {
                this.f50505d.d(this.f50503b, 0, this.f50502a, 0);
                System.arraycopy(this.f50502a, 0, bArr, i10, this.f50506e);
                reset();
                return this.f50506e;
            }
        }
    }

    public void reset() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f50503b;
            if (i10 < bArr.length) {
                bArr[i10] = 0;
                i10++;
            } else {
                this.f50504c = 0;
                this.f50505d.reset();
                return;
            }
        }
    }

    public void update(byte b10) {
        int i10 = this.f50504c;
        byte[] bArr = this.f50503b;
        if (i10 == bArr.length) {
            this.f50505d.d(bArr, 0, this.f50502a, 0);
            this.f50504c = 0;
        }
        byte[] bArr2 = this.f50503b;
        int i11 = this.f50504c;
        this.f50504c = i11 + 1;
        bArr2[i11] = b10;
    }

    public void update(byte[] bArr, int i10, int i11) {
        if (i11 >= 0) {
            int blockSize = this.f50505d.getBlockSize();
            int i12 = this.f50504c;
            int i13 = blockSize - i12;
            if (i11 > i13) {
                System.arraycopy(bArr, i10, this.f50503b, i12, i13);
                this.f50505d.d(this.f50503b, 0, this.f50502a, 0);
                this.f50504c = 0;
                i11 -= i13;
                i10 += i13;
                while (i11 > blockSize) {
                    this.f50505d.d(bArr, i10, this.f50502a, 0);
                    i11 -= blockSize;
                    i10 += blockSize;
                }
            }
            System.arraycopy(bArr, i10, this.f50503b, this.f50504c, i11);
            this.f50504c += i11;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
