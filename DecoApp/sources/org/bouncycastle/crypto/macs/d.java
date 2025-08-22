package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.paddings.a;

public class d implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50513a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50514b;

    /* renamed from: c  reason: collision with root package name */
    private int f50515c;

    /* renamed from: d  reason: collision with root package name */
    private o f50516d;

    /* renamed from: e  reason: collision with root package name */
    private a f50517e;

    /* renamed from: f  reason: collision with root package name */
    private int f50518f;

    public d(f fVar) {
        this(fVar, 8, (fVar.getBlockSize() * 8) / 2, (a) null);
    }

    public d(f fVar, int i10, int i11) {
        this(fVar, i10, i11, (a) null);
    }

    public d(f fVar, int i10, int i11, a aVar) {
        this.f50517e = null;
        if (i11 % 8 == 0) {
            this.f50513a = new byte[fVar.getBlockSize()];
            o oVar = new o(fVar, i10);
            this.f50516d = oVar;
            this.f50517e = aVar;
            this.f50518f = i11 / 8;
            this.f50514b = new byte[oVar.b()];
            this.f50515c = 0;
            return;
        }
        throw new IllegalArgumentException("MAC size must be multiple of 8");
    }

    public d(f fVar, a aVar) {
        this(fVar, 8, (fVar.getBlockSize() * 8) / 2, aVar);
    }

    public void a(k kVar) {
        reset();
        this.f50516d.d(kVar);
    }

    public String b() {
        return this.f50516d.a();
    }

    public int c() {
        return this.f50518f;
    }

    public int doFinal(byte[] bArr, int i10) {
        int b10 = this.f50516d.b();
        a aVar = this.f50517e;
        if (aVar == null) {
            while (true) {
                int i11 = this.f50515c;
                if (i11 >= b10) {
                    break;
                }
                this.f50514b[i11] = 0;
                this.f50515c = i11 + 1;
            }
        } else {
            aVar.d(this.f50514b, this.f50515c);
        }
        this.f50516d.e(this.f50514b, 0, this.f50513a, 0);
        this.f50516d.c(this.f50513a);
        System.arraycopy(this.f50513a, 0, bArr, i10, this.f50518f);
        reset();
        return this.f50518f;
    }

    public void reset() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f50514b;
            if (i10 < bArr.length) {
                bArr[i10] = 0;
                i10++;
            } else {
                this.f50515c = 0;
                this.f50516d.f();
                return;
            }
        }
    }

    public void update(byte b10) {
        int i10 = this.f50515c;
        byte[] bArr = this.f50514b;
        if (i10 == bArr.length) {
            this.f50516d.e(bArr, 0, this.f50513a, 0);
            this.f50515c = 0;
        }
        byte[] bArr2 = this.f50514b;
        int i11 = this.f50515c;
        this.f50515c = i11 + 1;
        bArr2[i11] = b10;
    }

    public void update(byte[] bArr, int i10, int i11) {
        if (i11 >= 0) {
            int b10 = this.f50516d.b();
            int i12 = this.f50515c;
            int i13 = b10 - i12;
            if (i11 > i13) {
                System.arraycopy(bArr, i10, this.f50514b, i12, i13);
                this.f50516d.e(this.f50514b, 0, this.f50513a, 0);
                this.f50515c = 0;
                i11 -= i13;
                i10 += i13;
                while (i11 > b10) {
                    this.f50516d.e(bArr, i10, this.f50513a, 0);
                    i11 -= b10;
                    i10 += b10;
                }
            }
            System.arraycopy(bArr, i10, this.f50514b, this.f50515c, i11);
            this.f50515c += i11;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
