package jcifs.internal.smb1.com;

import java.util.Date;
import jcifs.internal.smb1.a;
import jcifs.internal.smb1.c;
import jcifs.util.e;
import tl.g;

public class o extends a {
    static final int H1 = 1;
    static final int I1 = 2;
    static final int J1 = 4;
    static final int K1 = 0;
    static final int L1 = 16;
    static final int M1 = 32;
    static final int N1 = 48;
    static final int O1 = 64;
    static final int P1 = 4096;
    static final int Q1 = 16384;
    static final int R1 = 16;
    static final int S1 = 0;
    static final int T1 = 1;
    static final int U1 = 2;
    int A1;
    int B1;
    int C1;
    int D1;
    int E1;
    int F1;
    int G1;

    public o(g gVar, String str, int i10, int i11, int i12, int i13, c cVar) {
        super(gVar, c.f91087f1, str, cVar);
        int i14;
        int i15;
        this.D1 = i13;
        int i16 = i10 & 3;
        this.B1 = i16;
        if (i16 == 3) {
            this.B1 = 2;
        }
        int i17 = i11 & 1;
        if (i17 == 0 || (i11 & 2) == 0) {
            if (i11 != 0) {
                if ((i11 & 2) == 0) {
                    i14 = this.B1 | 32;
                } else if (i17 == 0) {
                    i14 = this.B1 | 48;
                }
            }
            i14 = this.B1 | 16;
        } else {
            i14 = this.B1 | 64;
        }
        this.B1 = i14;
        this.B1 &= -2;
        this.C1 = 22;
        if ((i12 & 64) == 64) {
            if ((i12 & 16) == 16) {
                i15 = 18;
            } else {
                this.F1 = 2;
                return;
            }
        } else if ((i12 & 16) != 16) {
            i15 = 1;
        } else if ((i12 & 32) == 32) {
            this.F1 = 16;
            return;
        } else {
            i15 = 17;
        }
        this.F1 = i15;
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
        int i11;
        if (J0()) {
            i11 = i10 + 1;
            bArr[i10] = 0;
        } else {
            i11 = i10;
        }
        return (i11 + d1(this.C0, bArr, i11)) - i10;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        wl.a.f((long) this.A1, bArr, i10);
        int i11 = i10 + 2;
        wl.a.f((long) this.B1, bArr, i11);
        int i12 = i11 + 2;
        wl.a.f((long) this.C1, bArr, i12);
        int i13 = i12 + 2;
        wl.a.f((long) this.D1, bArr, i13);
        int i14 = i13 + 2;
        this.E1 = 0;
        wl.a.g((long) 0, bArr, i14);
        int i15 = i14 + 4;
        wl.a.f((long) this.F1, bArr, i15);
        int i16 = i15 + 2;
        wl.a.g((long) this.G1, bArr, i16);
        int i17 = i16 + 4;
        int i18 = 0;
        while (i18 < 8) {
            bArr[i17] = 0;
            i18++;
            i17++;
        }
        return i17 - i10;
    }

    /* access modifiers changed from: protected */
    public int g1(g gVar, byte b10) {
        if (b10 == 46) {
            return gVar.w0("OpenAndX.ReadAndX");
        }
        return 0;
    }

    public String toString() {
        return new String("SmbComOpenAndX[" + super.toString() + ",flags=0x" + e.c(this.A1, 2) + ",desiredAccess=0x" + e.c(this.B1, 4) + ",searchAttributes=0x" + e.c(this.C1, 4) + ",fileAttributes=0x" + e.c(this.D1, 4) + ",creationTime=" + new Date((long) this.E1) + ",openFunction=0x" + e.c(this.F1, 2) + ",allocationSize=" + this.G1 + ",fileName=" + this.C0 + "]");
    }
}
