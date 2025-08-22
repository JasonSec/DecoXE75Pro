package org.bouncycastle.asn1;

import java.io.IOException;

public class a1 extends d {

    /* renamed from: f  reason: collision with root package name */
    private static final int f95475f = 1000;

    /* renamed from: d  reason: collision with root package name */
    private final int f95476d;

    /* renamed from: e  reason: collision with root package name */
    private final d[] f95477e;

    public a1(byte b10, int i10) {
        super(b10, i10);
        this.f95477e = null;
        this.f95476d = 1000;
    }

    public a1(h hVar) throws IOException {
        this(hVar.o().G(j.f96487a), 0);
    }

    public a1(byte[] bArr) {
        this(bArr, 0);
    }

    public a1(byte[] bArr, int i10) {
        this(bArr, i10, 1000);
    }

    public a1(byte[] bArr, int i10, int i11) {
        super(bArr, i10);
        this.f95477e = null;
        this.f95476d = i11;
    }

    a1(byte[] bArr, boolean z10) {
        super(bArr, z10);
        this.f95477e = null;
        this.f95476d = 1000;
    }

    public a1(d[] dVarArr) {
        this(dVarArr, 1000);
    }

    public a1(d[] dVarArr, int i10) {
        super(h0(dVarArr), false);
        this.f95477e = dVarArr;
        this.f95476d = i10;
    }

    static byte[] h0(d[] dVarArr) {
        if (r0 == 0) {
            return new byte[]{0};
        } else if (r0 == 1) {
            return dVarArr[0].f96085a;
        } else {
            int i10 = r0 - 1;
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                byte[] bArr = dVarArr[i11].f96085a;
                if (bArr[0] == 0) {
                    i12 += bArr.length - 1;
                    i11++;
                } else {
                    throw new IllegalArgumentException("only the last nested bitstring can have padding");
                }
            }
            byte[] bArr2 = dVarArr[i10].f96085a;
            byte b10 = bArr2[0];
            byte[] bArr3 = new byte[(i12 + bArr2.length)];
            bArr3[0] = b10;
            int i13 = 1;
            for (d dVar : dVarArr) {
                byte[] bArr4 = dVar.f96085a;
                int length = bArr4.length - 1;
                System.arraycopy(bArr4, 1, bArr3, i13, length);
                i13 += length;
            }
            return bArr3;
        }
    }

    /* access modifiers changed from: package-private */
    public void K(b0 b0Var, boolean z10) throws IOException {
        if (!L()) {
            byte[] bArr = this.f96085a;
            u2.i0(b0Var, z10, bArr, 0, bArr.length);
            return;
        }
        b0Var.v(z10, 35);
        b0Var.k(128);
        d[] dVarArr = this.f95477e;
        if (dVarArr != null) {
            b0Var.A(dVarArr);
        } else {
            byte[] bArr2 = this.f96085a;
            if (bArr2.length >= 2) {
                byte b10 = bArr2[0];
                int length = bArr2.length;
                int i10 = length - 1;
                int i11 = this.f95476d - 1;
                while (i10 > i11) {
                    u2.h0(b0Var, true, (byte) 0, this.f96085a, length - i10, i11);
                    i10 -= i11;
                }
                u2.h0(b0Var, true, b10, this.f96085a, length - i10, i10);
            }
        }
        b0Var.k(0);
        b0Var.k(0);
    }

    /* access modifiers changed from: package-private */
    public boolean L() {
        return this.f95477e != null || this.f96085a.length > this.f95476d;
    }

    /* access modifiers changed from: package-private */
    public int Q(boolean z10) throws IOException {
        if (!L()) {
            return u2.j0(z10, this.f96085a.length);
        }
        int i10 = z10 ? 4 : 3;
        if (this.f95477e != null) {
            int i11 = 0;
            while (true) {
                d[] dVarArr = this.f95477e;
                if (i11 >= dVarArr.length) {
                    return i10;
                }
                i10 += dVarArr[i11].Q(true);
                i11++;
            }
        } else {
            byte[] bArr = this.f96085a;
            if (bArr.length < 2) {
                return i10;
            }
            int i12 = this.f95476d;
            int length = (bArr.length - 2) / (i12 - 1);
            return i10 + (u2.j0(true, i12) * length) + u2.j0(true, this.f96085a.length - (length * (this.f95476d - 1)));
        }
    }
}
