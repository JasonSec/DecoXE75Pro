package jcifs.internal.smb1.trans2;

import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import vl.g;

public class j extends a {

    /* renamed from: n2  reason: collision with root package name */
    private final int f91271n2;

    /* renamed from: o2  reason: collision with root package name */
    private final g f91272o2;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public j(tl.g r12, int r13, int r14, long r15, long r17, long r19) {
        /*
            r11 = this;
            vl.b r10 = new vl.b
            r7 = 0
            r0 = r14
            r9 = r0 | 128(0x80, float:1.794E-43)
            r0 = r10
            r1 = r15
            r3 = r19
            r5 = r17
            r0.<init>(r1, r3, r5, r7, r9)
            r0 = r11
            r1 = r12
            r2 = r13
            r11.<init>(r12, r13, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.internal.smb1.trans2.j.<init>(tl.g, int, int, long, long, long):void");
    }

    public j(tl.g gVar, int i10, g gVar2) {
        super(gVar, c.f91090i1, (byte) 8);
        this.f91271n2 = i10;
        this.f91272o2 = gVar2;
        this.K1 = 6;
        this.L1 = 0;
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

    /* access modifiers changed from: protected */
    public int r1(byte[] bArr, int i10) {
        int p10 = this.f91272o2.p(bArr, i10) + i10;
        wl.a.h(0, bArr, p10);
        return (p10 + 6) - i10;
    }

    /* access modifiers changed from: protected */
    public int s1(byte[] bArr, int i10) {
        wl.a.f((long) this.f91271n2, bArr, i10);
        int i11 = i10 + 2;
        wl.a.f(h.u1(this.f91272o2.e()), bArr, i11);
        int i12 = i11 + 2;
        wl.a.f(0, bArr, i12);
        return (i12 + 2) - i10;
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        bArr[i10] = g1();
        bArr[i10 + 1] = 0;
        return 2;
    }

    public String toString() {
        return new String("Trans2SetFileInformation[" + super.toString() + ",fid=" + this.f91271n2 + "]");
    }
}
