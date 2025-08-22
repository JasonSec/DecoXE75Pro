package jcifs.internal.smb1.trans2;

import jcifs.internal.dfs.c;
import jcifs.internal.smb1.trans.a;
import tl.g;

public class d extends a {

    /* renamed from: n2  reason: collision with root package name */
    private int f91267n2 = 3;

    /* renamed from: o2  reason: collision with root package name */
    private final c f91268o2;

    public d(g gVar, String str) {
        super(gVar, jcifs.internal.smb1.c.f91090i1, (byte) 16);
        this.f91268o2 = new c(str, 3);
        this.J1 = 0;
        this.K1 = 0;
        this.L1 = 4096;
        this.M1 = 0;
    }

    public boolean H0() {
        return true;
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
        return (this.f91268o2.p(bArr, i10) + i10) - i10;
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        bArr[i10] = g1();
        bArr[i10 + 1] = 0;
        return 2;
    }

    public String toString() {
        return new String("Trans2GetDfsReferral[" + super.toString() + ",maxReferralLevel=0x" + this.f91267n2 + ",filename=" + this.C0 + "]");
    }
}
