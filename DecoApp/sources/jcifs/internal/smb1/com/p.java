package jcifs.internal.smb1.com;

import jcifs.internal.smb1.a;
import jcifs.internal.smb1.c;
import tl.g;
import ul.i;

public class p extends a implements i {
    private int A1;
    private int B1;
    private int C1;
    private int D1;
    private int E1;
    private int F1;
    private int G1;
    private int H1;
    private long I1;

    public p(g gVar) {
        super(gVar);
    }

    public p(g gVar, w wVar) {
        super(gVar, (c) wVar);
    }

    public long A() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        this.A1 = wl.a.a(bArr, i10);
        int i11 = i10 + 2;
        this.B1 = wl.a.a(bArr, i11);
        int i12 = i11 + 2;
        this.I1 = wl.a.e(bArr, i12);
        int i13 = i12 + 4;
        this.C1 = wl.a.b(bArr, i13);
        int i14 = i13 + 4;
        this.D1 = wl.a.a(bArr, i14);
        int i15 = i14 + 2;
        this.E1 = wl.a.a(bArr, i15);
        int i16 = i15 + 2;
        this.F1 = wl.a.a(bArr, i16);
        int i17 = i16 + 2;
        this.G1 = wl.a.a(bArr, i17);
        int i18 = i17 + 2;
        this.H1 = wl.a.b(bArr, i18);
        return (i18 + 6) - i10;
    }

    public long a() {
        return (long) l1();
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
        return o1();
    }

    public long e0() {
        return 0;
    }

    public final int k1() {
        return this.G1;
    }

    public final int l1() {
        return this.C1;
    }

    public final int m1() {
        return this.F1;
    }

    public final int n1() {
        return this.A1;
    }

    public final long o0() {
        return this.I1;
    }

    public final int o1() {
        return this.B1;
    }

    public final int p1() {
        return this.E1;
    }

    public final int q1() {
        return this.D1;
    }

    public final int r1() {
        return this.H1;
    }

    public String toString() {
        return new String("SmbComOpenAndXResponse[" + super.toString() + ",fid=" + this.A1 + ",fileAttributes=" + this.B1 + ",lastWriteTime=" + this.I1 + ",dataSize=" + this.C1 + ",grantedAccess=" + this.D1 + ",fileType=" + this.E1 + ",deviceState=" + this.F1 + ",action=" + this.G1 + ",serverFid=" + this.H1 + "]");
    }
}
