package jcifs.internal.smb1.trans2;

import jcifs.internal.dfs.d;
import jcifs.internal.smb1.trans.b;
import tl.g;

public class e extends b {
    public static final int T1 = 2;
    public static final int U1 = 4;
    public static final int V1 = 0;
    public static final int W1 = 1;
    private final d S1 = new d();

    public e(g gVar) {
        super(gVar);
        u1((byte) 16);
    }

    public boolean H0() {
        return true;
    }

    /* access modifiers changed from: protected */
    public int l1(byte[] bArr, int i10, int i11) {
        return (this.S1.f(bArr, i10, i11) + i10) - i10;
    }

    /* access modifiers changed from: protected */
    public int m1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int n1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    public String toString() {
        return new String("Trans2GetDfsReferralResponse[" + super.toString() + ",buffer=" + this.S1 + "]");
    }

    /* access modifiers changed from: protected */
    public int v1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int w1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int x1(byte[] bArr, int i10) {
        return 0;
    }

    public d y1() {
        return this.S1;
    }
}
