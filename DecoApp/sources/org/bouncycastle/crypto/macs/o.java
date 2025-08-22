package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.v1;

class o {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50582a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50583b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50584c;

    /* renamed from: d  reason: collision with root package name */
    private int f50585d;

    /* renamed from: e  reason: collision with root package name */
    private f f50586e;

    public o(f fVar, int i10) {
        this.f50586e = fVar;
        this.f50585d = i10 / 8;
        this.f50582a = new byte[fVar.getBlockSize()];
        this.f50583b = new byte[fVar.getBlockSize()];
        this.f50584c = new byte[fVar.getBlockSize()];
    }

    public String a() {
        return this.f50586e.b() + "/CFB" + (this.f50585d * 8);
    }

    public int b() {
        return this.f50585d;
    }

    /* access modifiers changed from: package-private */
    public void c(byte[] bArr) {
        this.f50586e.d(this.f50583b, 0, bArr, 0);
    }

    public void d(k kVar) throws IllegalArgumentException {
        f fVar;
        if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            byte[] a10 = v1Var.a();
            int length = a10.length;
            byte[] bArr = this.f50582a;
            if (length < bArr.length) {
                System.arraycopy(a10, 0, bArr, bArr.length - a10.length, a10.length);
            } else {
                System.arraycopy(a10, 0, bArr, 0, bArr.length);
            }
            f();
            fVar = this.f50586e;
            kVar = v1Var.b();
        } else {
            f();
            fVar = this.f50586e;
        }
        fVar.a(true, kVar);
    }

    public int e(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        int i12 = this.f50585d;
        if (i10 + i12 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i12 + i11 <= bArr2.length) {
            this.f50586e.d(this.f50583b, 0, this.f50584c, 0);
            int i13 = 0;
            while (true) {
                int i14 = this.f50585d;
                if (i13 < i14) {
                    bArr2[i11 + i13] = (byte) (this.f50584c[i13] ^ bArr[i10 + i13]);
                    i13++;
                } else {
                    byte[] bArr3 = this.f50583b;
                    System.arraycopy(bArr3, i14, bArr3, 0, bArr3.length - i14);
                    byte[] bArr4 = this.f50583b;
                    int length = bArr4.length;
                    int i15 = this.f50585d;
                    System.arraycopy(bArr2, i11, bArr4, length - i15, i15);
                    return this.f50585d;
                }
            }
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public void f() {
        byte[] bArr = this.f50582a;
        System.arraycopy(bArr, 0, this.f50583b, 0, bArr.length);
        this.f50586e.reset();
    }
}
