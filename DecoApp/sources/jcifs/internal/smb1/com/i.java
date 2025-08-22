package jcifs.internal.smb1.com;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb1.a;
import tl.g;

public class i extends a {
    private int A1;
    private byte B1;
    private byte C1;
    private long D1;
    private a[] E1;
    private a[] F1;
    private boolean G1;

    public i(g gVar) {
        super(gVar);
    }

    private a k1() {
        return new a(this.G1);
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        int i11 = 0;
        int i12 = i10;
        int i13 = 0;
        while (true) {
            a[] aVarArr = this.F1;
            if (i13 >= aVarArr.length) {
                break;
            }
            aVarArr[i13] = k1();
            i12 += this.F1[i13].f(bArr, i12, bArr.length);
            i13++;
        }
        while (true) {
            a[] aVarArr2 = this.E1;
            if (i11 >= aVarArr2.length) {
                return i10 - i12;
            }
            aVarArr2[i11] = k1();
            i12 += this.E1[i11].f(bArr, i12, bArr.length);
            i11++;
        }
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        this.A1 = wl.a.a(bArr, i10);
        int i11 = i10 + 2;
        byte b10 = bArr[i11];
        this.B1 = b10;
        if ((b10 & 16) == 16) {
            this.G1 = true;
        }
        this.C1 = bArr[i11 + 1];
        int i12 = i11 + 2;
        this.D1 = (long) wl.a.b(bArr, i12);
        int i13 = i12 + 4;
        this.F1 = new a[wl.a.a(bArr, i13)];
        int i14 = i13 + 2;
        this.E1 = new a[wl.a.a(bArr, i14)];
        return i10 - (i14 + 2);
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        int i11;
        a[] aVarArr = this.F1;
        if (aVarArr != null) {
            i11 = i10;
            for (a p10 : aVarArr) {
                i11 += p10.p(bArr, i11);
            }
        } else {
            i11 = i10;
        }
        a[] aVarArr2 = this.E1;
        if (aVarArr2 != null) {
            for (a p11 : aVarArr2) {
                i11 += p11.p(bArr, i11);
            }
        }
        return i10 - i11;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        wl.a.f((long) this.A1, bArr, i10);
        int i11 = i10 + 2;
        bArr[i11] = this.B1;
        bArr[i11 + 1] = this.C1;
        int i12 = i11 + 2;
        wl.a.g(this.D1, bArr, i12);
        int i13 = i12 + 4;
        a[] aVarArr = this.F1;
        long j10 = 0;
        wl.a.f(aVarArr != null ? (long) aVarArr.length : 0, bArr, i13);
        int i14 = i13 + 2;
        a[] aVarArr2 = this.E1;
        if (aVarArr2 != null) {
            j10 = (long) aVarArr2.length;
        }
        wl.a.f(j10, bArr, i14);
        return i10 - (i14 + 2);
    }

    public String toString() {
        return new String("SmbComLockingAndX[" + super.toString() + ",fid=" + this.A1 + ",typeOfLock=" + this.B1 + ",newOplockLevel=" + this.C1 + "]");
    }
}
