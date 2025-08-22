package jcifs.internal.smb1.trans2;

import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import jcifs.util.e;
import tl.g;

public class h extends a {

    /* renamed from: n2  reason: collision with root package name */
    private final int f91270n2;

    public h(g gVar, String str, int i10) {
        super(gVar, c.f91090i1, (byte) 5);
        this.C0 = str;
        this.f91270n2 = i10;
        this.J1 = 0;
        this.K1 = 2;
        this.L1 = 40;
        this.M1 = 0;
    }

    static long u1(int i10) {
        if (i10 == 4) {
            return 257;
        }
        if (i10 == 5) {
            return 258;
        }
        if (i10 == 20) {
            return 260;
        }
        throw new IllegalArgumentException("Unsupported information level " + i10);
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
        wl.a.f(u1(this.f91270n2), bArr, i10);
        int i11 = i10 + 2;
        int i12 = i11 + 1;
        bArr[i11] = 0;
        int i13 = i12 + 1;
        bArr[i12] = 0;
        int i14 = i13 + 1;
        bArr[i13] = 0;
        int i15 = i14 + 1;
        bArr[i14] = 0;
        return (i15 + d1(this.C0, bArr, i15)) - i10;
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        bArr[i10] = g1();
        bArr[i10 + 1] = 0;
        return 2;
    }

    public String toString() {
        return new String("Trans2QueryPathInformation[" + super.toString() + ",informationLevel=0x" + e.c(this.f91270n2, 3) + ",filename=" + this.C0 + "]");
    }
}
