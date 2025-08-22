package jcifs.internal.smb1.com;

import java.util.Date;
import jcifs.internal.smb1.a;
import jcifs.util.e;
import tl.g;
import ul.i;

public class l extends a implements i {
    static final int O1 = 1;
    static final int P1 = 2;
    static final int Q1 = 3;
    private byte A1;
    private int B1;
    private int C1;
    private int D1;
    private int E1;
    private int F1;
    private long G1;
    private long H1;
    private long I1;
    private long J1;
    private long K1;
    private long L1;
    private boolean M1;
    private boolean N1;

    public l(g gVar) {
        super(gVar);
    }

    public final long A() {
        return this.H1;
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        this.A1 = bArr[i10];
        this.B1 = wl.a.a(bArr, i11);
        int i12 = i11 + 2;
        this.C1 = wl.a.b(bArr, i12);
        int i13 = i12 + 4;
        this.G1 = wl.a.d(bArr, i13);
        int i14 = i13 + 8;
        this.H1 = wl.a.d(bArr, i14);
        int i15 = i14 + 8;
        this.I1 = wl.a.d(bArr, i15);
        int i16 = i15 + 8;
        this.J1 = wl.a.d(bArr, i16);
        int i17 = i16 + 8;
        this.D1 = wl.a.b(bArr, i17);
        int i18 = i17 + 4;
        this.K1 = wl.a.c(bArr, i18);
        int i19 = i18 + 8;
        this.L1 = wl.a.c(bArr, i19);
        int i20 = i19 + 8;
        this.E1 = wl.a.a(bArr, i20);
        int i21 = i20 + 2;
        this.F1 = wl.a.a(bArr, i21);
        int i22 = i21 + 2;
        int i23 = i22 + 1;
        this.M1 = (bArr[i22] & 255) > 0;
        return i23 - i10;
    }

    public long a() {
        return o1();
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    public int d() {
        return p1();
    }

    public long e0() {
        return m1();
    }

    public final long k1() {
        return this.K1;
    }

    public final int l1() {
        return this.C1;
    }

    public final long m1() {
        return this.G1;
    }

    public final int n1() {
        return this.F1;
    }

    public final long o0() {
        return this.I1;
    }

    public final long o1() {
        return this.L1;
    }

    public final int p1() {
        return this.D1;
    }

    public final int q1() {
        return this.B1;
    }

    public final int r1() {
        return this.E1;
    }

    public final byte s1() {
        return this.A1;
    }

    public final boolean t1() {
        return this.N1;
    }

    public String toString() {
        return new String("SmbComNTCreateAndXResponse[" + super.toString() + ",oplockLevel=" + this.A1 + ",fid=" + this.B1 + ",createAction=0x" + e.c(this.C1, 4) + ",creationTime=" + new Date(this.G1) + ",lastAccessTime=" + new Date(this.H1) + ",lastWriteTime=" + new Date(this.I1) + ",changeTime=" + new Date(this.J1) + ",extFileAttributes=0x" + e.c(this.D1, 4) + ",allocationSize=" + this.K1 + ",endOfFile=" + this.L1 + ",fileType=" + this.E1 + ",deviceState=" + this.F1 + ",directory=" + this.M1 + "]");
    }

    public final void u1(boolean z10) {
        this.N1 = z10;
    }
}
