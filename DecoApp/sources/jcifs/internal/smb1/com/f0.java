package jcifs.internal.smb1.com;

import jcifs.internal.smb1.a;
import jcifs.internal.smb1.c;
import tl.g;

public class f0 extends a {
    private int A1;
    private int B1;
    private int C1;
    private int D1;
    private int E1;
    private byte[] F1;
    private long G1;
    private int H1;
    private int I1;

    public f0(g gVar) {
        super(gVar, c.f91089h1, (c) null);
    }

    public f0(g gVar, int i10, long j10, int i11, byte[] bArr, int i12, int i13, c cVar) {
        super(gVar, c.f91089h1, cVar);
        this.A1 = i10;
        this.G1 = j10;
        this.B1 = i11;
        this.F1 = bArr;
        this.E1 = i12;
        this.C1 = i13;
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        int i11 = i10;
        while (true) {
            int i12 = this.H1;
            this.H1 = i12 - 1;
            if (i12 > 0) {
                bArr[i11] = -18;
                i11++;
            } else {
                System.arraycopy(this.F1, this.E1, bArr, i11, this.C1);
                return (i11 + this.C1) - i10;
            }
        }
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        int i11 = this.f91103l0;
        int i12 = (i10 - i11) + 26;
        this.D1 = i12;
        int i13 = (i12 - i11) % 4;
        this.H1 = i13;
        int i14 = i13 == 0 ? 0 : 4 - i13;
        this.H1 = i14;
        this.D1 = i12 + i14;
        wl.a.f((long) this.A1, bArr, i10);
        int i15 = i10 + 2;
        wl.a.g(this.G1, bArr, i15);
        int i16 = i15 + 4;
        int i17 = 0;
        while (i17 < 4) {
            bArr[i16] = -1;
            i17++;
            i16++;
        }
        wl.a.f((long) this.I1, bArr, i16);
        int i18 = i16 + 2;
        wl.a.f((long) this.B1, bArr, i18);
        int i19 = i18 + 2;
        int i20 = i19 + 1;
        bArr[i19] = 0;
        int i21 = i20 + 1;
        bArr[i20] = 0;
        wl.a.f((long) this.C1, bArr, i21);
        int i22 = i21 + 2;
        wl.a.f((long) this.D1, bArr, i22);
        int i23 = i22 + 2;
        wl.a.g(this.G1 >> 32, bArr, i23);
        return (i23 + 4) - i10;
    }

    /* access modifiers changed from: protected */
    public int g1(g gVar, byte b10) {
        String str;
        if (b10 == 46) {
            str = "WriteAndX.ReadAndX";
        } else if (b10 != 4) {
            return 0;
        } else {
            str = "WriteAndX.Close";
        }
        return gVar.w0(str);
    }

    public final void k1(int i10, long j10, int i11, byte[] bArr, int i12, int i13) {
        this.A1 = i10;
        this.G1 = j10;
        this.B1 = i11;
        this.F1 = bArr;
        this.E1 = i12;
        this.C1 = i13;
        this.D0 = null;
    }

    public final void l1(int i10) {
        this.I1 = i10;
    }

    public String toString() {
        return new String("SmbComWriteAndX[" + super.toString() + ",fid=" + this.A1 + ",offset=" + this.G1 + ",writeMode=" + this.I1 + ",remaining=" + this.B1 + ",dataLength=" + this.C1 + ",dataOffset=" + this.D1 + "]");
    }
}
