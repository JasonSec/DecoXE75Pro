package jcifs.internal.smb1.trans2;

import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import jcifs.smb.q;
import tl.g;
import yf.e;

public class f extends a {

    /* renamed from: n2  reason: collision with root package name */
    private int f91269n2;

    public f(g gVar, int i10) {
        super(gVar, c.f91090i1, (byte) 3);
        this.f91269n2 = i10;
        this.I1 = 2;
        this.J1 = 0;
        this.K1 = 0;
        this.L1 = e.f68397p0;
        this.M1 = 0;
    }

    private static int u1(int i10) {
        if (i10 == -1) {
            return 1;
        }
        if (i10 == 3) {
            return q.f91968n1;
        }
        throw new IllegalArgumentException("Unhandled information level");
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
        return 0;
    }

    /* access modifiers changed from: protected */
    public int s1(byte[] bArr, int i10) {
        wl.a.f((long) u1(this.f91269n2), bArr, i10);
        return (i10 + 2) - i10;
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        bArr[i10] = g1();
        bArr[i10 + 1] = 0;
        return 2;
    }

    public String toString() {
        return new String("Trans2QueryFSInformation[" + super.toString() + ",informationLevel=0x" + jcifs.util.e.c(this.f91269n2, 3) + "]");
    }
}
