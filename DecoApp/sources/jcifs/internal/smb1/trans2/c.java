package jcifs.internal.smb1.trans2;

import jcifs.internal.smb1.trans.a;
import jcifs.util.e;
import tl.g;

public class c extends a {

    /* renamed from: n2  reason: collision with root package name */
    private int f91261n2;

    /* renamed from: o2  reason: collision with root package name */
    private int f91262o2 = 260;

    /* renamed from: p2  reason: collision with root package name */
    private int f91263p2;

    /* renamed from: q2  reason: collision with root package name */
    private int f91264q2 = 0;

    /* renamed from: r2  reason: collision with root package name */
    private String f91265r2;

    /* renamed from: s2  reason: collision with root package name */
    private long f91266s2;

    public c(g gVar, int i10, int i11, String str, int i12, int i13) {
        super(gVar, jcifs.internal.smb1.c.f91090i1, (byte) 2);
        this.f91261n2 = i10;
        this.f91263p2 = i11;
        this.f91265r2 = str;
        this.K1 = 8;
        this.f91266s2 = (long) i12;
        this.L1 = i13;
        this.M1 = 0;
    }

    /* access modifiers changed from: protected */
    public int i1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int j1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int k1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    public void m1(int i10, String str) {
        super.reset();
        this.f91263p2 = i10;
        this.f91265r2 = str;
        this.f91107p0 = 0;
    }

    /* access modifiers changed from: protected */
    public int r1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int s1(byte[] bArr, int i10) {
        wl.a.f((long) this.f91261n2, bArr, i10);
        int i11 = i10 + 2;
        wl.a.f(this.f91266s2, bArr, i11);
        int i12 = i11 + 2;
        wl.a.f((long) this.f91262o2, bArr, i12);
        int i13 = i12 + 2;
        wl.a.g((long) this.f91263p2, bArr, i13);
        int i14 = i13 + 4;
        wl.a.f((long) this.f91264q2, bArr, i14);
        int i15 = i14 + 2;
        return (i15 + d1(this.f91265r2, bArr, i15)) - i10;
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        bArr[i10] = g1();
        bArr[i10 + 1] = 0;
        return 2;
    }

    public String toString() {
        return new String("Trans2FindNext2[" + super.toString() + ",sid=" + this.f91261n2 + ",searchCount=" + w0().v0() + ",informationLevel=0x" + e.c(this.f91262o2, 3) + ",resumeKey=0x" + e.c(this.f91263p2, 4) + ",flags=0x" + e.c(this.f91264q2, 2) + ",filename=" + this.f91265r2 + "]");
    }
}
